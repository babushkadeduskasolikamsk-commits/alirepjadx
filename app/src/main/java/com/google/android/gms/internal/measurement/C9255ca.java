package com.google.android.gms.internal.measurement;

import android.support.v4.media.AbstractC0272a;
import java.util.Collections;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.ca */
/* loaded from: classes5.dex */
public final class C9255ca {

    /* renamed from: b */
    public static volatile C9255ca f28964b;

    /* renamed from: c */
    public static final C9255ca f28965c = new C9255ca(true);

    /* renamed from: a */
    public final Map f28966a = Collections.EMPTY_MAP;

    public C9255ca(boolean z11) {
    }

    /* renamed from: a */
    public static C9255ca m34830a() {
        C9255ca c9255ca = f28964b;
        if (c9255ca != null) {
            return c9255ca;
        }
        synchronized (C9255ca.class) {
            try {
                C9255ca c9255ca2 = f28964b;
                if (c9255ca2 != null) {
                    return c9255ca2;
                }
                C9544tb c9544tb = C9544tb.f29327c;
                C9255ca c9255caM35060a = AbstractC9373ja.m35060a(C9255ca.class);
                f28964b = c9255caM35060a;
                return c9255caM35060a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public final AbstractC9441na m34831b(InterfaceC9408lb interfaceC9408lb, int i11) {
        AbstractC0272a.m854a(this.f28966a.get(new C9238ba(interfaceC9408lb, i11)));
        return null;
    }
}
