package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBconnect {

	private static Connection con=null;
	private DBconnect() {}
	static
	{
		try
		{
			DBcomponents dbc=new DBcomponents();
			Class.forName(dbc.driver);
			con=DriverManager.getConnection(dbc.dburl,dbc.dbname,dbc.dbpwd);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public static Connection connect()
	{
		return con;
	}
}
