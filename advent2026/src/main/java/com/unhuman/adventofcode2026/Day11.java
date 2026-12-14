package com.unhuman.adventofcode2026;

import com.unhuman.adventofcode.aoc_framework.InputParser;
import com.unhuman.adventofcode.aoc_framework.representation.ConfigGroup;
import com.unhuman.adventofcode.aoc_framework.representation.GroupItem;
import com.unhuman.adventofcode.aoc_framework.representation.ItemLine;

public class Day11 extends InputParser {
    private static final String REGEX_1 = "([acc\\d]*) = (acc|-?[\\d]+) ([+-]) (acc|-?[\\d]+)( if )?(acc|[\\d]+)? ?([<>])? ?(.*+)?";
    private static final String REGEX_2 = null;

    public Day11() {
        super(2026, 11, REGEX_1, REGEX_2);
    }

    record Equation(String firstValue, Character operation, String secondValue,
                    String conditionCheck, Character conditionOperator, String conditionAgainst) {
        long apply(long accumulator) {
            if ("acc".equals(conditionCheck)) {
                Long checkAgainst = Long.parseLong(conditionAgainst);
                if (conditionOperator.equals('>')) {
                    if (accumulator <= checkAgainst) {
                        // we can't do this condition, so just return accumulator, unchanged
                        return accumulator;
                    }
                }
                if (conditionOperator.equals('<')) {
                    // we can't do this condition, so just return accumulator, unchanged
                    if (accumulator >= checkAgainst) {
                        return accumulator;
                    }
                }
            }

            Long first = (firstValue.equals("acc")) ? accumulator : Long.parseLong(firstValue);
            Long second = (secondValue.equals("acc")) ? accumulator : Long.parseLong(secondValue);
            return (operation.equals('+')) ? first + second : first - second;
        }
    }

    public Day11(String filename) {
        super(filename, REGEX_1, REGEX_2);
    }

    @Override
    public Object processInput1(ConfigGroup configGroup, ConfigGroup configGroup1) {
        // easier to assume there's only one group
        GroupItem group0 = configGroup.getFirst();
        Long accumulator = 2026L;
        for (ItemLine line : group0) {
            Equation equation = new Equation(line.getString(1),
                    line.getChar(2), line.getString(3),
                    line.getString(5), line.getChar(6), line.getString(7));
            accumulator = equation.apply(accumulator);
        }


        return accumulator;
    }

    @Override
    public Object processInput2(ConfigGroup configGroup, ConfigGroup configGroup1) {
        return 2L;
    }
}
