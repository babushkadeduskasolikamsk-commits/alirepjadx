package com.google.android.gms.measurement.internal;

import android.text.TextUtils;

/* renamed from: com.google.android.gms.measurement.internal.y2 */
/* loaded from: classes.dex */
public final class C10748y2 {

    /* renamed from: a */
    public final zzjh f32473a;

    public C10748y2(zzjh zzjhVar) {
        this.f32473a = zzjhVar;
    }

    /* renamed from: c */
    public static C10748y2 m37694c(String str) {
        return new C10748y2((TextUtils.isEmpty(str) || str.length() > 1) ? zzjh.UNINITIALIZED : C10546l8.m37195j(str.charAt(0)));
    }

    /* renamed from: a */
    public final zzjh m37695a() {
        return this.f32473a;
    }

    /* renamed from: b */
    public final String m37696b() {
        return String.valueOf(C10546l8.m37196m(this.f32473a));
    }
}
