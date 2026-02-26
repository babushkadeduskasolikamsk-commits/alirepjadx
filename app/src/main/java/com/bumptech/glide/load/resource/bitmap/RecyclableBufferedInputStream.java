package com.bumptech.glide.load.resource.bitmap;

import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.UByte;

/* loaded from: classes.dex */
public class RecyclableBufferedInputStream extends FilterInputStream {

    /* renamed from: a */
    public volatile byte[] f25905a;

    /* renamed from: b */
    public int f25906b;

    /* renamed from: c */
    public int f25907c;

    /* renamed from: d */
    public int f25908d;

    /* renamed from: e */
    public int f25909e;

    /* renamed from: f */
    public final InterfaceC8337b f25910f;

    /* loaded from: classes4.dex */
    public static class InvalidMarkException extends IOException {
        private static final long serialVersionUID = -4338378848813561757L;

        public InvalidMarkException(String str) {
            super(str);
        }
    }

    public RecyclableBufferedInputStream(InputStream inputStream, InterfaceC8337b interfaceC8337b) {
        this(inputStream, interfaceC8337b, 65536);
    }

    /* renamed from: e */
    public static IOException m31633e() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    /* renamed from: a */
    public final int m31634a(InputStream inputStream, byte[] bArr) throws IOException {
        int i11 = this.f25908d;
        if (i11 != -1) {
            int i12 = this.f25909e - i11;
            int i13 = this.f25907c;
            if (i12 < i13) {
                if (i11 == 0 && i13 > bArr.length && this.f25906b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i13) {
                        i13 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f25910f.mo31449b(i13, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f25905a = bArr2;
                    this.f25910f.put(bArr);
                    bArr = bArr2;
                } else if (i11 > 0) {
                    System.arraycopy(bArr, i11, bArr, 0, bArr.length - i11);
                }
                int i14 = this.f25909e - this.f25908d;
                this.f25909e = i14;
                this.f25908d = 0;
                this.f25906b = 0;
                int i15 = inputStream.read(bArr, i14, bArr.length - i14);
                int i16 = this.f25909e;
                if (i15 > 0) {
                    i16 += i15;
                }
                this.f25906b = i16;
                return i15;
            }
        }
        int i17 = inputStream.read(bArr);
        if (i17 > 0) {
            this.f25908d = -1;
            this.f25909e = 0;
            this.f25906b = i17;
        }
        return i17;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f25905a == null || inputStream == null) {
            throw m31633e();
        }
        return (this.f25906b - this.f25909e) + inputStream.available();
    }

    /* renamed from: b */
    public synchronized void m31635b() {
        this.f25907c = this.f25905a.length;
    }

    /* renamed from: c */
    public synchronized void m31636c() {
        if (this.f25905a != null) {
            this.f25910f.put(this.f25905a);
            this.f25905a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f25905a != null) {
            this.f25910f.put(this.f25905a);
            this.f25905a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i11) {
        this.f25907c = Math.max(this.f25907c, i11);
        this.f25908d = this.f25909e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        byte[] bArr = this.f25905a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            throw m31633e();
        }
        if (this.f25909e >= this.f25906b && m31634a(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f25905a && (bArr = this.f25905a) == null) {
            throw m31633e();
        }
        int i11 = this.f25906b;
        int i12 = this.f25909e;
        if (i11 - i12 <= 0) {
            return -1;
        }
        this.f25909e = i12 + 1;
        return bArr[i12] & UByte.MAX_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        if (this.f25905a == null) {
            throw new IOException("Stream is closed");
        }
        int i11 = this.f25908d;
        if (-1 == i11) {
            throw new InvalidMarkException("Mark has been invalidated, pos: " + this.f25909e + " markLimit: " + this.f25907c);
        }
        this.f25909e = i11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j11) {
        if (j11 < 1) {
            return 0L;
        }
        byte[] bArr = this.f25905a;
        if (bArr == null) {
            throw m31633e();
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw m31633e();
        }
        int i11 = this.f25906b;
        int i12 = this.f25909e;
        if (i11 - i12 >= j11) {
            this.f25909e = (int) (i12 + j11);
            return j11;
        }
        long j12 = i11 - i12;
        this.f25909e = i11;
        if (this.f25908d == -1 || j11 > this.f25907c) {
            long jSkip = inputStream.skip(j11 - j12);
            if (jSkip > 0) {
                this.f25908d = -1;
            }
            return j12 + jSkip;
        }
        if (m31634a(inputStream, bArr) == -1) {
            return j12;
        }
        int i13 = this.f25906b;
        int i14 = this.f25909e;
        if (i13 - i14 >= j11 - j12) {
            this.f25909e = (int) ((i14 + j11) - j12);
            return j11;
        }
        long j13 = (j12 + i13) - i14;
        this.f25909e = i13;
        return j13;
    }

    public RecyclableBufferedInputStream(InputStream inputStream, InterfaceC8337b interfaceC8337b, int i11) {
        super(inputStream);
        this.f25908d = -1;
        this.f25910f = interfaceC8337b;
        this.f25905a = (byte[]) interfaceC8337b.mo31449b(i11, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i11, int i12) {
        int i13;
        int i14;
        byte[] bArr2 = this.f25905a;
        if (bArr2 == null) {
            throw m31633e();
        }
        if (i12 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i15 = this.f25909e;
            int i16 = this.f25906b;
            if (i15 < i16) {
                int i17 = i16 - i15 >= i12 ? i12 : i16 - i15;
                System.arraycopy(bArr2, i15, bArr, i11, i17);
                this.f25909e += i17;
                if (i17 == i12 || inputStream.available() == 0) {
                    return i17;
                }
                i11 += i17;
                i13 = i12 - i17;
            } else {
                i13 = i12;
            }
            while (true) {
                if (this.f25908d == -1 && i13 >= bArr2.length) {
                    i14 = inputStream.read(bArr, i11, i13);
                    if (i14 == -1) {
                        return i13 != i12 ? i12 - i13 : -1;
                    }
                } else {
                    if (m31634a(inputStream, bArr2) == -1) {
                        return i13 != i12 ? i12 - i13 : -1;
                    }
                    if (bArr2 != this.f25905a && (bArr2 = this.f25905a) == null) {
                        throw m31633e();
                    }
                    int i18 = this.f25906b;
                    int i19 = this.f25909e;
                    i14 = i18 - i19 >= i13 ? i13 : i18 - i19;
                    System.arraycopy(bArr2, i19, bArr, i11, i14);
                    this.f25909e += i14;
                }
                i13 -= i14;
                if (i13 == 0) {
                    return i12;
                }
                if (inputStream.available() == 0) {
                    return i12 - i13;
                }
                i11 += i14;
            }
        } else {
            throw m31633e();
        }
    }
}
