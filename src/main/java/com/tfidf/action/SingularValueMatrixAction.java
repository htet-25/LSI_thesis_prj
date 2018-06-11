package com.tfidf.action;

import java.io.Serializable;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

import com.database.util.DataBaseConnection;
import com.mysql.jdbc.Connection;
import com.tfidf.service.SingularValueService;

@ManagedBean(name = "singularValueAction")
@ViewScoped
public class SingularValueMatrixAction implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1613564845692241590L;
	/**
	 * 
	 */
	
	double [][] singularMatrix ;
	int columncount;
	
	public int getColumncount() {
		return columncount;
	}

	public void setColumncount(int columncount) {
		this.columncount = columncount;
	}

	
	public double[][] getSingularMatrix() {
		return singularMatrix;
	}

	public void setSingularMatrix(double[][] singularMatrix) {
		this.singularMatrix = singularMatrix;
	}

	@PostConstruct
	public void LoadData() 
	{
	
			Connection con = (Connection) DataBaseConnection.getConnection();
			SingularValueService uservice = new SingularValueService();
			
			singularMatrix = uservice.calculateSingularMatrix(con);
			columncount = singularMatrix[0].length;
				
	}
	
}
	

