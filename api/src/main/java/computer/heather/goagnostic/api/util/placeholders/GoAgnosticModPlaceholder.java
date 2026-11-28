package computer.heather.goagnostic.api.util.placeholders;

import computer.heather.goagnostic.api.baseclasses.GoAgnosticMod;

/**
 * Internal! Not intended for use by mod authors. Placeholder for the mod class during template generation.
 */
public class GoAgnosticModPlaceholder extends GoAgnosticMod{

    /**
     * Internal! Construct the placeholder mod instance.
     * @param modName the mod name.
     * @param modId the mod ID.
     * @param logger the mod logger.
     * @throws Exception if initialisation fails.
     */
    public GoAgnosticModPlaceholder(String modName, String modId, Logger logger) throws Exception {
        super(modName, modId, logger);
    }
    
}
