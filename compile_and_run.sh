#!/bin/bash

echo "========================================"
echo "Clinic Management System - Build Script"
echo "========================================"
echo

echo "[1/3] Cleaning previous build..."
rm -rf bin
mkdir -p bin

echo "[2/3] Compiling Java files..."
javac -d bin -sourcepath src src/ClinicManagementSystem.java

if [ $? -ne 0 ]; then
    echo
    echo "[ERROR] Compilation failed!"
    exit 1
fi

echo "[3/3] Running application..."
echo
java -cp bin ClinicManagementSystem

echo
echo "Application closed."

