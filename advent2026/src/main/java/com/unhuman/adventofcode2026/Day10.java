package com.unhuman.adventofcode2026;

import com.unhuman.adventofcode.aoc_framework.InputParser;
import com.unhuman.adventofcode.aoc_framework.representation.ConfigGroup;
import com.unhuman.adventofcode.aoc_framework.utility.Matrix;

import java.awt.Point;
import java.util.List;

public class Day10 extends InputParser {
    private static final String REGEX_1 = "(.)";
    private static final String REGEX_2 = null;

    public Day10() {
        super(2026, 10, REGEX_1, REGEX_2);
    }

    public Day10(String filename) {
        super(filename, REGEX_1, REGEX_2);
    }

    public long findRobotHomeTimes(Matrix matrix) {
        List<Point> robotLocations = matrix.getCharacterLocations('@');
        List<Point> shelterLocations = matrix.getCharacterLocations('S');

        // replace robot locations with .

        long score = 0L;
        for (Point robotStart: robotLocations) {
            for (Point shelterLocation: shelterLocations) {
                matrix.setValue(robotStart, '.');
                int pathScore = matrix.findShortestPathDijikstra(robotStart, shelterLocation, '#');
                if (pathScore != -1) {
                    shelterLocations.remove(shelterLocation);
                    score += pathScore;
                    break;
                }
            }
        }

        return score;
    }

    @Override
    public Object processInput1(ConfigGroup configGroup, ConfigGroup configGroup1) {
        long score = 1L;
        // easier to assume there's only one group
        for (int i = 0; i < configGroup.size(); i++) {
            Matrix matrix = new Matrix(configGroup.get(i), Matrix.DataType.CHARACTER);
            score *= findRobotHomeTimes(matrix);
        };



        return score;
    }

    @Override
    public Object processInput2(ConfigGroup configGroup, ConfigGroup configGroup1) {
        return 2L;
    }
}
