
# JDBC Update Operation

## Project Overview
This project demonstrates how to update records in a MySQL database using Java JDBC and PreparedStatement.

## Technologies Used
- Java
- JDBC (Java Database Connectivity)
- MySQL
- MySQL Connector/J
- Eclipse IDE

## Features
- Loads the MySQL JDBC driver.
- Establishes a connection to the MySQL database.
- Uses PreparedStatement to execute an UPDATE query.
- Updates the city of a record based on its email address.
- Displays a success or failure message.

## Database Details
- Database: jdbc_db
- Table: register
- Columns used: city and email

## How It Works
1. Loads the MySQL JDBC driver.
2. Establishes a database connection.
3. Prepares an SQL UPDATE statement.
4. Sets values using PreparedStatement parameters.
5. Executes the update using executeUpdate().
6. Displays the result.

## Learning Outcomes
- Understanding JDBC connectivity.
- Using PreparedStatement.
- Executing UPDATE queries from Java.
- Working with MySQL databases.

## Author
Java Full Stack Developer Learner
