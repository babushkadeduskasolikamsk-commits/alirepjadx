package com.airbnb.lottie;

import android.content.Context;
import java.io.File;
import p545r6.C20677b;
import p545r6.InterfaceC20676a;
import p617t6.C21773b;
import p617t6.C21777f;
import p617t6.C21778g;
import p617t6.InterfaceC21775d;
import p617t6.InterfaceC21776e;
import p669v6.C22413f;

/* renamed from: com.airbnb.lottie.d */
/* loaded from: classes3.dex */
public abstract class AbstractC3973d {

    /* renamed from: a */
    public static boolean f13420a = false;

    /* renamed from: b */
    public static boolean f13421b = false;

    /* renamed from: c */
    public static boolean f13422c = true;

    /* renamed from: d */
    public static boolean f13423d = true;

    /* renamed from: f */
    public static InterfaceC21776e f13425f;

    /* renamed from: g */
    public static InterfaceC21775d f13426g;

    /* renamed from: h */
    public static volatile C21778g f13427h;

    /* renamed from: i */
    public static volatile C21777f f13428i;

    /* renamed from: j */
    public static ThreadLocal f13429j;

    /* renamed from: e */
    public static AsyncUpdates f13424e = AsyncUpdates.AUTOMATIC;

    /* renamed from: k */
    public static InterfaceC20676a f13430k = new C20677b();

    /* renamed from: a */
    public static /* synthetic */ File m16672a(Context context) {
        return new File(context.getCacheDir(), "lottie_network_cache");
    }

    /* renamed from: b */
    public static void m16673b(String str) {
        if (f13421b) {
            m16678g().m71480a(str);
        }
    }

    /* renamed from: c */
    public static float m16674c(String str) {
        if (f13421b) {
            return m16678g().m71481b(str);
        }
        return 0.0f;
    }

    /* renamed from: d */
    public static AsyncUpdates m16675d() {
        return f13424e;
    }

    /* renamed from: e */
    public static boolean m16676e() {
        return f13423d;
    }

    /* renamed from: f */
    public static InterfaceC20676a m16677f() {
        return f13430k;
    }

    /* renamed from: g */
    public static C22413f m16678g() {
        C22413f c22413f = (C22413f) f13429j.get();
        if (c22413f != null) {
            return c22413f;
        }
        C22413f c22413f2 = new C22413f();
        f13429j.set(c22413f2);
        return c22413f2;
    }

    /* renamed from: h */
    public static boolean m16679h() {
        return f13421b;
    }

    /* renamed from: i */
    public static C21777f m16680i(Context context) {
        C21777f c21777f;
        if (!f13422c) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        C21777f c21777f2 = f13428i;
        if (c21777f2 != null) {
            return c21777f2;
        }
        synchronized (C21777f.class) {
            try {
                c21777f = f13428i;
                if (c21777f == null) {
                    InterfaceC21775d interfaceC21775d = f13426g;
                    if (interfaceC21775d == null) {
                        interfaceC21775d = new InterfaceC21775d() { // from class: com.airbnb.lottie.c
                            @Override // p617t6.InterfaceC21775d
                            /* renamed from: a */
                            public final File mo16671a() {
                                return AbstractC3973d.m16672a(applicationContext);
                            }
                        };
                    }
                    c21777f = new C21777f(interfaceC21775d);
                    f13428i = c21777f;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c21777f;
    }

    /* renamed from: j */
    public static C21778g m16681j(Context context) {
        C21778g c21778g;
        C21778g c21778g2 = f13427h;
        if (c21778g2 != null) {
            return c21778g2;
        }
        synchronized (C21778g.class) {
            try {
                c21778g = f13427h;
                if (c21778g == null) {
                    C21777f c21777fM16680i = m16680i(context);
                    InterfaceC21776e c21773b = f13425f;
                    if (c21773b == null) {
                        c21773b = new C21773b();
                    }
                    c21778g = new C21778g(c21777fM16680i, c21773b);
                    f13427h = c21778g;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c21778g;
    }
}
