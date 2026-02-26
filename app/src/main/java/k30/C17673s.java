package k30;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import x20.InterfaceC22878a;
import z20.C23313h;

/* renamed from: k30.s */
/* loaded from: classes5.dex */
public final class C17673s implements InterfaceC22878a {

    /* renamed from: a */
    public final C23313h f52491a;

    public C17673s(byte[] bArr) {
        this.f52491a = new C23313h(bArr);
    }

    @Override // x20.InterfaceC22878a
    /* renamed from: a */
    public byte[] mo377a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + 40);
        byte[] bArrM57574c = AbstractC17670p.m57574c(24);
        byteBufferAllocate.put(bArrM57574c);
        this.f52491a.mo73754b(byteBufferAllocate, bArrM57574c, bArr, bArr2);
        return byteBufferAllocate.array();
    }

    @Override // x20.InterfaceC22878a
    /* renamed from: b */
    public byte[] mo378b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 40) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 24);
        return this.f52491a.mo73753a(ByteBuffer.wrap(bArr, 24, bArr.length - 24), bArrCopyOf, bArr2);
    }
}
