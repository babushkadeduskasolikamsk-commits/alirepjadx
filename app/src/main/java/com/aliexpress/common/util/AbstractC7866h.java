package com.aliexpress.common.util;

import android.content.Context;
import com.aliexpress.service.utils.AbstractC8190i;
import dk.C14059a;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.aliexpress.common.util.h */
/* loaded from: classes4.dex */
public abstract class AbstractC7866h {

    /* renamed from: a */
    public static Set f24013a = new HashSet(100);

    /* renamed from: b */
    public static boolean f24014b = false;

    /* renamed from: a */
    public static void m29451a(Context context) {
        try {
            C14059a.m49704b().m49715l("CACHE_RECENTLY_SEARCH");
        } catch (Exception e11) {
            AbstractC8190i.m30866d("RecentViewedUtil", e11, new Object[0]);
        }
    }

    /* renamed from: b */
    public static void m29452b(Context context) {
        try {
            C14059a.m49704b().m49715l("CACHE_RECENTLY_VIEWED");
        } catch (Exception e11) {
            AbstractC8190i.m30866d("RecentViewedUtil", e11, new Object[0]);
        }
    }
}
