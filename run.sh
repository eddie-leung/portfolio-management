#!/bin/bash

mvn clean install -DskipTests assembly:single -q
mvn spring-boot:run