package pl.aoc.day05.buttons;

import java.math.BigInteger;

public class AppendButton implements Button {
    private BigInteger digit;

    public AppendButton(String num) {
        this.digit = BigInteger.valueOf(Integer.valueOf(num));
    }

    @Override
    public BigInteger action(BigInteger displayNumber) {
        return displayNumber.multiply(BigInteger.TEN).add(digit);
    }
}
