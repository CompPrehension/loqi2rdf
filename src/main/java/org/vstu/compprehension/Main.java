package org.vstu.compprehension;

import picocli.CommandLine;

public class Main {
    static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        int exitCode = new CommandLine(new ConverterCommand()).execute(args);
        System.exit(exitCode);
    }
}
