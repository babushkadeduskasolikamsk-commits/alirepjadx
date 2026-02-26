package com.yandex.pay.button;

import com.yandex.pay.YPayButtonColorScheme;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.yandex.pay.button.e */
/* loaded from: classes4.dex */
public abstract class AbstractC13450e {

    /* renamed from: com.yandex.pay.button.e$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f40158a;

        static {
            int[] iArr = new int[YPayButtonColorScheme.values().length];
            try {
                iArr[YPayButtonColorScheme.SYSTEM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[YPayButtonColorScheme.LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[YPayButtonColorScheme.DARK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f40158a = iArr;
        }
    }

    /* renamed from: a */
    public static final com.yandex.pay.wigets.button.properties.YPayButtonColorScheme m47962a(YPayButtonColorScheme yPayButtonColorScheme) {
        Intrinsics.checkNotNullParameter(yPayButtonColorScheme, "<this>");
        int i11 = a.f40158a[yPayButtonColorScheme.ordinal()];
        if (i11 == 1) {
            return com.yandex.pay.wigets.button.properties.YPayButtonColorScheme.SYSTEM;
        }
        if (i11 == 2) {
            return com.yandex.pay.wigets.button.properties.YPayButtonColorScheme.LIGHT;
        }
        if (i11 == 3) {
            return com.yandex.pay.wigets.button.properties.YPayButtonColorScheme.DARK;
        }
        throw new NoWhenBranchMatchedException();
    }
}
