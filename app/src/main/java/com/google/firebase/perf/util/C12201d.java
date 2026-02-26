package com.google.firebase.perf.util;

import android.os.Bundle;
import w40.C22673a;

/* renamed from: com.google.firebase.perf.util.d */
/* loaded from: classes.dex */
public final class C12201d {

    /* renamed from: b */
    public static final C22673a f36702b = C22673a.m72213e();

    /* renamed from: a */
    public final Bundle f36703a;

    public C12201d() {
        this(new Bundle());
    }

    /* renamed from: a */
    public boolean m43872a(String str) {
        return str != null && this.f36703a.containsKey(str);
    }

    /* renamed from: b */
    public C12202e m43873b(String str) {
        if (!m43872a(str)) {
            return C12202e.m43877a();
        }
        try {
            return C12202e.m43878b((Boolean) this.f36703a.get(str));
        } catch (ClassCastException e11) {
            f36702b.m72215b("Metadata key %s contains type other than boolean: %s", str, e11.getMessage());
            return C12202e.m43877a();
        }
    }

    /* renamed from: c */
    public C12202e m43874c(String str) {
        if (!m43872a(str)) {
            return C12202e.m43877a();
        }
        Object obj = this.f36703a.get(str);
        if (obj == null) {
            return C12202e.m43877a();
        }
        if (obj instanceof Float) {
            return C12202e.m43879e(Double.valueOf(((Float) obj).doubleValue()));
        }
        if (obj instanceof Double) {
            return C12202e.m43879e((Double) obj);
        }
        f36702b.m72215b("Metadata key %s contains type other than double: %s", str);
        return C12202e.m43877a();
    }

    /* renamed from: d */
    public final C12202e m43875d(String str) {
        if (!m43872a(str)) {
            return C12202e.m43877a();
        }
        try {
            return C12202e.m43878b((Integer) this.f36703a.get(str));
        } catch (ClassCastException e11) {
            f36702b.m72215b("Metadata key %s contains type other than int: %s", str, e11.getMessage());
            return C12202e.m43877a();
        }
    }

    /* renamed from: e */
    public C12202e m43876e(String str) {
        return m43875d(str).m43881d() ? C12202e.m43879e(Long.valueOf(((Integer) r3.m43880c()).intValue())) : C12202e.m43877a();
    }

    public C12201d(Bundle bundle) {
        this.f36703a = (Bundle) bundle.clone();
    }
}
