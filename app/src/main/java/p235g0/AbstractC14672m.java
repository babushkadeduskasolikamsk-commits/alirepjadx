package p235g0;

import android.webkit.ValueCallback;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: g0.m */
/* loaded from: classes3.dex */
public abstract class AbstractC14672m {

    /* renamed from: a */
    public static ConcurrentHashMap f43549a = new ConcurrentHashMap();

    /* renamed from: a */
    public static void m51742a(String str) {
        f43549a.remove(str);
    }

    /* renamed from: b */
    public static ValueCallback m51743b(String str) {
        return (ValueCallback) f43549a.get(str);
    }

    /* renamed from: c */
    public static void m51744c(String str, ValueCallback valueCallback) {
        f43549a.put(str, valueCallback);
    }
}
