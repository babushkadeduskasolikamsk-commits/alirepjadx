package okio.internal;

import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;
import okio.AbstractC19808n0;
import okio.C19774a0;
import okio.C19781e;
import okio.C19786g0;

/* renamed from: okio.internal.a */
/* loaded from: classes3.dex */
public abstract class AbstractC19792a {

    /* renamed from: a */
    public static final byte[] f58484a = AbstractC19808n0.m63986a("0123456789abcdef");

    /* renamed from: a */
    public static final byte[] m63913a() {
        return f58484a;
    }

    /* renamed from: b */
    public static final boolean m63914b(C19786g0 segment, int i11, byte[] bytes, int i12, int i13) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        int i14 = segment.f58458c;
        byte[] bArr = segment.f58456a;
        while (i12 < i13) {
            if (i11 == i14) {
                segment = segment.f58461f;
                Intrinsics.checkNotNull(segment);
                byte[] bArr2 = segment.f58456a;
                bArr = bArr2;
                i11 = segment.f58457b;
                i14 = segment.f58458c;
            }
            if (bArr[i11] != bytes[i12]) {
                return false;
            }
            i11++;
            i12++;
        }
        return true;
    }

    /* renamed from: c */
    public static final String m63915c(C19781e c19781e, long j11) throws EOFException {
        Intrinsics.checkNotNullParameter(c19781e, "<this>");
        if (j11 > 0) {
            long j12 = j11 - 1;
            if (c19781e.m63825n(j12) == 13) {
                String strMo63791M0 = c19781e.mo63791M0(j12);
                c19781e.skip(2L);
                return strMo63791M0;
            }
        }
        String strMo63791M02 = c19781e.mo63791M0(j11);
        c19781e.skip(1L);
        return strMo63791M02;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        if (r19 == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0087, code lost:
    
        return r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a5 A[LOOP:0: B:8:0x0026->B:46:0x00a5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a4 A[SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int m63916d(okio.C19781e r17, okio.C19774a0 r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 172
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.AbstractC19792a.m63916d(okio.e, okio.a0, boolean):int");
    }

    /* renamed from: e */
    public static /* synthetic */ int m63917e(C19781e c19781e, C19774a0 c19774a0, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return m63916d(c19781e, c19774a0, z11);
    }
}
