package k30;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import x20.InterfaceC22878a;
import z20.C23307b;

/* renamed from: k30.c */
/* loaded from: classes.dex */
public final class C17657c implements InterfaceC22878a {

    /* renamed from: b */
    public static final TinkFipsUtil.AlgorithmFipsCompatibility f52436b = TinkFipsUtil.AlgorithmFipsCompatibility.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* renamed from: a */
    public final C23307b f52437a;

    public C17657c(byte[] bArr) throws GeneralSecurityException {
        if (!f52436b.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f52437a = new C23307b(bArr, true);
    }

    @Override // x20.InterfaceC22878a
    /* renamed from: a */
    public byte[] mo377a(byte[] bArr, byte[] bArr2) {
        return this.f52437a.m73745b(AbstractC17670p.m57574c(12), bArr, bArr2);
    }

    @Override // x20.InterfaceC22878a
    /* renamed from: b */
    public byte[] mo378b(byte[] bArr, byte[] bArr2) {
        return this.f52437a.m73744a(Arrays.copyOf(bArr, 12), bArr, bArr2);
    }
}
