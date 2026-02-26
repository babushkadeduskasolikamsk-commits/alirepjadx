package com.aliexpress.aer.legacy.channel;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;

/* renamed from: com.aliexpress.aer.legacy.channel.p */
/* loaded from: classes.dex */
public class C5644p extends AbstractC5629a {
    @Override // com.aliexpress.aer.legacy.channel.InterfaceC5643o
    /* renamed from: e */
    public String mo22661e() throws PackageManager.NameNotFoundException {
        Bundle bundle;
        Context contextM22642a = C5631c.m22640b().m22642a();
        String string = null;
        try {
            ApplicationInfo applicationInfo = contextM22642a.getPackageManager().getApplicationInfo(contextM22642a.getPackageName(), 128);
            if (applicationInfo != null && (bundle = applicationInfo.metaData) != null) {
                string = bundle.getString("CHANNEL");
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        C5632d.m22646e("MultiChannelApk", "channel: " + string, new Object[0]);
        return string;
    }
}
