package com.google.common.hash;

import com.google.common.base.AbstractC11267o;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.google.common.hash.d */
/* loaded from: classes5.dex */
public abstract class AbstractC11665d extends AbstractC11664c {

    /* renamed from: a */
    public final ByteBuffer f35615a;

    /* renamed from: b */
    public final int f35616b;

    /* renamed from: c */
    public final int f35617c;

    public AbstractC11665d(int i11) {
        this(i11, i11);
    }

    @Override // com.google.common.hash.InterfaceC11667f
    /* renamed from: a */
    public final HashCode mo41566a() {
        m41604m();
        AbstractC11669h.m41608b(this.f35615a);
        if (this.f35615a.remaining() > 0) {
            mo41584p(this.f35615a);
            ByteBuffer byteBuffer = this.f35615a;
            AbstractC11669h.m41609c(byteBuffer, byteBuffer.limit());
        }
        return mo41582l();
    }

    @Override // com.google.common.hash.InterfaceC11667f
    /* renamed from: c */
    public final InterfaceC11667f mo41586c(ByteBuffer byteBuffer) {
        ByteOrder byteOrderOrder = byteBuffer.order();
        try {
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            return m41606q(byteBuffer);
        } finally {
            byteBuffer.order(byteOrderOrder);
        }
    }

    @Override // com.google.common.hash.AbstractC11664c, com.google.common.hash.InterfaceC11667f
    /* renamed from: i */
    public final InterfaceC11667f mo41590i(byte[] bArr, int i11, int i12) {
        return m41606q(ByteBuffer.wrap(bArr, i11, i12).order(ByteOrder.LITTLE_ENDIAN));
    }

    @Override // com.google.common.hash.AbstractC11664c
    /* renamed from: k */
    public final InterfaceC11667f mo41591k(char c11) {
        this.f35615a.putChar(c11);
        m41605n();
        return this;
    }

    /* renamed from: l */
    public abstract HashCode mo41582l();

    /* renamed from: m */
    public final void m41604m() {
        AbstractC11669h.m41608b(this.f35615a);
        while (this.f35615a.remaining() >= this.f35617c) {
            mo41583o(this.f35615a);
        }
        this.f35615a.compact();
    }

    /* renamed from: n */
    public final void m41605n() {
        if (this.f35615a.remaining() < 8) {
            m41604m();
        }
    }

    /* renamed from: o */
    public abstract void mo41583o(ByteBuffer byteBuffer);

    /* renamed from: p */
    public abstract void mo41584p(ByteBuffer byteBuffer);

    /* renamed from: q */
    public final InterfaceC11667f m41606q(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= this.f35615a.remaining()) {
            this.f35615a.put(byteBuffer);
            m41605n();
            return this;
        }
        int iPosition = this.f35616b - this.f35615a.position();
        for (int i11 = 0; i11 < iPosition; i11++) {
            this.f35615a.put(byteBuffer.get());
        }
        m41604m();
        while (byteBuffer.remaining() >= this.f35617c) {
            mo41583o(byteBuffer);
        }
        this.f35615a.put(byteBuffer);
        return this;
    }

    public AbstractC11665d(int i11, int i12) {
        AbstractC11267o.m40603d(i12 % i11 == 0);
        this.f35615a = ByteBuffer.allocate(i12 + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.f35616b = i12;
        this.f35617c = i11;
    }

    @Override // com.google.common.hash.InterfaceC11672k
    /* renamed from: d */
    public final InterfaceC11667f mo41587d(int i11) {
        this.f35615a.putInt(i11);
        m41605n();
        return this;
    }

    @Override // com.google.common.hash.InterfaceC11672k
    /* renamed from: f */
    public final InterfaceC11667f mo41589f(long j11) {
        this.f35615a.putLong(j11);
        m41605n();
        return this;
    }
}
