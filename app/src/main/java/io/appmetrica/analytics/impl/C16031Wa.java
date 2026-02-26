package io.appmetrica.analytics.impl;

import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.Wa */
/* loaded from: classes6.dex */
public final class C16031Wa extends JSONObject {
    public C16031Wa() {
    }

    /* renamed from: a */
    public final Long m54383a(String str) {
        try {
            return Long.valueOf(getLong(str));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    public final String m54384b(String str) {
        if (!has(str)) {
            return "";
        }
        try {
            return getString(str);
        } catch (Throwable unused) {
            return "";
        }
    }

    public C16031Wa(String str) {
        super(str);
    }
}
