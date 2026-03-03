public class OOPSBannerApp {

    static class CharacterPattern {
        private char character;
        private String[] pattern;

        public CharacterPattern(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public char getCharacter() {
            return character;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

    public static CharacterPattern[] getCharacterPatterns() {
        return new CharacterPattern[] {
            new CharacterPattern('O', new String[] {
                "  000  ",
                " 0   0 ",
                "0     0",
                "0     0",
                "0     0",
                " 0   0 ",
                "  000  "
            }),
            new CharacterPattern('P', new String[] {
                "  000  ",
                " 0   0 ",
                " 0   0 ",
                "  000  ",
                " 0     ",
                " 0     ",
                " 0     "
            }),
            new CharacterPattern('S', new String[] {
                "  000  ",
                " 0   0 ",
                "0     0",
                "  000  ",
                "      0",
                " 0   0 ",
                "  000  "
            })
        };
    }

    public static String assembleBanner() {
        StringBuilder banner = new StringBuilder();
        CharacterPattern[] patterns = getCharacterPatterns();
        for (int line = 0; line < 7; line++) {
            for (CharacterPattern pattern : patterns) {
                banner.append(pattern.getPattern()[line]).append("   ");
            }
            banner.append("\n");
        }
        return banner.toString();
    }

    public static void printBanner() {
        System.out.println(assembleBanner());
    }

    public static void main(String[] args) {
        printBanner();
    }
}