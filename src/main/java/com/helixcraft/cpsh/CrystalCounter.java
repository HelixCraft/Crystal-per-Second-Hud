package com.helixcraft.cpsh;

import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Crystal counter using a time-window approach.
 * Stores timestamps of crystal destructions and calculates count per second.
 */
public class CrystalCounter {
    // Time window in milliseconds (1 second)
    private static final long TIME_WINDOW_MS = 1000L;
    // Update interval in milliseconds (0.1 second)
    public static final long UPDATE_INTERVAL_MS = 100L;
    
    // Thread-safe deque to store timestamps
    private final ConcurrentLinkedDeque<Long> timestamps = new ConcurrentLinkedDeque<>();
    
    // Current count for display (updated every 100ms)
    private final AtomicInteger currentCount = new AtomicInteger(0);
    
    /**
     * Record a crystal destruction event at the current time.
     */
    public void recordCrystalDestroyed() {
        long now = System.currentTimeMillis();
        timestamps.add(now);
        // Clean old entries immediately for accuracy
        cleanOldTimestamps(now);
    }
    
    /**
     * Update the current count by removing old timestamps and counting remaining.
     * Should be called every 100ms.
     * @return current crystals per second
     */
    public int update() {
        long now = System.currentTimeMillis();
        cleanOldTimestamps(now);
        int count = timestamps.size();
        currentCount.set(count);
        return count;
    }
    
    /**
     * Get current count without updating.
     */
    public int getCurrentCount() {
        return currentCount.get();
    }
    
    /**
     * Remove timestamps outside the 1-second window.
     */
    private void cleanOldTimestamps(long now) {
        Long first;
        while ((first = timestamps.peekFirst()) != null && now - first > TIME_WINDOW_MS) {
            timestamps.removeFirst();
        }
    }
    
    /**
     * Reset counter (e.g., on world change).
     */
    public void reset() {
        timestamps.clear();
        currentCount.set(0);
    }
}