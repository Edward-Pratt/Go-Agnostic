package computer.heather.goagnostic.api.command.args;

import computer.heather.goagnostic.api.baseclasses.GoAgnosticMod;
import computer.heather.goagnostic.api.util.StringReader;
import computer.heather.goagnostic.api.util.StringReader.ParseException;
import computer.heather.goagnostic.api.util.player.Player;

/**
 * The supported command argument types. Use these with
 * {@link computer.heather.goagnostic.api.annotations.Command.Argument}.
 */
public enum ArgumentType {

    //String types
    /**
     * A single unquoted word, returned as a String.
     */
    WORD,
    /**
     * The remainder of the input, returned as a String. Must be the last argument.
     */
    GREEDY_STRING,
    /**
     * A single word or quoted string, returned as a String.
     */
    QUOTABLE_STRING,

    //Int
    /**
     * A signed 32-bit integer, returned as an Integer.
     */
    INTEGER,

    //Player
    /**
     * A single online {@link Player}. Older targets accept an exact username or UUID;
     * Brigadier targets also support single-player selectors such as <code>@p</code>.
     */
    PLAYER,

    //Boolean
    /**
     * A boolean value (true or false), returned as a Boolean.
     */
    BOOLEAN;

    //What else do we need?

    /**
     * Parse this argument type using Go!Agnostic's own parser rather than Brigadier.
     * The reader is advanced as input is consumed. Player parsing requires access to the server.
     * @param reader the reader to parse from, positioned at the argument.
     * @return the parsed value of the Java type described by this constant.
     * @throws ParseException For when a value cannot be parsed into the expected type.
     */
    public Object parse(StringReader reader) throws ParseException {

        switch(this) {
			case BOOLEAN:
				return reader.readBoolean();
			case GREEDY_STRING:
				return reader.readAll();
			case INTEGER:
				return reader.readInt();
			case PLAYER: {
                Player[] players = GoAgnosticMod.getInstance().getServer().getPlayers();
                String username = reader.readString(); 
                for (Player player : players) {
                    //Check username and then UUID.
                    if (player.getName().equals(username)) return player;
                    if (player.getUUID().equals(username)) return player;
                }
                //Throw if player couldn't be found
                throw new ParseException("Could not find an online player matching username/uuid!", username);
            }
			case QUOTABLE_STRING:
				return reader.readString();
			case WORD:
                return reader.readUnquotedString();            
        }

        return null;
        
    }

}