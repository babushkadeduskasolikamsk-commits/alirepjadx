package com.google.android.gms.internal.measurement;

import com.taobao.accs.data.Message;

/* renamed from: com.google.android.gms.internal.measurement.oc */
/* loaded from: classes.dex */
public abstract class AbstractC9460oc {
    /* renamed from: a */
    public static /* synthetic */ boolean m35385a(byte b11) {
        return b11 >= 0;
    }

    /* renamed from: b */
    public static /* synthetic */ void m35386b(byte b11, byte b12, char[] cArr, int i11) throws zzmq {
        if (b11 < -62 || m35389e(b12)) {
            throw new zzmq("Protocol message had invalid UTF-8.");
        }
        cArr[i11] = (char) (((b11 & 31) << 6) | (b12 & 63));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0018 A[PHI: r2
  0x0018: PHI (r2v3 byte) = (r2v2 byte), (r2v9 byte) binds: [B:9:0x0012, B:11:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void m35387c(byte r2, byte r3, byte r4, char[] r5, int r6) throws com.google.android.gms.internal.measurement.zzmq {
        /*
            boolean r0 = m35389e(r3)
            if (r0 != 0) goto L2e
            r0 = -96
            r1 = -32
            if (r2 != r1) goto L10
            if (r3 < r0) goto L2e
            r2 = -32
        L10:
            r1 = -19
            if (r2 != r1) goto L18
            if (r3 >= r0) goto L2e
            r2 = -19
        L18:
            boolean r0 = m35389e(r4)
            if (r0 != 0) goto L2e
            r2 = r2 & 15
            r3 = r3 & 63
            r4 = r4 & 63
            int r2 = r2 << 12
            int r3 = r3 << 6
            r2 = r2 | r3
            r2 = r2 | r4
            char r2 = (char) r2
            r5[r6] = r2
            return
        L2e:
            com.google.android.gms.internal.measurement.zzmq r2 = new com.google.android.gms.internal.measurement.zzmq
            java.lang.String r3 = "Protocol message had invalid UTF-8."
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.AbstractC9460oc.m35387c(byte, byte, byte, char[], int):void");
    }

    /* renamed from: d */
    public static /* synthetic */ void m35388d(byte b11, byte b12, byte b13, byte b14, char[] cArr, int i11) throws zzmq {
        if (m35389e(b12) || (((b11 << 28) + (b12 + 112)) >> 30) != 0 || m35389e(b13) || m35389e(b14)) {
            throw new zzmq("Protocol message had invalid UTF-8.");
        }
        int i12 = ((b11 & 7) << 18) | ((b12 & 63) << 12) | ((b13 & 63) << 6) | (b14 & 63);
        cArr[i11] = (char) ((i12 >>> 10) + 55232);
        cArr[i11 + 1] = (char) ((i12 & Message.EXT_HEADER_VALUE_MAX_LEN) + 56320);
    }

    /* renamed from: e */
    public static boolean m35389e(byte b11) {
        return b11 > -65;
    }
}
