package androidx.camera.core.impl.utils;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;
import kotlin.KotlinVersion;

/* renamed from: androidx.camera.core.impl.utils.b */
/* loaded from: classes3.dex */
public class C1095b extends FilterOutputStream {

    /* renamed from: a */
    public final OutputStream f3864a;

    /* renamed from: b */
    public ByteOrder f3865b;

    public C1095b(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f3864a = outputStream;
        this.f3865b = byteOrder;
    }

    /* renamed from: a */
    public void m4314a(ByteOrder byteOrder) {
        this.f3865b = byteOrder;
    }

    /* renamed from: b */
    public void m4315b(int i11) throws IOException {
        this.f3864a.write(i11);
    }

    /* renamed from: c */
    public void m4316c(int i11) throws IOException {
        ByteOrder byteOrder = this.f3865b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f3864a.write(i11 & KotlinVersion.MAX_COMPONENT_VALUE);
            this.f3864a.write((i11 >>> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
            this.f3864a.write((i11 >>> 16) & KotlinVersion.MAX_COMPONENT_VALUE);
            this.f3864a.write((i11 >>> 24) & KotlinVersion.MAX_COMPONENT_VALUE);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f3864a.write((i11 >>> 24) & KotlinVersion.MAX_COMPONENT_VALUE);
            this.f3864a.write((i11 >>> 16) & KotlinVersion.MAX_COMPONENT_VALUE);
            this.f3864a.write((i11 >>> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
            this.f3864a.write(i11 & KotlinVersion.MAX_COMPONENT_VALUE);
        }
    }

    /* renamed from: e */
    public void m4317e(short s11) throws IOException {
        ByteOrder byteOrder = this.f3865b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f3864a.write(s11 & 255);
            this.f3864a.write((s11 >>> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f3864a.write((s11 >>> 8) & KotlinVersion.MAX_COMPONENT_VALUE);
            this.f3864a.write(s11 & 255);
        }
    }

    /* renamed from: g */
    public void m4318g(long j11) throws IOException {
        m4316c((int) j11);
    }

    /* renamed from: h */
    public void m4319h(int i11) throws IOException {
        m4317e((short) i11);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f3864a.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        this.f3864a.write(bArr, i11, i12);
    }
}
