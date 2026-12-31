package com.restassured.databaseutility;
	import java.sql.Connection;
	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.ResultSet;
	import java.sql.SQLException;
	import java.sql.Statement;

	import com.mysql.jdbc.Driver;
import com.restassured.generic.fileutility.FileUtility;

import java.sql.DriverManager;
	import java.sql.ResultSet;
	import java.sql.SQLException;
	import java.sql.Statement;

	public class DataBaseUtility {
		
		static Connection con = null;
	    static ResultSet result = null;
	    static FileUtility fLib = new FileUtility();

	    /**
	     * Connect to database
	     * @throws Throwable
	     */
	    public static void connectToDB() throws Throwable {
	        Driver driverRef;
	        try {
	            driverRef = new Driver();
	            DriverManager.registerDriver(driverRef);
	            String url = fLib.readDataFromPropertiesFile("DBUrl");
	            String username = fLib.readDataFromPropertiesFile("DB_Username"); // fallback to "root" if not in configEnvData.properties
	            String password = fLib.readDataFromPropertiesFile("DB_Password"); // fallback to "root" if not in configEnvData.properties
	            con = DriverManager.getConnection(url, username, password);
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    public static void connectToDB(String url, String username, String password) {
	        try {
	            Driver driverRef = new Driver();
	            DriverManager.registerDriver(driverRef);
	            con = DriverManager.getConnection(url, username, password);
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    public static void closeDbconnection() {
	        try {
	            if (result != null && !result.isClosed()) {
	                result.close();
	            }
	            if (con != null && !con.isClosed()) {
	                con.close();
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    public static ResultSet executeSelectQuery(String query) {
	        result = null;
	        try {
	            Statement stat = con.createStatement();
	            result = stat.executeQuery(query);
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return result;
	    }

	    public static int executeNonselectQuery(String query) {
	        int rowCount = 0;
	        try {
	            Statement stat = con.createStatement();
	            rowCount = stat.executeUpdate(query);
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return rowCount;
	    }
	 
}
