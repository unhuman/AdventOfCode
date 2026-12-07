package com.unhuman.adventofcode2026;

import com.unhuman.adventofcode.aoc_framework.InputParser;
import com.unhuman.adventofcode.aoc_framework.representation.ConfigGroup;
import com.unhuman.adventofcode.aoc_framework.representation.GroupItem;
import com.unhuman.adventofcode.aoc_framework.representation.ItemLine;
import com.unhuman.adventofcode.aoc_framework.utility.Graph;
import com.unhuman.adventofcode.aoc_framework.utility.SparseMatrix;

import java.awt.Point;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class Day6 extends InputParser {
    enum CellType { CORNER, EDGE, MIDDLE }
    enum RowType { EDGE, MIDDLE }
    private static final String REGEX_1 = "(\\d+)";
    private static final String REGEX_2 = null;

//    private SparseMatrix<Long> matrix = new SparseMatrix<>();
//    {
//        matrix = new SparseMatrix<>();
//        matrix.put(new Point(47, 30), 1L);
//        matrix.put(new Point(29, 59), 2L);
//        matrix.put(new Point(56, 35), 3L);
//    }
//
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

//    public void setMatrix(SparseMatrix<Long> matrix) {
//        this.matrix = matrix;
//    }

    RowType determineRowType(Graph<Integer> graph, int rowStartCell) {
        switch (graph.get(rowStartCell).size()) {
            case 2: return RowType.EDGE;
            case 3: return RowType.MIDDLE;
            default:
                throw new RuntimeException("Invalid cell type for row determination" + graph.get(rowStartCell).size());
        }

    }

    CellType determineCellType(Graph<Integer> graph, int cell) {
        switch (graph.get(cell).size()) {
            case 2: return CellType.CORNER;
            case 3: return CellType.EDGE;
            case 4: return CellType.MIDDLE;
            default:
                throw new RuntimeException("Invalid cell type edges" + graph.get(cell).size());
        }
    }

    Integer getNextPlacement(Graph<Integer> graph, int item, SparseMatrix<Integer> matrix) {
        // If there is only one way to go, just go that way - this is useful on new rows
        Set<Integer> possiblePoints = graph.get(item).stream().filter(x -> matrix.getPopulatedPoints(x).size() == 0).collect(Collectors.toSet());
        if (possiblePoints.size() == 1) {
            return possiblePoints.stream().findFirst().get();
        }

        CellType cellType = determineCellType(graph, item);
        if (cellType == CellType.CORNER && matrix.size() == 1) {
            // First Corner = just pick one of them
            return graph.get(item).stream().findFirst().get();
        } else if (cellType == CellType.EDGE && matrix.getHeight() == 1) {
            // First Row.... - pick the point that is an edge or corner point and isn't in the matrix yet.
            return graph.get(item).stream().filter(
                    x -> (long) graph.get(x).size() < 4 && matrix.getPopulatedPoints(x).size() == 0).findFirst().get();
        } else {
            // pick the direction which would be connected in 2 directions
//            return graph.get(item).stream().filter(
//                    x -> matrix.getPopulatedPoints(x).stream().filter(y -> matrix.getPopulatedPoints(y).size() == 2).findFirst().get();
            Set<Integer> itemsCheck = graph.get(item);
            for (Integer itemCheck: itemsCheck) {
                Set<Integer> connecteds = graph.get(itemCheck);
                int countOfConnections = 0;
                int missingConnections = 0;
                for (Integer connected: connecteds) {
                    if (matrix.getPopulatedPoints(connected).size() == 1) {
                        countOfConnections++;
                    } else {
                        missingConnections++;
                    }
                }
                if (countOfConnections == 2 && missingConnections >= 1) {
                    return itemCheck;
                }
            }
            System.out.print("Confused item: " + item);
        }
        throw new RuntimeException("Invalid cell type " + cellType);
    }

    @Override
    public Object processInput2(ConfigGroup configGroup, ConfigGroup configGroup1) {
        // easier to assume there's only one group
        GroupItem group0 = configGroup.getFirst();
        Graph<Integer> graph = new Graph<>();
        for (ItemLine line : group0) {
            Integer firstNum = line.getInt(0);
            Set<Integer> links = new HashSet<>();
            for (int itemNum = 1; itemNum < line.size(); itemNum++) {
                links.add(line.getInt(itemNum));
            }
            graph.add(firstNum, links);
        }

        // Okay, find a corner and then start laying it out.  Then, we'll keep populating.
        final Set<Integer> corners = new HashSet<>();
        graph.forEach((key, data) -> {
            if (data.size() == 2) {
                corners.add(key);
            }
        });

        int row = 0;
        int col = 0;
        SparseMatrix<Integer> matrix = new SparseMatrix<>();
        Integer start = corners.stream().findFirst().get();

        int cornerCount = 0;

        Integer knownWidth = null;

        Integer current = start;
        // got to the "right" finding - first we just pick one of the 2 for just a direction to go.
        do {
            System.out.println("Col: " + col + " Row: " + row + " value: "
                    + current + " connections: " + graph.get(current));
            matrix.put(new Point(col++, row), current);
            if (determineCellType(graph, current).equals(CellType.CORNER)) {
                if (++cornerCount == 4) {
                    // we are done
                    break;
                }
                if (cornerCount == 2) {
                    knownWidth = col;
                    col = 0;
                    ++row;

                    // find a new start
                    current = graph.get(start).stream().filter(x -> matrix.getPopulatedPoints(x).size() == 0).findFirst().get();
                    start = current;
                    continue;
                }
            }

            // Put things in the right place
            if (knownWidth != null && col >= knownWidth) {
                // start the next row
                col = 0;
                ++row;
                current = graph.get(start).stream().filter(x -> matrix.getPopulatedPoints(x).size() == 0).findFirst().get();
                start = current;
                continue;
            }

            // Figure out where we go next
            current = getNextPlacement(graph, current, matrix);
        } while (true);


        return 2L;
    }
}
