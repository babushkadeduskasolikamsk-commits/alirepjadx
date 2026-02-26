package com.google.android.gms.measurement.internal;

import android.util.Log;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.r5 */
/* loaded from: classes5.dex */
public final class RunnableC10639r5 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f32099a;

    /* renamed from: b */
    public final /* synthetic */ String f32100b;

    /* renamed from: c */
    public final /* synthetic */ Object f32101c;

    /* renamed from: d */
    public final /* synthetic */ Object f32102d;

    /* renamed from: e */
    public final /* synthetic */ Object f32103e;

    /* renamed from: f */
    public final /* synthetic */ C10687u5 f32104f;

    public RunnableC10639r5(C10687u5 c10687u5, int i11, String str, Object obj, Object obj2, Object obj3) {
        this.f32099a = i11;
        this.f32100b = str;
        this.f32101c = obj;
        this.f32102d = obj2;
        this.f32103e = obj3;
        Objects.requireNonNull(c10687u5);
        this.f32104f = c10687u5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10687u5 c10687u5 = this.f32104f;
        C10496i6 c10496i6M36905x = c10687u5.f31753a.m36905x();
        if (!c10496i6M36905x.m37091k()) {
            Log.println(6, c10687u5.m37590z(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        if (c10687u5.m37576D() == 0) {
            C10433e7 c10433e7 = c10687u5.f31753a;
            if (c10433e7.m36904w().m37136B()) {
                c10433e7.mo36889c();
                c10687u5.m37577E('C');
            } else {
                c10433e7.mo36889c();
                c10687u5.m37577E('c');
            }
        }
        if (c10687u5.m37578F() < 0) {
            c10687u5.f31753a.m36904w().m37135A();
            c10687u5.m37579G(130000L);
        }
        int i11 = this.f32099a;
        char cM37576D = c10687u5.m37576D();
        long jM37578F = c10687u5.m37578F();
        String str = this.f32100b;
        Object obj = this.f32101c;
        Object obj2 = this.f32102d;
        Object obj3 = this.f32103e;
        char cCharAt = "01VDIWEA?".charAt(i11);
        String strM37572A = C10687u5.m37572A(true, str, obj, obj2, obj3);
        int length = String.valueOf(cCharAt).length();
        StringBuilder sb2 = new StringBuilder(length + 1 + String.valueOf(cM37576D).length() + String.valueOf(jM37578F).length() + 1 + strM37572A.length());
        sb2.append("2");
        sb2.append(cCharAt);
        sb2.append(cM37576D);
        sb2.append(jM37578F);
        sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        sb2.append(strM37572A);
        String string = sb2.toString();
        if (string.length() > 1024) {
            string = str.substring(0, 1024);
        }
        C10464g6 c10464g6 = c10496i6M36905x.f31788e;
        if (c10464g6 != null) {
            c10464g6.m36939a(string, 1L);
        }
    }
}
