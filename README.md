# SmartDrive Rentals

Java GUI application developed using **Java Swing**.  
The system allows registering cars and storing their data in a **MySQL database**.

---

## 🛠 Technologies Used
- Java
- Java Swing (GUI)
- MySQL
- JDBC
- XAMPP
- VS Code

---

## 📁 Project Structure
- `src/` → Java source code
- `lib/` → MySQL JDBC Connector JAR file
- `README.md`

---

## ⚙️ Database & Environment Setup

### 1️⃣ Install XAMPP
Download and install **XAMPP** from:
https://www.apachefriends.org

---

### 2️⃣ Start MySQL Server
1. Open **XAMPP Control Panel**
2. Click **Start** next to **MySQL**
3. Make sure MySQL status is **Running**

---

### 3️⃣ (Optional) Install MySQL Extension in VS Code
> This step is optional and used only to verify the database connection.

1. Open **VS Code**
2. Go to **Extensions**
3. Search for **MySQL** or **MySQL Shell / MySQL Explorer**
4. Install the extension

---

### 4️⃣ Connect to MySQL Using the Extension (Optional)
After MySQL is running in XAMPP:

1. Open the MySQL extension in VS Code
2. Click **Connect**
3. Enter connection details:
   - Host: `localhost`
   - Port: `3306`
   - User: `root`
   - Password: *(empty)*
4. Click **Connect**
5. Successful connection confirms MySQL is running correctly

---

### 5️⃣ JDBC MySQL Connector
- The **MySQL JDBC Connector JAR** file is already included in the project:

- Make sure the JAR file is added to the project classpath in your IDE

---

### 6️⃣ Database Connection Configuration
Check the database connection class (e.g. `DBConnection.java`) and ensure:

```java
String url = "jdbc:mysql://localhost:3306/smartdrive_db";
String user = "root";
String password = "";


▶️ How to Run the Program

Start MySQL from XAMPP

(Optional) Verify connection using MySQL Extension in VS Code

Open the project in VS Code

Navigate to:

src/CarForm.java


Run the file (Run Java)

The GUI window will open and database operations will work correctly.


thank you 