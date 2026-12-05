package pl.aoc.day05.buttons;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class ButtonFactory {
    private static final Pattern OCTAL = Pattern.compile("\\[oct]");
    private static final Pattern BKSP = Pattern.compile("\\[bksp]");
    private static final Pattern MULTIPLY = Pattern.compile("\\[\\*(\\d+)]");
    private static final Pattern DIVIDE = Pattern.compile("\\[/(\\d+)]");
    private static final Pattern REPLACE = Pattern.compile("\\[(\\d+)->(\\d+)]");
    private static final Pattern APPEND = Pattern.compile("\\[(\\d)]");

    private ButtonFactory() {
    }

    public static Button create(String template) {
        Matcher m;
        if (OCTAL.matcher(template).matches()) {
            return new OctalButton();
        }
        if (BKSP.matcher(template).matches()) {
            return new BKSPButton();
        }
        if ((m = MULTIPLY.matcher(template)).matches()) {
            return new MultiplieButton(m.group(1));
        }
        if ((m = DIVIDE.matcher(template)).matches()) {
            return new DivideButton(m.group(1));
        }
        if ((m = REPLACE.matcher(template)).matches()) {
            return new ReplaceButton(m.group(1), m.group(2));
        }
        if ((m = APPEND.matcher(template)).matches()) {
            return new AppendButton(m.group(1));
        }
        throw new IllegalArgumentException("Unknown button template: " + template);
    }
}
