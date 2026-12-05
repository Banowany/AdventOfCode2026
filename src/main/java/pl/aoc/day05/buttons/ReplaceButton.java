package pl.aoc.day05.buttons;

import java.math.BigInteger;

public class ReplaceButton implements Button {
    private String digitFrom;
    private String digitTo;

    public ReplaceButton(String digitFrom, String digitTo) {
        this.digitFrom = digitFrom;
        this.digitTo = digitTo;
    }

    @Override
    public BigInteger action(BigInteger displayNumber) {
        String replaced = displayNumber.toString().replace(digitFrom, digitTo);
        return new BigInteger(replaced);
    }

}
