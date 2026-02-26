package com.p125uc.webview.export.internal.utility;

import java.util.HashMap;
import java.util.Map;
import p315j$.util.DesugarCollections;

/* renamed from: com.uc.webview.export.internal.utility.i */
/* loaded from: classes5.dex */
public final class C13257i {

    /* renamed from: c */
    private static C13257i f39489c;

    /* renamed from: a */
    public Map<String, Object> f39490a;

    /* renamed from: b */
    private final int f39491b = 128;

    private C13257i() {
        this.f39490a = null;
        this.f39490a = DesugarCollections.synchronizedMap(new HashMap());
    }

    /* renamed from: a */
    public static C13257i m47307a() {
        if (f39489c == null) {
            synchronized (C13257i.class) {
                try {
                    if (f39489c == null) {
                        f39489c = new C13257i();
                    }
                } finally {
                }
            }
        }
        return f39489c;
    }

    /* renamed from: b */
    public final boolean m47310b(String str) {
        Boolean bool = (Boolean) m47308a(str);
        return bool != null && bool.booleanValue();
    }

    /* renamed from: c */
    public final int m47311c(String str) {
        Integer num = (Integer) m47308a(str);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* renamed from: a */
    public final boolean m47309a(String str, Object obj) {
        if (this.f39490a.size() >= 128) {
            return false;
        }
        this.f39490a.put(str, obj);
        return true;
    }

    /* renamed from: a */
    public final Object m47308a(String str) {
        if (this.f39490a.containsKey(str)) {
            return this.f39490a.get(str);
        }
        return null;
    }
}
