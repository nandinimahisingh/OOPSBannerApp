/**
 * OOPSBannerApp UC7 – Store Character Pattern in a Class
 *
 * This use case extends UC6 by implementing a CharacterPatternMap class
 * to encapsulate character-to-pattern mappings.
 *
 * @author Developer
 * @version 7.0
 */

public class OOPSBannerUC7 {

    /**
     * CharacterPatternMap – Inner static class for storing character-to-pattern mappings
     * Encapsulates a single character and its corresponding ASCII art pattern.
     */
    static class CharacterPatternMap {

        private Character character;
        private String[] pattern;

        /**
         * Constructor to initialize character and pattern
         * @param character the character to be mapped
         * @param pattern ASCII art representation (7 lines)
         */
        public CharacterPatternMap(Character character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        /**
         * @return mapped character
         */
        public Character getCharacter() {
            return character;
        }

        /**
         * @return ASCII pattern of character
         */
        public String[] getPattern() {
            return pattern;
        }
    }

    /**
     * Creates and initializes CharacterPatternMap array
     * @return array containing O, P, S and space patterns
     */
    public static CharacterPatternMap[] createCharacterPatternMaps() {

        CharacterPatternMap[] charMaps = new CharacterPatternMap[4];

        // O Pattern
        charMaps[0] = new CharacterPatternMap('O', new String[]{
                "  *****  ",
                " **   ** ",
                "**     **",
                "**     **",
                "**     **",
                " **   ** ",
                "  *****  "
        });

        // P Pattern
        charMaps[1] = new CharacterPatternMap('P', new String[]{
                "******   ",
                "**   **  ",
                "**   **  ",
                "******   ",
                "**       ",
                "**       ",
                "**       "
        });

        // S Pattern
        charMaps[2] = new CharacterPatternMap('S', new String[]{
                " ******  ",
                "**       ",
                "**       ",
                " *****   ",
                "      ** ",
                "      ** ",
                " ******  "
        });

        // Space Pattern
        charMaps[3] = new CharacterPatternMap(' ', new String[]{
                "   ",
                "   ",
                "   ",
                "   ",
                "   ",
                "   ",
                "   "
        });

        return charMaps;
    }

    /**
     * Retrieves ASCII pattern for given character
     * @param ch character to lookup
     * @param charMaps array of CharacterPatternMap
     * @return pattern array
     */
    public static String[] getCharacterPattern(char ch, CharacterPatternMap[] charMaps) {

        for (CharacterPatternMap map : charMaps) {
            if (map.getCharacter() == ch) {
                return map.getPattern();
            }
        }

        // return space pattern if not found
        return getCharacterPattern(' ', charMaps);
    }

    /**
     * Prints message as ASCII banner
     * @param message text to print
     * @param charMaps pattern mappings
     */
    public static void printMessage(String message, CharacterPatternMap[] charMaps) {

        for (int row = 0; row < 7; row++) {

            StringBuilder line = new StringBuilder();

            for (int i = 0; i < message.length(); i++) {
                String[] pattern = getCharacterPattern(message.charAt(i), charMaps);
                line.append(pattern[row]).append("  ");
            }

            System.out.println(line);
        }
    }

    /**
     * Main method – Entry point
     */
    public static void main(String[] args) {

        CharacterPatternMap[] charMaps = createCharacterPatternMaps();

        String message = "OOPS";

        printMessage(message, charMaps);
    }
}