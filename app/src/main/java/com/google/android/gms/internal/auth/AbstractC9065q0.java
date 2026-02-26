package com.google.android.gms.internal.auth;

import android.content.Context;
import android.os.StrictMode;
import android.support.v4.media.AbstractC0272a;
import androidx.collection.C1377a;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.auth.q0 */
/* loaded from: classes5.dex */
public abstract class AbstractC9065q0 implements InterfaceC9099x {

    /* renamed from: a */
    public static final Map f28703a = new C1377a();

    /* renamed from: b */
    public static AbstractC9065q0 m34489b(Context context, String str, Runnable runnable) {
        if (AbstractC9059p.m34474b()) {
            throw null;
        }
        synchronized (AbstractC9065q0.class) {
            AbstractC0272a.m854a(f28703a.get(null));
            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
            try {
                throw null;
            } finally {
            }
        }
    }

    /* renamed from: c */
    public static synchronized void m34490c() {
        Map map = f28703a;
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            throw null;
        }
        map.clear();
    }
}
