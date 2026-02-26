package cf0;

import javax.crypto.Mac;
import javax.crypto.SecretKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: cf0.a */
/* loaded from: classes6.dex */
public final class C3678a {

    /* renamed from: a */
    public final InterfaceC3680c f12549a;

    public C3678a(InterfaceC3680c hmacFactory) {
        Intrinsics.checkNotNullParameter(hmacFactory, "hmacFactory");
        this.f12549a = hmacFactory;
    }

    /* renamed from: a */
    public final byte[] m15910a(SecretKey secretKey, byte[] info, byte[] bArr, int i11) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Intrinsics.checkNotNullParameter(info, "info");
        byte[] bArrDoFinal = this.f12549a.mo15911a(bArr).doFinal(secretKey.getEncoded());
        byte[] bArr2 = new byte[i11];
        Mac macMo15911a = this.f12549a.mo15911a(bArrDoFinal);
        byte[] bArrDoFinal2 = new byte[0];
        int i12 = 1;
        int length = 0;
        while (true) {
            macMo15911a.update(bArrDoFinal2);
            macMo15911a.update(info);
            macMo15911a.update((byte) i12);
            bArrDoFinal2 = macMo15911a.doFinal();
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal2, "hmac.doFinal()");
            if (bArrDoFinal2.length + length >= i11) {
                System.arraycopy(bArrDoFinal2, 0, bArr2, length, i11 - length);
                return bArr2;
            }
            System.arraycopy(bArrDoFinal2, 0, bArr2, length, bArrDoFinal2.length);
            length += bArrDoFinal2.length;
            i12++;
        }
    }
}
