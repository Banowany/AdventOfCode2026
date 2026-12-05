package pl.aoc.day05.buttons;

import java.math.BigInteger;

public class BKSPButton implements Button {

    @Override
    public BigInteger action(BigInteger displayNumber) {
        return displayNumber.divide(BigInteger.valueOf(10));
    }

}
