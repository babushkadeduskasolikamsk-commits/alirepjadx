package p485p5;

import android.content.Context;
import anet.channel.util.ALog;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: p5.a */
/* loaded from: classes.dex */
public abstract class AbstractC20057a {

    /* renamed from: a */
    public static volatile Context f58814a;

    /* renamed from: b */
    public static volatile int f58815b;

    /* renamed from: c */
    public static volatile long f58816c;

    /* renamed from: d */
    public static InterfaceC20064h f58817d;

    /* renamed from: e */
    public static volatile double f58818e;

    /* renamed from: f */
    public static volatile double f58819f;

    /* renamed from: g */
    public static volatile String f58820g;

    /* renamed from: h */
    public static volatile String f58821h;

    /* renamed from: i */
    public static volatile String f58822i;

    /* renamed from: j */
    public static Map f58823j;

    /* renamed from: a */
    public static int m64354a() {
        if (f58815b > 0 && System.currentTimeMillis() - f58816c > 0) {
            f58816c = 0L;
            f58815b = 0;
        }
        return f58815b;
    }

    /* renamed from: b */
    public static synchronized Map m64355b() {
        if (f58823j == null) {
            return Collections.EMPTY_MAP;
        }
        return new HashMap(f58823j);
    }

    /* renamed from: c */
    public static InterfaceC20064h m64356c() {
        return f58817d;
    }

    /* renamed from: d */
    public static void m64357d(String str, String str2, String str3) {
        f58821h = str;
        f58822i = str2;
        f58820g = str3;
    }

    /* renamed from: e */
    public static void m64358e(Context context) {
        f58814a = context;
    }

    /* renamed from: f */
    public static void m64359f(InterfaceC20064h interfaceC20064h) {
        f58817d = interfaceC20064h;
    }

    /* renamed from: g */
    public static void m64360g(int i11, int i12) {
        ALog.m14360f("awcn.AmdcRuntimeInfo", "set amdc limit", null, "level", Integer.valueOf(i11), "time", Integer.valueOf(i12));
        if (i11 < 0 || i11 > 3) {
            return;
        }
        f58815b = i11;
        f58816c = System.currentTimeMillis() + (i12 * 1000);
    }
}
