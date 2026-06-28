package com.helixcraft.cpsh;

import java.util.concurrent.ConcurrentLinkedDeque;

public class CrystalCounter {
    public static final long RESET_TIMEOUT_MS = 500L;
    public static final long SMOOTHED_WINDOW_MS = 1000L;
    private static final int MAX_SAMPLES = 3;
    private static final long MIN_INTERVAL_MS = 50L;
    private static final int MAX_CPS = 20;

    private final ConcurrentLinkedDeque<Long> timestamps = new ConcurrentLinkedDeque<>();

    private final double[] lastCpsValues = new double[MAX_SAMPLES];
    private int sampleCount = 0;
    private int sampleIndex = 0;
    private long lastBreakTime = 0;
    private boolean hasFirstBreak = false;

    private int currentDisplayCps = 0;
    private boolean useSmoothed = false;

    public void setUseSmoothed(boolean smoothed) {
        this.useSmoothed = smoothed;
        if (smoothed) {
            currentDisplayCps = timestamps.size();
        } else {
            updateInstantDisplayCps();
        }
    }

    public void recordCrystalDestroyed() {
        long now = System.currentTimeMillis();
        timestamps.add(now);

        if (!hasFirstBreak) {
            hasFirstBreak = true;
            lastBreakTime = now;
        } else {
            long interval = now - lastBreakTime;
            lastBreakTime = now;

            if (interval > RESET_TIMEOUT_MS) {
                sampleCount = 0;
                sampleIndex = 0;
            } else {
                interval = Math.max(interval, MIN_INTERVAL_MS);
                double cps = Math.min(1000.0 / interval, MAX_CPS);
                lastCpsValues[sampleIndex] = cps;
                sampleIndex = (sampleIndex + 1) % MAX_SAMPLES;
                if (sampleCount < MAX_SAMPLES) {
                    sampleCount++;
                }
            }
        }

        updateDisplayCps();
    }

    public int update() {
        long now = System.currentTimeMillis();
        cleanOldTimestamps(now);

        if (useSmoothed) {
            currentDisplayCps = timestamps.size();
        } else {
            if (hasFirstBreak && now - lastBreakTime > RESET_TIMEOUT_MS) {
                reset();
            }
        }
        return currentDisplayCps;
    }

    public int getCurrentCount() {
        return currentDisplayCps;
    }

    private void updateDisplayCps() {
        if (useSmoothed) {
            currentDisplayCps = timestamps.size();
        } else {
            updateInstantDisplayCps();
        }
    }

    private void updateInstantDisplayCps() {
        if (sampleCount == 0) {
            currentDisplayCps = hasFirstBreak ? 1 : 0;
        } else if (sampleCount == 1) {
            int idx = sampleIndex == 0 ? MAX_SAMPLES - 1 : sampleIndex - 1;
            currentDisplayCps = (int) Math.round(lastCpsValues[idx]);
        } else {
            double sum = 0;
            for (int i = 0; i < sampleCount; i++) {
                sum += lastCpsValues[i];
            }
            currentDisplayCps = (int) Math.round(sum / sampleCount);
        }
    }

    private void cleanOldTimestamps(long now) {
        Long first;
        while ((first = timestamps.peekFirst()) != null && now - first > SMOOTHED_WINDOW_MS) {
            timestamps.removeFirst();
        }
    }

    public void reset() {
        timestamps.clear();
        sampleCount = 0;
        sampleIndex = 0;
        hasFirstBreak = false;
        lastBreakTime = 0;
        currentDisplayCps = 0;
    }
}
