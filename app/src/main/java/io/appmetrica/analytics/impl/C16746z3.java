package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* renamed from: io.appmetrica.analytics.impl.z3 */
/* loaded from: classes6.dex */
public final class C16746z3 extends AbstractC16196d3 {
    public C16746z3(int i11, @NonNull String str, @NonNull C16408lf c16408lf) {
        super(i11, str, c16408lf);
    }

    @VisibleForTesting
    /* renamed from: b */
    public final int m55610b() {
        return this.f47507a;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15756Km
    @Nullable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final byte[] mo53957a(@Nullable byte[] bArr) {
        if (bArr != null) {
            int length = bArr.length;
            int i11 = this.f47507a;
            if (length > i11) {
                byte[] bArr2 = new byte[i11];
                System.arraycopy(bArr, 0, bArr2, 0, i11);
                if (this.f47509c.f46585b) {
                    this.f47509c.m54081a(5, "\"%s\" %s exceeded limit of %d bytes", this.f47508b, bArr, Integer.valueOf(this.f47507a));
                }
                return bArr2;
            }
        }
        return bArr;
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: a */
    public final String m55608a() {
        return this.f47508b;
    }
}
