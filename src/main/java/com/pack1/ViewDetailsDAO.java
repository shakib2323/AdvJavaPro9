package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ViewDetailsDAO {

	public ArrayList<DetailBean> al=new ArrayList<DetailBean>();
	public ArrayList<DetailBean> reterive()
	{
		try
		{
		Connection con=DBconnect.connect();
		PreparedStatement ps=con.prepareStatement("select * from selfDetails");
		ResultSet rs=ps.executeQuery();
		while(rs.next())
		{
			DetailBean db=new DetailBean();
			db.setName(rs.getString(1));
			db.setAge(rs.getString(2));
			db.setEducation(rs.getString(3));
			db.setJobStatus(rs.getString(4));
			al.add(db);
		}
		
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return al;
	}
}
