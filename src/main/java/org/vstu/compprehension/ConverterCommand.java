package org.vstu.compprehension;

import its.model.definition.DomainModel;
import its.model.definition.loqi.DomainLoqiBuilder;
import its.model.definition.rdf.DomainRDFWriter;
import picocli.CommandLine;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Set;
import java.util.concurrent.Callable;

@CommandLine.Command(name = "loqi2rdf", mixinStandardHelpOptions = true, version = "1.0", description = "Converts .loqi files to RDF.")
public class ConverterCommand implements Callable<Integer> {
    @CommandLine.Mixin
    private CliOptions options;

    @Override
    public Integer call() {
        if (!options.inputFile.exists() || !options.inputFile.isFile()) {
            System.err.println("Error: input file does not exist -> " + options.inputFile.getAbsolutePath());
            return 1;
        }

        File finalOutputFile = (options.outputFile != null)
                ? options.outputFile
                : generateDefaultOutputName(options.inputFile);

        String currentStage = "initializing";

        try {
            currentStage = "parsing the .loqi file";
            DomainModel model;
            try (var reader = new FileReader(options.inputFile)) {
                model = DomainLoqiBuilder.buildDomain(reader);
            }

            currentStage = "converting the domain model to RDF";
            var rdfModel = DomainRDFWriter.saveDomain(model, options.rdfPrefix, Set.of());

            currentStage = "saving the RDF file";
            try (var writer = new FileWriter(finalOutputFile)) {
                rdfModel.write(writer, "TURTLE");
            }

            System.out.println("Success: File successfully converted and saved to " + finalOutputFile.getAbsolutePath());
            return 0;

        } catch (Exception e) {
            System.err.println("Error occurred while " + currentStage + ".");

            String reason = (e.getMessage() != null) ? e.getMessage() : e.getClass().getSimpleName();
            System.err.println("Reason: " + reason);

            e.printStackTrace();

            return 1;
        }
    }

    private File generateDefaultOutputName(File input) {
        String path = input.getAbsolutePath();
        if (path.toLowerCase().endsWith(".loqi")) {
            return new File(path.substring(0, path.length() - 4) + "rdf");
        }
        return new File(path + ".rdf");
    }
}
