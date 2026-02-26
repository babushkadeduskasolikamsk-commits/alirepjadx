package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: androidx.emoji2.text.flatbuffer.b */
/* loaded from: classes.dex */
public final class C1971b extends AbstractC1972c {
    /* renamed from: h */
    public static C1971b m9254h(ByteBuffer byteBuffer) {
        return m9255i(byteBuffer, new C1971b());
    }

    /* renamed from: i */
    public static C1971b m9255i(ByteBuffer byteBuffer, C1971b c1971b) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return c1971b.m9256f(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    /* renamed from: f */
    public C1971b m9256f(int i11, ByteBuffer byteBuffer) {
        m9257g(i11, byteBuffer);
        return this;
    }

    /* renamed from: g */
    public void m9257g(int i11, ByteBuffer byteBuffer) {
        m9263c(i11, byteBuffer);
    }

    /* renamed from: j */
    public C1970a m9258j(C1970a c1970a, int i11) {
        int iM9262b = m9262b(6);
        if (iM9262b != 0) {
            return c1970a.m9245f(m9261a(m9264d(iM9262b) + (i11 * 4)), this.f7022b);
        }
        return null;
    }

    /* renamed from: k */
    public int m9259k() {
        int iM9262b = m9262b(6);
        if (iM9262b != 0) {
            return m9265e(iM9262b);
        }
        return 0;
    }

    /* renamed from: l */
    public int m9260l() {
        int iM9262b = m9262b(4);
        if (iM9262b != 0) {
            return this.f7022b.getInt(iM9262b + this.f7021a);
        }
        return 0;
    }
}
