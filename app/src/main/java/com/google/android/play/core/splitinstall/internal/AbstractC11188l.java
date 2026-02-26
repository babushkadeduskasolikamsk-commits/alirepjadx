package com.google.android.play.core.splitinstall.internal;

import android.os.Build;
import io.appmetrica.analytics.impl.C16177c9;

/* renamed from: com.google.android.play.core.splitinstall.internal.l */
/* loaded from: classes.dex */
public abstract class AbstractC11188l {
    /* renamed from: a */
    public static InterfaceC11184j m40487a() {
        switch (Build.VERSION.SDK_INT) {
            case 21:
                return new C11198q();
            case 22:
                return new C11200r();
            case 23:
                return new C11208v();
            case 24:
                return new C11210w();
            case 25:
                return new C11214y();
            case 26:
                return new C11168b0();
            case C16177c9.f47433J /* 27 */:
                if (Build.VERSION.PREVIEW_SDK_INT == 0) {
                    return new C11171c0();
                }
                break;
        }
        return new C11175e0();
    }
}
