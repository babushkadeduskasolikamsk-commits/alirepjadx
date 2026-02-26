package com.google.crypto.tink.shaded.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;
import kotlin.UByte;

/* renamed from: com.google.crypto.tink.shaded.protobuf.x */
/* loaded from: classes5.dex */
public class C11911x extends InputStream {

    /* renamed from: a */
    public Iterator f36020a;

    /* renamed from: b */
    public ByteBuffer f36021b;

    /* renamed from: c */
    public int f36022c = 0;

    /* renamed from: d */
    public int f36023d;

    /* renamed from: e */
    public int f36024e;

    /* renamed from: f */
    public boolean f36025f;

    /* renamed from: g */
    public byte[] f36026g;

    /* renamed from: h */
    public int f36027h;

    /* renamed from: i */
    public long f36028i;

    public C11911x(Iterable iterable) {
        this.f36020a = iterable.iterator();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.f36022c++;
        }
        this.f36023d = -1;
        if (m42842a()) {
            return;
        }
        this.f36021b = AbstractC11909w.f36018e;
        this.f36023d = 0;
        this.f36024e = 0;
        this.f36028i = 0L;
    }

    /* renamed from: a */
    public final boolean m42842a() {
        this.f36023d++;
        if (!this.f36020a.hasNext()) {
            return false;
        }
        ByteBuffer byteBuffer = (ByteBuffer) this.f36020a.next();
        this.f36021b = byteBuffer;
        this.f36024e = byteBuffer.position();
        if (this.f36021b.hasArray()) {
            this.f36025f = true;
            this.f36026g = this.f36021b.array();
            this.f36027h = this.f36021b.arrayOffset();
        } else {
            this.f36025f = false;
            this.f36028i = AbstractC11878g1.m42507k(this.f36021b);
            this.f36026g = null;
        }
        return true;
    }

    /* renamed from: b */
    public final void m42843b(int i11) {
        int i12 = this.f36024e + i11;
        this.f36024e = i12;
        if (i12 == this.f36021b.limit()) {
            m42842a();
        }
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.f36023d == this.f36022c) {
            return -1;
        }
        if (this.f36025f) {
            int i11 = this.f36026g[this.f36024e + this.f36027h] & UByte.MAX_VALUE;
            m42843b(1);
            return i11;
        }
        int iM42519w = AbstractC11878g1.m42519w(this.f36024e + this.f36028i) & UByte.MAX_VALUE;
        m42843b(1);
        return iM42519w;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) {
        if (this.f36023d == this.f36022c) {
            return -1;
        }
        int iLimit = this.f36021b.limit();
        int i13 = this.f36024e;
        int i14 = iLimit - i13;
        if (i12 > i14) {
            i12 = i14;
        }
        if (this.f36025f) {
            System.arraycopy(this.f36026g, i13 + this.f36027h, bArr, i11, i12);
            m42843b(i12);
            return i12;
        }
        int iPosition = this.f36021b.position();
        this.f36021b.position(this.f36024e);
        this.f36021b.get(bArr, i11, i12);
        this.f36021b.position(iPosition);
        m42843b(i12);
        return i12;
    }
}
