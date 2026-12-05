package com.unhuman.adventofcode2026;

import com.unhuman.adventofcode.aoc_framework.InputParser;
import com.unhuman.adventofcode.aoc_framework.representation.ConfigGroup;
import com.unhuman.adventofcode.aoc_framework.representation.GroupItem;
import com.unhuman.adventofcode.aoc_framework.representation.ItemLine;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day5 extends InputParser {
    private static final String REGEX_1 = "\\[([0-9]*)([^0-9]*?)([0-9]*?)\\]";
    private static final String REGEX_2 = null;

    public Day5() {
        super(2026, 5, REGEX_1, REGEX_2);
    }

    public Day5(String filename) {
        super(filename, REGEX_1, REGEX_2);
    }

    record Button(Long firstNum, String operator, Long secondNum) {
        boolean isNumber() {
            return firstNum != null && operator == null && secondNum == null;
        }

        boolean isValid(long currentScore) {
            // this is too aggressive.
            if (operator == null) {
                return true;
            }

            if (operator.equals("->") && !Long.toString(currentScore).contains(Long.toString(firstNum))) {
                return true;
            }

            return currentScore != 0;
        }

        long press(long currentScore) {
            switch (operator) {
                case null:
                    // always valid
                    return currentScore * 10 + firstNum;
                case "*":
                    return currentScore * secondNum;
                case "/":
                    return currentScore / secondNum;
                case "->":
                    return Long.valueOf(
                                Long.toString(currentScore)
                                    .replaceAll(Long.toString(firstNum), Long.toString(secondNum)));
                case "bksp":
                    return currentScore / 10;
                case "oct":
                    return Long.valueOf(Long.toOctalString(currentScore));
                default:
                    throw new RuntimeException("unknown operator: " + operator);
            }
        }

        @Override
        public String toString() {
            return ((firstNum != null) ? firstNum : "")
                    + ((operator != null) ? operator : "")
                    + ((secondNum != null) ? secondNum : "");
        }
    }

    @Override
    public Object processInput1(ConfigGroup configGroup, ConfigGroup configGroup1) {
        // easier to assume there's only one group
        GroupItem group0 = configGroup.getFirst();
        List<Button> buttons = new ArrayList<>();
        for (ItemLine line : group0) {
            for (int itemNum = 0; itemNum < line.size(); itemNum += 3) {
                Long firstNum = line.getLong(itemNum);
                String operator = line.getString(itemNum + 1);
                Long secondNum = line.getLong(itemNum + 2);
                buttons.add(new Button(firstNum, operator, secondNum));
            }
        }

        Set<Long> totals = new HashSet<>();

        for (Button button1: buttons) {
            long currentScore = 0L;
//            if (!button1.isValid(currentScore)) {
//                continue;
//            }
            // track this button press
            currentScore += button1.press(currentScore);
            // if there's no value - nothing to do with this
            if (currentScore == 0) {
                continue;
            }
            totals.add(currentScore);

            Long priorCurrentScore1 = currentScore;
            for (Button button2: buttons) {
                currentScore = priorCurrentScore1;
//                if (!button2.isValid(currentScore)) {
//                    continue;
//                }
                // track this button press
                currentScore = button2.press(currentScore);
                // if there's no value - nothing to do with this
                if (currentScore == 0) {
                    continue;
                }

                totals.add(currentScore);

                Long priorCurrentScore2 = currentScore;
                for (Button button3: buttons) {
                    currentScore = priorCurrentScore2;
                    // track this button press
                    currentScore = button3.press(currentScore);

                    // if there's no value - nothing to do with this
                    if (currentScore == 0) {
                        continue;
                    }
                    totals.add(currentScore);
                }
            }
        }

        return totals.stream().mapToLong(Long::longValue).sum();
    }

    @Override
    public Object processInput2(ConfigGroup configGroup, ConfigGroup configGroup1) {
        return 2L;
    }
}
