package com.google.common.primitives;

import java.util.Comparator;

/* loaded from: classes5.dex */
enum UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator implements Comparator<byte[]> {
    INSTANCE;

    @Override // java.lang.Enum
    public String toString() {
        return "UnsignedBytes.lexicographicalComparator() (pure Java version)";
    }

    @Override // java.util.Comparator
    public int compare(byte[] bArr, byte[] bArr2) {
        int iMin = Math.min(bArr.length, bArr2.length);
        for (int i11 = 0; i11 < iMin; i11++) {
            int iM41766b = AbstractC11698f.m41766b(bArr[i11], bArr2[i11]);
            if (iM41766b != 0) {
                return iM41766b;
            }
        }
        return bArr.length - bArr2.length;
    }
}
