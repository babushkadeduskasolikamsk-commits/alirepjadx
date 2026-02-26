package okio;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* renamed from: okio.g */
/* loaded from: classes3.dex */
public interface InterfaceC19785g extends InterfaceC19802k0, ReadableByteChannel {
    /* renamed from: A */
    C19781e mo63775A();

    /* renamed from: C0 */
    short mo63776C0();

    /* renamed from: E0 */
    long mo63780E0();

    /* renamed from: F1 */
    int mo63782F1();

    /* renamed from: I0 */
    void mo63786I0(long j11);

    /* renamed from: J */
    long mo63787J(ByteString byteString);

    /* renamed from: M0 */
    String mo63791M0(long j11);

    /* renamed from: O */
    long mo63794O(byte b11, long j11, long j12);

    /* renamed from: P */
    long mo63795P(ByteString byteString);

    /* renamed from: P0 */
    ByteString mo63796P0(long j11);

    /* renamed from: T1 */
    long mo63800T1(InterfaceC19790i0 interfaceC19790i0);

    /* renamed from: X */
    String mo63803X(long j11);

    /* renamed from: a1 */
    byte[] mo63807a1();

    /* renamed from: a2 */
    long mo63808a2();

    /* renamed from: c1 */
    boolean mo63811c1();

    /* renamed from: c2 */
    InputStream mo63812c2();

    /* renamed from: d2 */
    int mo63813d2(C19774a0 c19774a0);

    /* renamed from: f */
    C19781e mo63815f();

    /* renamed from: g1 */
    long mo63818g1();

    /* renamed from: h0 */
    boolean mo63820h0(long j11, ByteString byteString);

    InterfaceC19785g peek();

    byte readByte();

    int readInt();

    short readShort();

    boolean request(long j11);

    void skip(long j11);

    /* renamed from: t1 */
    String mo63835t1(Charset charset);

    /* renamed from: y0 */
    String mo63839y0();

    /* renamed from: z0 */
    byte[] mo63840z0(long j11);
}
