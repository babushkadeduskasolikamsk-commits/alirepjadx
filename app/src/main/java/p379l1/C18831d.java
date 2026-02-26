package p379l1;

import androidx.camera.core.InterfaceC1197x0;
import androidx.camera.core.impl.C1034g2;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import java.nio.ByteBuffer;

/* renamed from: l1.d */
/* loaded from: classes3.dex */
public class C18831d {

    /* renamed from: a */
    public final IncorrectJpegMetadataQuirk f54910a;

    public C18831d(C1034g2 c1034g2) {
        this.f54910a = (IncorrectJpegMetadataQuirk) c1034g2.m4100b(IncorrectJpegMetadataQuirk.class);
    }

    /* renamed from: a */
    public byte[] m60530a(InterfaceC1197x0 interfaceC1197x0) {
        IncorrectJpegMetadataQuirk incorrectJpegMetadataQuirk = this.f54910a;
        if (incorrectJpegMetadataQuirk != null) {
            return incorrectJpegMetadataQuirk.m4558g(interfaceC1197x0);
        }
        ByteBuffer byteBufferMo3786f = interfaceC1197x0.mo3782N0()[0].mo3786f();
        byte[] bArr = new byte[byteBufferMo3786f.capacity()];
        byteBufferMo3786f.rewind();
        byteBufferMo3786f.get(bArr);
        return bArr;
    }
}
