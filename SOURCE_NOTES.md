RyucacClient 0.5.0 source update.
Based on the supplied 0.4.0 source archive. Added thirty additional read-only HUD diagnostics to ClientModules and wired each to the existing HUD renderer. These are local informational readouts; they do not automate combat, movement, inventory actions, or send gameplay packets. Existing Meteor-derived entries remain catalog-only unless explicitly implemented.

BUILD STATUS
This is a source archive, not an installable mod JAR. The source lineage did not include Gradle build files, Gradle wrapper, Fabric Loom setup, or pinned dependency versions. A complete matching Fabric project is required to build and test against Minecraft 1.21.11.
