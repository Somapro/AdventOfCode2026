package pl.somapro.advent26;

public class Button {

    Operation op;
    int digit1;
    String digit1Text;
    int digit2;
    String digit2Text;

    public Button(String buttonDefinition) {
        String strip = buttonDefinition.replace("[", "");
        strip = strip.replace("]", "");

        if (strip.equals("oct")) {
            this.op = Operation.MAKE_OCTAL;
        } else if (strip.equals("bksp")) {
            this.op = Operation.BACKSPACE;
        } else if (strip.startsWith("/")) {
            this.op = Operation.DIVIDE_BY;
        } else if (strip.startsWith("*")) {
            this.op = Operation.MULTIPLY_BY;
        } else if (strip.contains("->")) {
            this.op = Operation.REPLACE_TO;
        } else {
            this.op = Operation.ADD_NUMBER;
        }

        switch (this.op) {
            case ADD_NUMBER -> {
                this.digit1 = Integer.parseInt(strip);
                this.digit1Text = strip;
            }
            case MULTIPLY_BY -> {
                String tmpStrip = strip.replace("*", "");
                this.digit1 = Integer.parseInt(tmpStrip);
                this.digit1Text = tmpStrip;
            }
            case DIVIDE_BY -> {
                String tmpStrip = strip.replace("/", "");
                this.digit1 = Integer.parseInt(tmpStrip);
                this.digit1Text = tmpStrip;
            }
            case REPLACE_TO -> {
                String[] tmpStrip = strip.split("->");
                this.digit1 = Integer.parseInt(tmpStrip[0]);
                this.digit1Text = tmpStrip[0];
                this.digit2 = Integer.parseInt(tmpStrip[1]);
                this.digit2Text = tmpStrip[1];
            }
        }

    }

    public static long press(long screenVal, Button button) {
        switch (button.op) {
            case ADD_NUMBER -> {
                if (screenVal == 0) {
                    return button.digit1;
                } else {
                    return Long.parseLong(String.valueOf(screenVal).concat(Integer.toString(button.digit1)));
                }
            }
            case MULTIPLY_BY -> {
                return screenVal * button.digit1;
            }
            case DIVIDE_BY -> {
                return (long) Math.floor(((double) screenVal) / button.digit1);
            }
            case REPLACE_TO -> {
                return Long.parseLong(Long.toString(screenVal)
                        .replace(Integer.toString(button.digit1), Integer.toString(button.digit2)));
            }
            case MAKE_OCTAL -> {
                return Long.parseLong(Long.toOctalString(screenVal));
            }
            case BACKSPACE -> {
                String tmpVal = Long.toString(screenVal);
                if (tmpVal.length() == 1) {
                    return 0;
                } else {
                    return Long.parseLong(tmpVal.substring(0, tmpVal.length() - 1));
                }
            }
        }

        return screenVal;
    }

    public static int press(int screenVal, Button button) {

        return screenVal;
    }

    public static long press(long screenVal, Button button, int digitLimit) {
        long valToCheckExceed = press(screenVal, button);

        if (Long.toString(valToCheckExceed).length() > digitLimit) {
            // Button does nothing
            return screenVal;
        }

        return valToCheckExceed;
    }


    public static int press4Limit(int screenVal, Button button) {
        int valToCheckExceed = 0;

        switch (button.op) {
            case ADD_NUMBER -> {
                if (screenVal == 0) {
                    valToCheckExceed = button.digit1;
                } else {
                    valToCheckExceed = Integer.parseInt(String.valueOf(screenVal).concat(button.digit1Text));
                }
            }
            case MULTIPLY_BY -> {
                valToCheckExceed = screenVal * button.digit1;
            }
            case DIVIDE_BY -> {
                valToCheckExceed = (int) Math.floor(((float) screenVal) / button.digit1);
            }
            case REPLACE_TO -> {
                valToCheckExceed = Integer.parseInt(Long.toString(screenVal)
                        .replace(button.digit1Text, button.digit2Text));
            }
            case MAKE_OCTAL -> {
                valToCheckExceed = Integer.parseInt(Long.toOctalString(screenVal));
            }
            case BACKSPACE -> {
                String tmpVal = Integer.toString(screenVal);
                int tmpValLength = tmpVal.length();
                if (tmpValLength > 1) {
                    valToCheckExceed = Integer.parseInt(tmpVal.substring(0, tmpValLength - 1));
                }
            }
        }


        if (valToCheckExceed > 9999) {
            // Button did nothing
            return screenVal;
        }

        return valToCheckExceed;
    }

    enum Operation {
        ADD_NUMBER,
        MULTIPLY_BY,
        DIVIDE_BY,
        REPLACE_TO,
        MAKE_OCTAL,
        BACKSPACE
    }


}
