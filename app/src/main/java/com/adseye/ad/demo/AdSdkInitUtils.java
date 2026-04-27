package com.adseye.ad.demo;

import java.util.concurrent.atomic.AtomicBoolean;

public class AdSdkInitUtils {
    private final AtomicBoolean isAdSdkInit = new AtomicBoolean(false);

    private AdSdkInitUtils() {

    }

    private final static class Holder {
        private final static AdSdkInitUtils INSTANCE = new AdSdkInitUtils();
    }

    public static AdSdkInitUtils getInstance(){
        return Holder.INSTANCE;
    }

    public void set(boolean isAdSdkInit){
        this.isAdSdkInit.set(isAdSdkInit);
    }

    public boolean isAdSdkInit(){
        return isAdSdkInit.get();
    }
}
