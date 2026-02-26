package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.h6 */
/* loaded from: classes5.dex */
public final class C10480h6 {

    /* renamed from: a */
    public final String f31747a;

    /* renamed from: b */
    public boolean f31748b;

    /* renamed from: c */
    public String f31749c;

    /* renamed from: d */
    public final /* synthetic */ C10496i6 f31750d;

    public C10480h6(C10496i6 c10496i6, String str, String str2) {
        Objects.requireNonNull(c10496i6);
        this.f31750d = c10496i6;
        AbstractC13910m.m49329f(str);
        this.f31747a = str;
    }

    /* renamed from: a */
    public final String m37057a() {
        if (!this.f31748b) {
            this.f31748b = true;
            C10496i6 c10496i6 = this.f31750d;
            this.f31749c = c10496i6.m37080p().getString(this.f31747a, null);
        }
        return this.f31749c;
    }

    /* renamed from: b */
    public final void m37058b(String str) {
        SharedPreferences.Editor editorEdit = this.f31750d.m37080p().edit();
        editorEdit.putString(this.f31747a, str);
        editorEdit.apply();
        this.f31749c = str;
    }
}
