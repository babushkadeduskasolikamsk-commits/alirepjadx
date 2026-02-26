package com.google.common.hash;

import com.google.common.base.AbstractC11267o;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.google.common.hash.a */
/* loaded from: classes5.dex */
public abstract class AbstractC11662a extends AbstractC11664c {

    /* renamed from: a */
    public final ByteBuffer f35614a = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);

    @Override // com.google.common.hash.InterfaceC11667f
    /* renamed from: c */
    public InterfaceC11667f mo41586c(ByteBuffer byteBuffer) {
        mo41577n(byteBuffer);
        return this;
    }

    @Override // com.google.common.hash.AbstractC11664c, com.google.common.hash.InterfaceC11667f
    /* renamed from: i */
    public InterfaceC11667f mo41590i(byte[] bArr, int i11, int i12) {
        AbstractC11267o.m40619t(i11, i11 + i12, bArr.length);
        mo41568p(bArr, i11, i12);
        return this;
    }

    @Override // com.google.common.hash.AbstractC11664c, com.google.common.hash.InterfaceC11672k
    /* renamed from: j */
    public InterfaceC11667f mo41598g(byte[] bArr) {
        AbstractC11267o.m40615p(bArr);
        m41601o(bArr);
        return this;
    }

    @Override // com.google.common.hash.AbstractC11664c
    /* renamed from: k */
    public InterfaceC11667f mo41591k(char c11) {
        this.f35614a.putChar(c11);
        return m41600l(2);
    }

    /* renamed from: l */
    public final InterfaceC11667f m41600l(int i11) {
        try {
            mo41568p(this.f35614a.array(), 0, i11);
            return this;
        } finally {
            AbstractC11669h.m41607a(this.f35614a);
        }
    }

    /* renamed from: m */
    public abstract void mo41567m(byte b11);

    /* renamed from: n */
    public void mo41577n(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            mo41568p(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            AbstractC11669h.m41609c(byteBuffer, byteBuffer.limit());
        } else {
            for (int iRemaining = byteBuffer.remaining(); iRemaining > 0; iRemaining--) {
                mo41567m(byteBuffer.get());
            }
        }
    }

    /* renamed from: o */
    public void m41601o(byte[] bArr) {
        mo41568p(bArr, 0, bArr.length);
    }

    /* renamed from: p */
    public abstract void mo41568p(byte[] bArr, int i11, int i12);

    @Override // com.google.common.hash.InterfaceC11672k
    /* renamed from: d */
    public InterfaceC11667f mo41587d(int i11) {
        this.f35614a.putInt(i11);
        return m41600l(4);
    }

    @Override // com.google.common.hash.InterfaceC11672k
    /* renamed from: f */
    public InterfaceC11667f mo41589f(long j11) {
        this.f35614a.putLong(j11);
        return m41600l(8);
    }
}
