package com.google.common.primitives;

import com.google.common.annotations.VisibleForTesting;
import java.lang.reflect.Field;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Comparator;
import sun.misc.Unsafe;

@VisibleForTesting
/* loaded from: classes5.dex */
enum UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator implements Comparator<byte[]> {
    INSTANCE;

    static final boolean BIG_ENDIAN = ByteOrder.nativeOrder().equals(ByteOrder.BIG_ENDIAN);
    static final int BYTE_ARRAY_BASE_OFFSET;
    static final Unsafe theUnsafe;

    /* renamed from: com.google.common.primitives.UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator$a */
    public class C11691a implements PrivilegedExceptionAction {
        @Override // java.security.PrivilegedExceptionAction
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unsafe run() throws IllegalAccessException, SecurityException, IllegalArgumentException {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            throw new NoSuchFieldError("the Unsafe");
        }
    }

    static {
        Unsafe unsafe = getUnsafe();
        theUnsafe = unsafe;
        int iArrayBaseOffset = unsafe.arrayBaseOffset(byte[].class);
        BYTE_ARRAY_BASE_OFFSET = iArrayBaseOffset;
        if (!"64".equals(System.getProperty("sun.arch.data.model")) || iArrayBaseOffset % 8 != 0 || unsafe.arrayIndexScale(byte[].class) != 1) {
            throw new Error();
        }
    }

    private static Unsafe getUnsafe() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                return (Unsafe) AccessController.doPrivileged(new C11691a());
            }
        } catch (PrivilegedActionException e11) {
            throw new RuntimeException("Could not initialize intrinsics", e11.getCause());
        }
    }

    @Override // java.lang.Enum
    public String toString() {
        return "UnsignedBytes.lexicographicalComparator() (sun.misc.Unsafe version)";
    }

    @Override // java.util.Comparator
    public int compare(byte[] bArr, byte[] bArr2) {
        int iMin = Math.min(bArr.length, bArr2.length);
        int i11 = iMin & (-8);
        int i12 = 0;
        while (i12 < i11) {
            Unsafe unsafe = theUnsafe;
            int i13 = BYTE_ARRAY_BASE_OFFSET;
            long j11 = i12;
            long j12 = unsafe.getLong(bArr, i13 + j11);
            long j13 = unsafe.getLong(bArr2, i13 + j11);
            if (j12 != j13) {
                if (BIG_ENDIAN) {
                    return UnsignedLongs.m41753a(j12, j13);
                }
                int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j12 ^ j13) & (-8);
                return ((int) ((j12 >>> iNumberOfTrailingZeros) & 255)) - ((int) ((j13 >>> iNumberOfTrailingZeros) & 255));
            }
            i12 += 8;
        }
        while (i12 < iMin) {
            int iM41766b = AbstractC11698f.m41766b(bArr[i12], bArr2[i12]);
            if (iM41766b != 0) {
                return iM41766b;
            }
            i12++;
        }
        return bArr.length - bArr2.length;
    }
}
