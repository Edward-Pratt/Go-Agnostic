package computer.heather.goagnostic.api.command;

/**
 * A command source represented by either a player or the server.
 * Non-player sources are represented by the server, even if the original source wasn't the console.
 */
public interface CommandSource {
    
    /**
     * @return whether this source is a player.
     */
    public boolean isPlayer();

    /**
     * Send a message to this represented source, either the player or the server console.
     * When replying to a command, prefer {@link CommandContext#sendMessage(String)} so non-player
     * sources represented by the server still receive the response directly.
     * @param message the message to send.
     */
    public void sendMessage(String message);

    /**
     * @return the permission level of this source, from 0 to 4. Server sources report 4.
     */
    public int permissionLevel();
}
