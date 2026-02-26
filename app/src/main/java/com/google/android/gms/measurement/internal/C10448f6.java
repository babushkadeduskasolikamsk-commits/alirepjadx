package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.f6 */
/* loaded from: classes5.dex */
public final class C10448f6 {

    /* renamed from: a */
    public final String f31659a;

    /* renamed from: b */
    public final long f31660b;

    /* renamed from: c */
    public boolean f31661c;

    /* renamed from: d */
    public long f31662d;

    /* renamed from: e */
    public final /* synthetic */ C10496i6 f31663e;

    public C10448f6(C10496i6 c10496i6, String str, long j11) {
        Objects.requireNonNull(c10496i6);
        this.f31663e = c10496i6;
        AbstractC13910m.m49329f(str);
        this.f31659a = str;
        this.f31660b = j11;
    }

    /* renamed from: a */
    public final long m36933a() {
        if (!this.f31661c) {
            this.f31661c = true;
            C10496i6 c10496i6 = this.f31663e;
            this.f31662d = c10496i6.m37080p().getLong(this.f31659a, this.f31660b);
        }
        return this.f31662d;
    }

    /* renamed from: b */
    public final void m36934b(long j11) {
        SharedPreferences.Editor editorEdit = this.f31663e.m37080p().edit();
        editorEdit.putLong(this.f31659a, j11);
        editorEdit.apply();
        this.f31662d = j11;
    }
}
