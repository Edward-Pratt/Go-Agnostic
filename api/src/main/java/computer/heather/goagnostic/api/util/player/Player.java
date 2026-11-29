package computer.heather.goagnostic.api.util.player;

import computer.heather.goagnostic.api.command.CommandSource;

/*
Sometimes a mod needs to interact with a player in some capacity. Very little will be available here:
For now, name, uuid, coordinates, whether or not they're crouching, and sending messages
maybe at some point we could consider some basic item handling, somehow?
*/

/**
 * A player on the server. Prefer obtaining a fresh instance when needed rather than retaining references,
 * especially after the player has disconnected.
 */
public interface Player extends CommandSource {


    /**
     * @return the player's username.
     */
    public String getName();
    /**
     * @return the player's UUID as a string.
     */
    public String getUUID();
    
    /**
     * @return the player's X block coordinate.
     */
    public int getX();
    /**
     * @return the player's Y block coordinate.
     */
    public int getY();
    /**
     * @return the player's Z block coordinate.
     */
    public int getZ();

    /**
     * @return whether the player is crouching.
     */
    public boolean isCrouching();


    /**
     * @return true, as this command source is a player.
     */
    default boolean isPlayer() {
        return true;
    }

} 
