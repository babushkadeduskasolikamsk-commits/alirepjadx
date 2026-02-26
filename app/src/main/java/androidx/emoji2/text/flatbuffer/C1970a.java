package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* renamed from: androidx.emoji2.text.flatbuffer.a */
/* loaded from: classes.dex */
public final class C1970a extends AbstractC1972c {
    /* renamed from: f */
    public C1970a m9245f(int i11, ByteBuffer byteBuffer) {
        m9246g(i11, byteBuffer);
        return this;
    }

    /* renamed from: g */
    public void m9246g(int i11, ByteBuffer byteBuffer) {
        m9263c(i11, byteBuffer);
    }

    /* renamed from: h */
    public int m9247h(int i11) {
        int iM9262b = m9262b(16);
        if (iM9262b != 0) {
            return this.f7022b.getInt(m9264d(iM9262b) + (i11 * 4));
        }
        return 0;
    }

    /* renamed from: i */
    public int m9248i() {
        int iM9262b = m9262b(16);
        if (iM9262b != 0) {
            return m9265e(iM9262b);
        }
        return 0;
    }

    /* renamed from: j */
    public boolean m9249j() {
        int iM9262b = m9262b(6);
        return (iM9262b == 0 || this.f7022b.get(iM9262b + this.f7021a) == 0) ? false : true;
    }

    /* renamed from: k */
    public short m9250k() {
        int iM9262b = m9262b(14);
        if (iM9262b != 0) {
            return this.f7022b.getShort(iM9262b + this.f7021a);
        }
        return (short) 0;
    }

    /* renamed from: l */
    public int m9251l() {
        int iM9262b = m9262b(4);
        if (iM9262b != 0) {
            return this.f7022b.getInt(iM9262b + this.f7021a);
        }
        return 0;
    }

    /* renamed from: m */
    public short m9252m() {
        int iM9262b = m9262b(8);
        if (iM9262b != 0) {
            return this.f7022b.getShort(iM9262b + this.f7021a);
        }
        return (short) 0;
    }

    /* renamed from: n */
    public short m9253n() {
        int iM9262b = m9262b(12);
        if (iM9262b != 0) {
            return this.f7022b.getShort(iM9262b + this.f7021a);
        }
        return (short) 0;
    }
}
