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
        Set<String> lightMap = expandLinesToSingleDirectionalConnections(lines);

        // Switching light with directly connected light when expanded to A-B => B-A
        Set<String> lightMap2 = flipLightWithDirectlyConnected(lightMap);
        lightMap.addAll(lightMap2);
        System.out.printf("Number of light defs corrected: %d\n", lightMap.size());

        // Creating new table of lights with all directly connected lights included
        Map<String, String> correctedLights = groupLightsAndConstructFullConnectedList(lightMap);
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

//        System.out.printf("\n%s\n", tableOfLight[20][1]);
        System.out.printf("Light Id: 1 coords: %s\n", findCoordsForLight("1", tableOfLight));
        System.out.printf("Light Id: 2 coords: %s\n", findCoordsForLight("2", tableOfLight));
        System.out.printf("Light Id: 3 coords: %s\n", findCoordsForLight("3", tableOfLight));
        // Light Id: 1 coords: x: 13, y: 36
        // Light Id: 2 coords: x: 31, y: 7
        // Light Id: 3 coords: x: 4, y: 31
        // Light Id: 7 coords: x: 4, y: 25
        System.out.printf("Light Id: 7 coords: %s\n", findCoordsForLight("7", tableOfLight));
        System.out.printf("Light Id: 2026 coords: %s\n", findCoordsForLight("2026", tableOfLight));
        System.out.printf("Light 1 at coords: [11,20] = %s\n", tableOfLight[20][11]); // Light Id = 1 (Part 2)
        System.out.printf("Light 2 at coords: [10,22] = %s\n", tableOfLight[22][10]); // Light Id = 2 (Part 2)
        System.out.printf("Light 3 at coords: [12,20] = %s\n", tableOfLight[20][12]); // Light Id = 3 (Part 2)
        System.out.printf("Light 7 at coords: [12,22] = %s\n", tableOfLight[22][12]); // Light Id = 7 (Part 2)
        //Light 1 at coords: [11,20] = 441
        //Light 2 at coords: [10,22] = 50
        //Light 3 at coords: [12,20] = 273

        // Check for spaces/blanks in table cells
        for (int y = 0; y < tableOfLight.length; y++) {
            for (int x = 0; x < tableOfLight[y].length; x++) {
                Assertions.assertFalse(tableOfLight[y][x].contains(" "));
            }
        }
    }

    @Test
    void solution2_1() {
        String input = loadInputFile("day6", "input.txt");
        //1-1646,937
        //2-734
        //3-1047
        String[] lines = cleanLines(input);

        // Expand to single dict
        Set<String> lightMap = expandLinesToSingleDirectionalConnections(lines);

        // Switching light with directly connected light when expanded to A-B => B-A
        Set<String> lightMap2 = flipLightWithDirectlyConnected(lightMap);
        lightMap.addAll(lightMap2);
        System.out.printf("Number of light defs corrected: %d\n", lightMap.size());

        // Creating new table of lights with all directly connected lights included
        Map<String, String> correctedLights = groupLightsAndConstructFullConnectedList(lightMap);
        System.out.printf("All Lights in graph: %d\n", correctedLights.size());

        Map<String, String> cornerLights = correctedLights.entrySet()
                .stream().filter(e -> e.getValue().split(",").length == 3)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue)); // Adding one because of split function

        System.out.printf("All corners: %d\n", cornerLights.size());
//        cornerLights.forEach((k,v) -> System.out.printf("%s: %s\n", k,v));

        Map<String, String> borderLights = correctedLights.entrySet()
                .stream().filter(e -> e.getValue().split(",").length == 4)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue)); // Adding one because of split function

        System.out.printf("Border lights: %d\n", borderLights.size());
//        borderLights.forEach((k,v) -> System.out.printf("%s: %s\n", k,v));

        Map<String, String> centricLights = correctedLights.entrySet()
                .stream().filter(e -> e.getValue().split(",").length == 5)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue)); // Adding one because of split function

        System.out.printf("Centric lights: %d\n", centricLights.size());
//        centricLights.forEach((k,v) -> System.out.printf("%s: %s\n", k,v));

        final int T_SIZE = 41;
        String[][] tableOfLight = new String[T_SIZE][T_SIZE]; // y,x
        tableOfLight[20][11] = "1";
        tableOfLight[20][12] = "3";
        tableOfLight[22][10] = "2";
        tableOfLight[22][12] = "7";

        Map.Entry<String, String> l1 = centricLights.entrySet().stream().filter(e -> e.getKey().equals("2")).findFirst().get();
        Map.Entry<String, String> l2 = centricLights.entrySet().stream().filter(e -> e.getKey().equals("1")).findFirst().get();
        Map.Entry<String, String> l3 = centricLights.entrySet().stream().filter(e -> e.getKey().equals("3")).findFirst().get();

        // To be checked
