package com.tfidf.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import com.database.util.DataBaseConnection;
import com.tfidf.model.ProcessValue;

public class ProcessValueDao {
	
	public  boolean insertprocessList(ArrayList<ProcessValue> processvaluelsit, int parentid) 
	{
		String query = "";
		Connection con = null;
		try {
		con = DataBaseConnection.getConnection();
		PreparedStatement ps = null;
		 query = " insert into PROCESS_VALUE (PARENT_ID, PROCESS_VALUE ) values (?,?)";
		for (ProcessValue processvalue : processvaluelsit) {
			
				int i = 1;
				ps = con.prepareStatement(query);
				ps.setInt(i++, parentid);
				ps.setDouble(i++, processvalue.getProcess_value());
			 ps.execute();
			
		}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			DataBaseConnection.close(con);
		}
		return true;
	}
	
	
	public  ArrayList<ProcessValue> getAllData(int parentid)
	{

		ArrayList<ProcessValue> resList = new ArrayList<ProcessValue>();
		Connection con = null;
		ProcessValue processvalue;
		String query = "Select * from PROCESS_VALUE where parent_id"+parentid;
		
		
		try {
			con = DataBaseConnection.getConnection();
			Statement st = con.createStatement();
			 ResultSet rs = st.executeQuery(query);
			 
			 while(rs.next())
			 {
				 processvalue = new ProcessValue();
				 processvalue.setId(rs.getInt("ID"));
				 processvalue.setParent_id(rs.getInt("parent_id"));
				 processvalue.setProcess_value(rs.getDouble("process_value"));
				 resList.add(processvalue);
			 }
			 
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			DataBaseConnection.close(con);
		}
			
		return resList;
	}
	
	

}
