package com.p125uc.webview.export.internal.setup;

import android.util.Pair;
import com.p125uc.webview.export.cyclone.UCLoader;
import com.p125uc.webview.export.internal.p127uc.startup.C13233b;
import com.p125uc.webview.export.internal.utility.Log;
import java.io.File;

/* renamed from: com.uc.webview.export.internal.setup.m */
/* loaded from: classes5.dex */
public class C13214m extends AbstractRunnableC13147a {

    /* renamed from: c */
    ClassLoader f39325c = null;

    /* renamed from: d */
    private String f39326d;

    /* renamed from: e */
    private String f39327e;

    /* renamed from: f */
    private String f39328f;

    public C13214m(String str, String str2, String str3) {
        this.f39326d = null;
        this.f39327e = null;
        this.f39328f = null;
        this.f39093a = "LoadDexJob";
        this.f39094b = new Pair<>(257, 258);
        this.f39326d = str;
        this.f39327e = str2;
        this.f39328f = str3;
        Log.m47245i(this.f39093a, "<init> dexPath:" + this.f39326d + ", odexPath:" + this.f39327e + ", soDir:" + this.f39328f);
    }

    @Override // com.p125uc.webview.export.internal.setup.AbstractRunnableC13147a
    /* renamed from: a */
    public final void mo47001a() {
        ClassLoader classLoader = C13214m.class.getClassLoader();
        String absolutePath = new File(this.f39326d).getAbsolutePath();
        C13233b.m47169a(26);
        this.f39325c = new UCLoader(absolutePath, this.f39327e, this.f39328f, classLoader);
        C13233b.m47169a(27);
    }
}
