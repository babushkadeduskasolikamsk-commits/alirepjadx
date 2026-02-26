package k30;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import x20.InterfaceC22878a;
import z20.C23310e;

/* renamed from: k30.g */
/* loaded from: classes5.dex */
public final class C17661g implements InterfaceC22878a {

    /* renamed from: a */
    public final C23310e f52461a;

    public C17661g(byte[] bArr) {
        this.f52461a = new C23310e(bArr);
    }

    @Override // x20.InterfaceC22878a
    /* renamed from: a */
    public byte[] mo377a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + 28);
        byte[] bArrM57574c = AbstractC17670p.m57574c(12);
        byteBufferAllocate.put(bArrM57574c);
        this.f52461a.mo73754b(byteBufferAllocate, bArrM57574c, bArr, bArr2);
        return byteBufferAllocate.array();
    }

    @Override // x20.InterfaceC22878a
    /* renamed from: b */
    public byte[] mo378b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 12);
        return this.f52461a.mo73753a(ByteBuffer.wrap(bArr, 12, bArr.length - 12), bArrCopyOf, bArr2);
    }
}
