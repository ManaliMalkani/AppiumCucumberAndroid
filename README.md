# EVS Automation Setup Guide

This repository contains the automation framework for **EVS**. Follow the steps below to set up your local environment.

---

## 📂 Clone the Repository

```bash
git clone https://bitbucket.org/c4hybris/evs-automation.git
cd evs-automation
```

---

## ⚙️ Prerequisites

### 1. Install Homebrew (macOS only)
```bash
/bin/bash -c "$(curl -fsSL https://raw.githubusercontent.com/Homebrew/install/HEAD/install.sh)"
```

### 2. Install Java 17
```bash
brew install openjdk@17
echo 'export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"' >> ~/.zshrc
source ~/.zshrc
echo $JAVA_HOME
```

### 3. Install NVM (Node Version Manager)
```bash
curl -o- https://raw.githubusercontent.com/nvm-sh/nvm/v0.39.7/install.sh | bash
echo 'export NVM_DIR="$HOME/.nvm"' >> ~/.zshrc
echo '[ -s "$NVM_DIR/nvm.sh" ] && \. "$NVM_DIR/nvm.sh"' >> ~/.zshrc
source ~/.zshrc
nvm --version
```

### 4. Install Node.js via NVM
```bash
nvm install --lts
node -v
npm -v
```

### 5. Install Maven
```bash
brew install maven
mvn -v
```

### 6. Install IntelliJ IDEA
- Download IntelliJ IDEA from [JetBrains](https://www.jetbrains.com/idea/download/).
- Configure IntelliJ to use the correct JDK:
  - **Preferences → Project Structure → SDKs**
  - Add the JDK 17 path if missing.

---

## 📱 Mobile Automation Setup

### 1. Install Appium
```bash
npm install -g appium
npm install -g appium-doctor

appium driver install uiautomator2
appium driver list --installed
appium-doctor

install appium inspector
```

### 2. Install Android Studio
1. Download: [Android Studio](https://developer.android.com/studio)  
2. During installation, ensure these SDK components are checked:
   - Android SDK  
   - Android SDK Platform Tools  
   - Android SDK Command Line Tools  
   - Android Emulator  
   - One or more **system images** (e.g., Pixel 4, API 33)  

### 3. Configure Environment Variables
Edit your `~/.zshrc` file:
```bash
nano ~/.zshrc
```

Add:
```bash
export ANDROID_SDK_ROOT=$HOME/Library/Android/sdk
export PATH=$ANDROID_SDK_ROOT/emulator:$PATH
export PATH=$ANDROID_SDK_ROOT/platform-tools:$PATH
export PATH=$ANDROID_SDK_ROOT/cmdline-tools/latest/bin:$PATH
```

Reload:
```bash
source ~/.zshrc
```

---

## 📲 Creating an Emulator (AVD)

### Option 1: GUI (Android Studio)
1. Open **Android Studio**  
2. Go to **Tools → Device Manager**  
3. Click **+ Create Device**  
4. Choose a device (e.g., Pixel 4) → Next  
5. Select a system image (e.g., API 33, x86_64) → Download if needed  
6. Name the device (e.g., `evs-emulator`)  
7. Finish and start the emulator  

### Option 2: CLI
```bash
avdmanager list
avdmanager create avd -n evs-emulator -k "system-images;android-33;google_apis;x86_64" --device "pixel_4"
emulator -avd evs-emulator
```

---

## 🔎 Verify Emulator

Check that the emulator is running:
```bash
adb devices
```

Expected output:
```
List of devices attached
emulator-5554   device
```

---

## 🔎 Install Allure Emulator

brew install allure
allure --version

---

## 🚀 Start Appium Server

```bash
appium --log-level info
```

Leave this terminal open. You should see logs like:
```
Appium REST http interface listener started on 0.0.0.0:4723
```

---

## 🧪 Running the Tests

Once your environment is ready and the emulator + Appium server are running, execute the test suite with:

```bash
mvn clean test
```

### Run a Specific Test Class
```bash
mvn clean test -Dtest=TestRunner
```

### Run Tests with Tags (Cucumber)
If you’re using Cucumber tags, you can pass them as parameters:
```bash
mvn clean test -Dcucumber.filter.tags="@smoke"
```

### Generate Reports
After execution, test reports will be available in:
```
target/cucumber-reports/
```

---

✅ You are now ready to automate and run EVS mobile app tests!

---

## 🛠️ Troubleshooting

### 1. Error: `Could not find a driver for automationName 'UiAutomator2'`
- Cause: UiAutomator2 driver not installed in Appium.  
- Fix:
  ```bash
  appium driver install uiautomator2
  appium driver list --installed
  ```

### 2. Error: `adb: command not found`
- Cause: Android SDK platform-tools not added to PATH.  
- Fix: Ensure your `~/.zshrc` contains:
  ```bash
  export ANDROID_SDK_ROOT=$HOME/Library/Android/sdk
  export PATH=$ANDROID_SDK_ROOT/platform-tools:$PATH
  ```
  Then reload:
  ```bash
  source ~/.zshrc
  ```

### 3. Error: `emulator: command not found`
- Cause: Emulator binaries not added to PATH.  
- Fix: Add to `~/.zshrc`:
  ```bash
  export PATH=$ANDROID_SDK_ROOT/emulator:$PATH
  ```

### 4. Error: `SessionNotCreatedException`
- Cause: Emulator not running or Appium server not started.  
- Fix:
  1. Start emulator via Android Studio or CLI (`emulator -avd evs-emulator`)  
  2. Run Appium server in a separate terminal:
     ```bash
     appium --log-level info
     ```

### 5. Error: `mvn: command not found`
- Cause: Maven not installed or not added to PATH.  
- Fix:
  ```bash
  brew install maven
  mvn -v
  ```

### 6. General Debugging
- Run `appium-doctor` to verify Appium setup.  
- Run `adb devices` to confirm emulator/device is detected.  
- Check Java version:
  ```bash
  java -version
  ```
  Should be **Java 17**.

---

### 7. Running the Tests
- mvn clean install
- allure generate target/allure-results -o target/allure-report --clean
- allure open target/allure-report

- Run all positive tests:
- mvn clean test -Dcucumber.filter.tags="@Positive"

- Run multiple tags:
- mvn clean test -Dcucumber.filter.tags="@Positive or @UI"

- Run only UI tests:
- mvn clean test -Dcucumber.filter.tags="@UI"

-Run negative tests:
- mvn clean test -Dcucumber.filter.tags="@Negative"
