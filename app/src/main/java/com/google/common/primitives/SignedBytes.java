package com.google.common.primitives;

import com.google.common.base.AbstractC11267o;
import java.util.Comparator;

/* loaded from: classes5.dex */
public abstract class SignedBytes {

    public enum LexicographicalComparator implements Comparator<byte[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "SignedBytes.lexicographicalComparator()";
        }

        @Override // java.util.Comparator
        public int compare(byte[] bArr, byte[] bArr2) {
            int iMin = Math.min(bArr.length, bArr2.length);
            for (int i11 = 0; i11 < iMin; i11++) {
                int iM41744b = SignedBytes.m41744b(bArr[i11], bArr2[i11]);
                if (iM41744b != 0) {
                    return iM41744b;
                }
            }
            return bArr.length - bArr2.length;
        }
    }

    /* renamed from: a */
    public static byte m41743a(long j11) {
        byte b11 = (byte) j11;
        AbstractC11267o.m40607h(((long) b11) == j11, "Out of range: %s", j11);
        return b11;
    }

    /* renamed from: b */
    public static int m41744b(byte b11, byte b12) {
        return b11 - b12;
    }
}
