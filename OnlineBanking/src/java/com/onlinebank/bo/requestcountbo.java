/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.onlinebank.bo;

/**
 *
 * @author PDG002
 */
public class requestcountbo 
{
    String IP,startdate;
    int reqcount;

    public String getIP() {
        return IP;
    }

    public void setIP(String IP) {
        this.IP = IP;
    }

    public int getReqcount() {
        return reqcount;
    }

    public void setReqcount(int reqcount) {
        this.reqcount = reqcount;
    }

    public String getStartdate() {
        return startdate;
    }

    public void setStartdate(String startdate) {
        this.startdate = startdate;
    }
    
}
