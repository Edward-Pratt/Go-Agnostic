package computer.heather.goagnostic.api.util.server;

import java.io.File;
import java.util.StringJoiner;
import java.util.function.Consumer;

import computer.heather.goagnostic.api.command.CommandResult;
import computer.heather.goagnostic.api.command.CommandSource;
import computer.heather.goagnostic.api.util.player.Player;

/**
 * The interface for interacting with the Minecraft server. Some methods require an active server;
 * behaviour outside its lifecycle depends on the target. Mod authors are responsible for thread safety.
 */
public interface Server extends CommandSource {
    
    /**
     * @return false, as this command source is the server.
     */
    default boolean isPlayer() {
        return false;
    }

    /**
     * @return whether this is a dedicated server rather than an integrated server.
     */
    boolean isDedicated();

    /**
     * @return the root directory of the currently loaded world. May be relative to Minecraft's working
     *     directory; use {@link File#getAbsoluteFile()} if an absolute path is required.
     */
    File getWorldDir();

    /**
     * Run a command as a privileged server source, independently of the source that triggered your mod.
     * Don't rely on relative coordinates, as the execution position varies between targets.
     * Only captures output sent before the command returns. Use {@link #executeCommand(String, Consumer)} for
     * commands that reply later.
     * @param command the command to run, without a leading slash.
     * @return the captured output and Minecraft's reported success.
     */
    default CommandResult executeCommand(String command) {
        StringJoiner joiner = new StringJoiner("\n");
        boolean success = executeCommand(command, joiner::add);
        return new CommandResult(joiner.toString(), success);
    }

    /**
     * Run a command as a privileged server source, passing on its output as it arrives. Use this for commands
     * that reply later, such as those from mods that do their work on another thread.
     * Don't rely on relative coordinates, as the execution position varies between targets.
     * @param command the command to run, without a leading slash.
     * @param output receives each message the command sends, never null. May be called from ANY thread, and may
     *     still be called after this method has returned!
     * @return whether Minecraft reported success. This doesn't mean all of the output has arrived.
     */
    boolean executeCommand(String command, Consumer<String> output);
    
    /**
     * @return a snapshot of the currently connected players, in no guaranteed order.
     *     The array isn't updated as players join or leave.
     */
    Player[] getPlayers();


}
