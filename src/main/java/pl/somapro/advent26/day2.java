package pl.somapro.advent26;

public class day2 extends BaseUtil {
    public static void main(String[] args) {
        System.out.println("Elf puzzles");

//        String input = loadInputFile("day2", "example3.txt");
        String input = loadInputFile("day2", "input.txt");

        System.out.printf(input);

        String defaultSetup = "roygbv";
        int defaultSize = 6;

        long travel = 0;
        int currentPos = 0;
        for (char c : input.trim().toCharArray()) {
            int indexOfElement = defaultSetup.indexOf(c);
            if (currentPos >= indexOfElement) {
                travel += (defaultSize - currentPos) + indexOfElement;
            } else {
                travel += defaultSetup.indexOf(c) - currentPos;
            }

            currentPos = indexOfElement;
        }

        System.out.printf("\nResult : %d\n", travel);

        String input2 = loadInputFile("day2", "input.txt");

        System.out.printf(input2);
        input2 = input2.trim();

        long finalTravel = 0;
        String output = "";
        while (!input2.isEmpty()) {
            travel = 0;
            currentPos = 0;
            char currentStep = input2.trim().toCharArray()[0];
            for (char c : input2.trim().toCharArray()) {
                int indexOfElement = defaultSetup.indexOf(c);
                int tmpTravel;
                if (currentPos >= indexOfElement) {
                    tmpTravel = (defaultSize - currentPos) + indexOfElement;
                } else {
                    tmpTravel = defaultSetup.indexOf(c) - currentPos;
                }

                if (tmpTravel > travel) {
                    currentStep = c;
                    travel = tmpTravel;
                }

                if (tmpTravel == 6) {
                    break;
                }
            }

            output += currentStep;
            input2 = input2.replaceFirst(String.valueOf(currentStep), "");
        }

        System.out.printf("\nResult 2: %s", output);

        travel = 0;
        currentPos = 0;
        for (char c : output.trim().toCharArray()) {
            int indexOfElement = defaultSetup.indexOf(c);
            if (currentPos >= indexOfElement) {
                travel += (defaultSize - currentPos) + indexOfElement;
            } else {
                travel += defaultSetup.indexOf(c) - currentPos;
            }

            currentPos = indexOfElement;
        }

        System.out.printf("\nResult : %d\n", travel);

        System.out.printf("\nResult 2 final travel: %s", finalTravel);
    }
}
