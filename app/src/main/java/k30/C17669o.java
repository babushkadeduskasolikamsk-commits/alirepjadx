package k30;

import i30.InterfaceC15302a;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import x20.InterfaceC22893p;

/* renamed from: k30.o */
/* loaded from: classes5.dex */
public class C17669o implements InterfaceC22893p {

    /* renamed from: a */
    public final InterfaceC15302a f52486a;

    /* renamed from: b */
    public final int f52487b;

    public C17669o(InterfaceC15302a interfaceC15302a, int i11) throws InvalidAlgorithmParameterException {
        this.f52486a = interfaceC15302a;
        this.f52487b = i11;
        if (i11 < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        interfaceC15302a.mo53271a(new byte[0], i11);
    }

    @Override // x20.InterfaceC22893p
    /* renamed from: a */
    public void mo50824a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!AbstractC17660f.m57550b(mo50825b(bArr2), bArr)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    @Override // x20.InterfaceC22893p
    /* renamed from: b */
    public byte[] mo50825b(byte[] bArr) {
        return this.f52486a.mo53271a(bArr, this.f52487b);
    }
}
