package com.unhuman.adventofcode2026;

import com.unhuman.adventofcode.aoc_framework.InputParser;
import com.unhuman.adventofcode.aoc_framework.representation.ConfigGroup;
import com.unhuman.adventofcode.aoc_framework.representation.GroupItem;
import com.unhuman.adventofcode.aoc_framework.representation.ItemLine;
import com.unhuman.adventofcode.aoc_framework.utility.SparseMatrix;

import java.awt.Point;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Day7 extends InputParser {
//    A is at 10606,13707
//    B is +17,-161 from A
//    C is -91,+60 from D
//    E is at 10379,13888
//    G is +0,-0 from H
//    SHOVEL is between F and C
//    F is at 9960,13817
//    D is between E and B
    private static final String REGEX_1 = "([a-z]+)\\sis\\s(at|between)?\\s?([+-]?\\d+|[a-z]+)?(and|,)?\\s?([+-]?\\d+|[a-z]+)?\\s?(from)?\\s?([a-z]+)?/i";
    private static final String REGEX_2 = null;

    public Day7() {
        super(2026, 7, REGEX_1, REGEX_2);
    }

    public Day7(String filename) {
        super(filename, REGEX_1, REGEX_2);
    }

    record Rule(String name, String verb, String other1, String other2, Integer xOffset, Integer yOffset) { }

    @Override
    public Object processInput1(ConfigGroup configGroup, ConfigGroup configGroup1) {
        // easier to assume there's only one group
        GroupItem group0 = configGroup.getFirst();
        SparseMatrix<String> matrix = new SparseMatrix<>();
        List<Rule> rules = new ArrayList<>();
        for (ItemLine line : group0) {
            // Things to track:
            // 1. "is at" x, y
            // 2 is +/-x, +/-y FROM name
            // 3. is between name and name

            String name = line.getString(0);
            if ("at".equals(line.getString(1))) {
                int x = line.getInt(2);
                int y = line.getInt(4);
                matrix.put(x, y, name);
            } else if ("from".equals(line.getString(5))) {
                Integer xOffset = line.getInt(2);
                Integer yOffset = line.getInt(4);
                String fromName = line.getString(6);
                Rule rule = new Rule(name, "from", fromName, null, xOffset, yOffset);
                rules.add(rule);
            } else if ("between".equals(line.get(1))) {
                String between1 = line.getString(2);
                String between2 = line.getString(6);
                Rule rule = new Rule(name, "between", between1, between2, null, null);
                rules.add(rule);
            }
        }

        while (rules.size() > 0) {
            Iterator<Rule> rulesIterator = rules.iterator();
            while (rulesIterator.hasNext()) {
                Rule rule = rulesIterator.next();
                // check if rule can be applied
                if ("between".equals(rule.verb)) {
                    if (matrix.getPopulatedPoints(rule.other1).size() == 1
                        && matrix.getPopulatedPoints(rule.other2).size() == 1) {

                        // apply this rule
                        Point point1 = matrix.getPopulatedPoints(rule.other1).stream().findFirst().get();
                        Point point2 = matrix.getPopulatedPoints(rule.other2).stream().findFirst().get();
                        matrix.put((point1.x + point2.x) / 2, (point1.y + point2.y) / 2, rule.name);

                        // Check if we're done
                        if ("SHOVEL".equals(rule.name)) {
                            Point shovelPoint = matrix.getPopulatedPoints(rule.name).stream().findFirst().get();
                            return (shovelPoint.x + "," + shovelPoint.y);
                        }

                        // remove this rule
                        rulesIterator.remove();
                    }
                } else if ("from".equals(rule.verb)) {
                    if (matrix.getPopulatedPoints(rule.other1).size() == 1) {
                        // apply this rule
                        Point point = matrix.getPopulatedPoints(rule.other1).stream().findFirst().get();
                        matrix.put(point.x + rule.xOffset, point.y + rule.yOffset, rule.name);

                        // Check if we're done
                        if ("SHOVEL".equals(rule.name)) {
                            Point shovelPoint = matrix.getPopulatedPoints(rule.name).stream().findFirst().get();
                            return (shovelPoint.x + "," + shovelPoint.y);
                        }

                        // remove this rule
                        rulesIterator.remove();
                    }
                }
            }
        }

        throw new RuntimeException("Didn't find SHOVEL");
    }

    @Override
    public Object processInput2(ConfigGroup configGroup, ConfigGroup configGroup1) {
        // easier to assume there's only one group
        GroupItem group0 = configGroup.getFirst();
        SparseMatrix<String> matrix = new SparseMatrix<>();
        List<Rule> rules = new ArrayList<>();
        for (ItemLine line : group0) {
            // Things to track:
            // 1. "is at" x, y
            // 2 is +/-x, +/-y FROM name
            // 3. is between name and name

            String name = line.getString(0);
            if ("at".equals(line.getString(1))) {
                int x = line.getInt(2);
                int y = line.getInt(4);
                matrix.put(x, y, name);
            } else if ("from".equals(line.getString(5))) {
                Integer xOffset = line.getInt(2);
                Integer yOffset = line.getInt(4);
                String fromName = line.getString(6);
                Rule rule = new Rule(name, "from", fromName, null, xOffset, yOffset);
                rules.add(rule);
            } else if ("between".equals(line.get(1))) {
                String between1 = line.getString(2);
                String between2 = line.getString(6);
                Rule rule = new Rule(name, "between", between1, between2, null, null);
                rules.add(rule);
            }
        }

        boolean processed;
        do {
            processed = false;
            Iterator<Rule> rulesIterator = rules.iterator();
            while (rulesIterator.hasNext()) {
                Rule rule = rulesIterator.next();
                // check if rule can be applied
                if ("between".equals(rule.verb)) {
                    if (matrix.getPopulatedPoints(rule.other1).size() == 1
                            && matrix.getPopulatedPoints(rule.other2).size() == 1) {

                        // apply this rule
                        Point point1 = matrix.getPopulatedPoints(rule.other1).stream().findFirst().get();
                        Point point2 = matrix.getPopulatedPoints(rule.other2).stream().findFirst().get();
                        matrix.put((point1.x + point2.x) / 2, (point1.y + point2.y) / 2, rule.name);

                        // remove this rule
                        rulesIterator.remove();

                        // track processed
                        processed = true;
                    }
                } else if ("from".equals(rule.verb)) {
                    if (matrix.getPopulatedPoints(rule.other1).size() == 1) {
                        // apply this rule
                        Point point = matrix.getPopulatedPoints(rule.other1).stream().findFirst().get();
                        matrix.put(point.x + rule.xOffset, point.y + rule.yOffset, rule.name);

                        // remove this rule
                        rulesIterator.remove();

                        // track processed
                        processed = true;
                    }
                }
            }
        } while (processed);

        // TODO: Find the giant X
        System.out.println(matrix.toString(true));

        throw new RuntimeException("Time to find X");
    }
}
