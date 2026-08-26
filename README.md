# Evaluation Recorder

Evaluation Recorder is a Java 17 desktop application that converts a structured
course-record workbook into an evaluation-record workbook. Its Swing interface
collects the student's identifying details and evaluation date, while Apache POI
reads the raw `.xlsx` file and writes those details and course results into the
bundled evaluation template.

> **This is not a machine-learning project.** It does not train or run a model,
> infer results, or learn from student data. Its output is produced by deterministic
> rules in the Java source and the workbook template.

## Publication status

This repository is technically organized for GitHub, but it is **not cleared for
public release yet**. No software license has been granted. The MSU-branded image
and evaluation workbook template also need an ownership and permission review.
Read [RIGHTS-AND-PRIVACY.md](RIGHTS-AND-PRIVACY.md) before publishing or sharing
the repository.

Never commit a real raw record or generated evaluation workbook. These files can
contain student names, identifiers, grades, and other protected information.

## What the application does

1. Opens a user-selected raw `.xlsx` course record.
2. Reads course codes and grades from the legacy `Sheet1` layout.
3. Collects a name, ID number, evaluation month/year, and optional thesis and
   in-plant-training details.
4. Applies the legacy course-mapping rules to the packaged evaluation template.
5. Saves a new `.xlsx` evaluation record at a location selected by the user.

The current input contract is inherited from the original application: data is
read from `Sheet1`, beginning at Excel row 7, with the subject code in column C
and grade in column H. A missing row ends the record. Subject codes are expected
to have a letter prefix and numeric suffix, such as `PED001`.

Because the mapping and template are institution-specific, manually verify every
generated workbook before using it as an official record.

## Requirements

- A Java Development Kit (JDK), version 17
- Visual Studio Code with the recommended Java extensions, or any terminal
- Internet access on the first build so the Maven wrapper can download Maven and
  the declared dependencies
- A graphical desktop session; this is a Swing application

Confirm the selected Java version:

```sh
java -version
```

The output should report Java 17.

On macOS, this selects the installed Java 17 for the current terminal session:

```sh
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
```

## Build and test

Run commands from the repository root—the directory containing `pom.xml`:

```sh
./mvnw clean verify
```

On Windows, use:

```powershell
.\mvnw.cmd clean verify
```

`verify` compiles the application, runs the tests, and creates the packaged JAR.
For a normal package without first cleaning the build directory, run:

```sh
./mvnw package
```

The executable JAR is written to `target/evaluation-recorder.jar`. Run it with:

```sh
java -jar target/evaluation-recorder.jar
```

## Run and debug in VS Code

1. In VS Code, choose **File > Open Folder** and open this repository's root
   folder, not `src` or the old NetBeans folder.
2. Accept the recommendation to install **Extension Pack for Java**.
3. Open the Command Palette and run **Java: Configure Java Runtime**. Select a
   JDK 17 installation for this project.
4. Wait for the Java project importer to finish reading `pom.xml`.
5. Press **F5** and select **Run Evaluation Recorder**.

The checked-in `.vscode` files provide the launch configuration and two terminal
tasks: **Maven: clean verify** and **Maven: package**. They can be started from
**Terminal > Run Task**.

If VS Code cannot resolve the project, first run `./mvnw clean verify` in its
integrated terminal, then run **Java: Clean Java Language Server Workspace** from
the Command Palette.

## Repository layout

| Path | Purpose | Keep in Git? |
| --- | --- | --- |
| `src/main/java/EvalRecorder/EvalRecorder.java` | Swing UI and deterministic workbook-processing logic | Yes |
| `src/main/resources/templates/evaluation-template.xlsx` | Runtime evaluation template | Yes, after rights review |
| `src/main/resources/EvalRecorder/` | Runtime image resource | Yes, after rights review |
| `src/test/` | Automated checks using non-student data | Yes |
| `legacy/netbeans/EvalRecorder.form` | Historical NetBeans GUI-designer metadata | Yes, for reference only |
| `pom.xml`, `.mvn/`, `mvnw`, `mvnw.cmd` | Reproducible Maven build | Yes |
| `.java-version` | Preferred project JDK major version | Yes |
| `.vscode/` | Shared VS Code run/build settings | Yes |
| `.github/workflows/build.yml` | GitHub Actions build | Yes |
| `target/`, `build/`, `dist/` | Generated build output | No |
| Raw and generated spreadsheets | Sensitive working data | No |

See [MIGRATION.md](MIGRATION.md) for the NetBeans-to-Maven/VS Code decisions.

## Data safety

The application processes workbook content on the local machine. Keep real input
and output files outside this repository and use only invented, non-identifying
records for testing, screenshots, issues, and demonstrations. `.gitignore` is a
guardrail, not a privacy control: always inspect staged files before each commit.

## License

No license is currently granted. Public visibility does not give others permission
to use, copy, modify, or distribute this project. The copyright holders must choose
and approve a license before one is added.
