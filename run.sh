#!/bin/bash
javac --module-path lib/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml -cp "lib/jars/*:." -sourcepath . "$1.java" && java --module-path lib/javafx-sdk/lib --add-modules javafx.controls,javafx.fxml -cp "lib/jars/*:." "$1"
