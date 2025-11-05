# Number Range Summarizer

This is a Java project that summarizes a collection of numbers into a string of ranges.

## Prerequisites

To run this project, you will need to have a Java Development Kit (JDK) installed on your machine.

## Running the application

1.  **Compile the code:**

    Open a terminal or command prompt and navigate to the root directory of the project.

    ```bash
    mkdir bin
    javac -d bin src/main/java/numberrangesummarizer/*.java
    ```

2.  **Run the application:**

    ```bash
    java -cp bin numberrangesummarizer.NumberRangeSummarizerSolution
    ```

## Running the tests

1.  **Download JUnit:**

    Create a `lib` directory in the project root and download the JUnit Platform Console Standalone JAR.

    ```bash
    mkdir lib
    curl -o lib/junit-platform-console-standalone-1.9.3.jar https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.9.3/junit-platform-console-standalone-1.9.3.jar
    ```

2.  **Compile the test code:**

    ```bash
    javac -d bin -cp "bin:lib/junit-platform-console-standalone-1.9.3.jar" src/test/java/numberrangesummarizer/*.java
    ```

3.  **Run the tests:**

    ```bash
    java -jar lib/junit-platform-console-standalone-1.9.3.jar --class-path bin --scan-class-path
    ```
