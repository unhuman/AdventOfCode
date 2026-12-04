package com.unhuman.adventofcode2026;

import com.unhuman.adventofcode.aoc_framework.InputParser;
import com.unhuman.adventofcode.aoc_framework.representation.ConfigGroup;
import com.unhuman.adventofcode.aoc_framework.representation.GroupItem;
import com.unhuman.adventofcode.aoc_framework.representation.ItemLine;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class Day4 extends InputParser {
    private static final char[] CHARS = new char[]{ 'r', 'o', 'y', 'g', 'b', 'v'};
    private static final String REGEX_1 = "(r|o|y|g|b|v|\\?)";
    private static final String REGEX_2 = null;

    public Day4() {
        super(2026, 4, REGEX_1, REGEX_2);
    }

    public Day4(String filename) {
        super(filename, REGEX_1, REGEX_2);
    }

    @Override
    public Object processInput1(ConfigGroup configGroup, ConfigGroup configGroup1) {
        Long instructions = 0L;
        // easier to assume there's only one group
        GroupItem group0 = configGroup.getFirst();
        for (ItemLine line : group0) {
            instructions += determineShortestInstructions(
                    Pattern.compile(line.toString().replace('?', '.')));
        }

        // Here's code for a 2nd group, if needed
//        GroupItem group1 = configGroup1.getFirst;
//        for (ItemLine line : group1) {
//            for (int itemNum = 0; itemNum < line.size(); itemNum++) {
////                char value = line.getChar(itemNum);
////                String value = line.getString(itemNum);
////                Long value = line.getLong(itemNum);
//            }
//        }


        return instructions;
    }

    private int determineShortestInstructions(Pattern line, String currentTest) {
        int textLength = line.toString().length();
        List<String> nextTests = new ArrayList<>();


        // be ready to match up part of our string
        String lineRepresentatation = line.toString().substring(0, currentTest.length() + 1);
        Pattern partTester = Pattern.compile(lineRepresentatation);

        for (char character: CHARS) {
            String newTest = currentTest + character;
            String checkerString = "";

            // Build up checkerstring to validate against the size of the target
            do {
                checkerString += newTest;
            } while (checkerString.length() < textLength);
            // truncate it to the length of the target
            checkerString = checkerString.substring(0, textLength);
            // check for match
            if (line.matcher(checkerString).matches()) {
                return newTest.length();
            }
            // otherwise, we need to continue to build on this test.
            if (newTest.length() < textLength) {
                // ensure that the line can start with this - otherwise skip it
                if (partTester.matcher(newTest).matches()) {
                    nextTests.add(newTest);
                }
            }
        }

        int bestLen = Integer.MAX_VALUE;
        for (String nextTest: nextTests) {
            int nextTestLength = determineShortestInstructions(line, nextTest);
            if (nextTestLength < bestLen) {
                bestLen = nextTestLength;
            }
        }
        return bestLen;
    }

    private int determineShortestInstructions(Pattern line) {
        return determineShortestInstructions(line, "");
    }

    @Override
    public Object processInput2(ConfigGroup configGroup, ConfigGroup configGroup1) {
        Long instructions = 0L;
        // easier to assume there's only one group
        GroupItem group0 = configGroup.getFirst();
        String bigLine = "";
        for (ItemLine line : group0) {
            bigLine += line.toString();
        }
        instructions += determineShortestInstructions(
                Pattern.compile(bigLine.toString().replace('?', '.')));

        return instructions;
        }
}
