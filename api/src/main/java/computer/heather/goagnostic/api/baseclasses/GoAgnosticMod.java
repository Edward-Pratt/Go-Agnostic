package computer.heather.goagnostic.api.baseclasses;

import java.util.function.Consumer;
import java.util.function.Supplier;

import computer.heather.goagnostic.api.annotations.Mod;
import computer.heather.goagnostic.api.util.player.Player;
import computer.heather.goagnostic.api.util.server.Server;

/**
 * Base class for a Go!Agnostic mod. Annotate your subclass with
 * {@link computer.heather.goagnostic.api.annotations.Mod} and override the event methods you need.
 * The default event methods do nothing.
 */
public class GoAgnosticMod {

    /*
    
    Hi! 
    Use @override to override any of the below non-final methods in your own mod class.
    Anything that's not a valid override will be ignored by Go!Agnostic. That of course doesn't mean you can't have them present and use them on your own, they just won't be called by Go!Agnostic.

    Logger class here means there's a simple logger - Go!Agnostic will map these to each separate modloader / version's logging system for you.

    Non-abstract methods do not have to be overridden! Depending on the method they'll either do nothing or have some basic default behaviour.
    Abstract methods of course must be overriden.

    Final non-internal methods are there to be used as desired.

    Some methods are internal and shouldn't be interacted with. 

    */
    

    /**
     * The mod's display name.
     */
    public final String MOD_NAME;
    /**
     * The mod's ID.
     */
    public final String MOD_ID;
    /**
     * The logger provided by the target adapter.
     */
    public final Logger LOGGER;

    private Mod.Target target;

    private Supplier<Server> serverSupplier;

    private static GoAgnosticMod INSTANCE;


    //Instance shenanigans to let the mod instance be accessible anywhere.
    //Instance can only ever be set once!
    /**
     * @return the singleton mod instance, or null before it has been constructed.
     */
    public static GoAgnosticMod getInstance() {
        return INSTANCE;
    }

    private static void setInstance(GoAgnosticMod instance) throws Exception {
        if (INSTANCE == null) INSTANCE = instance;
        //Not throwing error and instead silently ignoring - as on integrated servers this gets called twice and either can be used.
    }

    /**
     * Construct the mod. Go!Agnostic supplies these values when instantiating your subclass.
     * Don't construct additional mod instances yourself.
     * @param modName the mod's display name.
     * @param modId the mod's ID.
     * @param logger the logger provided by Go!Agnostic.
     * @throws Exception if initialisation fails.
     */
    public GoAgnosticMod(String modName, String modId, Logger logger) throws Exception {
        MOD_NAME = modName;
        MOD_ID = modId;
        LOGGER = logger;
        setInstance(this);
    }

    /*
    Let's put lifecycle events in here - other events may be elsewhere?
    Default implementation for all does nothing, but can be overridden as desired.
    What even counts as lifecycle for this? Do tick events count?
    */

    /**
     * Called when a server starts loading.
     */
    public void onServerStarting() {
        // Default implementation does nothing
    }

    /**
     * Called once the server has started.
     */
    public void onServerStarted() {
        // Default implementation does nothing
    }

    /**
     * Called when the server is stopping.
     */
    public void onServerStopping() {
        // Default implementation does nothing
    }

    /**
     * Called at the start of each server tick.
     */
    public void serverTick() {
        //Again, default implementation does nothing
    }

    /**
     * Called when a player joins the server.
     * @param player the player joining.
     */
    public void playerJoin(Player player) {
        //last comment of this type
    }
    
    /**
     * Called when a player leaves the server.
     * @param player the player leaving.
     */
    public void playerLeave(Player player) {
        
    }


    /**
     * Obtain the target this instance of the mod is running on, rather than all targets it was built for.
     * This is set after your mod's constructor has completed, so don't use it in your constructor!
     * @return the current concrete target, or null before it has been set. Sentinel selectors are never returned.
     */
    public final Mod.Target getTarget() {
        return target;
    }


    /**
     * Obtain the server interface at any time. Individual server methods may not be safe outside an active
     * server lifecycle; behaviour in that case depends on the target.
     * @return the server interface.
     */
    public final Server getServer() {
        return serverSupplier.get();
    }

    /**
     * Internal! Not intended for use by mod authors. Set the target returned by {@link #getTarget()}.
     * @param target the target this instance of the mod is running on.
     */
    public final void internal_setTarget(Mod.Target target) {
        this.target = target;
    }

    /**
     * Internal! Not intended for use by mod authors. Set the supplier used by {@link #getServer()}.
     * @param supplier the supplier of server interfaces.
     */
    public final void internal_setServerSupplier(Supplier<Server> supplier) {
        this.serverSupplier = supplier;
    }


    //Logger class, this is a good spot for it I think

    /**
     * A simple logger mapped to the target modloader's logging system. You can also supply your own logging functions.
     */
    public static final class Logger {

        /**
         * Construct a logger using the supplied logging functions.
         * @param info the info logging function.
         * @param warn the warning logging function.
         * @param error the error logging function.
         */
        public Logger(Consumer<String> info, Consumer<String> warn, Consumer<String> error) {
            this.info = info;
            this.warn = warn;
            this.error = error;
        }

        private final Consumer<String> info;
        private final Consumer<String> warn;
        private final Consumer<String> error;

        /**
         * Log an informational message.
         * @param message the message to log.
         */
        public void info(String message) {
            info.accept(message);
        }

        /**
         * Log a warning.
         * @param message the message to log.
         */
        public void warn(String message) {
            warn.accept(message);
        }

        /**
         * Log an error.
         * @param message the message to log.
         */
        public void error(String message) {
            error.accept(message);
        }


    }





}
