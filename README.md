# DeepTweaks

DeepTweaks is a NeoForge mod that collects focused quality-of-life and modpack-friendly tweaks into one configurable package. Every gameplay feature is intended to be individually toggleable so pack authors and players can keep only the pieces they want.

## Active Branches

- `1.21.1`: primary NeoForge development line for Minecraft 1.21.1 on NeoForge 21.1.219
- `fabric/1.21.1`: reserved for a later Fabric port
- `26.1`: reserved for a later NeoForge port
- `fabric/26.1`: reserved for a later Fabric port

## Local Development

- `./gradlew build` builds the jar and runs JUnit checks.
- `./gradlew runClient` launches a local client dev instance.
- `./gradlew runServer` launches a local dedicated server dev instance.
- `./gradlew runGameTestServer` runs registered game tests and exits with a failing code on regression.
- `./gradlew ci` runs the baseline verification suite used in CI.

The working test worlds and run directories for this thread live in the repository-local `.local/` folder so future work in this checkout keeps using the same local sandbox.

## Feature Model

The initial scaffold includes a feature registry plus a common config layer that will automatically create one toggle per registered tweak. No gameplay tweaks are shipped yet; the current commit sets the foundation so later feature work can land with config coverage, unit tests, and GameTests from the start.
