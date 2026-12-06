package com.unhuman.adventofcode2026;

import com.unhuman.adventofcode.aoc_framework.InputParser;
import com.unhuman.adventofcode.aoc_framework.representation.ConfigGroup;
import com.unhuman.adventofcode.aoc_framework.representation.GroupItem;
import com.unhuman.adventofcode.aoc_framework.representation.ItemLine;
import com.unhuman.adventofcode.aoc_framework.utility.Graph;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public class Day6 extends InputParser {
    private static final String REGEX_1 = "(\\d+)";
    private static final String REGEX_2 = null;

    public Day6() {
        super(2026, 6, REGEX_1, REGEX_2);
    }

    public Day6(String filename) {
        super(filename, REGEX_1, REGEX_2);
    }

    @Override
    public Object processInput1(ConfigGroup configGroup, ConfigGroup configGroup1) {
        // easier to assume there's only one group
        GroupItem group0 = configGroup.getFirst();
        Graph<Long> graph = new Graph<>();
        for (ItemLine line : group0) {
            Long firstNum = line.getLong(0);
            Set<Long> links = new HashSet<>();
            for (int itemNum = 1; itemNum < line.size(); itemNum++) {
                links.add(line.getLong(itemNum));
            }
            graph.add(firstNum, links);
        }

        while (graph.size() > 1) {
            // Find the lowest value connected items.
            final AtomicInteger lowest = new AtomicInteger(Integer.MAX_VALUE);
            final Set<Long> setOfKeys = new HashSet<>();
            graph.forEach((key, data) -> {
                if (data.size() < lowest.get()) {
                    lowest.set(data.size());
                    setOfKeys.clear();
                }
                if (data.size() == lowest.get()) {
                    setOfKeys.add(key);
                }
            });

            // Disconnect
            graph.disconnect(setOfKeys);
        }

        return graph.keySet().stream().findFirst().get();
    }

    @Override
    public Object processInput2(ConfigGroup configGroup, ConfigGroup configGroup1) {
        return 2L;
    }
}
