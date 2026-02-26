package com.aliexpress.aer.webview.domain.usecase;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.webview.domain.usecase.h */
/* loaded from: classes4.dex */
public final class C7551h {

    /* renamed from: b */
    public static final a f23419b = new a(null);

    /* renamed from: a */
    public final Context f23420a;

    /* renamed from: com.aliexpress.aer.webview.domain.usecase.h$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7551h(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f23420a = context;
    }

    /* renamed from: a */
    public final String m28600a(int i11) {
        switch (i11) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return "2G";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return "3G";
            case 13:
            case 18:
            case 19:
                return "4G";
            case 20:
                return "5G";
            default:
                return "";
        }
    }

    /* renamed from: b */
    public final String m28601b(ConnectivityManager connectivityManager) {
        NetworkCapabilities networkCapabilities;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        return (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) ? "" : networkCapabilities.hasTransport(1) ? "wifi" : networkCapabilities.hasTransport(3) ? "ethernet" : networkCapabilities.hasTransport(0) ? "cellular" : "";
    }

    /* renamed from: c */
    public final String m28602c(ConnectivityManager connectivityManager) {
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return "";
        }
        int type = activeNetworkInfo.getType();
        return type != 1 ? type != 9 ? m28600a(activeNetworkInfo.getSubtype()) : "ethernet" : "wifi";
    }

    /* renamed from: d */
    public final String m28603d() {
        Object systemService = this.f23420a.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        return Build.VERSION.SDK_INT >= 23 ? m28601b(connectivityManager) : m28602c(connectivityManager);
    }

    public /* synthetic */ C7551h(Context context, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? AbstractC8160a.m30717b() : context);
    }
}
