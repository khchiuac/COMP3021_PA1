## Overview

This document will teach you how to run `PA1_obfuscated.jar` so that you can
test and be more clear about the functions you are going to implement.
Note that after obfuscated, a software may have different behaviors compared to its original version.
If you notice any unexpected behaviors, for example, crashing under valid inputs, please contact the TAs.

## Configure Java Environment

To run Java programs in terminals, you need to configure the `PATH` environment variable in your OS.

Please follow the [tutorial](https://www.java.com/en/download/help/path.xml) according to your OS.

To test whether you have successfully configured, open a new terminal and try the following commands.
```
java --version
```
It should show you the version of java runtime environment.
```
javac --version
```
It should show you the version of java compiler.

### Different Java versions

If you have installed multiple java versions, for example, Java 8 and Java 12, 
the default version will be the first appeared one in `PATH`.

Suppose you have Java 8 installed at $PATH_JDK8 and Java 12 installed at $PATH_JDK12.

To set Java 8 as default version, the `PATH` should be configured as
```
...:$PATH_JDK8:...:$PATH_JDK12:...
```

To set Java 12 as default version, the `PATH` should be configured as
```
...:$PATH_JDK12:...:$PATH_JDK8:...
```

## Run JAR Package

Make sure you have successfully configured Java 12.

To run PA1, you can open a terminal at current folder and type the following command:
```
java -jar PA1_obfuscated.jar
```

For other running ways, e.g., input a map, please refer to the README file in the project folder.
