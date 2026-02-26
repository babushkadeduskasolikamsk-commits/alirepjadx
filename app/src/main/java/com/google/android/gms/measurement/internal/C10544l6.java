package com.google.android.gms.measurement.internal;

import p00.C20000c;
import p00.C20001d;

/* renamed from: com.google.android.gms.measurement.internal.l6 */
/* loaded from: classes5.dex */
public final class C10544l6 {

    /* renamed from: a */
    public final C10433e7 f31901a;

    public C10544l6(C10472ge c10472ge) {
        this.f31901a = c10472ge.m37018f0();
    }

    /* renamed from: a */
    public final boolean m37187a() {
        try {
            C10433e7 c10433e7 = this.f31901a;
            C20000c c20000cM64268a = C20001d.m64268a(c10433e7.mo36890d());
            if (c20000cM64268a != null) {
                return c20000cM64268a.m64265e("com.android.vending", 128).versionCode >= 80837300;
            }
            c10433e7.mo36887a().m37588w().m37556a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e11) {
            this.f31901a.mo36887a().m37588w().m37557b("Failed to retrieve Play Store version for Install Referrer", e11);
            return false;
        }
    }
}
