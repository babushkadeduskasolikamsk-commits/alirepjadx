package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import io.appmetrica.analytics.coreutils.internal.p305io.GZIPCompressor;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.v3 */
/* loaded from: classes6.dex */
public final class C16646v3 {

    /* renamed from: a */
    public final C16621u3 f48743a;

    /* renamed from: b */
    public final GZIPCompressor f48744b;

    public C16646v3() {
        this(new C16621u3(), new GZIPCompressor());
    }

    /* renamed from: a */
    public final byte[] m55486a(byte[] bArr) {
        try {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 16);
            C16621u3 c16621u3 = this.f48743a;
            byte[] bytes = "hBnBQbZrmjPXEWVJ".getBytes();
            c16621u3.getClass();
            AESEncrypter aESEncrypter = new AESEncrypter(AESEncrypter.DEFAULT_ALGORITHM, bytes, bArrCopyOfRange);
            if (bArr != null && bArr.length != 0) {
                return this.f48744b.uncompress(aESEncrypter.decrypt(bArr, 16, bArr.length - 16));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public C16646v3(C16621u3 c16621u3, GZIPCompressor gZIPCompressor) {
        this.f48743a = c16621u3;
        this.f48744b = gZIPCompressor;
    }
}
