package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class DetailDAO {
   
	public int insertData(DetailBean db)
	{
		int rowCount=0;
		try
		{
			Connection con=DBconnect.connect();
			PreparedStatement ps=con.prepareStatement("insert into SelfDetails values(?,?,?,?)");
			ps.setString(1, db.getName());
			ps.setString(2,db.Age);
			ps.setString(3, db.Education);
			ps.setString(4, db.JobStatus);
			rowCount=ps.executeUpdate();
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return rowCount;
	}
}
