package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.LongSummaryStatistics;
import java.util.Objects;


public class Sorter {
    private static final Logger log = LoggerFactory.getLogger(Sorter.class);

    private final List<Long> integers = new ArrayList<>();
    private final List<Double> doubles = new ArrayList<>();
    private final List<String> strings = new ArrayList<>();

    public void acceptLine(String raw) {
        if (raw == null) return;
        String input = raw.trim();
        if (input.isEmpty()) return;


        try {
            long l = Long.parseLong(input);
            integers.add(l);
            return;
        } catch (NumberFormatException ignored) {}

        try {
            double d = Double.parseDouble(input);
            doubles.add(d);
            return;
        } catch (NumberFormatException ignored) {}

        strings.add(input);
    }


    public LongSummaryStatistics integerStatistics() {
        LongSummaryStatistics stats = new LongSummaryStatistics();
        for (Long l : integers) stats.accept(l);
        return stats;
    }

    public DoubleSummaryStatistics doubleStatistics() {
        DoubleSummaryStatistics stats = new DoubleSummaryStatistics();
        for (Double d : doubles) stats.accept(d);
        return stats;
    }


    public List<Long> getIntegers() { return List.copyOf(integers); }
    public List<Double> getDoubles() { return List.copyOf(doubles); }
    public List<String> getStrings() { return List.copyOf(strings); }
}
