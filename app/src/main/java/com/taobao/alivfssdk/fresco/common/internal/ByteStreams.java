package com.taobao.alivfssdk.fresco.common.internal;

import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

/* loaded from: classes5.dex */
public final class ByteStreams {
    private static final int BUF_SIZE = 4096;

    public static class BytesBuffer {
        private static final int MAX_RECYCLED = 2;
        private static final Object RECYCLER_LOCK = new Object();
        private static BytesBuffer sFirstRecycledEvent;
        private static int sRecycledCount;
        byte[] buf = new byte[4096];
        private BytesBuffer mNextRecycledEvent;

        private BytesBuffer() {
        }

        public static BytesBuffer obtain() {
            synchronized (RECYCLER_LOCK) {
                try {
                    BytesBuffer bytesBuffer = sFirstRecycledEvent;
                    if (bytesBuffer == null) {
                        return new BytesBuffer();
                    }
                    sFirstRecycledEvent = bytesBuffer.mNextRecycledEvent;
                    bytesBuffer.mNextRecycledEvent = null;
                    sRecycledCount--;
                    return bytesBuffer;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        private void reset() {
        }

        public void recycle() {
            synchronized (RECYCLER_LOCK) {
                try {
                    if (sRecycledCount < 2) {
                        reset();
                        sRecycledCount++;
                        BytesBuffer bytesBuffer = sFirstRecycledEvent;
                        if (bytesBuffer != null) {
                            this.mNextRecycledEvent = bytesBuffer;
                        }
                        sFirstRecycledEvent = this;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static final class FastByteArrayOutputStream extends ByteArrayOutputStream {
        private FastByteArrayOutputStream() {
        }

        public void writeTo(byte[] bArr, int i11) {
            System.arraycopy(((ByteArrayOutputStream) this).buf, 0, bArr, i11, ((ByteArrayOutputStream) this).count);
        }
    }

    private ByteStreams() {
    }

    public static long copy(InputStream inputStream, OutputStream outputStream) throws IOException {
        Preconditions.checkNotNull(inputStream);
        Preconditions.checkNotNull(outputStream);
        BytesBuffer bytesBufferObtain = BytesBuffer.obtain();
        try {
            byte[] bArr = bytesBufferObtain.buf;
            long j11 = 0;
            while (true) {
                int i11 = inputStream.read(bArr);
                if (i11 == -1) {
                    return j11;
                }
                outputStream.write(bArr, 0, i11);
                j11 += i11;
            }
        } finally {
            bytesBufferObtain.recycle();
        }
    }

    public static int read(InputStream inputStream, byte[] bArr, int i11, int i12) throws IOException {
        Preconditions.checkNotNull(inputStream);
        Preconditions.checkNotNull(bArr);
        if (i12 < 0) {
            throw new IndexOutOfBoundsException("len is negative");
        }
        int i13 = 0;
        while (i13 < i12) {
            int i14 = inputStream.read(bArr, i11 + i13, i12 - i13);
            if (i14 == -1) {
                break;
            }
            i13 += i14;
        }
        return i13;
    }

    public static void readFully(InputStream inputStream, byte[] bArr, int i11, int i12) throws IOException {
        int i13 = read(inputStream, bArr, i11, i12);
        if (i13 == i12) {
            return;
        }
        throw new EOFException("reached end of stream after reading " + i13 + " bytes; " + i12 + " bytes expected");
    }

    public static byte[] toByteArray(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        copy(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] toByteArray(InputStream inputStream, int i11) throws IOException {
        byte[] bArr = new byte[i11];
        int i12 = i11;
        while (i12 > 0) {
            int i13 = i11 - i12;
            int i14 = inputStream.read(bArr, i13, i12);
            if (i14 == -1) {
                return Arrays.copyOf(bArr, i13);
            }
            i12 -= i14;
        }
        int i15 = inputStream.read();
        if (i15 == -1) {
            return bArr;
        }
        FastByteArrayOutputStream fastByteArrayOutputStream = new FastByteArrayOutputStream();
        fastByteArrayOutputStream.write(i15);
        copy(inputStream, fastByteArrayOutputStream);
        byte[] bArr2 = new byte[fastByteArrayOutputStream.size() + i11];
        System.arraycopy(bArr, 0, bArr2, 0, i11);
        fastByteArrayOutputStream.writeTo(bArr2, i11);
        return bArr2;
    }
}
