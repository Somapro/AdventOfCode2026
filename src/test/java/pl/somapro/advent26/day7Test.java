package pl.somapro.advent26;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.stream.Collectors;

import static org.junit.jupiter.params.shadow.com.univocity.parsers.common.ArgumentUtils.findDuplicates;
import static org.junit.jupiter.params.shadow.com.univocity.parsers.common.ArgumentUtils.indexOf;
import static pl.somapro.advent26.BaseUtil.*;

public class day7Test {

    @Test
    void solution1_1() {
        String input = loadInputFile("day7", "example1_1.txt");
        String[] lines = cleanLines(input);

        Set<String> varsToResolve = new HashSet<>();
        Map<String, String> resolvedVars = new HashMap();

        Set<String> newVarsToResolve = new HashSet<>();
        Set<String> deleteVarsToResolve = new HashSet<>();

        varsToResolve.add("SHOVEL");

        while(varsToResolve.size() > 0) {
            System.out.printf("varsToResolve size: %d\n", varsToResolve.size());
            varsToResolve.forEach(var -> System.out.printf(var + "\n"));
            for (String line : lines) {
                for (String key : varsToResolve) {
                    if (line.startsWith(key)) {
                        if (line.contains(" between ")) {
                            String[] parts = line.split(" between ");
                            String[] parts2 = parts[1].split(" and ");
                            if (!resolvedVars.containsKey(parts2[0]) || !resolvedVars.containsKey(parts2[1])) {
                                if (!resolvedVars.containsKey(parts2[0]))
                                    newVarsToResolve.add(parts2[0]);
                                if (!resolvedVars.containsKey(parts2[1]))
                                    newVarsToResolve.add(parts2[1]);
                            } else {
                                String coordsBefore = resolvedVars.get(parts2[0]);
                                String coordsAfter = resolvedVars.get(parts2[1]);
                                String[] coordsBeforeXY = coordsBefore.split(",");
                                String[] coordsAfterXY = coordsAfter.split(",");

                                int resX = (Integer.parseInt(coordsAfterXY[0]) + Integer.parseInt(coordsBeforeXY[0]))/2;
                                int resY = (Integer.parseInt(coordsAfterXY[1]) + Integer.parseInt(coordsBeforeXY[1]))/2;
                                resolvedVars.put(key, String.format("%d,%d",resX,resY));
                                deleteVarsToResolve.add(key);
                            }
                        } else if (line.contains(" at ")) {
                            String[] parts = line.split(" at ");
                            String key2 = line.split(" ")[0];
                            resolvedVars.put(key2, parts[1]);
                            deleteVarsToResolve.add(key2);
                        } else if (line.contains(" from ")) {
                            String[] parts = line.split(" from ");
                            if (resolvedVars.containsKey(parts[1])) {
                                String coords = resolvedVars.get(parts[1]);
                                String[] coordsXY = coords.split(",");
                                String[] diffs = parts[0].split(" is ");
                                String[] diffXY = diffs[1].split(",");

                                int resX = Integer.parseInt(coordsXY[0]) + Integer.parseInt(diffXY[0]);
                                int resY = Integer.parseInt(coordsXY[1]) + Integer.parseInt(diffXY[1]);
                                String key2 = line.split(" ")[0];
                                resolvedVars.put(key2, String.format("%d,%d",resX,resY));
                                deleteVarsToResolve.add(key2);
                            } else {
                                if (!resolvedVars.containsKey(parts[1]))
                                    newVarsToResolve.add(parts[1]);
                            }
                        }
                    }
                }
                varsToResolve.addAll(newVarsToResolve);
                varsToResolve.removeAll(deleteVarsToResolve);
                System.out.printf("resolvedVars size: %d\n", resolvedVars.size());
                newVarsToResolve.clear();
                deleteVarsToResolve.clear();
            }
        }

        System.out.println();
        System.out.printf("resolvedVars size: %d\n", resolvedVars.size());
        resolvedVars.forEach((key, value) -> System.out.printf("Var: %s resolved to: %s\n", key, value));

        Assertions.assertEquals("10185,13797", resolvedVars.get("SHOVEL"));
    }

