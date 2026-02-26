package com.google.android.play.core.appupdate;

import android.app.PendingIntent;
import java.util.Map;

/* renamed from: com.google.android.play.core.appupdate.a */
/* loaded from: classes5.dex */
public class C11124a {

    /* renamed from: a */
    public final String f34764a;

    /* renamed from: b */
    public final int f34765b;

    /* renamed from: c */
    public final int f34766c;

    /* renamed from: d */
    public final int f34767d;

    /* renamed from: e */
    public final Integer f34768e;

    /* renamed from: f */
    public final int f34769f;

    /* renamed from: g */
    public final long f34770g;

    /* renamed from: h */
    public final long f34771h;

    /* renamed from: i */
    public final long f34772i;

    /* renamed from: j */
    public final long f34773j;

    /* renamed from: k */
    public final PendingIntent f34774k;

    /* renamed from: l */
    public final PendingIntent f34775l;

    /* renamed from: m */
    public final PendingIntent f34776m;

    /* renamed from: n */
    public final PendingIntent f34777n;

    /* renamed from: o */
    public final Map f34778o;

    /* renamed from: p */
    public boolean f34779p = false;

    public C11124a(String str, int i11, int i12, int i13, Integer num, int i14, long j11, long j12, long j13, long j14, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4, Map map) {
        this.f34764a = str;
        this.f34765b = i11;
        this.f34766c = i12;
        this.f34767d = i13;
        this.f34768e = num;
        this.f34769f = i14;
        this.f34770g = j11;
        this.f34771h = j12;
        this.f34772i = j13;
        this.f34773j = j14;
        this.f34774k = pendingIntent;
        this.f34775l = pendingIntent2;
        this.f34776m = pendingIntent3;
        this.f34777n = pendingIntent4;
        this.f34778o = map;
    }

    /* renamed from: d */
    public static C11124a m40384d(String str, int i11, int i12, int i13, Integer num, int i14, long j11, long j12, long j13, long j14, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4, Map map) {
        return new C11124a(str, i11, i12, i13, num, i14, j11, j12, j13, j14, pendingIntent, pendingIntent2, pendingIntent3, pendingIntent4, map);
    }

    /* renamed from: a */
    public boolean m40385a(AbstractC11129d abstractC11129d) {
        return m40387c(abstractC11129d) != null;
    }

    /* renamed from: b */
    public int m40386b() {
        return this.f34766c;
    }

    /* renamed from: c */
    public final PendingIntent m40387c(AbstractC11129d abstractC11129d) {
        if (abstractC11129d.mo40397b() == 0) {
            PendingIntent pendingIntent = this.f34775l;
            if (pendingIntent != null) {
                return pendingIntent;
            }
            if (m40390g(abstractC11129d)) {
                return this.f34777n;
            }
            return null;
        }
        if (abstractC11129d.mo40397b() == 1) {
            PendingIntent pendingIntent2 = this.f34774k;
            if (pendingIntent2 != null) {
                return pendingIntent2;
            }
            if (m40390g(abstractC11129d)) {
                return this.f34776m;
            }
        }
        return null;
    }

    /* renamed from: e */
    public final void m40388e() {
        this.f34779p = true;
    }

    /* renamed from: f */
    public final boolean m40389f() {
        return this.f34779p;
    }

    /* renamed from: g */
    public final boolean m40390g(AbstractC11129d abstractC11129d) {
        return abstractC11129d.mo40396a() && this.f34772i <= this.f34773j;
    }
}
