package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* renamed from: com.my.tracker.obfuscated.f */
/* loaded from: classes5.dex */
final class C12660f {

    /* renamed from: a */
    int f37982a = 1;

    /* renamed from: b */
    int f37983b = -1;

    /* renamed from: a */
    public void m46042a(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            this.f37982a = 1;
            this.f37983b = -1;
            return;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("level", -1);
        int intExtra2 = intentRegisterReceiver.getIntExtra("scale", -1);
        this.f37982a = intentRegisterReceiver.getIntExtra("status", 1);
        if (intExtra < 0 || intExtra2 <= 0) {
            this.f37983b = -1;
        } else {
            this.f37983b = (intExtra * 100) / intExtra2;
        }
    }

    /* renamed from: b */
    public void m46044b(Context context) {
    }

    /* renamed from: a */
    public void m46043a(C12696n0 c12696n0, Context context) {
        c12696n0.m46298f(this.f37982a);
        int i11 = this.f37983b;
        if (i11 >= 0) {
            c12696n0.m46294e(i11);
        }
    }
}