    @Test
    void solution1_2() {
        String input = loadInputFile("day7", "input.txt");
        String[] lines = cleanLines(input);

        Set<String> varsToResolve = new HashSet<>();
        Map<String, String> resolvedVars = new HashMap();

        Set<String> newVarsToResolve = new HashSet<>();
        Set<String> deleteVarsToResolve = new HashSet<>();

        varsToResolve.add("SHOVEL");

        while(varsToResolve.size() > 0 && !resolvedVars.containsKey("SHOVEL")) {
            System.out.printf("varsToResolve size: %d\n", varsToResolve.size());
            varsToResolve.forEach(var -> System.out.printf(var + "\n"));
            for (String line : lines) {
                for (String key : varsToResolve) {
                    if (line.startsWith(key + " ")) {
                        if (line.contains(" between ")) {
                            String[] parts = line.split(" between ");
                            String[] parts2 = parts[1].split(" and ");
                            if (!resolvedVars.containsKey(parts2[0]) || !resolvedVars.containsKey(parts2[1])) {
                                if (!resolvedVars.containsKey(parts2[0]))
                                    newVarsToResolve.add(parts2[0]);
                                if (!resolvedVars.containsKey(parts2[1]))
                                    newVarsToResolve.add(parts2[1]);
                            } else {
                                String coordsBefore = resolvedVars.get(parts2[0]);
                                String coordsAfter = resolvedVars.get(parts2[1]);
                                System.out.printf("key: %s, coordsBefore: %s, coordsAfter: %s\n", key, coordsBefore, coordsAfter);
                                String[] coordsBeforeXY = coordsBefore.split(",");
                                String[] coordsAfterXY = coordsAfter.split(",");
                                int resX;
                                if (Integer.parseInt(coordsAfterXY[0]) >= Integer.parseInt(coordsBeforeXY[0])) {
                                    resX = (Integer.parseInt(coordsAfterXY[0]) + Integer.parseInt(coordsBeforeXY[0])) / 2;
                                } else {
                                    resX = (Integer.parseInt(coordsBeforeXY[0]) + Integer.parseInt(coordsAfterXY[0])) / 2;
                                }

                                int resY;
                                if (Integer.parseInt(coordsAfterXY[1]) >= Integer.parseInt(coordsBeforeXY[1])) {
                                    resY = (Integer.parseInt(coordsAfterXY[1]) + Integer.parseInt(coordsBeforeXY[1])) / 2;
                                } else {
                                    resY = (Integer.parseInt(coordsBeforeXY[1]) + Integer.parseInt(coordsAfterXY[1])) / 2;
                                }
                                resolvedVars.put(key, String.format("%d,%d",resX,resY));
                                deleteVarsToResolve.add(key);
                            }
                        } else if (line.contains(" at ")) {
                            String[] parts = line.split(" at ");
                            String key2 = line.split(" ")[0];
                            resolvedVars.put(key2, parts[1]);
                            deleteVarsToResolve.add(key2);
                        } else if (line.contains(" from ")) {
                            String[] parts = line.split(" from ");
                            if (resolvedVars.containsKey(parts[1])) {
                                String coords = resolvedVars.get(parts[1]);
                                String[] coordsXY = coords.split(",");
                                String[] diffs = parts[0].split(" is ");
                                String[] diffXY = diffs[1].split(",");

                                int resX;
                                if (Integer.parseInt(coordsXY[0]) >= Integer.parseInt(diffXY[0])) {
                                    resX = Integer.parseInt(coordsXY[0]) + Integer.parseInt(diffXY[0]);
                                } else {
                                    resX = Integer.parseInt(diffXY[0]) + Integer.parseInt(coordsXY[0]);
                                }

                                int resY;
                                if (Integer.parseInt(coordsXY[1]) >= Integer.parseInt(diffXY[1])) {
                                    resY = Integer.parseInt(coordsXY[1]) + Integer.parseInt(diffXY[1]);
                                } else {
                                    resY = Integer.parseInt(diffXY[1]) + Integer.parseInt(coordsXY[1]);
                                }
                                String key2 = line.split(" ")[0];
                                resolvedVars.put(key2, String.format("%d,%d",resX,resY));
                                deleteVarsToResolve.add(key2);
                            } else {
                                if (!resolvedVars.containsKey(parts[1]))
                                    newVarsToResolve.add(parts[1]);
                            }
                        }
                    }
                }
                varsToResolve.addAll(newVarsToResolve);
                varsToResolve.removeAll(deleteVarsToResolve);
//                System.out.printf("resolvedVars size: %d\n", resolvedVars.size());
                newVarsToResolve.clear();
                deleteVarsToResolve.clear();
            }
        }

        System.out.println();
        System.out.printf("resolvedVars size: %d\n", resolvedVars.size());
        resolvedVars.forEach((key, value) -> System.out.printf("Var: %s resolved to: %s\n", key, value));

        Assertions.assertEquals("19959,11185", resolvedVars.get("SHOVEL"));
    }

