package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.d6 */
/* loaded from: classes.dex */
public final class C10416d6 {

    /* renamed from: a */
    public final String f31551a;

    /* renamed from: b */
    public final boolean f31552b;

    /* renamed from: c */
    public boolean f31553c;

    /* renamed from: d */
    public boolean f31554d;

    /* renamed from: e */
    public final /* synthetic */ C10496i6 f31555e;

    public C10416d6(C10496i6 c10496i6, String str, boolean z11) {
        Objects.requireNonNull(c10496i6);
        this.f31555e = c10496i6;
        AbstractC13910m.m49329f(str);
        this.f31551a = str;
        this.f31552b = z11;
    }

    /* renamed from: a */
    public final boolean m36853a() {
        if (!this.f31553c) {
            this.f31553c = true;
            C10496i6 c10496i6 = this.f31555e;
            this.f31554d = c10496i6.m37080p().getBoolean(this.f31551a, this.f31552b);
        }
        return this.f31554d;
    }

    /* renamed from: b */
    public final void m36854b(boolean z11) {
        SharedPreferences.Editor editorEdit = this.f31555e.m37080p().edit();
        editorEdit.putBoolean(this.f31551a, z11);
        editorEdit.apply();
        this.f31554d = z11;
    }
}
