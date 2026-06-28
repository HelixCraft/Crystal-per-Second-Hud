# SKILL_CORRECTIONS.md

## Fabric Development Skill (minecraft-fabric-yarn)

### 1. ModMenu Integration Guide – Kotlin/Groovy DSL Inconsistency

**File:** `guides/modmenu-integration.md`

**Problem:** Section 5 (Stonecutter) shows the `modCompileOnly` dependency
in Kotlin DSL syntax (`${property("deps.modmenu")}` with parentheses and
double quotes), while the entire rest of the skill and all examples use
Groovy DSL. The skill has no Kotlin DSL projects anywhere else.

**Why it matters:** A user copying the Kotlin syntax into a Groovy
`build.gradle` gets a compile error. Groovy DSL requires single quotes
for the property key: `property('deps.modmenu')`.

**Correction:** Change the Stonecutter section's dependency snippet to
Groovy DSL to match the rest of the skill:

```groovy
modCompileOnly "com.terraformersmc:modmenu:${property('deps.modmenu')}"
```

### 2. ModMenu Integration Guide – `repositories` Block Ambiguity

**File:** `guides/modmenu-integration.md`

**Problem:** The guide tells users to add the Terraformers maven to the
`repositories {}` block but doesn't distinguish between the project-level
`repositories {}` and `publishing.repositories {}`. In a Stonecutter
central `build.gradle` with an existing `publishing { repositories {} }`
block, it's easy to accidentally add the maven to the wrong block, which
causes dependency resolution failures.

**Why it matters:** A misplaced `repositories {}` entry silently doesn't
get used for dependency resolution, leading to confusing "not found"
errors. This happened during implementation.

**Correction:** Add a note clarifying that the Terraformers maven must go
in the **project-level** `repositories {}` block (outside `publishing`),
and show both blocks explicitly if both exist:

```groovy
repositories { // project-level — ModMenu goes here
    maven { name = "Terraformers"; url = "https://maven.terraformersmc.com/" }
}

publishing {
    repositories {} // publishing-only — NOT here
}
```

### 3. ModMenu Integration Guide – `modCompileOnly` Behaviour with 26.1

**File:** `guides/modmenu-integration.md`

**Problem:** The guide states `modCompileOnly` works for all versions but
doesn't verify it against the 26.1 Loom setup (where Fabric Loom 1.17
switched from `modImplementation` to `implementation` for regular mod
dependencies). `modCompileOnly` still works, but the guide should note
that it's been verified for both pre-26.1 and 26.1+ Loom.

**Why it matters:** Developers targeting 26.1 may hesitate to use
`modCompileOnly` if they see the rest of the build script using
`implementation` instead of `modImplementation` for that version.

**Correction:** `modCompileOnly` does NOT work on 26.1+ — Loom 1.17
dropped `modCompileOnly`. Use `compileOnly` instead. Add a version-
conditional branch:

```groovy
if (sc.current.parsed >= "26.1") {
    compileOnly "com.terraformersmc:modmenu:${property('deps.modmenu')}"
} else {
    modCompileOnly "com.terraformersmc:modmenu:${property('deps.modmenu')}"
}
```
