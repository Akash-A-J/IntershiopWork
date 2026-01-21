# ICTAK Internship Portal – Selenium Automation Framework (Java + TestNG)

## 📌 Project Overview
This repository contains a complete **Selenium Web Automation Framework** built for testing the **ICTAK Internship Portal**.  
The framework is designed using **Java, Selenium WebDriver, TestNG, Maven**, and **Page Object Model (POM)** for maintainability and scalability.

The automation suite covers key workflows such as:
- Login & Invalid login validation
- Nomination module automation
- Institution requests
- Upcoming programs
- Digital MoU confirmation flow
- Logout validation
- CSV file upload automation
- Data-driven testing using Excel

---

## 🛠 Tech Stack
- **Language:** Java  
- **Automation Tool:** Selenium WebDriver  
- **Testing Framework:** TestNG  
- **Build Tool:** Maven  
- **Design Pattern:** Page Object Model (POM)  
- **Test Data:** Excel (Apache POI), CSV  
- **Config Management:** `config.properties`  
- **Reports:** TestNG `test-output`  
- **Version Control:** Git & GitHub  

---

## 📁 Project Structure
```
project-root/
│
├── src/test/java/
│   ├── base/
│   │   └── Base.java
│   │
│   ├── pages/
│   │   ├── Faq.java
│   │   ├── HomePage.java
│   │   ├── InstitutionRequest.java
│   │   ├── LatestConf.java
│   │   ├── LatestIctak.java
│   │   ├── LoginPage.java
│   │   ├── Nominate.java
│   │   ├── SignOut.java
│   │   └── UpcomingPrgm.java
│   │
│   ├── testcases/
│   │   └── TestCase.java
│   │
│   └── utility/
│       └── ExcelUtility.java
│
├── src/test/resources/
│   ├── Book1.xlsx
│   ├── config.properties
│   └── pay.csv
│
├── target/
├── test-output/
│
├── pom.xml
└── README.md
```

---

## 📂 Folder Explanation

### ✅ `src/test/java/base/`
Contains:
- **Base.java**
  - WebDriver setup (Chrome)
  - Browser configuration
  - URL initialization
  - Wait handling
  - Driver teardown

### ✅ `src/test/java/pages/`
Page Object Model classes:
- **LoginPage.java** – Login flow
- **HomePage.java** – Home validations/navigation
- **Nominate.java** – Nomination workflows + CSV Upload
- **InstitutionRequest.java** – Institution request actions
- **LatestIctak.java / LatestConf.java** – Latest MoU confirmation workflows
- **UpcomingPrgm.java** – Upcoming program validations
- **Faq.java** – FAQ workflow
- **SignOut.java** – Logout validation

### ✅ `src/test/java/testcases/`
Contains:
- **TestCase.java**
  - TestNG test methods executing end-to-end scenarios

### ✅ `src/test/java/utility/`
Contains:
- **ExcelUtility.java**
  - Reads Excel test data
  - Supports Data Driven Testing (DDT)

### ✅ `src/test/resources/`
Stores all test data/configuration files:
- `config.properties` – URL, username/password, browser config
- `Book1.xlsx` – Excel test data
- `pay.csv` – CSV file used for upload automation

### ✅ `test-output/`
Contains TestNG execution output reports:
- emailable-report.html
- index.html
- testng-results.xml

---

## ⚙️ Prerequisites
Before running the project, ensure the following are installed:
- Java JDK 8+
- Maven
- Google Chrome
- IDE: Eclipse / IntelliJ

---

## 🚀 Setup Instructions

### 1️⃣ Clone Repository
```bash
git clone https://github.com/your-username/your-repo-name.git
```

### 2️⃣ Import Maven Project in Eclipse
- File → Import → Existing Maven Project
- Select the project folder

### 3️⃣ Install Maven Dependencies
```bash
mvn clean install
```

---

## ▶️ Running the Tests

### ✅ Run full suite using Maven
```bash
mvn test
```

### ✅ Run through Eclipse/TestNG
- Right-click `TestCase.java`
- Run As → TestNG Test

---

## 📌 Configuration File
Update values in:

📄 `src/test/resources/config.properties`

Example:
```properties
url=https://your-test-url.com
username=your_username
password=your_password
browser=chrome
```

---

## 📤 CSV Upload Automation
CSV file path is dynamically loaded from resources:

✅ `src/test/resources/pay.csv`

Example logic in automation:
```java
String csvPath = System.getProperty("user.dir")
        + "\\src\\test\\resources\\pay.csv";

driver.findElement(By.xpath("//input[@type='file']")).sendKeys(csvPath);
```

---

## 📊 Reports
After execution, reports are generated in:

📁 `test-output/`

Open:
✅ `test-output/emailable-report.html`

---

## ✅ Features Implemented
- Page Object Model (POM)
- Data-driven testing using Excel
- CSV upload automation
- Explicit waits for stable execution
- Modular reusable methods
- TestNG reporting

---

## 🔮 Future Enhancements
- Extent Report integration
- Screenshot capture on failure
- CI/CD execution (Jenkins / GitHub Actions)
- Parallel test execution

---

## 👤 Author
**Akash A J, Gautham Surendran, Asish A**  
SDET | Automation Tester  
