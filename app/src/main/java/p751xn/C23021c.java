package p751xn;

import android.os.Build;
import b40.AbstractC3287a;
import kotlin.jvm.internal.Intrinsics;
import p787yn.C23250g;
import q40.C20364a;

/* renamed from: xn.c */
/* loaded from: classes4.dex */
public final class C23021c {

    /* renamed from: a */
    public final C23250g f68329a;

    public C23021c(String componentName) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        this.f68329a = new C23250g(componentName);
    }

    /* renamed from: a */
    public final void m72911a(String str, String str2) {
        AbstractC3287a.m14929a(C20364a.f59966a).m68742d(str + " : " + str2);
    }

    /* renamed from: b */
    public final String m72912b(C23023e c23023e) {
        String str;
        if (c23023e == null) {
            return "request is null";
        }
        String str2 = "isForMainFrame: " + c23023e.m72924c();
        if (Build.VERSION.SDK_INT >= 24) {
            str = "isRedirect: " + c23023e.m72925d();
        } else {
            str = "";
        }
        String str3 = " original " + c23023e.m72922a();
        return c23023e.m72923b() + " " + str3 + " " + str2 + " " + str;
    }

    /* renamed from: c */
    public final void m72913c(String str, String str2) {
        this.f68329a.m73613j(str, str2);
        m72911a("onPageFinished", str2 + " original: " + str);
    }

    /* renamed from: d */
    public final void m72914d(String str) {
        m72911a("onPageStarted", str);
    }

    /* renamed from: e */
    public final void m72915e(String str, int i11, String str2) {
        m72911a("onReceivedError", str2 + " => " + i11);
        this.f68329a.m73611f(str, str2, Integer.valueOf(i11));
    }

    /* renamed from: f */
    public final void m72916f(C23023e c23023e, Integer num) {
        m72911a("onReceivedError", (c23023e != null ? c23023e.m72923b() : null) + " => " + num);
        this.f68329a.m73612g(c23023e != null ? c23023e.m72922a() : null, c23023e != null ? Boolean.valueOf(c23023e.m72924c()) : null, c23023e != null ? c23023e.m72923b() : null, num);
    }

    /* renamed from: g */
    public final void m72917g(C23023e c23023e, String str) {
        m72911a("onReceivedHttpError", (c23023e != null ? c23023e.m72923b() : null) + " => " + str);
        this.f68329a.m73614l(c23023e != null ? c23023e.m72922a() : null, c23023e != null ? Boolean.valueOf(c23023e.m72924c()) : null, c23023e != null ? c23023e.m72923b() : null, str);
    }

    /* renamed from: h */
    public final void m72918h(C23023e c23023e) {
        m72911a("shouldInterceptRequest", m72912b(c23023e));
        this.f68329a.m73615n(c23023e != null ? Boolean.valueOf(c23023e.m72924c()) : null, c23023e != null ? c23023e.m72923b() : null);
    }

    /* renamed from: i */
    public final void m72919i(String str, String str2) {
        m72911a("shouldOverrideUrlLoading", "original " + str + " " + str2);
    }

    /* renamed from: j */
    public final void m72920j(C23023e c23023e) {
        m72911a("shouldOverrideUrlLoading", m72912b(c23023e));
    }
}
