package com.adseye.ad.demo;

import android.util.Log;

import androidx.multidex.MultiDexApplication;

import com.qumeng.overseas.advlib.api.AiClkAdManager;
import com.qumeng.overseas.advlib.core.QMConfig;
import com.qumeng.overseas.advlib.core.QMCustomControl;
import com.qumeng.overseas.advlib.core.SdkInitListener;

import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.Map;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/**
 * Created by huangxiquan on 2018/5/8.
 */

public class MyApplication extends MultiDexApplication {
    private final String TAG = MyApplication.class.getName();

    public static void handleSSLHandshake() {
        try {
            TrustManager[] trustAllCerts = new TrustManager[]{new X509TrustManager() {
                public X509Certificate[] getAcceptedIssuers() {
                    return new X509Certificate[0];
                }

                @Override
                public void checkClientTrusted(X509Certificate[] certs, String authType) {
                }

                @Override
                public void checkServerTrusted(X509Certificate[] certs, String authType) {
                }
            }};

            SSLContext sc = SSLContext.getInstance("TLS");
            // trustAllCerts信任所有的证书
            sc.init(null, trustAllCerts, new SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
            HttpsURLConnection.setDefaultHostnameVerifier(new HostnameVerifier() {
                @Override
                public boolean verify(String hostname, SSLSession session) {
                    return true;
                }
            });
        } catch (Exception ignored) {
        }
    }

    @Override
    public void onCreate() {
        super.onCreate();
        Map<String, String> map = new HashMap<>();
        map.put(QMConfig.AppId_TopOn, "h69ef0e1b04262");
        map.put(QMConfig.AppKEY_TopOn, "ae034cddf81a676d25853436e5327f0f4");
        AiClkAdManager.getInstance().setMediaUserId("media_user_id_test_1");
        AiClkAdManager.getInstance().init(new QMConfig.Builder()
                .extraMap(map)
                .customControl(new QMCustomControl() {
                })
                .sdkInitListener(new SdkInitListener() {
                    @Override
                    public void onSdkInitCompleted() {
                        Log.i(TAG, "onSdkInitCompleted:");
                        AdSdkInitUtils.getInstance().set(true);
                    }

                    @Override
                    public void onPreSdkInitCompleted() {
                        Log.i(TAG, "onPreSdkInitCompleted:");
                        AdSdkInitUtils.getInstance().set(true);
                    }
                })
                .build(this));

        handleSSLHandshake();
    }
}
