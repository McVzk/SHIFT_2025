package org.example;

import picocli.CommandLine;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.concurrent.Callable;

@CommandLine.Command(name = "shape-desc", mixinStandardHelpOptions = true,
        description = "Sort content from files by their types")
public class ProgramCli implements Callable<Integer> {
    private final String INTEGERS = "integer.txt";
    private final String FLOATS = "floats.txt";
    private final String STRINGS = "strings.txt";

    @CommandLine.Option(names = {"-o"}, description = "Path to result file directory", defaultValue = "")
    private String fileResult;

    @CommandLine.Parameters(description = "Paths for input files", arity = "1..*")
    private ArrayList<String> files;

    @CommandLine.Option(names = {"-p"}, description = "Prefix for output file", defaultValue = "")
    private String filePrefix;

    @CommandLine.Option(names = {"-a"}, description = "Append to existing files")
    private boolean append;

    @CommandLine.Option(names = {"-s"}, description = "Short statistic")
    private boolean shortStat;

    @CommandLine.Option(names = {"-f"}, description = "Full statistic")
    private boolean fullStat;

    private static final Logger log = LoggerFactory.getLogger(ProgramCli.class);

    @Override
    public Integer call() {
        if (files == null || files.isEmpty()) {
            System.err.println("Input files not found");
            return 1;
        }

        Sorter sorter = new Sorter();
        try {
            FileHandler handler = new FileHandler(files);
            handler.forEachLine(sorter::acceptLine);
        } catch (Exception e) {
            log.error("Failed to read input files", e);
            System.err.println("Failed to read input files: " + e.getMessage());
            return 2;
        }


        Path base = fileResult == null || fileResult.isBlank() ? Path.of(".") : Path.of(fileResult);
        Writer.writeFile(base.resolve(filePrefix + INTEGERS), sorter.getIntegers(), append);
        Writer.writeFile(base.resolve(filePrefix + FLOATS), sorter.getDoubles(), append);
        Writer.writeFile(base.resolve(filePrefix + STRINGS), sorter.getStrings(), append);

        if (fullStat) {
            Stat.printFullStatistic(sorter.getIntegers(), sorter.getDoubles(), sorter.getStrings());
            return 0;
        }
        if (shortStat) {
            Stat.printShortStatistic(sorter.getIntegers(), sorter.getDoubles(), sorter.getStrings());
            return 0;
        }
        return 0;
    }
}
