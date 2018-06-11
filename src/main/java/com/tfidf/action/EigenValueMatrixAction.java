package com.tfidf.action;

import java.io.Serializable;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

import com.database.util.DataBaseConnection;
import com.mysql.jdbc.Connection;
import com.tfidf.service.EigenVectorMatrixService;

@ManagedBean(name = "eigenValueAction")
@ViewScoped
public class EigenValueMatrixAction implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1613564845692241590L;
	/**
	 * 
	 */
	
	double [][] eigenvalueMatrix ;
	int columncount;
	
	public int getColumncount() {
		return columncount;
	}

	public void setColumncount(int columncount) {
		this.columncount = columncount;
	}

	
	

	public double[][] getEigenvalueMatrix() {
		return eigenvalueMatrix;
	}

	public void setEigenvalueMatrix(double[][] eigenvalueMatrix) {
		this.eigenvalueMatrix = eigenvalueMatrix;
	}

	@PostConstruct
	public void LoadData() 
	{
	
			Connection con = (Connection) DataBaseConnection.getConnection();
			EigenVectorMatrixService vservice = new EigenVectorMatrixService();
			
			eigenvalueMatrix = vservice.caculateVmatrix(con);
			columncount = eigenvalueMatrix[0].length;
				
	}
	
}
	

