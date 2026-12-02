package com.unhuman.adventofcode2026;

import com.unhuman.adventofcode.aoc_framework.InputParser;
import com.unhuman.adventofcode.aoc_framework.representation.ConfigGroup;
import com.unhuman.adventofcode.aoc_framework.representation.GroupItem;
import com.unhuman.adventofcode.aoc_framework.representation.ItemLine;

import java.util.HashMap;
import java.util.Map;

public class Day2 extends InputParser {
    private static final String REGEX_1 = "(.)";
    private static final String REGEX_2 = null;

    private static final String RAINBOW = "roygbv";
    private static final String RAINBOW_DISTANCER = RAINBOW + RAINBOW;


    public Day2() {
        super(2026, 2, REGEX_1, REGEX_2);
    }

    public Day2(String filename) {
        super(filename, REGEX_1, REGEX_2);
    }

    @Override
    public Object processInput1(ConfigGroup configGroup, ConfigGroup configGroup1) {
        final Map<Character, Map<Character, Integer>> rainbow = new HashMap<>();
        for (char c: RAINBOW.toCharArray()) {
            int from = RAINBOW_DISTANCER.indexOf(c);
            rainbow.put(c, new HashMap<>());

            for (char c2: RAINBOW.toCharArray()) {
                int to = RAINBOW_DISTANCER.indexOf(c2, from + 1);
                rainbow.get(c).put(c2, to - from);
            }
        }

        // easier to assume there's only one group
        GroupItem group0 = configGroup.getFirst();
        Long distance = 0L;
        Character fromChar = 'r';
        ItemLine line = group0.getFirst();
        for (int itemNum = 0; itemNum < line.size(); itemNum++) {
            Character toChar = line.getChar(itemNum);
            distance += rainbow.get(fromChar).get(toChar);
            fromChar = toChar;
        }

        return distance;
    }

    @Override
    public Object processInput2(ConfigGroup configGroup, ConfigGroup configGroup1) {
        final Map<Character, Map<Character, Integer>> rainbow = new HashMap<>();
        for (char c: RAINBOW.toCharArray()) {
            int from = RAINBOW_DISTANCER.indexOf(c);
            rainbow.put(c, new HashMap<>());

            for (char c2: RAINBOW.toCharArray()) {
                int to = RAINBOW_DISTANCER.indexOf(c2, from + 1);
                rainbow.get(c).put(c2, to - from);
            }
        }

        final Map<Character, Long> counts = new HashMap<>();

        // easier to assume there's only one group
        GroupItem group0 = configGroup.getFirst();
        Long distance = 0L;
        Character fromChar = 'r';
        ItemLine line = group0.getFirst();
        for (int itemNum = 0; itemNum < line.size(); itemNum++) {
            Character countChar = line.getChar(itemNum);
            if (!counts.containsKey(countChar)) {
                counts.put(countChar, 0L);
            }
            counts.put(countChar, counts.get(countChar) + 1);
        }

        int charIndex = 0;
        Character startChar = RAINBOW.charAt(charIndex);
        Character destChar = RAINBOW.charAt(0);
        do {
            Long currentCounts = counts.get(destChar);
            charIndex = (charIndex + RAINBOW.length()) % RAINBOW.length();
            // skip something not found
            if ((currentCounts == null)) {
                // duplicate :(
                destChar = RAINBOW.charAt((--charIndex + RAINBOW.length()) % RAINBOW.length());
                continue;
            }
            distance += rainbow.get(startChar).get(destChar)
                    + (currentCounts - 1) * rainbow.size();
            startChar = destChar;
            // duplicate :(
            destChar = RAINBOW.charAt((--charIndex + RAINBOW.length()) % RAINBOW.length());
        } while (charIndex != 0);

        return distance;
    }
}
