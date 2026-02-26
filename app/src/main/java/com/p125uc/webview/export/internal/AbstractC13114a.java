package com.p125uc.webview.export.internal;

import android.os.Handler;
import android.os.Looper;
import com.p125uc.webview.export.internal.interfaces.IWebView;
import java.util.LinkedHashSet;

/* renamed from: com.uc.webview.export.internal.a */
/* loaded from: classes5.dex */
public abstract class AbstractC13114a {

    /* renamed from: a */
    public static LinkedHashSet<IWebView> f39006a = new LinkedHashSet<>();

    /* renamed from: b */
    public static int f39007b = -1;

    /* renamed from: c */
    public static int f39008c = -1;

    /* renamed from: d */
    public static int f39009d = -1;

    /* renamed from: e */
    public static Handler f39010e = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public void mo46963a(int i11, int i12) {
    }

    /* renamed from: a */
    public abstract void mo46964a(IWebView iWebView, int i11);

    /* renamed from: b */
    public abstract void mo46965b(IWebView iWebView);

    /* renamed from: a */
    public static void m46962a(IWebView iWebView) {
        f39006a.add(iWebView);
    }
}
