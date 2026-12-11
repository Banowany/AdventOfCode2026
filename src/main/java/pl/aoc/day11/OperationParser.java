package pl.aoc.day11;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class OperationParser {
    private static final Pattern ADDITION = Pattern.compile(
            "acc = acc \\+ (?<amount>-?\\d+)(?: if acc (?<conditionOp>[<>]) (?<conditionValue>-?\\d+))?"
    );
    private static final Pattern SUBTRACTION = Pattern.compile(
            "acc = (?<amount>-?\\d+) - acc(?: if acc (?<conditionOp>[<>]) (?<conditionValue>-?\\d+))?"
    );

    private OperationParser() {}

    public static Operation parse(String line) {
        var matcher = ADDITION.matcher(line);
        OperationType type;

        if (matcher.matches()) {
            type = OperationType.ADD;
        } else {
            matcher = SUBTRACTION.matcher(line);
            if (!matcher.matches()) {
                throw new IllegalArgumentException("Nieznana operacja: " + line);
            }
            type = OperationType.SUBTRACT;
        }

        var amount = Long.parseLong(matcher.group("amount"));
        var conditionOp = matcher.group("conditionOp");
        var condition = conditionOp == null
                ? null
                : new Condition(conditionOp.charAt(0), Long.parseLong(matcher.group("conditionValue")));

        return new Operation(type, amount, condition);
    }
}
