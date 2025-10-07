package org.funcionarios.utils;

import java.nio.file.Paths;

public class PathFXML {

    public static String pathBase() {
        return Paths.get("src/main/java/org/funcionarios/view").toAbsolutePath().toString();
    }
}
