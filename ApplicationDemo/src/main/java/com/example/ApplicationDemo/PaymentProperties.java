package com.example.ApplicationDemo;

import org.springframework.boot.context.properties.ConfigurationProperties;
//import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component 
@ConfigurationProperties (prefix = "payment-property")
public class PaymentProperties {
    private String type;
    private int retrycount;
    private boolean isenabled;
    private int timeout;

    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    public int getRetryCount() {
        return retrycount;
    }
    public void setRetryCount(int retryCount) {
        this.retrycount = retryCount;
    }
    public boolean isEnabled() {
        return isenabled;
    }
    public void setEnabled(boolean isenabled) {
        this.isenabled = isenabled;
    }
    public int getTimeOut() {
        return timeout;
    }
    public void setTimeOut(int timeOut) {
        this.timeout = timeOut;
    }

    
}
