package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: io.appmetrica.analytics.impl.lf */
/* loaded from: classes6.dex */
public final class C16408lf extends AbstractC15817Nb {

    /* renamed from: d */
    public static final int[] f48100d = {3, 6, 4};

    /* renamed from: e */
    public static final C16408lf f48101e = new C16408lf("");

    public C16408lf(@Nullable String str) {
        super(str);
    }

    /* renamed from: c */
    public static C16408lf m55088c() {
        return f48101e;
    }

    /* renamed from: a */
    public final void m55090a(C16177c9 c16177c9, String str) {
        String string;
        int[] iArr = f48100d;
        for (int i11 = 0; i11 < 3; i11++) {
            if (c16177c9.f47454c == iArr[i11]) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(": ");
                if (c16177c9.f47454c == 3 && TextUtils.isEmpty(c16177c9.f47455d)) {
                    string = "Native crash of app";
                } else if (c16177c9.f47454c == 4) {
                    StringBuilder sb3 = new StringBuilder(c16177c9.f47455d);
                    byte[] bArr = c16177c9.f47456e;
                    if (bArr != null) {
                        String str2 = new String(bArr);
                        if (!TextUtils.isEmpty(str2)) {
                            sb3.append(" with value ");
                            sb3.append(str2);
                        }
                    }
                    string = sb3.toString();
                } else {
                    string = c16177c9.f47455d;
                }
                sb2.append(string);
                m54080a(4, sb2.toString());
                return;
            }
        }
    }

    public C16408lf() {
        this("");
    }

    /* renamed from: a */
    public final void m55091a(@NonNull C16227e9 c16227e9, String str) {
        for (C16177c9 c16177c9 : c16227e9.f47602c) {
            if (c16177c9 != null) {
                m55090a(c16177c9, str);
            }
        }
    }

    /* renamed from: a */
    public final void m55089a(C15954T5 c15954t5, String str) {
        if (AbstractC16577s9.f48547d.contains(EnumC15935Sa.m54226a(c15954t5.f46870d))) {
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append(": ");
            sb2.append(c15954t5.getName());
            if (AbstractC16577s9.f48548e.contains(EnumC15935Sa.m54226a(c15954t5.f46870d)) && !TextUtils.isEmpty(c15954t5.getValue())) {
                sb2.append(" with value ");
                sb2.append(c15954t5.getValue());
            }
            m54080a(4, sb2.toString());
        }
    }
}
