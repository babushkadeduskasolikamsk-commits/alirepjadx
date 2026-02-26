package k30;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import x20.InterfaceC22878a;
import x20.InterfaceC22893p;

/* renamed from: k30.h */
/* loaded from: classes5.dex */
public final class C17662h implements InterfaceC22878a {

    /* renamed from: a */
    public final InterfaceC17666l f52462a;

    /* renamed from: b */
    public final InterfaceC22893p f52463b;

    /* renamed from: c */
    public final int f52464c;

    public C17662h(InterfaceC17666l interfaceC17666l, InterfaceC22893p interfaceC22893p, int i11) {
        this.f52462a = interfaceC17666l;
        this.f52463b = interfaceC22893p;
        this.f52464c = i11;
    }

    @Override // x20.InterfaceC22878a
    /* renamed from: a */
    public byte[] mo377a(byte[] bArr, byte[] bArr2) {
        byte[] bArrEncrypt = this.f52462a.encrypt(bArr);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return AbstractC17660f.m57549a(bArrEncrypt, this.f52463b.mo50825b(AbstractC17660f.m57549a(bArr2, bArrEncrypt, Arrays.copyOf(ByteBuffer.allocate(8).putLong(bArr2.length * 8).array(), 8))));
    }

    @Override // x20.InterfaceC22878a
    /* renamed from: b */
    public byte[] mo378b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i11 = this.f52464c;
        if (length < i11) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length - i11);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, bArr.length - this.f52464c, bArr.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        this.f52463b.mo50824a(bArrCopyOfRange2, AbstractC17660f.m57549a(bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(bArr2.length * 8).array(), 8)));
        return this.f52462a.mo57530a(bArrCopyOfRange);
    }
}
