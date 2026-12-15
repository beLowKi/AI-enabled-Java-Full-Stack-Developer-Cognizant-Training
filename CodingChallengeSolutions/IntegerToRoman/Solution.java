package IntegerToRoman;

import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;

class Solution {

    public final Map<Character, Integer> ROMAN_NUMERALS = Map.of(
        'I', 1,
        'V', 5,
        'X', 10,
        'L', 50,
        'C', 100,
        'D', 500,
        'M', 1000
    );
    

    // Returns the largest roman numeral that fits the given number
    public Character largestRomanOf(
        int num, 
        TreeMap<Character, Integer> mapping
    ) {
        
        for (Map.Entry<Character, Integer> entry : mapping.descendingMap().entrySet()) {
            if ( entry.getValue() <= num ) {
                return entry.getKey();
            }
        }

        return null;
    }
    

    public boolean isPowOf10(int num) {
        double log = Math.log10(num);
        return (int)log == log;
    }
    
    
    // Returns the subtractive form of the given number.
    // Double as an "isSpecialCase" check; returning an empty
    // Optional if the number can't be converted to subtractive.
    public Optional<String> getSubtractiveForm(
        int num,
        TreeMap<Character, Integer> mapping
    ) {

        // Catches numbers greater than supported special cases
        // OR if they're a power of 10 OR half a power of 10 and 
        // thus never a special case.
        if ( num >= ROMAN_NUMERALS.get('M') || isPowOf10(num) || isPowOf10(num*2) ) {
            // System.out.println("Over 1000 || isPow10 || isPow10/2: " + num);
            return Optional.empty();
        };
        
        // Largest roman numeral character that fits in this number
        Character prevChar = largestRomanOf(num, mapping);
        
        // Getting the next roman numeral character
        // NOTE numbers > the max (1000) are caught by previous if statement
        Character nextChar = mapping.higherKey(prevChar);
        
        // Gets prior prevChar if not pow10
        // this is for numbers starting with 9
        if ( !isPowOf10(ROMAN_NUMERALS.get(prevChar)) ) {
            prevChar = mapping.lowerKey(prevChar);
        }
        
        // System.out.println(num + " Prev Char=" + prevChar + " Next Char=" + nextChar);

        // Special cases are a power of 10 character (or V) minus the previous character;
        // e.g., 4 => I (1) V (5) && 400 => C (100) D (500)
        if ( num != ( ROMAN_NUMERALS.get(nextChar) - ROMAN_NUMERALS.get(prevChar) )  ) {
            return Optional.empty();
        }

        return Optional.of("" + prevChar + nextChar);
    }
    
    
    // Returns the numeric value of the given subtractive-form numeral
    public int getSubtractiveValue(final String s) {
        if ( s.length() != 2 ) {
            throw new IllegalArgumentException("Not subtractive-form");
        }

        return ROMAN_NUMERALS.get(s.charAt(1)) - ROMAN_NUMERALS.get(s.charAt(0));
    }
    
    
    public String intToRoman(int num) {

        // Creating ordered map of roman numeral mappings
        final TreeMap<Character, Integer> mapping = new TreeMap<>(
            Comparator
                .<Character>comparingInt(ROMAN_NUMERALS::get)
                .thenComparing(Comparator.naturalOrder())
        );

        mapping.putAll(ROMAN_NUMERALS);
        
        // Buildling output string
        StringBuilder out = new StringBuilder();
        StringBuilder in = new StringBuilder(String.valueOf(num));
        
        int tensPlace = (int)Math.log10(num);
        // System.out.println(num + " has " + (tensPlace + 1) + " digits");

        while ( in.length() > 0 ) {
            
            // Popping next digit
            int digit = Integer.parseInt(String.valueOf(in.charAt(0)));
            in.deleteCharAt(0);

            // Converting this value into a roman numeral
            int value = digit * Math.powExact(10, tensPlace--);
            // System.out.println("Converting " + value);
            
            StringBuilder segment = new StringBuilder();
            
            while ( value > 0 ) {

                // System.out.println(value);
                String romanNumeral;
                
                // Special cases for 4, 40, 400, 9, 90, 900
                Optional<String> substractive = getSubtractiveForm(value, mapping);
                if ( !substractive.isEmpty() ) {
                    // System.out.println("Found subtractive");
                    romanNumeral = substractive.get();
                    value -= getSubtractiveValue(romanNumeral);
                    
                // Normal greedy algo
                } else {
                    Character numeral = largestRomanOf(value, mapping);
                    romanNumeral = String.valueOf(numeral);
                    value -= ROMAN_NUMERALS.get(numeral);
                }

                segment.append(romanNumeral);
                
            }

            out.append(segment);

        }
        
        return out.toString();
        
    }


    // public static void main(String[] args) {

    //     Solution s = new Solution();
    //     System.out.println("Roman numeral of 1: " + s.intToRoman(1));
    //     // System.out.println("Roman numeral of 3: " + s.intToRoman(3));
    //     System.out.println("Roman numeral of 4: " + s.intToRoman(4));
    //     System.out.println("Roman numeral of 5: " + s.intToRoman(5));
    //     System.out.println("Roman numeral of 7: " + s.intToRoman(7));
    //     System.out.println("Roman numeral of 9: " + s.intToRoman(9));
    //     System.out.println("Roman numeral of 10: " + s.intToRoman(10));
    //     System.out.println("Roman numeral of 14: " + s.intToRoman(14));
    //     System.out.println("Roman numeral of 15: " + s.intToRoman(15));
    //     System.out.println("Roman numeral of 17: " + s.intToRoman(17));
    //     System.out.println("Roman numeral of 19: " + s.intToRoman(19));
    //     System.out.println("Roman numeral of 20: " + s.intToRoman(20));
    //     System.out.println("Roman numeral of 1111: " + s.intToRoman(1111));
    //     System.out.println("Roman numeral of 900: " + s.intToRoman(900));
    //     System.out.println("Roman numeral of 999: " + s.intToRoman(999));
    //     System.out.println("Roman numeral of 9999: " + s.intToRoman(1999));
    // }
    
}