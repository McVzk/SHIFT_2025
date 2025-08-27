package org.example;

import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.LongSummaryStatistics;
import java.util.List;
import java.util.Optional;

public class Stat {

    public static void printShortStatistic(List<Long> integers,
                                           List<Double> doubles,
                                           List<String> strings) {
        if (!integers.isEmpty()) {
            System.out.println("Integers count: " + integers.size());
        }
        if (!doubles.isEmpty()) {
            System.out.println("Floats count: " + doubles.size());
        }
        if (!strings.isEmpty()) {
            System.out.println("Strings count: " + strings.size());
        }
    }

    public static void printFullStatistic(List<Long> integers,
                                          List<Double> doubles,
                                          List<String> strings) {
        printShortStatistic(integers, doubles, strings);
        System.out.println();

        if (!integers.isEmpty()) {
            LongSummaryStatistics s = integers.stream().mapToLong(Long::longValue).summaryStatistics();
            System.out.println("Min integer: " + s.getMin() +
                    "\nMax integer: " + s.getMax() +
                    "\nSum integer: " + s.getSum() +
                    "\nAvg integer: " + s.getAverage() +
                    "\n");
        }

        if (!doubles.isEmpty()) {
            DoubleSummaryStatistics s = doubles.stream().mapToDouble(Double::doubleValue).summaryStatistics();
            System.out.println("Min float: " + s.getMin() +
                    "\nMax float: " + s.getMax() +
                    "\nSum float: " + s.getSum() +
                    "\nAvg float: " + s.getAverage() +
                    "\n");
        }

        if (!strings.isEmpty()) {
            Optional<String> longest = strings.stream().max(Comparator.comparingInt(String::length));
            Optional<String> shortest = strings.stream().min(Comparator.comparingInt(String::length));
            System.out.println("Length of the longest string: " + longest.map(String::length).orElse(0) +
                    "\nLength of the shortest string: " + shortest.map(String::length).orElse(0));
        }
    }
}
