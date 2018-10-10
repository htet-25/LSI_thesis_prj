package com.tfidf.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.database.util.DataBaseConnection;

public class SVUDao {
	
	public double[][] getSVUMatrix(String tablename)
	{
		double[][] res = null;
		Connection con = null;
		String query = "Select * from "+tablename;
		try {
				con = DataBaseConnection.getConnection();
				Statement st = con.createStatement();
				 ResultSet rs = st.executeQuery(query);
				 String row = "";
				 String[] eachrow = null;
				 
				 if(rs.getRow()>0)
				 {
					 row = rs.getString("COLUMN_DATA");
					 eachrow = row.split(",");
					 res = new double[rs.getRow()][eachrow.length] ;
				 }
				 
				 int i = 0;
				 while(rs.next())
				 {					
					 row = rs.getString("COLUMN_DATA");
					 eachrow = row.split(",");
					 for(int j=0; j<eachrow.length; j++)
					 {
						 res[i][j] = Double.parseDouble(eachrow[j]);
					 }
					 i++;
				 }
				 
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}finally {
				DataBaseConnection.close(con);
			}	 
		
		
		return res;
	}

}
