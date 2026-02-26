package com.aliexpress.module.traffic.service;

import android.app.Activity;
import android.content.Context;
import android.webkit.WebView;
import er.InterfaceC14288a;
import er.InterfaceC14289b;
import java.util.Map;
import p548r9.AbstractC20694c;

/* loaded from: classes.dex */
public abstract class ITrafficService extends AbstractC20694c {
    public abstract void affiliates2sStat(Context context, String str);

    public abstract void deepLinkControllerInit(Context context);

    public abstract int getActivityNum();

    public abstract String getActivityReferrer(Activity activity);

    public abstract String getAdid(Context context);

    public abstract void getAdid(Context context, InterfaceC14288a interfaceC14288a);

    public abstract void getAdid(InterfaceC14288a interfaceC14288a);

    public abstract String getInstallReferrer();

    public abstract String getOutsideSrcApp();

    public abstract String getUA(WebView webView);

    public abstract boolean isAffiHomeUrl(String str);

    public abstract void isLimitAdTrackingEnabled(Context context, InterfaceC14289b interfaceC14289b);

    public abstract boolean isLimitAdTrackingEnabled(Context context);

    public abstract void setDeepLinkUrl(String str);

    public abstract void setTrafficTrackMap(Map<String, String> map);

    public abstract void trackAffUrl(Context context, String str);

    public abstract void trackEvent(String str);
}
