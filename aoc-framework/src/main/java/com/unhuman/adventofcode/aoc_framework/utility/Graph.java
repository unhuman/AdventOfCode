package com.unhuman.adventofcode.aoc_framework.utility;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class Graph<K> extends HashMap<K, Set<K>> {

    public void add(K point, Set<K> connections) {
        if (!containsKey(point)) {
            put(point, new HashSet<>());
        }
        get(point).addAll(connections);

        for (K connection : connections) {
            if (!containsKey(connection)) {
                put(connection, new HashSet<>());
            }
            get(connection).add(point);
        }
    }

    public void disconnect(Set<K> points) {
        // Disconnect all the connections
        for (K point: points) {
            Set<K> connections = get(point);
            connections.forEach(connection ->
                get(connection).remove(point)
            );
        }
        // remove all the points
        points.forEach(this::remove);
    }
}
