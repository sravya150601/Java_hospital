# Installing Java on Windows - Step by Step Guide

## Problem
You're seeing this error:
```
javac : The term 'javac' is not recognized as the name of a cmdlet, function, script file, or operable program.
```

This means Java Development Kit (JDK) is not installed or not in your system PATH.

---

## Solution: Install Java JDK

### Step 1: Download Java JDK

1. Go to: **https://www.oracle.com/java/technologies/downloads/**
2. Choose **Java 17** (LTS - Long Term Support)
3. Click on **Windows** tab
4. Download **x64 Installer** (`.exe` file)

**Alternative (Free):** Use OpenJDK from https://adoptium.net/

---

### Step 2: Install Java

1. Run the downloaded `.exe` file
2. Click **Next** through the installation wizard
3. **IMPORTANT:** Note the installation path (usually `C:\Program Files\Java\jdk-17`)
4. Complete the installation

---

### Step 3: Set Environment Variables

#### Method A: Using PowerShell (Easy)

1. **Open PowerShell as Administrator:**
   - Press `Win + X`
   - Select **Windows PowerShell (Admin)** or **Terminal (Admin)**

2. **Run these commands** (adjust JDK version if different):

```powershell
# Set JAVA_HOME
[System.Environment]::SetEnvironmentVariable('JAVA_HOME', 'C:\Program Files\Java\jdk-17', 'Machine')

# Get current PATH
$currentPath = [System.Environment]::GetEnvironmentVariable('Path', 'Machine')

# Add Java bin to PATH (if not already there)
if ($currentPath -notlike "*Java*bin*") {
    $newPath = $currentPath + ';C:\Program Files\Java\jdk-17\bin'
    [System.Environment]::SetEnvironmentVariable('Path', $newPath, 'Machine')
    Write-Host "Java added to PATH successfully!" -ForegroundColor Green
} else {
    Write-Host "Java is already in PATH" -ForegroundColor Yellow
}
```

3. **Close and reopen PowerShell** (or restart your computer)

#### Method B: Using GUI (Manual)

1. Press `Win + X` → Select **System**
2. Click **Advanced system settings** (on the right)
3. Click **Environment Variables** button
4. In **System variables** section:

   **Add JAVA_HOME:**
   - Click **New**
   - Variable name: `JAVA_HOME`
   - Variable value: `C:\Program Files\Java\jdk-17` (your actual path)
   - Click **OK**

   **Update PATH:**
   - Find and select **Path** variable
   - Click **Edit**
   - Click **New**
   - Add: `%JAVA_HOME%\bin`
   - Click **OK** on all windows

5. **Restart PowerShell or your computer**

---

### Step 4: Verify Installation

Open a **NEW** PowerShell window and run:

```powershell
java -version
```

Expected output:
```
java version "17.0.x" 2023-xx-xx LTS
Java(TM) SE Runtime Environment (build 17.0.x+xx)
Java HotSpot(TM) 64-Bit Server VM (build 17.0.x+xx, mixed mode, sharing)
```

Then check the compiler:
```powershell
javac -version
```

Expected output:
```
javac 17.0.x
```

---

## Troubleshooting

### "Command not found" after installation

**Solution:** You need to restart PowerShell or your computer for PATH changes to take effect.

1. Close ALL PowerShell/Terminal windows
2. Open a NEW PowerShell window
3. Try `java -version` again

If still not working:
```powershell
# Check if JAVA_HOME is set
$env:JAVA_HOME

# Check if Java is in PATH
$env:Path -split ';' | Select-String -Pattern 'Java'
```

### Wrong Java version or multiple Java installations

List all Java installations:
```powershell
Get-ChildItem -Path "C:\Program Files\Java" -Directory
Get-ChildItem -Path "C:\Program Files (x86)\Java" -Directory -ErrorAction SilentlyContinue
```

Update JAVA_HOME to point to the correct version.

### Permission denied

Make sure you're running PowerShell **as Administrator** when setting environment variables.

---

## Alternative: Use Online Java Compiler (Temporary Solution)

If you can't install Java right now, you can test small parts of code online:
- https://www.onlinegdb.com/online_java_compiler
- https://www.programiz.com/java-programming/online-compiler/

**Note:** This won't work well for GUI applications like our Clinic Management System.

---

## After Java is Installed

Once Java is properly installed, return to your project directory and run:

```powershell
cd C:\Users\schitneedi\Documents\my_projects\hw-1

# Compile
javac -d bin -sourcepath src src/ClinicManagementSystem.java

# Run
java -cp bin ClinicManagementSystem
```

Or simply double-click:
```
compile_and_run.bat
```

---

## Quick Install with Package Manager (Advanced)

If you use **Chocolatey** (package manager for Windows):

```powershell
# Install Chocolatey first (if not installed):
# Visit: https://chocolatey.org/install

# Then install Java:
choco install openjdk17 -y
```

If you use **Winget** (Windows Package Manager):

```powershell
winget install Microsoft.OpenJDK.17
```

---

## Recommended Version

**Java 17 LTS** is recommended because:
- ✅ Long Term Support (LTS)
- ✅ Stable and widely used
- ✅ Compatible with all Java Swing applications
- ✅ Supported until 2029

---

## Need Help?

If you're still having issues:

1. **Check installation path:** Open File Explorer and verify Java is installed at `C:\Program Files\Java\`
2. **Check environment variables:** 
   ```powershell
   [System.Environment]::GetEnvironmentVariable('JAVA_HOME', 'Machine')
   [System.Environment]::GetEnvironmentVariable('Path', 'Machine')
   ```
3. **Restart computer:** Sometimes a full restart is needed for changes to take effect

---

**Once Java is installed, you'll be able to compile and run your Clinic Management System!** 🎉

