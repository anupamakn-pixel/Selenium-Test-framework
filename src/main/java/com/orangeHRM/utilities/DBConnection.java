package com.orangeHRM.utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.Logger;

import com.orangeHRM.base.BaseClass;

public class DBConnection {
	private static final String DB_URL = "jdbc:mysql://localhost:3306/orangehrm";
	private static final String DB_USERNAME = "root";
	private static final String DB_PASSWORD = "";
	private static final Logger logger = BaseClass.logger;

	public static Connection getDBConnection() {
		try {
			logger.info("Starting DB Connection....");
			Connection conn = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
			logger.info("DB Connection successful");
			return conn;
		} catch (SQLException e) {
			logger.error("Error while establishing the DB conneci ");
			e.printStackTrace();
			return null;
		}
	}
	//Get the employee details from DB and store in a map
	public static Map<String,String> getEmployeeDetails(String employee_id){
		String query="SELECT emp_firstname,emp_middle_name,emp_lastname FROM hs_hr_employee";
		Map<String,String> employeeDetails=new HashMap<>();
		try (Connection conn=getDBConnection();
		Statement stmt=conn.createStatement();
		ResultSet rs=stmt.executeQuery(query)){
			logger.info("Executing query:"+query);
			if(rs.next()){
				String firstName=rs.getString("emp_firstname");
				String middleName=rs.getString("emp_middle_name");
				String lastName=rs.getString("emp_lastname");
				
				//Store in a map
				employeeDetails.put("firstName",firstName);
				employeeDetails.put("middleName",middleName!=null? middleName:" ");
				employeeDetails.put("lastName",lastName);
				logger.info("Query executed successfully");
				logger.info("Employee Data fetched"+ employeeDetails);

			}
			else {
				logger.error("employee not found");
				
			}
	
	}
		catch(Exception e) {
			logger.error("Err  while executing query");
			e.printStackTrace();
		}
		return employeeDetails;
	}
	
	
}
