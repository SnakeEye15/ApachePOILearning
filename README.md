# 📚 ApachePOILearning

A sample Java project demonstrating **data-driven API testing** using [Apache POI](https://poi.apache.org/) for Excel data extraction and [RestAssured](https://rest-assured.io/) for REST API automation.  
This project is ideal for learning how to integrate Excel-based test data with automated API tests in Java.

---

## 🚀 Features

- **Read test data from Excel files** using Apache POI
- **Perform REST API calls** using RestAssured
- **Data-driven test execution** with TestNG
- **Flexible test data mapping** via HashMap
- **Easy configuration via Maven**

---

## 📦 Project Structure

```
ApachePOILearning/
├── src/
│   └── test/
│       └── java/
│           ├── DataDriven.java
│           ├── LibraryAPI.java
│           └── SampleTestCase.java
├── DemoTestData.xlsx
├── pom.xml
└── README.md
```

---

## 🛠️ Technologies Used

- **Java 8+**
- **Apache POI** (Excel file reading)
- **RestAssured** (API testing)
- **TestNG** (test framework)
- **Maven** (dependency management)

---

## 📋 How It Works

### 1. **Excel Data Extraction**

The `DataDriven` class reads test data from an Excel file (`DemoTestData.xlsx`).  
You specify the sheet name and test case name, and it returns the corresponding row's data as a list.

```java
DataDriven data = new DataDriven();
ArrayList<String> testdata = data.getData("Add profile", "Test");
```

### 2. **API Automation**

The `LibraryAPI` class uses RestAssured to send a POST request to add a book, using data fetched from Excel.

```java
HashMap<String, Object> map = new HashMap<>();
map.put("name", data.get(1));
map.put("isbn", data.get(2));
map.put("aisle", data.get(3));
map.put("author", data.get(4));

RestAssured.baseURI = "http://216.10.245.166";
String response = given()
    .header("Content-Type", "application/json")
    .body(map)
    .when().post("Library/Addbook.php")
    .then().assertThat().statusCode(200)
    .extract().response().asString();
```

### 3. **Test Execution**

Run your tests using TestNG.  
Sample usage is provided in `SampleTestCase.java`.

---

## 📑 Sample Excel Data Format

| TestCases      | name   | isbn   | aisle | author |
|----------------|--------|--------|-------|--------|
| RestAddBook    | Book1  | 12345  | 678   | John   |
| Add profile    | dgfd   | sfe    | ds    | ...    |
| Delete Profile | gg     | sdfe   | jtds  | ...    |

---

## ⚡ Getting Started

### 1. **Clone the Repository**

```bash
git clone https://github.com/yourusername/ApachePOILearning.git
cd ApachePOILearning
```

### 2. **Add Your Excel File**

Place your `DemoTestData.xlsx` in the project root directory.

### 3. **Build the Project**

```bash
mvn clean install
```

### 4. **Run Tests**

You can run TestNG tests from your IDE or via Maven:

```bash
mvn test
```

---

## 📝 Configuration

- **Excel File Path:** Update the file path in `DataDriven.java` if your Excel file is located elsewhere.
- **Sheet Name & Test Case Name:** Pass these as arguments to `getData()` for flexible data selection.

---

## 🧩 Dependencies

All dependencies are managed via Maven in `pom.xml`:

- `org.apache.poi:poi-ooxml`
- `io.rest-assured:rest-assured`
- `org.testng:testng`
- `com.fasterxml.jackson.core:jackson-databind`
- `org.apache.logging.log4j:log4j-core`

---

## 💡 Customization

- Extend the `DataDriven` class for more complex data extraction.
- Add more API test cases in `LibraryAPI.java`.
- Integrate with CI/CD for automated test runs.

---

## 🤝 Contributing

Pull requests are welcome!  
For major changes, please open an issue first to discuss what you would like to change.

---

## 📄 License

This project is licensed under the MIT License.

---

## 🙏 Acknowledgements

- [Apache POI](https://poi.apache.org/)
- [RestAssured](https://rest-assured.io/)
- [TestNG](https://testng.org/doc/)

---

**Happy Testing! 🚀**
