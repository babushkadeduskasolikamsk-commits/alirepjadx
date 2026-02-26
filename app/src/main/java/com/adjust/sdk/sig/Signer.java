package com.adjust.sdk.sig;

import android.content.Context;
import android.os.Build;
import java.util.Map;

/* loaded from: classes.dex */
public class Signer {

    /* renamed from: a */
    public boolean f13335a = false;

    /* renamed from: b */
    public C3961d f13336b;

    /* renamed from: c */
    public InterfaceC3958a f13337c;

    /* renamed from: d */
    public C3960c f13338d;

    public static String getVersion() {
        return "3.61.0";
    }

    /* renamed from: a */
    public final synchronized void m16580a() {
        if (this.f13335a) {
            return;
        }
        this.f13336b = new C3961d();
        this.f13338d = new C3960c(Build.VERSION.SDK_INT);
        this.f13337c = new NativeLibHelper();
        this.f13335a = true;
    }

    public synchronized void onResume() {
        m16580a();
        C3961d c3961d = this.f13336b;
        InterfaceC3958a interfaceC3958a = this.f13337c;
        c3961d.getClass();
        if (!C3961d.f13340a) {
            ((NativeLibHelper) interfaceC3958a).m16578a();
        }
    }

    public synchronized void sign(Context context, Map<String, String> map, String str, String str2) {
        m16580a();
        C3961d c3961d = this.f13336b;
        C3960c c3960c = this.f13338d;
        InterfaceC3958a interfaceC3958a = this.f13337c;
        c3961d.getClass();
        C3961d.m16584a(context, c3960c, interfaceC3958a, map, str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x017d A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:3:0x0001, B:5:0x000f, B:10:0x001b, B:12:0x0030, B:15:0x0041, B:17:0x006d, B:19:0x0079, B:21:0x0081, B:23:0x0089, B:25:0x0091, B:28:0x009b, B:29:0x0158, B:30:0x0160, B:32:0x017d, B:33:0x018a), top: B:38:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void sign(android.content.Context r10, java.util.Map<java.lang.String, java.lang.String> r11, java.util.Map<java.lang.String, java.lang.String> r12, java.util.Map<java.lang.String, java.lang.String> r13) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adjust.sdk.sig.Signer.sign(android.content.Context, java.util.Map, java.util.Map, java.util.Map):void");
    }
}
