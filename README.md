# Axis SOAP Client Example

## About

Java client from 2010 for a USGS SOAP web service, made with Apache Axis 1.4 and WSDL2Java.

## Context

[`BasisServiceClient`](BasisServiceClient) is an Eclipse project for Java 6.
It is a client for the USGS `BasisService` SOAP service at `sabdata.cr.usgs.gov`.

The Java files in [`src/gov/usgs/cr/sabdata/sab_soap/BasisService`](BasisServiceClient/src/gov/usgs/cr/sabdata/sab_soap/BasisService) are generated.
The Axis 1.4 WSDL2Java tool made them from the WSDL of the service.
[`generate_wsdl2java.txt`](BasisServiceClient/generate_wsdl2java.txt) has the command and links to the Axis user guide.

The Axis 1.4 jar files are in the project folder.

## Test program

[`Test.java`](BasisServiceClient/src/Test.java) connects to the service and does these steps:

1. It asks whether the basis IDs 1, 28 and 99 exist, and prints each answer.
2. It gets the active basis IDs and prints them.

The service also has the operations `test`, `getBasisInfo` and `getBasisIDs`. The test program does not use them.

Known limitation:

- If a `basisExists` call fails, the program prints the answer of the previous call. If no call has succeeded, it stops with a `NullPointerException`.

## Building

1. Go to the [`BasisServiceClient`](BasisServiceClient) folder.
2. Compile: `javac -cp "$(ls *.jar | paste -sd: -)" -d bin $(find src -name '*.java')`.
3. Run: `java -cp "bin:$(ls *.jar | paste -sd: -)" Test`.
