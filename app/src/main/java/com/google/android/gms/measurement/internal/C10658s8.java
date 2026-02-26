package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzdd;
import d00.AbstractC13910m;

/* renamed from: com.google.android.gms.measurement.internal.s8 */
/* loaded from: classes.dex */
public final class C10658s8 {

    /* renamed from: a */
    public final Context f32150a;

    /* renamed from: b */
    public Boolean f32151b;

    /* renamed from: c */
    public long f32152c;

    /* renamed from: d */
    public zzdd f32153d;

    /* renamed from: e */
    public boolean f32154e;

    /* renamed from: f */
    public final Long f32155f;

    /* renamed from: g */
    public String f32156g;

    public C10658s8(Context context, zzdd zzddVar, Long l11) {
        this.f32154e = true;
        AbstractC13910m.m49335l(context);
        Context applicationContext = context.getApplicationContext();
        AbstractC13910m.m49335l(applicationContext);
        this.f32150a = applicationContext;
        this.f32155f = l11;
        if (zzddVar != null) {
            this.f32153d = zzddVar;
            this.f32154e = zzddVar.f29496c;
            this.f32152c = zzddVar.f29495b;
            this.f32156g = zzddVar.f29498e;
            Bundle bundle = zzddVar.f29497d;
            if (bundle != null) {
                this.f32151b = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
