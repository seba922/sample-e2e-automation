package org.example.util;

import java.util.concurrent.ThreadLocalRandom;

public class RandomNumber {

    public static int getRandomNumber(int from, int to) {
        return ThreadLocalRandom.current().nextInt(from, to);
    }
}
