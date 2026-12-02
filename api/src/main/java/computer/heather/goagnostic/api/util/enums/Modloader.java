package computer.heather.goagnostic.api.util.enums;

/**
 * Modloaders that can be represented by a Go!Agnostic target.
 * The presence of a modloader here doesn't mean there's a build target for it yet!
 * See {@link computer.heather.goagnostic.api.annotations.Mod.Target} for available targets.
 */
public enum Modloader {
    
    /** Fabric. */
    FABRIC,
    /** Forge. */
    FORGE,
    /** NeoForge. */
    NEOFORGE,
    /** Spigot. */
    SPIGOT

}
