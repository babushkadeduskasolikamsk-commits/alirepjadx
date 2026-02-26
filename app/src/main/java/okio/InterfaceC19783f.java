package okio;

import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;

/* renamed from: okio.f */
/* loaded from: classes3.dex */
public interface InterfaceC19783f extends InterfaceC19790i0, WritableByteChannel {
    /* renamed from: J0 */
    InterfaceC19783f mo63788J0(long j11);

    /* renamed from: M1 */
    InterfaceC19783f mo63792M1(ByteString byteString);

    /* renamed from: R */
    InterfaceC19783f mo63797R();

    /* renamed from: Z1 */
    OutputStream mo63805Z1();

    /* renamed from: f */
    C19781e mo63815f();

    /* renamed from: f0 */
    InterfaceC19783f mo63816f0(String str);

    @Override // okio.InterfaceC19790i0, java.io.Flushable
    void flush();

    /* renamed from: n0 */
    InterfaceC19783f mo63826n0(String str, int i11, int i12);

    /* renamed from: o0 */
    long mo63828o0(InterfaceC19802k0 interfaceC19802k0);

    InterfaceC19783f write(byte[] bArr);

    InterfaceC19783f write(byte[] bArr, int i11, int i12);

    InterfaceC19783f writeByte(int i11);

    InterfaceC19783f writeInt(int i11);

    InterfaceC19783f writeShort(int i11);

    /* renamed from: x1 */
    InterfaceC19783f mo63838x1(long j11);

    /* renamed from: z1 */
    InterfaceC19783f mo63841z1(String str, Charset charset);
}
