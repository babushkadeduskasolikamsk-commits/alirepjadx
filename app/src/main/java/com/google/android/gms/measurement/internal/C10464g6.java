package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import d00.AbstractC13910m;
import kotlin.jvm.internal.LongCompanionObject;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.g6 */
/* loaded from: classes.dex */
public final class C10464g6 {

    /* renamed from: a */
    public final String f31685a;

    /* renamed from: b */
    public final String f31686b;

    /* renamed from: c */
    public final String f31687c;

    /* renamed from: d */
    public final long f31688d;

    /* renamed from: e */
    public final /* synthetic */ C10496i6 f31689e;

    public /* synthetic */ C10464g6(C10496i6 c10496i6, String str, long j11, byte[] bArr) {
        Objects.requireNonNull(c10496i6);
        this.f31689e = c10496i6;
        AbstractC13910m.m49329f("health_monitor");
        AbstractC13910m.m49324a(j11 > 0);
        this.f31685a = "health_monitor:start";
        this.f31686b = "health_monitor:count";
        this.f31687c = "health_monitor:value";
        this.f31688d = j11;
    }

    /* renamed from: a */
    public final void m36939a(String str, long j11) {
        C10496i6 c10496i6 = this.f31689e;
        c10496i6.mo36698h();
        if (m36942d() == 0) {
            m36941c();
        }
        if (str == null) {
            str = "";
        }
        SharedPreferences sharedPreferencesM37080p = c10496i6.m37080p();
        String str2 = this.f31686b;
        long j12 = sharedPreferencesM37080p.getLong(str2, 0L);
        if (j12 <= 0) {
            SharedPreferences.Editor editorEdit = c10496i6.m37080p().edit();
            editorEdit.putString(this.f31687c, str);
            editorEdit.putLong(str2, 1L);
            editorEdit.apply();
            return;
        }
        long jNextLong = c10496i6.f31753a.m36874C().m37442q0().nextLong() & LongCompanionObject.MAX_VALUE;
        long j13 = j12 + 1;
        long j14 = LongCompanionObject.MAX_VALUE / j13;
        SharedPreferences.Editor editorEdit2 = c10496i6.m37080p().edit();
        if (jNextLong < j14) {
            editorEdit2.putString(this.f31687c, str);
        }
        editorEdit2.putLong(str2, j13);
        editorEdit2.apply();
    }

    /* renamed from: b */
    public final Pair m36940b() {
        long jAbs;
        C10496i6 c10496i6 = this.f31689e;
        c10496i6.mo36698h();
        c10496i6.mo36698h();
        long jM36942d = m36942d();
        if (jM36942d == 0) {
            m36941c();
            jAbs = 0;
        } else {
            jAbs = Math.abs(jM36942d - c10496i6.f31753a.mo36891e().currentTimeMillis());
        }
        long j11 = this.f31688d;
        if (jAbs < j11) {
            return null;
        }
        if (jAbs > j11 + j11) {
            m36941c();
            return null;
        }
        String string = c10496i6.m37080p().getString(this.f31687c, null);
        long j12 = c10496i6.m37080p().getLong(this.f31686b, 0L);
        m36941c();
        return (string == null || j12 <= 0) ? C10496i6.f31785A : new Pair(string, Long.valueOf(j12));
    }

    /* renamed from: c */
    public final void m36941c() {
        C10496i6 c10496i6 = this.f31689e;
        c10496i6.mo36698h();
        long jCurrentTimeMillis = c10496i6.f31753a.mo36891e().currentTimeMillis();
        SharedPreferences.Editor editorEdit = c10496i6.m37080p().edit();
        editorEdit.remove(this.f31686b);
        editorEdit.remove(this.f31687c);
        editorEdit.putLong(this.f31685a, jCurrentTimeMillis);
        editorEdit.apply();
    }

    /* renamed from: d */
    public final long m36942d() {
        return this.f31689e.m37080p().getLong(this.f31685a, 0L);
    }
}
