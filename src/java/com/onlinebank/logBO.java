/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.onlinebank;

/**
 *
 * @author PDG002
 */
public class logBO {
    
    String id,ipaddress,logdate,LOGS;

    public String getLOGS() {
        return LOGS;
    }

    public void setLOGS(String LOGS) {
        this.LOGS = LOGS;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIpaddress() {
        return ipaddress;
    }

    public void setIpaddress(String ipaddress) {
        this.ipaddress = ipaddress;
    }

    public String getLogdate() {
        return logdate;
    }

    public void setLogdate(String logdate) {
        this.logdate = logdate;
    }
    
    
    
}
