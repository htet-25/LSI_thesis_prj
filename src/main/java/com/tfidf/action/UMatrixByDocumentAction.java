package com.tfidf.action;

import java.io.Serializable;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

import com.database.util.DataBaseConnection;
import com.mysql.jdbc.Connection;
import com.tfidf.service.EigenvaluesService;

@ManagedBean(name = "umatrixCalculation")
@ViewScoped
public class UMatrixByDocumentAction implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1613564845692241590L;
	/**
	 * 
	 */
	
	double [][] umatrix ;
	int columncount;
	
	public int getColumncount() {
		return columncount;
	}

	public void setColumncount(int columncount) {
		this.columncount = columncount;
	}

	public double[][] getUmatrix() {
		return umatrix;
		
	}

	public void setUmatrix(double[][] umatrix) {
		this.umatrix = umatrix;
	}

	@PostConstruct
	public void LoadData() 
	{
	
			Connection con = (Connection) DataBaseConnection.getConnection();
			EigenvaluesService uservice = new EigenvaluesService();
			
			umatrix = uservice.caculateUmatrix(con);
			columncount = umatrix[0].length;
				
	}
	
}
	

