package com.p125uc.webview.export.internal.p127uc.startup;

import android.os.SystemClock;
import android.util.Pair;
import com.p125uc.webview.export.internal.SDKFactory;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.uc.webview.export.internal.uc.startup.b */
/* loaded from: classes5.dex */
public final class C13233b {

    /* renamed from: a */
    private static ConcurrentHashMap<Integer, Pair<Long, Long>> f39395a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private static ConcurrentHashMap<Integer, String> f39396b = new ConcurrentHashMap<>();

    static {
        m47169a(534);
    }

    /* renamed from: a */
    public static void m47168a() {
        m47169a(1);
        m47170a(2, SystemClock.elapsedRealtime());
        long j11 = SDKFactory.f38993q;
        long j12 = SDKFactory.f38994r;
        if (f39395a.containsKey(539)) {
            return;
        }
        f39395a.put(539, new Pair<>(Long.valueOf(j11), Long.valueOf(j12)));
    }

    /* renamed from: b */
    public static void m47172b() {
        m47169a(272);
    }

    /* renamed from: c */
    public static Pair<Object, Object> m47173c() {
        return new Pair<>(f39395a, f39396b);
    }

    /* renamed from: d */
    public static long m47174d() {
        return System.currentTimeMillis();
    }

    /* renamed from: a */
    public static void m47169a(int i11) {
        if (f39395a.containsKey(Integer.valueOf(i11))) {
            return;
        }
        f39395a.put(Integer.valueOf(i11), new Pair<>(Long.valueOf(System.currentTimeMillis()), Long.valueOf(SystemClock.currentThreadTimeMillis())));
    }

    /* renamed from: a */
    public static void m47170a(int i11, long j11) {
        if (f39395a.containsKey(Integer.valueOf(i11))) {
            return;
        }
        m47171a(i11, String.valueOf(j11));
    }

    /* renamed from: a */
    public static void m47171a(int i11, String str) {
        if (f39396b.containsKey(Integer.valueOf(i11))) {
            return;
        }
        f39396b.put(Integer.valueOf(i11), str);
    }
}
