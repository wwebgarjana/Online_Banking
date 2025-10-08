
package com.DDOS.jpcap;

//import Sample.AnnoyingBeep;
import com.DDOS.dao.DdosDetectDao;
import com.DDOS.dao.SourceCheckandCountDao;
import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;


public class ddosattackdetection 
{       
    Toolkit toolkit;
    Timer timer;
    DdosDetectDao dddao=new DdosDetectDao();
    SourceCheckandCountDao sccdao=new SourceCheckandCountDao();
        
    public boolean checkSuspectedIPWithnum_periodAndTH()
    {
        boolean flag=false;
        ArrayList alist=null;
        int num_period=dddao.getnum_periodThreshold();
        int th=dddao.getThThreshold();
      //  int max_th=dddao.getMax_ThThreshold();
       // int node_th=dddao.getNode_ThThreshold();
        //System.out.println("Threshold :"+threshold);
        alist=dddao.getsuspectedIPAddress(num_period,th);
        String ip="";
        int alen=alist.size();
        for(int i=0; i<alen;i++)
        {
            ip=alist.get(i).toString();
            sccdao.updateSourceIPStatus(ip, 1);
            
            System.out.println("IP "+ip+" Added to Source black list ");
        }
        return flag;
    }
    
    public boolean checkSuspectedIPWithMax_Th()
    {
        boolean flag=false;
        ArrayList alist=null;
        //int num_period=dddao.getnum_periodThreshold();
       // int th=dddao.getThThreshold();
        int max_th=dddao.getMax_ThThreshold();
       // int node_th=dddao.getNode_ThThreshold();
        //System.out.println("Threshold :"+threshold);
        alist=dddao.getsuspectedIPAddressWithMax_Threshold(max_th);
        String ip=""; 
        int alen=alist.size();
        for(int i=0; i<alen;i++)
        {
            ip=alist.get(i).toString();
            sccdao.updateSourceIPStatus(ip, 1);
            
            System.out.println("IP "+ip+" Added to Source black list ");
        }
        return flag;
    }
    
    
   
    
    public void AttackDetectionModule() 
    {
	toolkit = Toolkit.getDefaultToolkit();
        timer = new Timer();
        timer.schedule(new ddosattackdetection.RemindTask(),
	               0,        //initial delay
	              60*1000);  //(100*1000)subsequent rate
    }
    
     class RemindTask extends TimerTask 
     {

        public void run() 
        {
	   toolkit.beep();
           checkSuspectedIPWithnum_periodAndTH();
           
           sccdao.TruncatePacketCount();
           //sccdao.ResetPacketCount();
        }
     }
     
     
    
}