//        Assertions.assertEquals("7", tableOfLight[12][22]);
        // What are the coordinates of the light with ID 2026?

        // 2026 is last LightId
//        System.out.printf("Light Id: 1 direct conns: %s\n", correctedLights.get("1"));
//        System.out.printf("Light Id: 2 direct conns: %s\n", correctedLights.get("2"));
//        System.out.printf("Light Id: 3 direct conns: %s\n", correctedLights.get("3"));
//        System.out.printf("Light Id: 7 direct conns: %s\n", correctedLights.get("7"));
//        System.out.printf("Light Id: 2026 direct conns: %s\n", correctedLights.get("2026"));
//        System.out.printf("Light Id: 765 direct conns: %s\n", correctedLights.get("765"));

        // Light with Id 1x
//        String coordsL1 = findLight2026(x, y, "1", correctedLights, 0, tableOfLight); // 0 = north, 1 = east, 2 = south, 3 = west
//        x1 = 11;
//        y1 = 20;
//        x2 = 12;
//        y2 = 20;
//        x3 = 10;
//        y3 = 22;
//        x4 = 12;
//        y4 = 22;
        List<String> currentPoints = new ArrayList<>();
        currentPoints.add("11_20");
        currentPoints.add("12_20");
        currentPoints.add("10_22");
        currentPoints.add("12_22");
        int[] directions = new int[4];
        while (directions[0] >= 0 &&
                directions[1] >= 0 &&
                directions[2] >= 0 &&
                directions[3] >= 0)
        for (int i = 0; i < currentPoints.size(); i++) {
            if (directions[i] >= 0) {
                directions[i] = findLight2026v3(i, currentPoints, correctedLights, tableOfLight, directions[i]);
            }
        }
        printLightTable(tableOfLight);
        System.out.printf("Light Id: 2026 coords: %s\n", findCoordsForLight("2026", tableOfLight));
    }

    private String findLight2026(int x, int y, String lightId, Map<String, String> correctedLights, int dirToMove, String[][] tableOfLight) {
        if (lightId.equals("2026")) {
            return "x: " + x + ", y: " + y;
        }

        tableOfLight[y][x] = lightId;

        String directConns = correctedLights.get(lightId);
        String[] parts = directConns.split(",");

        int x2 = 0;
        int y2 = 0;

        if (dirToMove == 0) {
            x2 = x;
            y2 = y-1;
        } else if (dirToMove == 1) {
            x2 = x+1;
            y2 = y;
        } else if (dirToMove == 2) {
            x2 = x;
            y2 = y+1;
        } else if (dirToMove == 3) {
            x2 = x-1;
            y2 = y;
        }

        dirToMove++;
        int dirToMove2 = dirToMove % 4;

        if (tableOfLight[y2][x2] == null) {
            return findLight2026(x2, y2, parts[dirToMove2].trim(), correctedLights, dirToMove2, tableOfLight);
        } else {
            return "Finish on light Id: " + lightId;
        }
    }

    private String findLight2026v2(int x, int y, String lightId, Map<String, String> correctedLights, String[][] tableOfLight) {
        if (lightId.equals("2026")) {
            System.out.printf("Light Id: 2026 - " + "x: " + x + ", y: " + y + "\n");
            return "x: " + x + ", y: " + y;
        }

        if (x < 0 || y < 0) {
            return null;
        }

        if (x > 40 || y > 40) {
            return null;
        }

//        if (tableOfLight[y][x] != null) {
//            return null;
//        }

        tableOfLight[y][x] = lightId;

        String directConns = correctedLights.get(lightId);
        String[] parts = directConns.split(",");

//        int x2 = 0;
//        int y2 = 0;

//        if (dirToMove == 0) {
//            x2 = x;
//            y2 = y-1;
        if (y-1 >= 0 && tableOfLight[y-1][x] == null) {
            findLight2026v2(x, y - 1, parts[0].trim(), correctedLights, tableOfLight);
        }
//        } else if (dirToMove == 1) {
//            x2 = x+1;
//            y2 = y;
        if (x+1 < 41 && tableOfLight[y][x+1] == null) {
            findLight2026v2(x + 1, y, parts[1].trim(), correctedLights, tableOfLight);
        }
//        } else if (dirToMove == 2) {
//            x2 = x;
//            y2 = y+1;
        if (y+1 < 41 && parts.length >= 3 && !parts[2].trim().isBlank() && tableOfLight[y+1][x] == null) {
            findLight2026v2(x, y + 1, parts[2].trim(), correctedLights, tableOfLight);
        }
//        } else if (dirToMove == 3) {
//            x2 = x-1;
//            y2 = y;
        if (x-1 >= 0 && parts.length >= 4 && !parts[3].trim().isBlank() && tableOfLight[y][x-1] == null) {
            findLight2026v2(x - 1, y, parts[3].trim(), correctedLights, tableOfLight);
        }
//        }

//        dirToMove++;
//        int dirToMove2 = dirToMove % 4;

//        if (tableOfLight[y2][x2] == null) {
//            return findLight2026v2(x2, y2, parts[dirToMove2].trim(), correctedLights, dirToMove2, tableOfLight);
//        } else {
            return "Finish on light Id: " + lightId;
//        }
    }

    private Integer findLight2026v3(int cidx, List<String> coords, Map<String, String> correctedLights, String[][] tableOfLight, int dirToMove) {
        String[] coordParts = coords.get(cidx).split("_");
        int x = Integer.parseInt(coordParts[0]);
        int y = Integer.parseInt(coordParts[1]);

        String lightId = tableOfLight[y][x];
        if (lightId.equals("2026")) {
            System.out.printf("Light Id: 2026 - " + "x: " + x + ", y: " + y + "\n");
            return -1;
        }

        if (x < 0 || y < 0) {
            return -1;
        }

        if (x > 40 || y > 40) {
            return -1;
        }

        String directConns = correctedLights.get(lightId);
        try {
            String[] parts = directConns.split(",");

            int x2 = 0;
            int y2 = 0;

            String updatedLightId = null;
            if (dirToMove == 0) {
                x2 = x;
                y2 = y-1;
                updatedLightId = parts[0].trim();
            } else if (dirToMove == 1) {
                x2 = x+1;
                y2 = y;
                updatedLightId = parts[1].trim();
            } else if (dirToMove == 2 && parts.length > 2) {
                x2 = x;
                y2 = y+1;
                updatedLightId = parts[2].trim();
            } else if (dirToMove == 3 && parts.length > 3) {
                x2 = x-1;
                y2 = y;
                updatedLightId = parts[3].trim();
            }

            if (updatedLightId == null || updatedLightId.isBlank()) {
                return -1;
            }

            dirToMove++;

            tableOfLight[y2][x2] = updatedLightId;
            coords.remove(cidx);
            coords.addFirst(x2+"_"+y2);
        } catch (NullPointerException e) {
            System.out.printf("\nLightId: " + lightId + " was not found in correctedLights list\n");
            e.printStackTrace();
        }

        return dirToMove % 4;
    }

    private String findCoordsForLight(String light, String[][] tableOfLight) {
        for (int y = 0; y < tableOfLight.length; y++) {
            for (int x = 0; x < tableOfLight[y].length; x++) {
                if (tableOfLight[y][x] != null && tableOfLight[y][x].equals(light)) {
                    return "x: " + x + ", y: " + y;
                }
            }
        }

        return "not found";
    }

    private String printLightTable(String[][] tableOfLight) {
        for (int y = 0; y < tableOfLight.length; y++) {
            String row = "";
            for (int x = 0; x < tableOfLight[y].length; x++) {
                    row +=  " -- " + tableOfLight[y][x];
            }
            System.out.printf(row + "\n");
        }

        return "not found";
    }

    private static Map<String, String> groupLightsAndConstructFullConnectedList(Set<String> lightMap) {
        Map<String, String> correctedLights = new HashMap<>();
        for (String entry : lightMap) {
            String[] parts = entry.split("-");

            String allConnections = correctedLights.getOrDefault(parts[0], "");

            correctedLights.put(parts[0], allConnections + parts[1] + ", ");
        }
        return correctedLights;
    }

    private static Set<String> flipLightWithDirectlyConnected(Set<String> lightMap) {
        Set<String> lightMap2 = new HashSet<>();
        for (String entry : lightMap) {
            String[] parts = entry.split("-");
            lightMap2.add(parts[1] + "-" + parts[0]);
        }
        return lightMap2;
    }

    private static Set<String> expandLinesToSingleDirectionalConnections(String[] lines) {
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
        return lightMap;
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
