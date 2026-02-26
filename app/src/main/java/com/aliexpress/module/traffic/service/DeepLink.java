package com.aliexpress.module.traffic.service;

import android.content.Context;

/* loaded from: classes.dex */
public abstract class DeepLink {

    public interface OnGetDeepLinkUrlCallback {
        void onGetDeepLinkUrlFailed(String str);

        void onGetDeepLinkUrlSuccess(String str);
    }

    public abstract void initialize(Context context);
}
