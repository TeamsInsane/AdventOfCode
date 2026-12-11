package com.github.TeamsInsane.challenge;

import com.github.TeamsInsane.annotation.PartLoader;
import com.github.TeamsInsane.interfaces.AdventDay;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DustyShed implements AdventDay {
    @Override
    public int day() {
        return 1;
    }

    @PartLoader(part = 1)
    public void partOne() {
        System.out.println(multiplytopThree(Map.Entry.<String, Long>comparingByValue().reversed()));
    }

    @PartLoader(part = 2)
    public void partTwo() {
        System.out.println(multiplytopThree(Map.Entry.<String, Long>comparingByValue()));
    }

    private long multiplytopThree(Comparator<Map.Entry<String, Long>> comparator) {
        HashMap<String, Long> values = new HashMap<>();
        List<String> data = readLines("day1.txt");

        for (String value : data) {
            values.put(value, values.getOrDefault(value, 0L) + 1);
        }

        return values.entrySet().stream()
                .sorted(comparator)
                .limit(3)
                .map(Map.Entry::getKey)
                .map(Long::parseLong)
                .reduce(1L, (a, b) -> a * b);
    }
}
