package pl.aoc.day05.buttons;

import java.math.BigInteger;

public class DivideButton implements Button {
    private BigInteger digit;

    public DivideButton(String num) {
        this.digit = BigInteger.valueOf(Integer.valueOf(num));
    }

    @Override
    public BigInteger action(BigInteger displayNumber) {
        return displayNumber.divide(digit);
    }

}
