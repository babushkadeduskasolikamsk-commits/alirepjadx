package y20;

import com.google.crypto.tink.AbstractC11786d;
import j30.C17426x;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import x20.InterfaceC22878a;

/* renamed from: y20.j */
/* loaded from: classes5.dex */
public final class C23120j implements InterfaceC22878a {

    /* renamed from: c */
    public static final byte[] f68560c = new byte[0];

    /* renamed from: a */
    public final C17426x f68561a;

    /* renamed from: b */
    public final InterfaceC22878a f68562b;

    public C23120j(C17426x c17426x, InterfaceC22878a interfaceC22878a) {
        this.f68561a = c17426x;
        this.f68562b = interfaceC22878a;
    }

    @Override // x20.InterfaceC22878a
    /* renamed from: a */
    public byte[] mo377a(byte[] bArr, byte[] bArr2) {
        byte[] bArrMo42311a = AbstractC11786d.m41993i(this.f68561a).mo42311a();
        return m73184c(this.f68562b.mo377a(bArrMo42311a, f68560c), ((InterfaceC22878a) AbstractC11786d.m41990f(this.f68561a.m56927N(), bArrMo42311a, InterfaceC22878a.class)).mo377a(bArr, bArr2));
    }

    @Override // x20.InterfaceC22878a
    /* renamed from: b */
    public byte[] mo378b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i11 = byteBufferWrap.getInt();
            if (i11 <= 0 || i11 > bArr.length - 4) {
                throw new GeneralSecurityException("invalid ciphertext");
            }
            byte[] bArr3 = new byte[i11];
            byteBufferWrap.get(bArr3, 0, i11);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            return ((InterfaceC22878a) AbstractC11786d.m41990f(this.f68561a.m56927N(), this.f68562b.mo378b(bArr3, f68560c), InterfaceC22878a.class)).mo378b(bArr4, bArr2);
        } catch (IndexOutOfBoundsException e11) {
            e = e11;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (NegativeArraySizeException e12) {
            e = e12;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (BufferUnderflowException e13) {
            e = e13;
            throw new GeneralSecurityException("invalid ciphertext", e);
        }
    }

    /* renamed from: c */
    public final byte[] m73184c(byte[] bArr, byte[] bArr2) {
        return ByteBuffer.allocate(bArr.length + 4 + bArr2.length).putInt(bArr.length).put(bArr).put(bArr2).array();
    }
}
