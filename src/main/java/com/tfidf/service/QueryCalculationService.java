package com.tfidf.service;

import java.sql.Connection;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;

import com.database.util.ComperatorClass;
import com.database.util.DataBaseConnection;
import com.tfidf.dao.DocumentDao;
import com.tfidf.dao.SVUDao;
import com.tfidf.model.ComparisonPaperData;
import com.tfidf.model.DocumentData;
import com.tfidf.model.WordCountSearchData;

import Jama.Matrix;

public class QueryCalculationService {
    static DecimalFormat df = new DecimalFormat("#.0000");
	
	public ArrayList<ComparisonPaperData> getSimilarityResult(DocumentData document,int threadshowvalue)
	{
		ArrayList<ComparisonPaperData> reslist = new ArrayList<>();
		ArrayList<String>distinctWordlist = new ArrayList<>();
		ArrayList<DocumentData> doclist = new ArrayList<>();
		DocumentDao documentDao = new DocumentDao();
		Connection con = DataBaseConnection.getConnection();
		
		double [][] res;
		try {
			doclist = documentDao.getAllDatawithProcessValue(con);
			SVUDao svudao = new SVUDao();
			Matrix U = new Matrix(svudao.getSVUMatrix("U_MATRIX",con));
			Matrix S = new Matrix(svudao.getSVUMatrix("SINGULAR_MATRIX",con));
			S = S.inverse();
			distinctWordlist = documentDao.getDistinctWordList(new WordCountSearchData(), con);
			res = new double[distinctWordlist.size()][1];
			for(int i=0; i<distinctWordlist.size(); i++)
			{
				for(int j=0; j<document.getWords().size(); j++)
				{
					if(distinctWordlist.get(i).equalsIgnoreCase(document.getWords().get(j)))
					{
						res[i][0] = 1;
						break;
					}else
						res[i][0] = 0;

				}
			}
			if(res.length != 0)
			{
				Matrix q = new Matrix(res);
				 q = q.transpose().times(U);
                 q = q.times(S);
                 reslist = calculateSamilarity(q , doclist);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			DataBaseConnection.close(con);
		}
			
		return reslist;
	}
	
	
	public static ArrayList<ComparisonPaperData> calculateSamilarity(Matrix query, ArrayList<DocumentData> doculist)
    {
       
        double totalnumerator = 0;
        double totalsquare = 0;
        double similarity = 0;
        double qsquare = 0;
        double tcosinesquareroot = 0;
        double tqcosinesquareroot = 0;
        String finalresult = "";
        ArrayList<ComparisonPaperData> rankinlist = new ArrayList<>();


        for(int j = 0; j<query.getColumnDimension(); j++)
        {
            qsquare  += Math.pow(query.get(0,j),2);
        }
        tqcosinesquareroot = Math.sqrt(qsquare);

        for (DocumentData app:doculist)
        {
            ComparisonPaperData rank = new ComparisonPaperData();
            totalnumerator = 0;
            totalsquare = 0;
            tcosinesquareroot = 0;
            for(int i=0; i<app.getProcessValuelsit().size(); i++)
            {
                totalnumerator += Double.valueOf(df.format(query.get(0,i) * app.getProcessValuelsit().get(i).getProcess_value()));
              //  totalsquare += Double.valueOf(df.format(Math.pow(query.get(0,i),2) + Math.pow(app.getVectorTransporseValue().get(i),2)));
                totalsquare += Double.valueOf(df.format(Math.pow(app.getProcessValuelsit().get(i).getProcess_value(),2)));

            }
            tcosinesquareroot = Math.sqrt(totalsquare);
            tcosinesquareroot = tcosinesquareroot * tqcosinesquareroot;
            totalsquare = totalsquare + qsquare;
            similarity = Double.valueOf(df.format(totalnumerator/(totalsquare-totalnumerator)));
            rank.setLabel(app.getCode()+" "+ app.getDescription());
           // rank.setSimilarityValue(similarity);
            rank.setSimilarityValue(Double.valueOf(df.format(totalnumerator/tcosinesquareroot)));
            rankinlist.add(rank);
           // finalresult = similarity +":"+app.getApp_name();
            //res.add(finalresult);
        }
        Collections.sort(rankinlist , new ComperatorClass());
      
        return  rankinlist;
    }
	
	

}
