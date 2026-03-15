# LOQI to RDF Converter (loqi2rdf)

This repository provides a command-line utility designed to convert LOQI (`.loqi`) domain definition files into the Resource Description Framework (RDF) format.

This application serves as a thin executable wrapper around the core parsing and conversion logic implemented in the [its_DomainModel](https://github.com/CompPrehension/its_DomainModel) library.
The formal syntactic rules of the LOQI language are defined using an ANTLR4 grammar, which is located at [LoqiGrammar.g4](./grammar/LoqiGrammar.g4).
A collection of sample `.loqi` files demonstrating various features and constructs of the language can be found in the [examples](./examples) directory.

## Requirements

* **Java**: JDK 25 or higher.

## Building from Source

To build the executable JAR file using Maven, run the following command in the root directory of the project:

```bash
mvn clean package
```

## Usage

The utility is executed via the command line. Assuming the application is packaged as an executable JAR file (`loqi2rdf.jar`), the basic syntax is as follows:

```bash
java -jar loqi2rdf.jar <inputFile> [options]

```

### Arguments and Options

* `<inputFile>`
  **(Required)** The positional argument specifying the path to the source `.loqi` file.
* `--output=<outputFile>`
  **(Optional)** The file path where the resulting `.rdf` file should be saved. If this option is omitted, the application will automatically generate an output file in the same directory as the input file, replacing the `.loqi` extension with `.rdf`.
* `--prefix=<rdfPrefix>`
  **(Optional)** Specifies the default RDF prefix to be applied during the generation of the RDF model.
* `-h`, `--help`
  Displays the standard help message and exits.
* `-V`, `--version`
  Displays the version information and exits.

### Execution Example

```bash
java -jar loqi2rdf.jar ./data/domain.loqi --output=./data/domain_output.rdf
```
