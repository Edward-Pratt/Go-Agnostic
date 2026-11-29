package computer.heather.goagnostic.api.util.chat;

/**
 * Minecraft's legacy chat colour and formatting codes, usable across all targets.
 */
public class ChatSymbols {
    

    /**
     * Formatting codes for chat text.
     */
    public static enum Formatting {
        //Shuffles each character repeatedly so it's impossible to read
        /**
         * Continuously scramble the displayed characters.
         */
        OBFUSCATED("§k"),
        //Emboldens the text
        /**
         * Display bold text.
         */
        BOLD("§l"),
        //Draws a line through the centre of the text vertically
        /**
         * Draw a line through the text.
         */
        STRIKETHROUGH("§m"),
        //Draws a line underneath the text
        /**
         * Draw a line beneath the text.
         */
        UNDERLINE("§n"),
        //Italicises the text  
        /**
         * Display italic text.
         */
        ITALIC("§o"),
        //Removes all formatting codes
        /**
         * Reset colour and formatting.
         */
        RESET("§r");

        private final String code;

        Formatting(String code) {
            this.code = code;
        }

        /**
         * @return the formatting code, including the section sign.
         */
        public String getCode() {
            return code;
        }

        /**
         * @return the formatting code, allowing direct concatenation with text.
         */
        @Override
        public String toString() {
            return code;
        }

    }

    //Fuck ignoring the U.
    /**
     * Colour codes for chat text.
     */
    public static enum Colour {

        /**
         * Black text.
         */
        BLACK("§0"),
        /**
         * Dark blue text.
         */
        DARK_BLUE("§1"),
        /**
         * Dark green text.
         */
        DARK_GREEN("§2"),
        /**
         * Dark aqua text.
         */
        DARK_AQUA("§3"),
        /**
         * Dark red text.
         */
        DARK_RED("§4"),
        /**
         * Dark purple text.
         */
        DARK_PURPLE("§5"),
        /**
         * Gold text.
         */
        GOLD("§6"),
        /**
         * Grey text.
         */
        GRAY("§7"),
        /**
         * Dark grey text.
         */
        DARK_GRAY("§8"),
        /**
         * Blue text.
         */
        BLUE("§9"),
        /**
         * Green text.
         */
        GREEN("§a"),
        /**
         * Aqua text.
         */
        AQUA("§b"),
        /**
         * Red text.
         */
        RED("§c"),
        /**
         * Light purple text.
         */
        LIGHT_PURPLE("§d"),
        /**
         * Yellow text.
         */
        YELLOW("§e"),
        /**
         * White text.
         */
        WHITE("§f");

        private final String code;

        Colour(String code) {
            this.code = code;
        }

        /**
         * @return the colour code, including the section sign.
         */
        public String getCode() {
            return code;
        }

        /**
         * @return the colour code, allowing direct concatenation with text.
         */
        @Override
        public String toString() {
            return code;
        }
    }

    
}
