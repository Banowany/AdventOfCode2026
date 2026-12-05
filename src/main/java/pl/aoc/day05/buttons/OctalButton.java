package pl.aoc.day05.buttons;

import java.math.BigInteger;

public class OctalButton implements Button {
    @Override
    public BigInteger action(BigInteger displayNumber) {
        String octal = displayNumber.toString(8);
        return new BigInteger(octal, 10);
    }
}
