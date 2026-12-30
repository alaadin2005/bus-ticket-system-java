package com.digitalbd;
import java.sql.*;
public class Database {
	private String hostName = "jdbc:mysql://" + env("DB_HOST", "localhost") + ":3306/ticketing_system?useSSL=false&allowPublicKeyRetrieval=true";
	private String userName = env("DB_USER", "root");
	private String userPassword = env("DB_PASSWORD", "");
	public Statement statement;
	private Connection con;

	private static String env(String key, String fallback) {
		String value = System.getenv(key);
		return value == null ? fallback : value;
	}

	public Database() {
		this.con = null;
		this.statement = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			this.con = DriverManager.getConnection(hostName,userName,userPassword);
			this.statement = this.con.createStatement();
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
}
