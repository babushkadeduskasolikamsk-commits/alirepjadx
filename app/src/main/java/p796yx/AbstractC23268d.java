package p796yx;

import java.util.Iterator;
import kotlin.collections.ByteIterator;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: yx.d */
/* loaded from: classes4.dex */
public abstract class AbstractC23268d {
    /* renamed from: a */
    public static final void m73640a(Iterator it, C23265a c23265a, int i11) {
        if (i11 == 0) {
            m73643d(c23265a, m73641b(it));
            return;
        }
        int i12 = 0;
        if (i11 == 1) {
            while (i12 < 8) {
                c23265a.m73632b(((Number) it.next()).byteValue());
                i12++;
            }
            return;
        }
        if (i11 == 2) {
            int iM73641b = m73641b(it);
            m73643d(c23265a, iM73641b);
            while (i12 < iM73641b) {
                c23265a.m73632b(((Number) it.next()).byteValue());
                i12++;
            }
            return;
        }
        if (i11 == 5) {
            while (i12 < 4) {
                c23265a.m73632b(((Number) it.next()).byteValue());
                i12++;
            }
        } else {
            throw new IllegalStateException(("Unsupported wire type: " + i11).toString());
        }
    }

    /* renamed from: b */
    public static final int m73641b(Iterator it) {
        int i11 = 0;
        int i12 = 0;
        while (it.hasNext()) {
            byte bByteValue = ((Number) it.next()).byteValue();
            i11 |= (bByteValue & ByteCompanionObject.MAX_VALUE) << i12;
            if ((bByteValue & ByteCompanionObject.MIN_VALUE) == 0) {
                return i11;
            }
            i12 += 7;
            if (i12 >= 32) {
                throw new IllegalStateException("Malformed VarInt");
            }
        }
        throw new IllegalStateException("Truncated VarInt");
    }

    /* renamed from: c */
    public static final byte[] m73642c(byte[] original, int i11, int i12) {
        Intrinsics.checkNotNullParameter(original, "original");
        C23265a c23265a = new C23265a(original.length);
        ByteIterator it = ArrayIteratorsKt.iterator(original);
        while (it.hasNext()) {
            int iM73641b = m73641b(it);
            int i13 = iM73641b & 7;
            if ((iM73641b >> 3) == i11) {
                iM73641b = (i12 << 3) | i13;
            }
            m73643d(c23265a, iM73641b);
            m73640a(it, c23265a, i13);
        }
        return c23265a.m73631a();
    }

    /* renamed from: d */
    public static final void m73643d(C23265a c23265a, int i11) {
        do {
            int i12 = i11 & 127;
            i11 >>>= 7;
            if (i11 != 0) {
                i12 |= 128;
            }
            c23265a.m73632b((byte) i12);
        } while (i11 != 0);
    }
}
