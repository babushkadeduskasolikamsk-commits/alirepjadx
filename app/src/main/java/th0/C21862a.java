package th0;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: th0.a */
/* loaded from: classes6.dex */
public final class C21862a implements InterfaceC21869h, InterfaceC21871j {

    /* renamed from: a */
    public final String f64940a;

    /* renamed from: b */
    public final byte[] f64941b;

    public C21862a(String contentType, byte[] bytes) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.f64940a = contentType;
        this.f64941b = bytes;
    }

    @Override // th0.InterfaceC21871j
    /* renamed from: O0 */
    public byte[] mo69874O0() {
        return this.f64941b;
    }

    @Override // th0.InterfaceC21869h
    public long getContentLength() {
        return mo69874O0().length;
    }

    @Override // th0.InterfaceC21869h, th0.InterfaceC21871j
    public String getContentType() {
        return this.f64940a;
    }

    @Override // th0.InterfaceC21869h
    public void writeTo(OutputStream stream) throws IOException {
        Intrinsics.checkNotNullParameter(stream, "stream");
        stream.write(mo69874O0());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
