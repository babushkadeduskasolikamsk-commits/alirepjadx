package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;
import kotlin.UByte;

/* renamed from: com.google.protobuf.x */
/* loaded from: classes5.dex */
public class C12583x extends InputStream {

    /* renamed from: a */
    public Iterator f37725a;

    /* renamed from: b */
    public ByteBuffer f37726b;

    /* renamed from: c */
    public int f37727c = 0;

    /* renamed from: d */
    public int f37728d;

    /* renamed from: e */
    public int f37729e;

    /* renamed from: f */
    public boolean f37730f;

    /* renamed from: g */
    public byte[] f37731g;

    /* renamed from: h */
    public int f37732h;

    /* renamed from: i */
    public long f37733i;

    public C12583x(Iterable iterable) {
        this.f37725a = iterable.iterator();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.f37727c++;
        }
        this.f37728d = -1;
        if (m45725a()) {
            return;
        }
        this.f37726b = AbstractC12579v.f37717e;
        this.f37728d = 0;
        this.f37729e = 0;
        this.f37733i = 0L;
    }

    /* renamed from: a */
    public final boolean m45725a() {
        this.f37728d++;
        if (!this.f37725a.hasNext()) {
            return false;
        }
        ByteBuffer byteBuffer = (ByteBuffer) this.f37725a.next();
        this.f37726b = byteBuffer;
        this.f37729e = byteBuffer.position();
        if (this.f37726b.hasArray()) {
            this.f37730f = true;
            this.f37731g = this.f37726b.array();
            this.f37732h = this.f37726b.arrayOffset();
        } else {
            this.f37730f = false;
            this.f37733i = AbstractC12554i1.m45523k(this.f37726b);
            this.f37731g = null;
        }
        return true;
    }

    /* renamed from: b */
    public final void m45726b(int i11) {
        int i12 = this.f37729e + i11;
        this.f37729e = i12;
        if (i12 == this.f37726b.limit()) {
            m45725a();
        }
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.f37728d == this.f37727c) {
            return -1;
        }
        if (this.f37730f) {
            int i11 = this.f37731g[this.f37729e + this.f37732h] & UByte.MAX_VALUE;
            m45726b(1);
            return i11;
        }
        int iM45535w = AbstractC12554i1.m45535w(this.f37729e + this.f37733i) & UByte.MAX_VALUE;
        m45726b(1);
        return iM45535w;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) {
        if (this.f37728d == this.f37727c) {
            return -1;
        }
        int iLimit = this.f37726b.limit();
        int i13 = this.f37729e;
        int i14 = iLimit - i13;
        if (i12 > i14) {
            i12 = i14;
        }
        if (this.f37730f) {
            System.arraycopy(this.f37731g, i13 + this.f37732h, bArr, i11, i12);
            m45726b(i12);
            return i12;
        }
        int iPosition = this.f37726b.position();
        AbstractC12585y.m45731c(this.f37726b, this.f37729e);
        this.f37726b.get(bArr, i11, i12);
        AbstractC12585y.m45731c(this.f37726b, iPosition);
        m45726b(i12);
        return i12;
    }
}
