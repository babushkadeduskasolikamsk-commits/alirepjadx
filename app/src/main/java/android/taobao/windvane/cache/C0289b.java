package android.taobao.windvane.cache;

import android.support.v4.media.AbstractC0272a;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p235g0.AbstractC14671l;

/* renamed from: android.taobao.windvane.cache.b */
/* loaded from: classes3.dex */
public class C0289b {

    /* renamed from: b */
    public static C0289b f720b;

    /* renamed from: a */
    public List f721a = new ArrayList();

    /* renamed from: b */
    public static C0289b m920b() {
        if (f720b == null) {
            synchronized (C0289b.class) {
                try {
                    if (f720b == null) {
                        f720b = new C0289b();
                    }
                } finally {
                }
            }
        }
        return f720b;
    }

    /* renamed from: a */
    public InputStream m921a(String str, String[] strArr, Map map, Map map2) {
        List list = this.f721a;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC0272a.m854a(it.next());
                try {
                    throw null;
                } catch (Throwable unused) {
                }
            }
        }
        AbstractC14671l.m51719a("WVCustomCacheManager", "custom cache not hit " + str);
        return null;
    }
}
