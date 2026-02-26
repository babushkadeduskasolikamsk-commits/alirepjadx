package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* renamed from: androidx.emoji2.text.flatbuffer.c */
/* loaded from: classes.dex */
public abstract class AbstractC1972c {

    /* renamed from: a */
    public int f7021a;

    /* renamed from: b */
    public ByteBuffer f7022b;

    /* renamed from: c */
    public int f7023c;

    /* renamed from: d */
    public int f7024d;

    /* renamed from: e */
    public Utf8 f7025e = Utf8.m9244a();

    /* renamed from: a */
    public int m9261a(int i11) {
        return i11 + this.f7022b.getInt(i11);
    }

    /* renamed from: b */
    public int m9262b(int i11) {
        if (i11 < this.f7024d) {
            return this.f7022b.getShort(this.f7023c + i11);
        }
        return 0;
    }

    /* renamed from: c */
    public void m9263c(int i11, ByteBuffer byteBuffer) {
        this.f7022b = byteBuffer;
        if (byteBuffer == null) {
            this.f7021a = 0;
            this.f7023c = 0;
            this.f7024d = 0;
        } else {
            this.f7021a = i11;
            int i12 = i11 - byteBuffer.getInt(i11);
            this.f7023c = i12;
            this.f7024d = this.f7022b.getShort(i12);
        }
    }

    /* renamed from: d */
    public int m9264d(int i11) {
        int i12 = i11 + this.f7021a;
        return i12 + this.f7022b.getInt(i12) + 4;
    }

    /* renamed from: e */
    public int m9265e(int i11) {
        int i12 = i11 + this.f7021a;
        return this.f7022b.getInt(i12 + this.f7022b.getInt(i12));
    }
}
