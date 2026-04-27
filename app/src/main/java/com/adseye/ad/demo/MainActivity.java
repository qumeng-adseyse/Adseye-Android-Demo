package com.adseye.ad.demo;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;

import com.adseye.ad.demo.R;
import com.qumeng.overseas.advlib.api.AiClkAdManager;
import com.qumeng.overseas.advlib.core.AdRequestParam;
import com.qumeng.overseas.advlib.core.IMultiAdObject;
import com.qumeng.overseas.advlib.core.IMultiAdRequest;
import com.qumeng.overseas.advlib.core.QMNativeAdViewBinder;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends Activity {
    private final String TAG = MainActivity.class.getName();
    private ViewGroup bannerContainer, splashContainer;
    private LinearLayout viewById;
    private TextView tvLoading;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_layout);

        tvLoading = this.findViewById(R.id.tv_loading);

        // banner广告
        loadBanner();

        // 开屏广告
        loadSplash();

        // 插屏广告
        loadInterstitial();

        // 激励视频广告
        loadRewarded();

        // native广告
        loadNative();
    }

    private void loadBanner() {
        bannerContainer = findViewById(R.id.banner_container);

        // banner广告
        findViewById(R.id.banner_load_ad).setOnClickListener(view -> {
            Log.i(TAG, "invokeBanner:");
            if(!AdSdkInitUtils.getInstance().isAdSdkInit()){
                Toast.makeText(MainActivity.this, "广告SDK还在初始化中, 请稍后再试...", Toast.LENGTH_SHORT).show();
                return;
            }

            if (tvLoading.getVisibility() == View.VISIBLE) {
                Toast.makeText(MainActivity.this, "有广告还在Loading中", Toast.LENGTH_SHORT).show();
                return;
            }

            tvLoading.setVisibility(View.VISIBLE);
            AdRequestParam requestParam = new AdRequestParam.Builder()
                    .adslotID("9020765")
                    .adType(AdRequestParam.ADTYPE_BANNER)
                    .bannerSize(320, 50)
                    .adLoadListener(new AdRequestParam.ADLoadListener() {

                        @Override
                        public void onADLoaded(IMultiAdObject adModel) {
                            Log.i(TAG, "Banner AD -- onADLoaded:");
                            if (adModel != null) {
                                Toast.makeText(MainActivity.this, "Banner广告加载成功", Toast.LENGTH_SHORT).show();

                                tvLoading.setVisibility(View.GONE);

                                adModel.setRevenueListener(new IMultiAdObject.RevenueListener() {
                                    @Override
                                    public void onRevenue(Bundle bundle) {
                                        Log.i(TAG, "Banner AD -- onRevenue...");
                                    }
                                });

                                adModel.onShowBanner(bannerContainer, new AdRequestParam.ADBannerListener() {
                                    @Override
                                    public void onAdClose() {
                                        Log.d(TAG, "onAdClose");
                                    }

                                    @Override
                                    public void onAdRefresh(Bundle bundle) {
                                        Log.d(TAG, "onAdRefresh");
                                    }

                                    @Override
                                    public void onAdRefreshFailed(String errMessage) {
                                        Log.d(TAG, "onAdRefreshFailed:" + errMessage);
                                    }

                                    @Override
                                    public void onAdClick() {
                                        Log.d(TAG, "onAdClick");
                                    }

                                    @Override
                                    public void onADExposed() {
                                        Log.d(TAG, "onADExposed");
                                    }

                                    @Override
                                    public void onAdFailed(String errorMsg) {
                                        Log.d(TAG, "onAdFailed:" + errorMsg);
                                    }
                                });
                            }
                        }

                        @Override
                        public void onAdFailed(String errorMsg) {
                            Log.e(TAG, "Banner AD -- onAdFailed:" + errorMsg);
                            tvLoading.setVisibility(View.GONE);
                            Toast.makeText(MainActivity.this, "Banner广告请求失败：" + errorMsg, Toast.LENGTH_SHORT).show();
                        }
                    }).extraBundle(new Bundle()).build();

            IMultiAdRequest multiAdRequest = AiClkAdManager.getInstance().createAdRequest();
            if (multiAdRequest != null) {
                multiAdRequest.invokeADV(requestParam);
            }
        });
    }


    private void loadSplash() {
        splashContainer = findViewById(R.id.splash_container);
        viewById = findViewById(R.id.lyout_root);
        // 开屏广告
        findViewById(R.id.app_open_load_ad).setOnClickListener(view -> {
            Log.i(TAG, "invokeSplash:");
            if(!AdSdkInitUtils.getInstance().isAdSdkInit()){
                Toast.makeText(MainActivity.this, "广告SDK还在初始化中, 请稍后再试...", Toast.LENGTH_SHORT).show();
                return;
            }

            if (tvLoading.getVisibility() == View.VISIBLE) {
                Toast.makeText(MainActivity.this, "有广告还在Loading中", Toast.LENGTH_SHORT).show();
                return;
            }

            tvLoading.setVisibility(View.VISIBLE);
            AdRequestParam requestParam = new AdRequestParam.Builder()
                    .adslotID("9020767")
                    .adType(AdRequestParam.ADTYPE_SPLASH)
                    .adLoadListener(new AdRequestParam.ADLoadListener() {

                        @Override
                        public void onADLoaded(IMultiAdObject adModel) {
                            Log.i(TAG, "Splash AD -- onADLoaded:");
                            if (adModel != null) {
                                Toast.makeText(MainActivity.this, "开屏广告加载成功", Toast.LENGTH_SHORT).show();

                                tvLoading.setVisibility(View.GONE);

                                adModel.setRevenueListener(new IMultiAdObject.RevenueListener() {
                                    @Override
                                    public void onRevenue(Bundle bundle) {
                                        Log.i(TAG, "RewardVideo AD -- onRevenue...");
                                    }
                                });

                                viewById.setVisibility(View.GONE);
                                splashContainer.setVisibility(View.VISIBLE);
                                adModel.showSplashView(splashContainer, "splash_test_1", new IMultiAdObject.SplashEventListener() {
                                    @Override
                                    public void onAdClicked() {
                                        Log.i(TAG, "Splash AD -- onObClicked:");
                                    }

                                    @Override
                                    public void onAdShow() {
                                        Log.i(TAG, "Splash AD -- onObShow:");
                                    }

                                    @Override
                                    public void onAdSkip() {
                                        splashContainer.removeAllViews();
                                        splashContainer.setVisibility(View.GONE);
                                        viewById.setVisibility(View.VISIBLE);
                                        Log.i(TAG, "Splash AD -- onAdSkip:");
                                    }

                                    @Override
                                    public void onAdTimeOver() {
                                        splashContainer.removeAllViews();
                                        splashContainer.setVisibility(View.GONE);
                                        viewById.setVisibility(View.VISIBLE);
                                        Log.i(TAG, "Splash AD -- onAdTimeOver:");
                                    }

                                    @Override
                                    public void onAdFailed(String s) {
                                        splashContainer.setVisibility(View.GONE);
                                        viewById.setVisibility(View.VISIBLE);
                                        tvLoading.setVisibility(View.GONE);
                                        Log.i(TAG, "Splash AD -- onAdFailed:");
                                    }
                                });
                            }
                        }

                        @Override
                        public void onAdFailed(String errorMsg) {
                            Log.i(TAG, "Splash AD -- onAdFailed:" + errorMsg);
                            tvLoading.setVisibility(View.GONE);
                            Toast.makeText(MainActivity.this, "开屏广告请求失败：" + errorMsg, Toast.LENGTH_SHORT).show();
                        }
                    })
                    .build();

            IMultiAdRequest multiAdRequest = AiClkAdManager.getInstance().createAdRequest();

            if (multiAdRequest != null) {
                multiAdRequest.invokeADV(requestParam);
            }
        });
    }

    private void loadInterstitial() {
        // 插屏广告
        findViewById(R.id.interstitial_load_button).setOnClickListener(view -> {
            Log.i(TAG, "invokeInterstitial:");
            if(!AdSdkInitUtils.getInstance().isAdSdkInit()){
                Toast.makeText(MainActivity.this, "广告SDK还在初始化中, 请稍后再试...", Toast.LENGTH_SHORT).show();
                return;
            }

            if (tvLoading.getVisibility() == View.VISIBLE) {
                Toast.makeText(MainActivity.this, "有广告还在Loading中", Toast.LENGTH_SHORT).show();
                return;
            }

            tvLoading.setVisibility(View.VISIBLE);
            AdRequestParam requestParam = new AdRequestParam.Builder()
                    .adslotID("9020763")
                    .adType(AdRequestParam.ADTYPE_INTERACTION)
                    .adLoadListener(new AdRequestParam.ADLoadListener() {

                        @Override
                        public void onADLoaded(IMultiAdObject iMultiAdObjectInteraction) {
                            Log.i(TAG, "Interaction AD -- onADLoaded:");
                            if (iMultiAdObjectInteraction != null) {
                                Toast.makeText(MainActivity.this, "插屏广告加载成功", Toast.LENGTH_SHORT).show();

                                tvLoading.setVisibility(View.GONE);

                                iMultiAdObjectInteraction.setRevenueListener(new IMultiAdObject.RevenueListener() {
                                    @Override
                                    public void onRevenue(Bundle bundle) {
                                        Log.i(TAG, "RewardVideo AD -- onRevenue...");
                                    }
                                });

                                iMultiAdObjectInteraction.showInteractionAd(MainActivity.this, "interaction_test_1", new AdRequestParam.ADInteractionListener() {
                                    //                            adModel.showInteractionAd(MainActivity.this, new AdRequestParam.ADInteractionListener() {
                                    @Override
                                    public void onAdClose(Bundle bundle) {
                                        Log.i(TAG, "Interaction AD -- onAdClose:");
                                    }

                                    @Override
                                    public void onAdClick() {
                                        Log.i(TAG, "Interaction AD -- onAdClick:");
                                    }

                                    @Override
                                    public void onADExposed() {
                                        Log.i(TAG, "Interaction AD -- ADExposed:");
                                    }

                                    @Override
                                    public void onAdFailed(String s) {
                                        tvLoading.setVisibility(View.GONE);
                                        Log.i(TAG, "Interaction AD -- onAdFailed:");
                                    }
                                });
                            }
                        }

                        @Override
                        public void onAdFailed(String errorMsg) {
                            Log.i(TAG, "Interaction AD -- onAdFailed:" + errorMsg);
                            tvLoading.setVisibility(View.GONE);
                            Toast.makeText(MainActivity.this, "插屏广告请求失败：" + errorMsg, Toast.LENGTH_SHORT).show();
                        }
                    })
                    .build();

            IMultiAdRequest multiAdRequest = AiClkAdManager.getInstance().createAdRequest();

            if (multiAdRequest != null) {
                multiAdRequest.invokeADV(requestParam);
            }
        });
    }

    private void loadRewarded() {
        // 激励视频广告
        findViewById(R.id.rewarded_load_button).setOnClickListener(view -> {
            Log.i(TAG, "invokeRewardVideo:");
            if(!AdSdkInitUtils.getInstance().isAdSdkInit()){
                Toast.makeText(MainActivity.this, "广告SDK还在初始化中, 请稍后再试...", Toast.LENGTH_SHORT).show();
                return;
            }

            if (tvLoading.getVisibility() == View.VISIBLE) {
                Toast.makeText(MainActivity.this, "有广告还在Loading中", Toast.LENGTH_SHORT).show();
                return;
            }

            tvLoading.setVisibility(View.VISIBLE);
            AdRequestParam requestParam = new AdRequestParam.Builder()
                    .adslotID("9020764")
                    .adType(AdRequestParam.ADTYPE_REWARD_VIDEO)
                    .adLoadListener(new AdRequestParam.ADLoadListener() {

                        @Override
                        public void onADLoaded(IMultiAdObject iMultiAdObjectReward) {
                            Log.i(TAG, "RewardVideo AD -- onADLoaded:");
                            if (iMultiAdObjectReward != null) {
                                Toast.makeText(MainActivity.this, "激励视频广告加载成功", Toast.LENGTH_SHORT).show();

                                tvLoading.setVisibility(View.GONE);

                                iMultiAdObjectReward.setRevenueListener(new IMultiAdObject.RevenueListener() {
                                    @Override
                                    public void onRevenue(Bundle bundle) {
                                        Log.i(TAG, "RewardVideo AD -- onRevenue...");
                                    }
                                });

                                iMultiAdObjectReward.showRewardVideo(MainActivity.this, "reward_test_1", new AdRequestParam.ADRewardVideoListener() {
                                    @Override
                                    public void onAdShow(Bundle bundle) {
                                        Log.i(TAG, "RewardVideo AD -- onADShow...");
                                    }

                                    @Override
                                    public void onAdClick(Bundle bundle) {
                                        Log.i(TAG, "RewardVideo AD -- onADClick...");
                                    }

                                    @Override
                                    public void onAdClose(Bundle bundle) {
                                        Log.i(TAG, "RewardVideo AD -- onADClose...");
                                    }

                                    @Override
                                    public void onVideoComplete(Bundle bundle) {
                                        Log.i(TAG, "RewardVideo AD -- onVideoComplete...");
                                    }

                                    @Override
                                    public void onVideoStart(Bundle bundle) {
                                        Log.i(TAG, "RewardVideo AD -- onVideoStart...");
                                    }

                                    @Override
                                    public void onVideoError(Bundle bundle) {
                                        tvLoading.setVisibility(View.GONE);
                                        if (bundle != null) {
                                            int code = bundle.getInt("code", 0);
                                            Log.i(TAG, "code:" + code);
                                        }
                                        Log.i(TAG, "RewardVideo AD -- onVideoFail...");
                                    }

                                    @Override
                                    public void onReward(Bundle bundle) {
                                        Log.i(TAG, "RewardVideo AD -- onReward...");
                                    }

                                    @Override
                                    public void onSkippedVideo(Bundle bundle) {
                                        Log.i(TAG, "RewardVideo AD -- onSkippedVideo...");
                                    }
                                });
                            }
                        }

                        @Override
                        public void onAdFailed(String errorMsg) {
                            Log.e(TAG, "RewardVideo AD -- onAdFailed:" + errorMsg);
                            tvLoading.setVisibility(View.GONE);
                            Toast.makeText(MainActivity.this, "激励视频广告请求失败：" + errorMsg, Toast.LENGTH_SHORT).show();

                        }
                    }).extraBundle(new Bundle()).build();

            IMultiAdRequest multiAdRequest = AiClkAdManager.getInstance().createAdRequest();
            if (multiAdRequest != null) {
                multiAdRequest.invokeADV(requestParam);
            }
        });
    }


    private void loadNative() {
        // native广告
        findViewById(R.id.native_load_ad).setOnClickListener(view -> {
            Log.i(TAG, "invokeNative:");
            if(!AdSdkInitUtils.getInstance().isAdSdkInit()){
                Toast.makeText(MainActivity.this, "广告SDK还在初始化中, 请稍后再试...", Toast.LENGTH_SHORT).show();
                return;
            }

            if (tvLoading.getVisibility() == View.VISIBLE) {
                Toast.makeText(MainActivity.this, "有广告还在Loading中", Toast.LENGTH_SHORT).show();
                return;
            }

            tvLoading.setVisibility(View.VISIBLE);
            AdRequestParam requestParam = new AdRequestParam.Builder()
                    .adslotID("9020766")
                    .adType(AdRequestParam.ADTYPE_FEED)
                    .adLoadListener(new AdRequestParam.ADLoadListener() {

                        @Override
                        public void onADLoaded(IMultiAdObject iMultiAdObjectFeed) {
                            Log.i(TAG, "Native AD -- onADLoaded:");
                            if (iMultiAdObjectFeed != null) {
                                Toast.makeText(MainActivity.this, "Native广告加载成功", Toast.LENGTH_SHORT).show();

                                tvLoading.setVisibility(View.GONE);

                                FrameLayout nativeView = findViewById(R.id.native_adContent);
                                ViewGroup native_ad_container = findViewById(R.id.native_ad_container);
                                nativeView.setVisibility(View.VISIBLE);
                                View title = findViewById(R.id.native_ad_title);
                                View desc = findViewById(R.id.native_ad_desc);
                                View btn = findViewById(R.id.native_ad_btn);
                                View icon = findViewById(R.id.native_ad_icon);
                                View mediaContainer = findViewById(R.id.native_ad_media);
                                View adLogo = findViewById(R.id.native_ad_icon_small);

                                List<View> clickViews = new ArrayList<>();

                                clickViews.add(title);
                                clickViews.add(desc);
                                clickViews.add(btn);
                                clickViews.add(icon);
                                clickViews.add(mediaContainer);
                                clickViews.add(adLogo);
                                QMNativeAdViewBinder.Builder qmNativeAdViewBinderBuilder = new QMNativeAdViewBinder.Builder(native_ad_container)
                                        .setTitleTextViewId(R.id.native_ad_title)
                                        .setMediaContentFrameLayoutId(R.id.native_ad_media)
                                        .setCallToActionButtonId(R.id.native_ad_btn)
                                        .setIconContentViewId(R.id.native_ad_icon)
                                        .setBodyTextViewId(R.id.native_ad_desc);
                                QMNativeAdViewBinder build = qmNativeAdViewBinderBuilder.build();
                                iMultiAdObjectFeed.bindEvent(nativeView, build, clickViews, clickViews, new AdRequestParam.ADBannerListener() {
                                    @Override
                                    public void onAdClose() {
                                    }

                                    @Override
                                    public void onAdRefresh(Bundle bundle) {
                                        Log.i(TAG, "Feed AD -- onAdRefresh...");
                                    }

                                    @Override
                                    public void onAdRefreshFailed(String s) {
                                        tvLoading.setVisibility(View.GONE);
                                    }

                                    @Override
                                    public void onAdClick() {
                                        Log.i(TAG, "Feed AD -- onAdClick...");
                                    }

                                    @Override
                                    public void onADExposed() {
                                        Log.i(TAG, "Feed AD -- onADExposed...");
                                    }

                                    @Override
                                    public void onAdFailed(String s) {
                                        tvLoading.setVisibility(View.GONE);
                                    }
                                });

                                if (title instanceof TextView) {
                                    ((TextView) title).setText(iMultiAdObjectFeed.getTitle());
                                }
                                if (desc instanceof TextView) {
                                    ((TextView) desc).setText(iMultiAdObjectFeed.getDesc());
                                }
                                if (btn instanceof Button) {
                                    ((Button) btn).setText(iMultiAdObjectFeed.getCallToAction());
                                }
                                if (mediaContainer instanceof ViewGroup) {
                                    FrameLayout.LayoutParams mainMediaParam = new FrameLayout.LayoutParams(FrameLayout.LayoutParams.WRAP_CONTENT, FrameLayout.LayoutParams.WRAP_CONTENT);
                                    ((ViewGroup) mediaContainer).removeAllViews();
                                    View mediaView = iMultiAdObjectFeed.getMediaiView(MainActivity.this, (ViewGroup) mediaContainer);
                                    if (mediaView != null) {
                                        if (mediaView.getParent() != null && mediaView.getParent() != mediaContainer) {
                                            ((ViewGroup) mediaView.getParent()).removeView(mediaView);
                                        }
                                        mainMediaParam.gravity = Gravity.CENTER;
                                        ((ViewGroup) mediaContainer).addView(mediaView, mainMediaParam);
                                    }
                                }
                                if (icon instanceof ViewGroup) {
                                    ((ViewGroup) icon).removeAllViews();
                                    ((ViewGroup) icon).addView(iMultiAdObjectFeed.getIconView(MainActivity.this), new ViewGroup.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
                                }
                                if (adLogo instanceof ViewGroup) {
                                    ((ViewGroup) adLogo).removeAllViews();
                                    ((ViewGroup) adLogo).addView(iMultiAdObjectFeed.getAdLogoView(MainActivity.this), new ViewGroup.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
                                }
                            }

                        }

                        @Override
                        public void onAdFailed(String errorMsg) {
                            Log.e(TAG, "Native AD -- onAdFailed:" + errorMsg);
                            tvLoading.setVisibility(View.GONE);
                            Toast.makeText(MainActivity.this, "Native广告请求失败：" + errorMsg, Toast.LENGTH_SHORT).show();

                        }
                    }).extraBundle(new Bundle()).build();

            IMultiAdRequest multiAdRequest = AiClkAdManager.getInstance().createAdRequest();
            if (multiAdRequest != null) {
                multiAdRequest.invokeADV(requestParam);
            }
        });
    }
}
