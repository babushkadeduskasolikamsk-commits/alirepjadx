package com.aliexpress.module.webview.service;

import android.app.Activity;
import androidx.fragment.app.FragmentManager;
import p548r9.AbstractC20694c;

/* loaded from: classes4.dex */
public abstract class IWebviewService extends AbstractC20694c {
    public abstract FragmentManager getSupportFragmentManagerFromSimpleWebviewActivity(Activity activity);

    public abstract boolean isSimpleWebViewActivity(Activity activity);

    public abstract void selectAddress(Activity activity, String str, String str2);

    public abstract void setLandscape(Activity activity, String str);
}
