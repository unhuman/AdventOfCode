package com.unhuman.adventofcode2026;

import com.unhuman.adventofcode.aoc_framework.InputParser;
import com.unhuman.adventofcode.aoc_framework.representation.ConfigGroup;
import com.unhuman.adventofcode.aoc_framework.representation.GroupItem;
import com.unhuman.adventofcode.aoc_framework.representation.ItemLine;
import com.unhuman.adventofcode.aoc_framework.utility.Pair;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Day1 extends InputParser {
    private static final String REGEX_1 = "(\\d+)";
    private static final String REGEX_2 = null;

    public Day1() {
        super(2026, 1, REGEX_1, REGEX_2);
    }

    public Day1(String filename) {
        super(filename, REGEX_1, REGEX_2);
    }

    @Override
    public Object processInput1(ConfigGroup configGroup, ConfigGroup configGroup1) {
        // easier to assume there's only one group
        GroupItem group0 = configGroup.getFirst();
        Map<Long, Long> counts = new HashMap<>();
        for (ItemLine line : group0) {
            for (int itemNum = 0; itemNum < line.size(); itemNum++) {
//                char value = line.getChar(itemNum);
//                String value = line.getString(itemNum);
                Long value = line.getLong(itemNum);
                long count = counts.containsKey(value) ? counts.get(value) + 1 : 1;
                counts.put(value, count);
            }
        }

        List<Pair<Long, Long>> mosts = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            mosts.add(new Pair(0L, 0L));
        }

        counts.forEach((number, count) -> {
            for (int i = 0; i < 3; i++) {
                // we found somethimg greater
                if (count > mosts.get(i).getLeft()) {
                    // Shift all the others down
                    for (int j = mosts.size() - 1; j > i; j--) {
                        mosts.set(j, mosts.get(j - 1));
                    }
                    // put our value in place
                    mosts.set(i, new Pair<>(count, number));
                    // we have handled this item
                    break;
                }
            }
        });

        List<Integer> numbers = List.of(2, 3, 4);

        int product = numbers.stream()
                .collect(Collectors.reducing(1, (a, b) -> a * b)); // Result: 24

        return mosts.stream().map(pair -> pair.getRight()).collect(Collectors.reducing(1L, (a, b) -> a * b));
    }

    @Override
    public Object processInput2(ConfigGroup configGroup, ConfigGroup configGroup1) {
        // easier to assume there's only one group
        GroupItem group0 = configGroup.getFirst();
        Map<Long, Long> counts = new HashMap<>();
        for (ItemLine line : group0) {
            for (int itemNum = 0; itemNum < line.size(); itemNum++) {
//                char value = line.getChar(itemNum);
//                String value = line.getString(itemNum);
                Long value = line.getLong(itemNum);
                long count = counts.containsKey(value) ? counts.get(value) + 1 : 1;
                counts.put(value, count);
            }
        }

        List<Pair<Long, Long>> mosts = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            mosts.add(new Pair(Long.MAX_VALUE, Long.MAX_VALUE));
        }

        counts.forEach((number, count) -> {
            for (int i = 0; i < 3; i++) {
                // we found somethimg greater
                if (count < mosts.get(i).getLeft()) {
                    // Shift all the others down
                    for (int j = mosts.size() - 1; j > i; j--) {
                        mosts.set(j, mosts.get(j - 1));
                    }
                    // put our value in place
                    mosts.set(i, new Pair<>(count, number));
                    // we have handled this item
                    break;
                }
            }
        });

        List<Integer> numbers = List.of(2, 3, 4);

        int product = numbers.stream()
                .collect(Collectors.reducing(1, (a, b) -> a * b)); // Result: 24

        return mosts.stream().map(pair -> pair.getRight()).collect(Collectors.reducing(1L, (a, b) -> a * b));
    }
}
