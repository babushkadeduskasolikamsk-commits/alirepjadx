package com.google.android.gms.internal.measurement;

import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: com.google.android.gms.internal.measurement.i */
/* loaded from: classes5.dex */
public abstract /* synthetic */ class AbstractC9346i {
    /* renamed from: a */
    public static /* synthetic */ BigDecimal m35020a(BigDecimal bigDecimal) {
        return bigDecimal.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimal.stripTrailingZeros();
    }
}
