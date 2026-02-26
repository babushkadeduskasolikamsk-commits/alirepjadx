package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import t30.C21734g;

/* renamed from: com.google.firebase.crashlytics.internal.common.e */
/* loaded from: classes.dex */
public class C11991e {

    /* renamed from: a */
    public final Float f36223a;

    /* renamed from: b */
    public final boolean f36224b;

    public C11991e(Float f11, boolean z11) {
        this.f36224b = z11;
        this.f36223a = f11;
    }

    /* renamed from: a */
    public static C11991e m43183a(Context context) {
        boolean zM43185e = false;
        Float fM43184d = null;
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                zM43185e = m43185e(intentRegisterReceiver);
                fM43184d = m43184d(intentRegisterReceiver);
            }
        } catch (IllegalStateException e11) {
            C21734g.m69545f().m69550e("An error occurred getting battery state.", e11);
        }
        return new C11991e(fM43184d, zM43185e);
    }

    /* renamed from: d */
    public static Float m43184d(Intent intent) {
        int intExtra = intent.getIntExtra("level", -1);
        int intExtra2 = intent.getIntExtra("scale", -1);
        if (intExtra == -1 || intExtra2 == -1) {
            return null;
        }
        return Float.valueOf(intExtra / intExtra2);
    }

    /* renamed from: e */
    public static boolean m43185e(Intent intent) {
        int intExtra = intent.getIntExtra("status", -1);
        if (intExtra == -1) {
            return false;
        }
        return intExtra == 2 || intExtra == 5;
    }

    /* renamed from: b */
    public Float m43186b() {
        return this.f36223a;
    }

    /* renamed from: c */
    public int m43187c() {
        Float f11;
        if (!this.f36224b || (f11 = this.f36223a) == null) {
            return 1;
        }
        return ((double) f11.floatValue()) < 0.99d ? 2 : 3;
    }
}
