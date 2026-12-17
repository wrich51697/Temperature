# Temperature Converter

Java coursework by William Richmond, maintained as a small JavaFX and JUnit example. The application converts Celsius and Fahrenheit in both directions through a desktop interface.

## Setup

Requires a **JDK 21 or newer**, with `JAVA_HOME` pointing to that JDK. The Maven build targets Java 21 and uses JavaFX 21. The included Maven Wrapper downloads Maven and dependencies on first use.

```sh
git clone https://github.com/wrich51697/Temperature.git
cd Temperature
```

Windows PowerShell:

```powershell
.\mvnw.cmd clean test
.\mvnw.cmd javafx:run
```

macOS/Linux:

```sh
sh mvnw clean test
sh mvnw javafx:run
```

Enter a numeric temperature and select **F to C** or **C to F**. The interface displays two decimal places. Invalid input, NaN, infinity, and overflowing conversions are rejected. Negative temperatures are supported; this educational calculator does not impose physical minimums.

## Design and verification

- `Celsius` and `Fahrenheit` contain conversion logic independently of JavaFX controls.
- `HW1Controller` handles input and results; `HW1` launches the FXML interface.
- JUnit checks reference points, fractional/negative values, round trips, setters, non-finite input, and overflow.

Automated model tests do not verify the visual layout or interactive accessibility. This is an academic demonstration, not a production measurement application. Maintenance corrects the launcher configuration and adds explicit input boundaries.

William Richmond — [portfolio](https://www.wbr.it.com/). MIT license; see LICENSE.
