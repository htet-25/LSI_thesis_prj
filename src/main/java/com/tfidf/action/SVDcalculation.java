package com.tfidf.action;

import java.io.Serializable;
import java.sql.SQLException;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.view.ViewScoped;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpSession;

import com.tfidf.dao.DocumentDao;
import com.tfidf.service.EigenVectorMatrixService;

@ManagedBean(name = "svdcalculation")
@ViewScoped
public class SVDcalculation implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	boolean sbut;
	boolean ubut;
	boolean vbut;
	String previousbut;
	int tvalue;
	
	



	public int getTvalue() {
		return tvalue;
	}



	public void setTvalue(int tvalue) {
		this.tvalue = tvalue;
	}



	@PostConstruct
	public void init()
	{
		FacesContext facesContext = FacesContext.getCurrentInstance();
		HttpSession session = (HttpSession) facesContext.getExternalContext().getSession(true);
		previousbut =  (String) session.getAttribute("previousbut");
		this.sbut = false;
		this.ubut = false;
		this.vbut = false;
//		if(previousbut != null)
//		{
//			if(previousbut.equals("showmatrix"))
//			{
//				this.sbut = false;
//				this.ubut = true;
//				this.vbut = true;
//			}
//			else if(previousbut.equals("sbut"))
//			{
//				this.sbut = false;
//				this.vbut = false;
//				this.ubut = true;
//			}
//			else if(previousbut.equals("vbut"))
//			{
//				this.sbut = false;
//				this.vbut = false;
//				this.ubut = false;
//			}else
//			{
//				this.sbut = true;
//				this.ubut = true;
//				this.vbut = true;
//			}
//		}else
//		{
//			this.sbut = true;
//			this.ubut = true;
//			this.vbut = true;
//		}
		
	}
	
	

	public boolean isVbut() {
		return vbut;
	}



	public void setVbut(boolean vbut) {
		this.vbut = vbut;
	}



	public boolean isSbut() {
		return sbut;
	}

	public void setSbut(boolean sbut) {
		this.sbut = sbut;
	}

	public boolean isUbut() {
		return ubut;
	}

	public void setUbut(boolean ubut) {
		this.ubut = ubut;
	}

	public String showMatrix() 
	{
		FacesContext facesContext = FacesContext.getCurrentInstance();
		HttpSession session = (HttpSession) facesContext.getExternalContext().getSession(true);
		session.setAttribute("previousbut", "showmatrix");
	 return "documentMatrixShow";
	}
	
	public String showEigenValueMatrix() 
	{
		FacesContext facesContext = FacesContext.getCurrentInstance();
		HttpSession session = (HttpSession) facesContext.getExternalContext().getSession(true);
		session.setAttribute("previousbut", "vbut");
	 return "eigenvalueMatrixShow";
	}
	
	public String calculateUMatrix() 
	{
		FacesContext facesContext = FacesContext.getCurrentInstance();
		HttpSession session = (HttpSession) facesContext.getExternalContext().getSession(true);
		session.setAttribute("previousbut", "ubut");

	 return "umatrixShow";
	}
	public String showSingularValue()
	{
		FacesContext facesContext = FacesContext.getCurrentInstance();
		HttpSession session = (HttpSession) facesContext.getExternalContext().getSession(true);
		session.setAttribute("previousbut", "sbut");

		return "singularmatrixShow";
	}
	
	public String viewallDocument()
	{
		return "documentSearch";
	}
	
	public String deleteAllData()
	{
		DocumentDao documentDao = new DocumentDao();

		try {
			if(documentDao.deleteALlData())
			{
				FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "INFO!", "Delete All Data Successfully."));
				return null;
			}else
			{
				FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "INFO!", "Can't Delete."));
				return null;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "INFO!", "Can't Delete."));
			return null;
		}
			
	}
	
	public String processData()
	{
		EigenVectorMatrixService vectorMatrixService = new EigenVectorMatrixService();
		if(vectorMatrixService.processTrainedData(tvalue))
		{
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "INFO!", "Process Data Successfully."));
			return null;
		}else
		{
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "ERROR!", "Can't Process Data!"));
			return null;
		}
				
	}
	
	public String resetVectorValues()
	{
		DocumentDao docDao = new DocumentDao();
		
		try {
			if(docDao.resetVectorValues())
			{
				FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "INFO!", "Reset Vector Values Successfully."));			
			}else
			{
				FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "INFO!", "Can't reset!"));
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	

}
