package com.taobao.accs.utl;

import p009a5.AbstractC0115a;
import p424n5.C19388a;
import p424n5.C19389b;

/* loaded from: classes5.dex */
public class AppMonitorAdapter {
    public static void commitAlarmFail(String str, String str2, String str3, String str4, String str5) {
        C19388a c19388a = new C19388a();
        c19388a.f56880e = str;
        c19388a.f56881f = str2;
        c19388a.f56877b = str3;
        c19388a.f56878c = str4;
        c19388a.f56879d = str5;
        c19388a.f56876a = false;
        AbstractC0115a.m388b().mo390a(c19388a);
    }

    public static void commitAlarmSuccess(String str, String str2, String str3) {
        C19388a c19388a = new C19388a();
        c19388a.f56880e = str;
        c19388a.f56881f = str2;
        c19388a.f56877b = str3;
        c19388a.f56876a = true;
        AbstractC0115a.m388b().mo390a(c19388a);
    }

    public static void commitCount(String str, String str2, String str3, double d11) {
        C19389b c19389b = new C19389b();
        c19389b.f56884c = str;
        c19389b.f56885d = str2;
        c19389b.f56882a = str3;
        c19389b.f56883b = d11;
        AbstractC0115a.m388b().mo391b(c19389b);
    }
}
