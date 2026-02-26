package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.billinginterface.internal.ProductType;

/* renamed from: io.appmetrica.analytics.impl.j3 */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC16346j3 {

    /* renamed from: a */
    public static final /* synthetic */ int[] f47945a;

    static {
        int[] iArr = new int[ProductType.values().length];
        f47945a = iArr;
        try {
            iArr[ProductType.INAPP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f47945a[ProductType.SUBS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
