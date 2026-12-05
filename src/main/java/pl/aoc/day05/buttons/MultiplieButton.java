package pl.aoc.day05.buttons;

import java.math.BigInteger;

public class MultiplieButton implements Button {
    private BigInteger digit;

    public MultiplieButton(String num) {
        this.digit = BigInteger.valueOf(Integer.valueOf(num));
    }

    @Override
    public BigInteger action(BigInteger displayNumber) {
        return displayNumber.multiply(digit);
    }

}
