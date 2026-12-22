package pl.somapro.advent26;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.stream.Collectors;

import static pl.somapro.advent26.BaseUtil.cleanLines;
import static pl.somapro.advent26.BaseUtil.loadInputFile;

public class day6Test {

    @Test
    void solution1_1() {
        String input = loadInputFile("day6", "input.txt");
        String[] lines = cleanLines(input);

        // Expand to single dict
        Set<String> lightMap = new HashSet<>();
        for (String light : lines) {
            String[] parts = light.split("-");

            int id = Integer.parseInt(parts[0]);

            String[] conns = parts[1].split(",");
            for (String conn : conns) {
                String entry = String.format("%s-%s", id, conn);
                lightMap.add(entry);
            }
        }
        System.out.printf("Number of light defs: %d\n", lightMap.size());

        // Switching light with directly connected light when expanded to A-B => B-A
        Set<String> lightMap2 = new HashSet<>();
        for (String entry : lightMap) {
            String[] parts = entry.split("-");
            lightMap2.add(parts[1] + "-" + parts[0]);
        }

        lightMap.addAll(lightMap2);
        System.out.printf("Number of light defs corrected: %d\n", lightMap.size());

        // Creating new table of lights with all directly connected lights included
        Map<String, String> correctedLights = new HashMap<>();
        for (String entry : lightMap) {
            String[] parts = entry.split("-");

            String allConnections = correctedLights.getOrDefault(parts[0], "");

            correctedLights.put(parts[0], allConnections + parts[1] + ", ");
        }
        System.out.printf("All Lights in graph: %d\n", correctedLights.size());
//        correctedLights.forEach((k,v) -> System.out.printf("%s: %s\n", k,v));

        Map<String, String> cornerLights = correctedLights.entrySet()
                .stream().filter(e -> e.getValue().split(",").length == 3)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue)); // Adding one because of split function

        System.out.printf("All corners: %d\n", cornerLights.size());
        cornerLights.forEach((k,v) -> System.out.printf("%s: %s\n", k,v));

        Map<String, String> borderLights = correctedLights.entrySet()
                .stream().filter(e -> e.getValue().split(",").length == 4)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue)); // Adding one because of split function

        System.out.printf("Border lights: %d\n", borderLights.size());
        borderLights.forEach((k,v) -> System.out.printf("%s: %s\n", k,v));

        Map<String, String> centricLights = correctedLights.entrySet()
                .stream().filter(e -> e.getValue().split(",").length == 5)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue)); // Adding one because of split function

        System.out.printf("Centric lights: %d\n", centricLights.size());
        centricLights.forEach((k,v) -> System.out.printf("%s: %s\n", k,v));

        // Take one corner and calculate both axes
        String corner1 = new ArrayList<>(cornerLights.keySet()).getFirst();
        String cornerConnected = cornerLights.get(corner1);
        String[] cornerConnParts = cornerConnected.split(",");

        final int T_SIZE = 41;
        String[][] tableOfLight = new String[T_SIZE][T_SIZE]; // y,x
        tableOfLight[0][0] = corner1;
        tableOfLight[0][1] = cornerConnParts[0].trim();
        tableOfLight[1][0] = cornerConnParts[1].trim();
        for (int x = 1; x < T_SIZE-1; x++) {
            String tmpLight1 = findConn(tableOfLight[0][x-1], tableOfLight[0][x], cornerLights, borderLights, centricLights);
            tableOfLight[0][x+1] = tmpLight1;
        }

        for (int y = 1; y < T_SIZE-1; y++) {
            String tmpLight2 = findConn(tableOfLight[y-1][0], tableOfLight[y][0], cornerLights, borderLights, centricLights);
            tableOfLight[y+1][0] = tmpLight2;
        }

        for (int y = 1; y < T_SIZE; y++) {
            for (int x = 1; x < T_SIZE; x++) {
                String connectedLightLeftIds = centricLights.get(tableOfLight[y][x-1]);
                if (connectedLightLeftIds != null) {
                    // We have four lights attached
                    connectedLightLeftIds = removeSingle(connectedLightLeftIds, tableOfLight[y-1][x-1]);
                    connectedLightLeftIds = removeSingle(connectedLightLeftIds, tableOfLight[y][x-2]);

                    // For centric light we need to check another light to be sure
                    String connectedLightTopIds = centricLights.get(tableOfLight[y-1][x]);
                    if (connectedLightTopIds != null) {
                        connectedLightTopIds = removeSingle(connectedLightTopIds, tableOfLight[y - 1][x - 1]);
                        connectedLightTopIds = removeSingle(connectedLightTopIds, tableOfLight[y - 1][x + 1]);
                    } else {
                        // Let's check borders too
                        connectedLightTopIds = borderLights.get(tableOfLight[y-1][x]);
                        if (connectedLightTopIds != null) {
                            connectedLightTopIds = removeSingle(connectedLightTopIds, tableOfLight[y - 1][x - 1]);
                            if (x + 1 < T_SIZE) {
                                connectedLightTopIds = removeSingle(connectedLightTopIds, tableOfLight[y - 1][x + 1]);
                            }
                        }

                        // Or even corners
                        if (connectedLightTopIds == null) {
                            connectedLightTopIds = cornerLights.get(tableOfLight[y - 1][x]);
                            if (connectedLightTopIds != null) {
                                connectedLightTopIds = removeSingle(connectedLightTopIds, tableOfLight[y - 1][x - 1]);
                            }
                        }
                    }

                    String[] left = connectedLightLeftIds.split(",");
                    String[] top = connectedLightTopIds.split(",");

                    for (int i = 0; i < left.length; i++) {
                        for (int j = 0; j < top.length; j++) {
                            if (left[i].equals(top[j]) && !left[i].isBlank()) {
                                connectedLightLeftIds = left[i];
                                break;
                            }
                        }
                    }
                } else {
                    // We have three lights attached
                    connectedLightLeftIds = borderLights.get(tableOfLight[y][x-1]);
                    if (connectedLightLeftIds != null) {
                        connectedLightLeftIds = removeSingle(connectedLightLeftIds, tableOfLight[y - 1][x - 1]);
                        if (y + 1 < T_SIZE) {
                            connectedLightLeftIds = removeSingle(connectedLightLeftIds, tableOfLight[y + 1][x - 1]);
                        }
                        if (x - 2 >= 0) {
                            connectedLightLeftIds = removeSingle(connectedLightLeftIds, tableOfLight[y][x - 2]);
                        }
                    }
                }

                if (connectedLightLeftIds == null) {
                    // We have two lights attached
                    connectedLightLeftIds = cornerLights.get(tableOfLight[y][x-1]);
                    connectedLightLeftIds = removeSingle(connectedLightLeftIds, tableOfLight[y-1][x-1]);
                }

                tableOfLight[y][x] = connectedLightLeftIds.replace(",", "");
            }
        }

        Assertions.assertEquals("943", tableOfLight[20][20]); // [y][x]
        Assertions.assertNotNull(tableOfLight[40][0]);
        Assertions.assertNotNull(tableOfLight[0][40]);
        Assertions.assertNotNull(tableOfLight[40][40]);

        // Check for spaces/blanks in table cells
        for (int y = 0; y < tableOfLight.length; y++) {
            for (int x = 0; x < tableOfLight[y].length; x++) {
                Assertions.assertFalse(tableOfLight[y][x].contains(" "));
            }
        }
    }

    private String removeSingle(String connectedLightLeftIds, String id) {
        String[] parts = connectedLightLeftIds.split(",");
        List<String> newParts = new ArrayList<>();
        for (int i = 0; i < parts.length; i++) {
            String part = parts[i];
            if (part.trim().equals(id)) {
                continue;
            }

            if (!part.isBlank()) {
                newParts.add(part.trim());
            }
        }
        return String.join(",", newParts);
    }

    private String findConn(String prevId, String lightId, Map<String, String> cornerLights, Map<String, String> lightMap, Map<String, String> centricLights) {
        if (cornerLights.containsKey(lightId)) {
            System.out.printf("\nHit corner light with Id: %s\n", lightId);
            return null;
        }

        String connectedLightIds = lightMap.get(lightId);
        String[] connLightsParts = connectedLightIds.split(",");
        // Classify next lights
        String nextBorderLight = "";
        for (String part : connLightsParts) {
            part = part.trim();

            if (part.equals(prevId)) {
                // It's previous light
            } else if (centricLights.containsKey(part)) {
                // It's centric light
            } else if (!part.isBlank()) {
                nextBorderLight = part;
            }
        }

        return nextBorderLight;
    }
}
