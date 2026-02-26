package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.T9 */
/* loaded from: classes6.dex */
public final class C15958T9 {

    /* renamed from: c */
    public static volatile C15958T9 f46884c;

    /* renamed from: a */
    public final Context f46885a;

    /* renamed from: b */
    public final HashMap f46886b = new HashMap();

    public C15958T9(Context context) {
        this.f46885a = context;
    }

    /* renamed from: a */
    public static C15958T9 m54285a(Context context) {
        if (f46884c == null) {
            synchronized (C15958T9.class) {
                try {
                    if (f46884c == null) {
                        f46884c = new C15958T9(context);
                    }
                } finally {
                }
            }
        }
        return f46884c;
    }

    /* renamed from: a */
    public final C16602t9 m54286a(String str) {
        if (!this.f46886b.containsKey(str)) {
            synchronized (this) {
                try {
                    if (!this.f46886b.containsKey(str)) {
                        this.f46886b.put(str, new C16602t9(this.f46885a, str));
                    }
                } finally {
                }
            }
        }
        return (C16602t9) this.f46886b.get(str);
    }
}
