package android.taobao.windvane.cache;

import p202f.C14319a;
import p235g0.AbstractC14670k;
import p235g0.AbstractC14671l;
import p418n.AbstractC19261b;

/* renamed from: android.taobao.windvane.cache.c */
/* loaded from: classes.dex */
public class C0290c {

    /* renamed from: a */
    public static C0290c f722a;

    /* renamed from: b */
    public static synchronized C0290c m922b() {
        try {
            if (f722a == null) {
                f722a = new C0290c();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f722a;
    }

    /* renamed from: a */
    public WVFileCache m923a(String str, String str2, int i11, boolean z11) {
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a("FileCacheFactory", "createFileCache: " + str + "/" + str2 + " capacity: " + i11 + " sdcard: " + z11);
        }
        if (str2 == null || i11 < 10) {
            if (AbstractC14671l.m51726h()) {
                AbstractC14671l.m51719a("FileCacheFactory", "createFileCache: url is null, or capacity is too small");
            }
            return null;
        }
        boolean z12 = z11 && AbstractC14670k.m51718a();
        String strM61824d = AbstractC19261b.m61824d(C14319a.f42267y, str, str2, z12);
        String strM61827g = AbstractC19261b.m61827g(C14319a.f42267y, str, str2);
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a("FileCacheFactory", "base dir: " + strM61824d);
        }
        WVFileCache wVFileCache = new WVFileCache(strM61824d, strM61827g, i11, z12);
        if (wVFileCache.m910i()) {
            return wVFileCache;
        }
        AbstractC14671l.m51739u("FileCacheFactory", "init FileCache failed");
        return null;
    }
}
