package com.google.android.play.core.splitinstall.internal;

import android.util.Pair;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.google.android.play.core.splitinstall.internal.v0 */
/* loaded from: classes5.dex */
public abstract class AbstractC11209v0 {
    /* renamed from: a */
    public static long m40517a(ByteBuffer byteBuffer) {
        m40523g(byteBuffer);
        return m40521e(byteBuffer, byteBuffer.position() + 16);
    }

    /* renamed from: b */
    public static long m40518b(ByteBuffer byteBuffer) {
        m40523g(byteBuffer);
        return m40521e(byteBuffer, byteBuffer.position() + 12);
    }

    /* renamed from: c */
    public static Pair m40519c(RandomAccessFile randomAccessFile) throws IOException {
        if (randomAccessFile.length() < 22) {
            return null;
        }
        Pair pairM40522f = m40522f(randomAccessFile, 0);
        return pairM40522f != null ? pairM40522f : m40522f(randomAccessFile, 65535);
    }

    /* renamed from: d */
    public static void m40520d(ByteBuffer byteBuffer, long j11) {
        m40523g(byteBuffer);
        int iPosition = byteBuffer.position() + 16;
        if (j11 >= 0 && j11 <= 4294967295L) {
            byteBuffer.putInt(byteBuffer.position() + iPosition, (int) j11);
            return;
        }
        throw new IllegalArgumentException("uint32 value of out range: " + j11);
    }

    /* renamed from: e */
    public static long m40521e(ByteBuffer byteBuffer, int i11) {
        return byteBuffer.getInt(i11) & 4294967295L;
    }

    /* renamed from: f */
    public static Pair m40522f(RandomAccessFile randomAccessFile, int i11) throws IOException {
        int i12;
        long length = randomAccessFile.length();
        if (length < 22) {
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(((int) Math.min(i11, (-22) + length)) + 22);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        long jCapacity = length - byteBufferAllocate.capacity();
        randomAccessFile.seek(jCapacity);
        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
        m40523g(byteBufferAllocate);
        int iCapacity = byteBufferAllocate.capacity();
        if (iCapacity < 22) {
            i12 = -1;
        } else {
            int i13 = iCapacity - 22;
            int iMin = Math.min(i13, 65535);
            for (int i14 = 0; i14 < iMin; i14++) {
                i12 = i13 - i14;
                if (byteBufferAllocate.getInt(i12) == 101010256 && ((char) byteBufferAllocate.getShort(i12 + 20)) == i14) {
                    break;
                }
            }
            i12 = -1;
        }
        if (i12 == -1) {
            return null;
        }
        byteBufferAllocate.position(i12);
        ByteBuffer byteBufferSlice = byteBufferAllocate.slice();
        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
        return Pair.create(byteBufferSlice, Long.valueOf(jCapacity + i12));
    }

    /* renamed from: g */
    public static void m40523g(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }
}