    Map<String, String> makeShovel() {
        String input = loadInputFile("day7", "input.txt");
        String[] lines = cleanLines(input);

        Set<String> varsToResolve = new HashSet<>();
        Map<String, String> resolvedVars = new HashMap();

        Set<String> newVarsToResolve = new HashSet<>();
        Set<String> deleteVarsToResolve = new HashSet<>();

        varsToResolve.add("SHOVEL");

        int iter = 0;
        while(varsToResolve.size() > 0 && iter < 10000) {
            System.out.printf("varsToResolve size: %d\n", varsToResolve.size());
            varsToResolve.forEach(var -> System.out.printf(var + "\n"));
            for (String line : lines) {
                for (String key : varsToResolve) {
                    if (line.startsWith(key + " ")) {
                        if (line.contains(" between ")) {
                            String[] parts = line.split(" between ");
                            String[] parts2 = parts[1].split(" and ");
                            if (!resolvedVars.containsKey(parts2[0]) || !resolvedVars.containsKey(parts2[1])) {
                                if (!resolvedVars.containsKey(parts2[0]))
                                    newVarsToResolve.add(parts2[0]);
                                if (!resolvedVars.containsKey(parts2[1]))
                                    newVarsToResolve.add(parts2[1]);
                            } else {
                                String coordsBefore = resolvedVars.get(parts2[0]);
                                String coordsAfter = resolvedVars.get(parts2[1]);
//                                System.out.printf("key: %s, coordsBefore: %s, coordsAfter: %s\n", key, coordsBefore, coordsAfter);
                                String[] coordsBeforeXY = coordsBefore.split(",");
                                String[] coordsAfterXY = coordsAfter.split(",");
                                int resX;
                                if (Integer.parseInt(coordsAfterXY[0]) >= Integer.parseInt(coordsBeforeXY[0])) {
                                    resX = (Integer.parseInt(coordsAfterXY[0]) + Integer.parseInt(coordsBeforeXY[0])) / 2;
                                } else {
                                    resX = (Integer.parseInt(coordsBeforeXY[0]) + Integer.parseInt(coordsAfterXY[0])) / 2;
                                }

                                int resY;
                                if (Integer.parseInt(coordsAfterXY[1]) >= Integer.parseInt(coordsBeforeXY[1])) {
                                    resY = (Integer.parseInt(coordsAfterXY[1]) + Integer.parseInt(coordsBeforeXY[1])) / 2;
                                } else {
                                    resY = (Integer.parseInt(coordsBeforeXY[1]) + Integer.parseInt(coordsAfterXY[1])) / 2;
                                }
                                resolvedVars.put(key, String.format("%d,%d",resX,resY));
                                deleteVarsToResolve.add(key);
                            }
                        } else if (line.contains(" at ")) {
                            String[] parts = line.split(" at ");
                            String key2 = line.split(" ")[0];
                            resolvedVars.put(key2, parts[1]);
                            deleteVarsToResolve.add(key2);
                        } else if (line.contains(" from ")) {
                            String[] parts = line.split(" from ");
                            if (resolvedVars.containsKey(parts[1])) {
                                String coords = resolvedVars.get(parts[1]);
                                String[] coordsXY = coords.split(",");
                                String[] diffs = parts[0].split(" is ");
                                String[] diffXY = diffs[1].split(",");

                                int resX;
                                if (Integer.parseInt(coordsXY[0]) >= Integer.parseInt(diffXY[0])) {
                                    resX = Integer.parseInt(coordsXY[0]) + Integer.parseInt(diffXY[0]);
                                } else {
                                    resX = Integer.parseInt(diffXY[0]) + Integer.parseInt(coordsXY[0]);
                                }

                                int resY;
                                if (Integer.parseInt(coordsXY[1]) >= Integer.parseInt(diffXY[1])) {
                                    resY = Integer.parseInt(coordsXY[1]) + Integer.parseInt(diffXY[1]);
                                } else {
                                    resY = Integer.parseInt(diffXY[1]) + Integer.parseInt(coordsXY[1]);
                                }
                                String key2 = line.split(" ")[0];
                                resolvedVars.put(key2, String.format("%d,%d",resX,resY));
                                deleteVarsToResolve.add(key2);
                            } else {
                                if (!resolvedVars.containsKey(parts[1]))
                                    newVarsToResolve.add(parts[1]);
                            }
                        }
                    } else if (line.endsWith(" " + key)) {
                        if (line.contains(" between ")) {
                            String[] parts = line.split(" between ");
                            String[] parts2 = parts[1].split(" and ");
                            if (!resolvedVars.containsKey(parts2[0]))
                                newVarsToResolve.add(parts2[0]);
//                            else {
//                                System.out.printf("Var %s is resolved!\n", parts2[0]);
//                            }

                            String[] parts3 = parts[0].split(" ");
                            if (!resolvedVars.containsKey(parts3[0]))
                                newVarsToResolve.add(parts3[0]);
//                            else {
//                                System.out.printf("Var %s is resolved!\n", parts3[0]);
//                            }

                            if (resolvedVars.containsKey(parts2[0]) && resolvedVars.containsKey(parts3[0])) {
//                                System.out.printf("Line can be resolved!: %s\n", line);
                                String coordsStart = resolvedVars.get(parts3[0]);
                                String coordsBefore = resolvedVars.get(parts2[0]);
                                String[] coordsStartXY = coordsStart.split(",");
                                String[] coordsBeforeXY = coordsBefore.split(",");
                                int resX;
                                if (Integer.parseInt(coordsBeforeXY[0]) >= Integer.parseInt(coordsStartXY[0])) {
                                    resX = (Integer.parseInt(coordsBeforeXY[0]) - Integer.parseInt(coordsStartXY[0])) * 2 + Integer.parseInt(coordsStartXY[0]);
                                } else {
                                    resX = (Integer.parseInt(coordsStartXY[0]) - Integer.parseInt(coordsBeforeXY[0])) * 2 + Integer.parseInt(coordsBeforeXY[0]);
                                }

                                int resY;
                                if (Integer.parseInt(coordsBeforeXY[1]) >= Integer.parseInt(coordsStartXY[1])) {
                                    resY = (Integer.parseInt(coordsBeforeXY[1]) - Integer.parseInt(coordsStartXY[1])) * 2 + Integer.parseInt(coordsStartXY[1]);
                                } else {
                                    resY = (Integer.parseInt(coordsStartXY[1]) - Integer.parseInt(coordsBeforeXY[1])) * 2 + Integer.parseInt(coordsStartXY[1]);
                                }
                                resolvedVars.put(key, String.format("%d,%d",resX,resY));
                                deleteVarsToResolve.add(key);
                            }
                        } else if (line.contains(" from ")) {
                            String[] parts = line.split(" ");
                            if (!resolvedVars.containsKey(parts[0]))
                                newVarsToResolve.add(parts[0]);
                            else {
//                                System.out.printf("Var %s is resolved [from]!\n", parts[0]);

                                String coords = resolvedVars.get(parts[0]);
                                String[] coordsXY = coords.split(",");
                                String[] diffXY = parts[2].split(",");

                                int resX;
                                if (Integer.parseInt(coordsXY[0]) >= Integer.parseInt(diffXY[0])) {
                                    resX = Integer.parseInt(coordsXY[0]) - Integer.parseInt(diffXY[0]);
                                } else {
                                    resX = Integer.parseInt(diffXY[0]) - Integer.parseInt(coordsXY[0]);
                                }

                                int resY;
                                if (Integer.parseInt(coordsXY[1]) >= Integer.parseInt(diffXY[1])) {
                                    resY = Integer.parseInt(coordsXY[1]) - Integer.parseInt(diffXY[1]);
                                } else {
                                    resY = Integer.parseInt(diffXY[1]) - Integer.parseInt(coordsXY[1]);
                                }
                                resolvedVars.put(key, String.format("%d,%d",resX,resY));
                                deleteVarsToResolve.add(key);
                            }
                        }
                    } else if (line.contains(" between " + key + " and ")) {
                        String[] parts = line.split(" between ");
                        String[] parts2 = parts[1].split(" and ");

                        if (!resolvedVars.containsKey(parts2[1]))
                            newVarsToResolve.add(parts2[1]);
//                        else {
//                            System.out.printf("Var %s is resolved!\n", parts2[1]);
//                        }

                        String[] parts3 = parts[0].split(" ");
                        if (!resolvedVars.containsKey(parts3[0]))
                            newVarsToResolve.add(parts3[0]);
//                        else {
//                            System.out.printf("Var %s is resolved!\n", parts3[0]);
//                        }

                        if (resolvedVars.containsKey(parts2[1]) && resolvedVars.containsKey(parts3[0])) {
//                            System.out.printf("Line can be resolved!: %s\n", line);
                            String coordsStart = resolvedVars.get(parts3[0]);
                            String coordsAfter = resolvedVars.get(parts2[1]);
                            String[] coordsStartXY = coordsStart.split(",");
                            String[] coordsAfterXY = coordsAfter.split(",");
                            int resX;
                            if (Integer.parseInt(coordsAfterXY[0]) >= Integer.parseInt(coordsStartXY[0])) {
                                resX = Integer.parseInt(coordsStartXY[0]) - (Integer.parseInt(coordsAfterXY[0]) - Integer.parseInt(coordsStartXY[0])) * 2;
                            } else {
                                resX = Integer.parseInt(coordsAfterXY[0]) - (Integer.parseInt(coordsStartXY[0]) - Integer.parseInt(coordsAfterXY[0])) * 2;
                            }

                            int resY;
                            if (Integer.parseInt(coordsAfterXY[1]) >= Integer.parseInt(coordsStartXY[1])) {
                                resY = Integer.parseInt(coordsStartXY[1]) - (Integer.parseInt(coordsAfterXY[1]) - Integer.parseInt(coordsStartXY[1])) * 2;
                            } else {
                                resY = Integer.parseInt(coordsStartXY[1]) - (Integer.parseInt(coordsStartXY[1]) - Integer.parseInt(coordsAfterXY[1])) * 2;
                            }
                            resolvedVars.put(key, String.format("%d,%d",resX,resY));
                            deleteVarsToResolve.add(key);
                        }
                    }
                }
                varsToResolve.addAll(newVarsToResolve);
                varsToResolve.removeAll(deleteVarsToResolve);
                System.out.printf("resolvedVars size: %d\n", resolvedVars.size());
                newVarsToResolve.clear();
                deleteVarsToResolve.clear();
            }
            iter++;
        }

        return resolvedVars;
    }

