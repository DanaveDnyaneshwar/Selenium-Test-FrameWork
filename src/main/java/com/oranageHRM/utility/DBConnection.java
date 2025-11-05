package com.oranageHRM.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.Logger;
import org.testng.asserts.SoftAssert;

import com.oranageHRM.base.BaseClass;

public class DBConnection {

	private static final String DB_URL = "jdbc:mysql://localhost:3306/orangehrm1";

	private static final String DB_Username = "root";

	private static final String DB_Password = "";
	
	public static final Logger logger = BaseClass.logger;

	public static Connection getDBConnection() throws SQLException {
		try {
			logger.info("Connect to DB");
			Connection conn = DriverManager.getConnection(DB_URL, DB_Username, DB_Password);
			logger.info("Succsseful Db Connection");
			return conn;
		} catch (SQLException e) {
			logger.info("Error While establishing DB Connection");
			e.printStackTrace();
		}
		return null;
	}
	protected ThreadLocal<SoftAssert> softassert = ThreadLocal.withInitial(SoftAssert::new);
	// get employee deatails and store in a map
	public static Map<String, String> getEmployeeDeatlis(String Employee_id) throws SQLException {
		String query = "SELECT emp_firstname, emp_middle_name, emp_lastname from hs_hr_employee WHERE employee_id = Employee_id";

		Map<String, String> employeeDetails = new HashMap<>();

		try (Connection conn = getDBConnection();
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(query)) {
			logger.info("Executing Query:" + query);

			if (rs.next()) {
				String FirstName = rs.getString("emp_firstname");
				String MiddleName = rs.getString("emp_middle_name");
				String LastName = rs.getString("emp_lastname");

				// Store in a map
				employeeDetails.put("FirstName", FirstName);
				employeeDetails.put("MiddleName", MiddleName!=null? MiddleName:"" );
				employeeDetails.put("LastName", LastName);
				logger.info("Query executed sucessfully");
				logger.info("Emplyee data fetched :"+employeeDetails);
			} else {

				logger.error("Employee not found");

			}

		} catch (SQLException e) {
			logger.error("Error While executing query");
			e.printStackTrace();
		}
		return employeeDetails;

	}
}
