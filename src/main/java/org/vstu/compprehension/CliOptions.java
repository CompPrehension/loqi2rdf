package org.vstu.compprehension;

import its.model.definition.rdf.RDFUtils;
import org.jetbrains.annotations.NotNull;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;

import java.io.File;

public class CliOptions {    
    @Parameters(index = "0", description = "Source .loqi file")
    public File inputFile;

    @Option(names = {"--output"}, description = "Target .rdf file path (optional)")
    public File outputFile;
    
    @Option(names = {"--prefix"}, description = "Rdf prefix (optional)", defaultValue = RDFUtils.POAS_PREF)
    public String rdfPrefix;
}
