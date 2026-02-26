package com.aliexpress.module.ugc.adapter.service;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import java.util.HashMap;
import p548r9.AbstractC20694c;

/* loaded from: classes.dex */
public abstract class IUgcAdapterService extends AbstractC20694c {
    public abstract Object createReportAction(Activity activity);

    public abstract void destroyReportAction(Object obj);

    public abstract void dispatch(Activity activity, String str, String str2, WebView webView, Fragment fragment);

    public abstract void doReportActionForAE(Object obj, HashMap<String, String> map, boolean z11);

    public abstract String getReportString(Context context);

    public abstract void initialize(Application application);

    public abstract void initializeApplication(Application application);

    public abstract void mtkHandlerInit(Application application);

    public abstract void onReportActionEventBean(Activity activity, EventBean eventBean);

    public abstract void registerReportActionEventBean(InterfaceC8163a interfaceC8163a);
}
