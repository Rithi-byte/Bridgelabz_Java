package designPattern;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * 11. Flyweight Pattern
 *
 * Save memory by sharing common data between many small objects.
 * A document has many characters but only a few distinct fonts.
 *  1. Create Font class (shared object).
 *  2. Create FontFactory to reuse fonts.
 *  3. Create Character class with position.
 *  4. Use shared Font objects.
 */
public class FlyweightPattern {

    // Shared (intrinsic) data: immutable so it is safe to share
    static final class Font {
        private final String fontFamily;
        private final int fontSize;

        Font(String fontFamily, int fontSize) {
            this.fontFamily = fontFamily;
            this.fontSize = fontSize;
        }

        @Override
        public String toString() {
            return fontFamily + " " + fontSize + "pt";
        }
    }

    // Creates each Font only once and reuses it afterwards
    static class FontFactory {
        private static final Map<String, Font> fontCache = new HashMap<>();

        static Font getFont(String fontFamily, int fontSize) {
            String cacheKey = fontFamily + "-" + fontSize;
            // Create the font only if it does not exist yet
            if (!fontCache.containsKey(cacheKey)) {
                fontCache.put(cacheKey, new Font(fontFamily, fontSize));
                System.out.println("Created new font: " + cacheKey);
            }
            return fontCache.get(cacheKey);
        }

        static int getCreatedFontCount() {
            return fontCache.size();
        }
    }

    // Unique (extrinsic) data per character: symbol and position.
    // Inside this file "Character" means this class, not java.lang.Character.
    static class Character {
        private final char symbol;
        private final int rowPosition;
        private final int columnPosition;
        private final Font sharedFont;

        Character(char symbol, int rowPosition, int columnPosition, Font sharedFont) {
            this.symbol = symbol;
            this.rowPosition = rowPosition;
            this.columnPosition = columnPosition;
            this.sharedFont = sharedFont;
        }

        void display() {
            System.out.println("'" + symbol + "' at (" + rowPosition + "," + columnPosition + ") in " + sharedFont);
        }
    }

    public static void main(String[] args) {
        String headingText = "HELLO";
        String bodyText = "world";
        List<Character> documentCharacters = new ArrayList<>();

        // All heading characters share one font object
        for (int columnIndex = 0; columnIndex < headingText.length(); columnIndex++) {
            documentCharacters.add(new Character(headingText.charAt(columnIndex), 1, columnIndex,
                    FontFactory.getFont("Arial", 24)));
        }

        // All body characters share a second font object
        for (int columnIndex = 0; columnIndex < bodyText.length(); columnIndex++) {
            documentCharacters.add(new Character(bodyText.charAt(columnIndex), 2, columnIndex,
                    FontFactory.getFont("Times New Roman", 12)));
        }

        for (Character documentCharacter : documentCharacters) {
            documentCharacter.display();
        }

        // 10 characters but only 2 font objects
        System.out.println("\nCharacters created: " + documentCharacters.size());
        System.out.println("Font objects created: " + FontFactory.getCreatedFontCount());
        System.out.println("First two characters share a font? "
                + (documentCharacters.get(0).sharedFont == documentCharacters.get(1).sharedFont));
    }
}