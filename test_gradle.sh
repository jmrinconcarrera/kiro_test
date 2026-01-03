#!/bin/bash

# Simple test script to run gradle tests
export JAVA_HOME=$(/usr/libexec/java_home)
export PATH=$JAVA_HOME/bin:$PATH

# Try to run tests directly with java
java -Xmx1024m -cp "$(find ~/.gradle -name "gradle-launcher-*.jar" | head -1)" org.gradle.launcher.GradleMain test --tests="com.example.androidloginapp.DataModelsTest"