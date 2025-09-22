#!/bin/bash

mvn clean install -DskipTests assembly:single -q
mvn spring-boot:run -Dspring-boot.run.arguments="--sample.input.file.path=sample_input/input1.txt"