    @Test
    void solution2_1() {
        String input = loadInputFile("day7", "input.txt");
        String[] lines = cleanLines(input);

        Set<String> varsToResolve = new HashSet<>();
        Map<String, String> resolvedVars = makeShovel();

        Map<String, List<String>> same = findSames(lines);

        Set<String> newVarsToResolve = new HashSet<>();
        Set<String> deleteVarsToResolve = new HashSet<>();

        varsToResolve.add("X");

        while(varsToResolve.size()  != 616) { // && !resolvedVars.containsKey("X")
            System.out.printf("varsToResolve size: %d\n", varsToResolve.size());
            //varsToResolve.forEach(var -> System.out.printf(var + "\n"));
            for (String line : lines) {
                for (String key : varsToResolve) {
                    if (line.startsWith(key + " ")) {
                        if (line.contains(" between ")) {
                            String[] parts = line.split(" between ");
                            String[] parts2 = parts[1].split(" and ");
                            if (!resolvedVars.containsKey(parts2[0]) || !resolvedVars.containsKey(parts2[1])) {
//                                if (!resolvedVars.containsKey(parts2[0]) && !resolvedVars.containsKey(parts2[1])) {
//                                    System.out.printf("%s\n", line);
//                                    //sSystem.out.printf("%s - both between vars are not resolved yet: %s, %s\n", key, parts2[0], parts2[1]);
//                                }
                                if (!resolvedVars.containsKey(parts2[0]))
                                    newVarsToResolve.add(parts2[0]);
                                if (!resolvedVars.containsKey(parts2[1]))
                                    newVarsToResolve.add(parts2[1]);
                            } else {
                                String coordsBefore = resolvedVars.get(parts2[0]);
                                String coordsAfter = resolvedVars.get(parts2[1]);
//                                System.out.printf("key: %s, coordsBefore: %s, coordsAfter: %s\n", key, coordsBefore, coordsAfter);
                                String[] coordsBeforeXY = coordsBefore.split(",");
                                String[] coordsAfterXY = coordsAfter.split(",");
                                int resX;
                                if (Integer.parseInt(coordsAfterXY[0]) >= Integer.parseInt(coordsBeforeXY[0])) {
                                    resX = (Integer.parseInt(coordsAfterXY[0]) + Integer.parseInt(coordsBeforeXY[0])) / 2;
                                } else {
                                    resX = (Integer.parseInt(coordsBeforeXY[0]) + Integer.parseInt(coordsAfterXY[0])) / 2;
                                }

                                int resY;
                                if (Integer.parseInt(coordsAfterXY[1]) >= Integer.parseInt(coordsBeforeXY[1])) {
                                    resY = (Integer.parseInt(coordsAfterXY[1]) + Integer.parseInt(coordsBeforeXY[1])) / 2;
                                } else {
                                    resY = (Integer.parseInt(coordsBeforeXY[1]) + Integer.parseInt(coordsAfterXY[1])) / 2;
                                }
                                resolvedVars.put(key, String.format("%d,%d",resX,resY));
                                if (same.values().stream().anyMatch(l -> l.contains(key))) {
                                    String anotherKey = same
                                            .entrySet()
                                            .stream()
                                            .filter(entry -> entry.getValue().contains(key))
                                            .map(entry -> entry.getValue())
                                            .filter(txt -> !txt.equals(key)).findFirst().get().get(0);
                                    resolvedVars.put(anotherKey, String.format("%d,%d",resX,resY));
                                    deleteVarsToResolve.add(anotherKey);
                                }
                                deleteVarsToResolve.add(key);
                            }
                        } else if (line.contains(" at ")) {
                            String[] parts = line.split(" at ");
                            String key2 = line.split(" ")[0];
                            resolvedVars.put(key2, parts[1]);
                            if (same.values().contains(key2)) {
                                String anotherKey = same
                                        .entrySet()
                                        .stream()
                                        .filter(entry -> entry.getValue().contains(key2))
                                        .map(entry -> entry.getValue())
                                        .filter(txt -> !txt.equals(key2)).findFirst().get().get(0);
                                resolvedVars.put(anotherKey, parts[1]);
                                deleteVarsToResolve.add(anotherKey);
                            }
                            deleteVarsToResolve.add(key2);
                        } else if (line.contains(" from ")) {
                            String[] parts = line.split(" from ");
                            if (resolvedVars.containsKey(parts[1])) {
                                String coords = resolvedVars.get(parts[1]);
                                String[] coordsXY = coords.split(",");
                                String[] diffs = parts[0].split(" is ");
                                String[] diffXY = diffs[1].split(",");

                                int resX;
                                if (Integer.parseInt(coordsXY[0]) >= Integer.parseInt(diffXY[0])) {
                                    resX = Integer.parseInt(coordsXY[0]) + Integer.parseInt(diffXY[0]);
                                } else {
                                    resX = Integer.parseInt(diffXY[0]) + Integer.parseInt(coordsXY[0]);
                                }

                                int resY;
                                if (Integer.parseInt(coordsXY[1]) >= Integer.parseInt(diffXY[1])) {
                                    resY = Integer.parseInt(coordsXY[1]) + Integer.parseInt(diffXY[1]);
                                } else {
                                    resY = Integer.parseInt(diffXY[1]) + Integer.parseInt(coordsXY[1]);
                                }
                                String key2 = line.split(" ")[0];
                                resolvedVars.put(key2, String.format("%d,%d",resX,resY));
                                if (same.values().stream().anyMatch(l -> l.contains(key2))) {
                                    String anotherKey = same
                                            .entrySet()
                                            .stream()
                                            .filter(entry -> entry.getValue().contains(key2))
                                            .map(entry -> entry.getValue())
                                            .filter(txt -> !txt.equals(key2)).findFirst().get().get(0);
                                    resolvedVars.put(anotherKey, String.format("%d,%d",resX,resY));
                                    deleteVarsToResolve.add(anotherKey);
                                }
                                deleteVarsToResolve.add(key2);
                            } else {
                                if (!resolvedVars.containsKey(parts[1]))
                                    newVarsToResolve.add(parts[1]);
                            }
                        }
                    } else if (line.endsWith(" " + key)) {
                        if (line.contains(" between ")) {
                            String[] parts = line.split(" between ");
                            String[] parts2 = parts[1].split(" and ");

                            if (!resolvedVars.containsKey(parts2[0]))
                                newVarsToResolve.add(parts2[0]);
//                            else {
//                                System.out.printf("Var %s is resolved!\n", parts2[0]);
//                            }

                            String[] parts3 = parts[0].split(" ");
                            if (!resolvedVars.containsKey(parts3[0]))
                                newVarsToResolve.add(parts3[0]);
//                            else {
//                                System.out.printf("Var %s is resolved!\n", parts3[0]);
//                            }

//                            if (!resolvedVars.containsKey(parts2[0]) && !resolvedVars.containsKey(parts3[0])) {
//                                //System.out.printf("%s - both between vars are not resolved yet: %s, %s\n", key, parts2[0], parts3[0]);
//                                System.out.printf("%s\n", line);
//                            }

                            if (resolvedVars.containsKey(parts2[0]) && resolvedVars.containsKey(parts3[0])) {
//                                System.out.printf("Line can be resolved!: %s\n", line);
                                String coordsStart = resolvedVars.get(parts3[0]);
                                String coordsBefore = resolvedVars.get(parts2[0]);
                                String[] coordsStartXY = coordsStart.split(",");
                                String[] coordsBeforeXY = coordsBefore.split(",");
                                int resX;
                                if (Integer.parseInt(coordsBeforeXY[0]) >= Integer.parseInt(coordsStartXY[0])) {
                                    resX = (Integer.parseInt(coordsBeforeXY[0]) - Integer.parseInt(coordsStartXY[0])) * 2 + Integer.parseInt(coordsStartXY[0]);
                                } else {
                                    resX = (Integer.parseInt(coordsStartXY[0]) - Integer.parseInt(coordsBeforeXY[0])) * 2 + Integer.parseInt(coordsBeforeXY[0]);
                                }

                                int resY;
                                if (Integer.parseInt(coordsBeforeXY[1]) >= Integer.parseInt(coordsStartXY[1])) {
                                    resY = (Integer.parseInt(coordsBeforeXY[1]) - Integer.parseInt(coordsStartXY[1])) * 2 + Integer.parseInt(coordsStartXY[1]);
                                } else {
                                    resY = (Integer.parseInt(coordsStartXY[1]) - Integer.parseInt(coordsBeforeXY[1])) * 2 + Integer.parseInt(coordsStartXY[1]);
                                }
                                resolvedVars.put(key, String.format("%d,%d",resX,resY));
                                if (same.values().stream().anyMatch(l -> l.contains(key))) {
                                    String anotherKey = same
                                            .entrySet()
                                            .stream()
                                            .filter(entry -> entry.getValue().contains(key))
                                            .map(entry -> entry.getValue())
                                            .filter(txt -> !txt.equals(key)).findFirst().get().get(0);
                                    resolvedVars.put(anotherKey, String.format("%d,%d",resX,resY));
                                    deleteVarsToResolve.add(anotherKey);
                                }
                                deleteVarsToResolve.add(key);
                            }
                        } else if (line.contains(" from ")) {
                            String[] parts = line.split(" ");
                            if (!resolvedVars.containsKey(parts[0]))
                                newVarsToResolve.add(parts[0]);
                            else {
//                                System.out.printf("Var %s is resolved [from]!\n", parts[0]);

                                String coords = resolvedVars.get(parts[0]);
                                String[] coordsXY = coords.split(",");
                                String[] diffXY = parts[2].split(",");

                                int resX;
                                if (Integer.parseInt(coordsXY[0]) >= Integer.parseInt(diffXY[0])) {
                                    resX = Integer.parseInt(coordsXY[0]) - Integer.parseInt(diffXY[0]);
                                } else {
                                    resX = Integer.parseInt(diffXY[0]) - Integer.parseInt(coordsXY[0]);
                                }

                                int resY;
                                if (Integer.parseInt(coordsXY[1]) >= Integer.parseInt(diffXY[1])) {
                                    resY = Integer.parseInt(coordsXY[1]) - Integer.parseInt(diffXY[1]);
                                } else {
                                    resY = Integer.parseInt(diffXY[1]) - Integer.parseInt(coordsXY[1]);
                                }
                                resolvedVars.put(key, String.format("%d,%d",resX,resY));
                                if (same.values().stream().anyMatch(l -> l.contains(key))) {
                                    String anotherKey = same
                                            .entrySet()
                                            .stream()
                                            .filter(entry -> entry.getValue().contains(key))
                                            .map(entry -> entry.getValue())
                                            .filter(txt -> !txt.equals(key)).findFirst().get().get(0);
                                    resolvedVars.put(anotherKey, String.format("%d,%d",resX,resY));
                                    deleteVarsToResolve.add(anotherKey);
                                }
                                deleteVarsToResolve.add(key);
                            }
                        }
                    } else if (line.contains(" between " + key + " and ")) {
                        String[] parts = line.split(" between ");
                        String[] parts2 = parts[1].split(" and ");

                        if (!resolvedVars.containsKey(parts2[1]))
                            newVarsToResolve.add(parts2[1]);
//                        else {
//                            System.out.printf("Var %s is resolved!\n", parts2[1]);
//                        }

                        String[] parts3 = parts[0].split(" ");
                        if (!resolvedVars.containsKey(parts3[0]))
                            newVarsToResolve.add(parts3[0]);
//                        else {
//                            System.out.printf("Var %s is resolved!\n", parts3[0]);
//                        }

                        if (resolvedVars.containsKey(parts2[1]) && resolvedVars.containsKey(parts3[0])) {
//                            System.out.printf("Line can be resolved!: %s\n", line);
                            String coordsStart = resolvedVars.get(parts3[0]);
                            String coordsAfter = resolvedVars.get(parts2[1]);
                            String[] coordsStartXY = coordsStart.split(",");
                            String[] coordsAfterXY = coordsAfter.split(",");
                            int resX;
                            if (Integer.parseInt(coordsAfterXY[0]) >= Integer.parseInt(coordsStartXY[0])) {
                                resX = Integer.parseInt(coordsStartXY[0]) - (Integer.parseInt(coordsAfterXY[0]) - Integer.parseInt(coordsStartXY[0])) * 2;
                            } else {
                                resX = Integer.parseInt(coordsAfterXY[0]) - (Integer.parseInt(coordsStartXY[0]) - Integer.parseInt(coordsAfterXY[0])) * 2;
                            }

                            int resY;
                            if (Integer.parseInt(coordsAfterXY[1]) >= Integer.parseInt(coordsStartXY[1])) {
                                resY = Integer.parseInt(coordsStartXY[1]) - (Integer.parseInt(coordsAfterXY[1]) - Integer.parseInt(coordsStartXY[1])) * 2;
                            } else {
                                resY = Integer.parseInt(coordsStartXY[1]) - (Integer.parseInt(coordsStartXY[1]) - Integer.parseInt(coordsAfterXY[1])) * 2;
                            }
                            resolvedVars.put(key, String.format("%d,%d",resX,resY));
                            if (same.values().stream().anyMatch(l -> l.contains(key))) {
                                String anotherKey = same
                                        .entrySet()
                                        .stream()
                                        .filter(entry -> entry.getValue().contains(key))
                                        .map(entry -> entry.getValue())
                                        .filter(txt -> !txt.equals(key)).findFirst().get().get(0);
                                resolvedVars.put(anotherKey, String.format("%d,%d",resX,resY));
                                deleteVarsToResolve.add(anotherKey);
                            }
                            deleteVarsToResolve.add(key);
                        }
                    }
                }
                varsToResolve.addAll(newVarsToResolve);
                varsToResolve.removeAll(deleteVarsToResolve);
//                varsToResolve.removeAll(resolvedVars.keySet());
                //sSystem.out.printf("resolvedVars size: %d\n", resolvedVars.size());
                newVarsToResolve.clear();
                deleteVarsToResolve.clear();
            }
        }

        System.out.println();
        System.out.printf("resolvedVars size: %d\n", resolvedVars.size());
        resolvedVars.forEach((key, value) -> System.out.printf("Var: %s resolved to: %s\n", key, value));

        BaseUtil.saveToFile(resolvedVars, "day7_resolved_vars.txt");

//        int minX = Integer.MAX_VALUE;
//        int maxX = 0;
//        int minY = Integer.MAX_VALUE;
//        int maxY = 0;
//        for (String var : resolvedVars.values()) {
//            String[] parts = var.split(",");
//            if (Integer.parseInt(parts[0]) > maxX) {
//                maxX = Integer.parseInt(parts[0]);
//            }
//            if (Integer.parseInt(parts[0]) < minX) {
//                minX = Integer.parseInt(parts[0]);
//            }
//            if (Integer.parseInt(parts[1]) > maxY) {
//                maxY = Integer.parseInt(parts[1]);
//            }
//            if (Integer.parseInt(parts[1]) < minY) {
//                minY = Integer.parseInt(parts[1]);
//            }
//        }
//
//        System.out.printf("minX: %d, maxX: %d, minY: %d, maxY: %d", minX, maxX, minY, maxY);

//        Set<String> additionalLines = new HashSet<>();
//        for (String line : lines) {
//            if (line.contains(" between ")) {
//                String[] parts = line.split(" between ");
//                String[] parts2 = parts[1].split(" and ");
//
//                if (resolvedVars.containsKey(parts2[0]) && resolvedVars.containsKey(parts2[1])) {
//                    // Both vars are resolved for between
//                    additionalLines.add(parts2[0] + " is between %s and " + parts2[1]);
//                    additionalLines.add(parts2[1] + " is between %s and " + parts2[0]);
//                }
//            }
//        }
//
//        List<String> doubledLinesToResolve = new ArrayList<>();
//        additionalLines.forEach(value -> {
//            for (String varToResolve : varsToResolve) {
//                String lineToSeek = String.format(value, varToResolve);
//                for (String line : lines) {
//                    if (line.trim().equals(lineToSeek)) {
//                        doubledLinesToResolve.add(line);
//                    }
//                }
//            }
//        });
//        doubledLinesToResolve.forEach(line -> System.out.printf("Doubled solving: %s\n", line));
//        Assertions.assertEquals("19959,11185", resolvedVars.get("SHOVEL"));
    }

    private Map<String, List<String>> findSames(String[] lines) {
        Map<String, List<String>> samePoints = new HashMap<>();
        for (String line : lines) {
            if (line.contains(" between ")) {
                String[] parts = line.split(" is ");
                List<String> entries = samePoints.getOrDefault(parts[1], new ArrayList<>());
                entries.add(line.split(" ")[0]);
                samePoints.put(parts[1], entries);
            } else if (line.contains(" from ")) {
                String[] parts = line.split(" is ");
                List<String> entries = samePoints.getOrDefault(parts[1], new ArrayList<>());
                entries.add(line.split(" ")[0]);
                samePoints.put(parts[1], entries);
            } else if (line.contains(" at ")) {
                String[] parts = line.split(" at ");
                List<String> entries = samePoints.getOrDefault(parts[1], new ArrayList<>());
                entries.add(line.split(" ")[0]);
                samePoints.put(parts[1], entries);
            }
        }

        Map<String, List<String>> samePoints2 = new HashMap<>();
        for (String key : samePoints.keySet()) {
            if (samePoints.get(key).size() > 1) {
                samePoints2.put(key, samePoints.get(key));
            }
        }

        return samePoints2;
    }
}
