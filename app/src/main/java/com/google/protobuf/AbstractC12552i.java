package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;

/* renamed from: com.google.protobuf.i */
/* loaded from: classes.dex */
public abstract class AbstractC12552i {

    /* renamed from: d */
    public static volatile int f37599d = 100;

    /* renamed from: a */
    public int f37600a;

    /* renamed from: b */
    public int f37601b;

    /* renamed from: c */
    public boolean f37602c;

    /* renamed from: com.google.protobuf.i$b */
    public static final class b extends AbstractC12552i {

        /* renamed from: e */
        public final byte[] f37603e;

        /* renamed from: f */
        public final boolean f37604f;

        /* renamed from: g */
        public int f37605g;

        /* renamed from: h */
        public int f37606h;

        /* renamed from: i */
        public int f37607i;

        /* renamed from: j */
        public int f37608j;

        /* renamed from: k */
        public boolean f37609k;

        /* renamed from: l */
        public int f37610l;

        @Override // com.google.protobuf.AbstractC12552i
        /* renamed from: j */
        public ByteString mo45444j() {
            int iM45451q = m45451q();
            if (iM45451q > 0) {
                int i11 = this.f37605g;
                int i12 = this.f37607i;
                if (iM45451q <= i11 - i12) {
                    ByteString byteStringWrap = (this.f37604f && this.f37609k) ? ByteString.wrap(this.f37603e, i12, iM45451q) : ByteString.copyFrom(this.f37603e, i12, iM45451q);
                    this.f37607i += iM45451q;
                    return byteStringWrap;
                }
            }
            return iM45451q == 0 ? ByteString.EMPTY : ByteString.wrap(m45450p(iM45451q));
        }

        @Override // com.google.protobuf.AbstractC12552i
        /* renamed from: k */
        public String mo45445k() throws InvalidProtocolBufferException {
            int iM45451q = m45451q();
            if (iM45451q > 0) {
                int i11 = this.f37605g;
                int i12 = this.f37607i;
                if (iM45451q <= i11 - i12) {
                    String str = new String(this.f37603e, i12, iM45451q, AbstractC12579v.f37714b);
                    this.f37607i += iM45451q;
                    return str;
                }
            }
            if (iM45451q == 0) {
                return "";
            }
            if (iM45451q < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.AbstractC12552i
        /* renamed from: l */
        public String mo45446l() throws InvalidProtocolBufferException {
            int iM45451q = m45451q();
            if (iM45451q > 0) {
                int i11 = this.f37605g;
                int i12 = this.f37607i;
                if (iM45451q <= i11 - i12) {
                    String strM45096h = Utf8.m45096h(this.f37603e, i12, iM45451q);
                    this.f37607i += iM45451q;
                    return strM45096h;
                }
            }
            if (iM45451q == 0) {
                return "";
            }
            if (iM45451q <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        /* renamed from: m */
        public int m45447m() {
            return this.f37607i - this.f37608j;
        }

        /* renamed from: n */
        public int m45448n(int i11) throws InvalidProtocolBufferException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int iM45447m = i11 + m45447m();
            if (iM45447m < 0) {
                throw InvalidProtocolBufferException.parseFailure();
            }
            int i12 = this.f37610l;
            if (iM45447m > i12) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f37610l = iM45447m;
            m45453s();
            return i12;
        }

        /* renamed from: o */
        public byte m45449o() throws InvalidProtocolBufferException {
            int i11 = this.f37607i;
            if (i11 == this.f37605g) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f37603e;
            this.f37607i = i11 + 1;
            return bArr[i11];
        }

        /* renamed from: p */
        public byte[] m45450p(int i11) throws InvalidProtocolBufferException {
            if (i11 > 0) {
                int i12 = this.f37605g;
                int i13 = this.f37607i;
                if (i11 <= i12 - i13) {
                    int i14 = i11 + i13;
                    this.f37607i = i14;
                    return Arrays.copyOfRange(this.f37603e, i13, i14);
                }
            }
            if (i11 > 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i11 == 0) {
                return AbstractC12579v.f37716d;
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        /* renamed from: q */
        public int m45451q() {
            int i11;
            int i12 = this.f37607i;
            int i13 = this.f37605g;
            if (i13 != i12) {
                byte[] bArr = this.f37603e;
                int i14 = i12 + 1;
                byte b11 = bArr[i12];
                if (b11 >= 0) {
                    this.f37607i = i14;
                    return b11;
                }
                if (i13 - i14 >= 9) {
                    int i15 = i12 + 2;
                    int i16 = (bArr[i14] << 7) ^ b11;
                    if (i16 < 0) {
                        i11 = i16 ^ (-128);
                    } else {
                        int i17 = i12 + 3;
                        int i18 = (bArr[i15] << 14) ^ i16;
                        if (i18 >= 0) {
                            i11 = i18 ^ 16256;
                        } else {
                            int i19 = i12 + 4;
                            int i21 = i18 ^ (bArr[i17] << 21);
                            if (i21 < 0) {
                                i11 = (-2080896) ^ i21;
                            } else {
                                i17 = i12 + 5;
                                byte b12 = bArr[i19];
                                int i22 = (i21 ^ (b12 << 28)) ^ 266354560;
                                if (b12 < 0) {
                                    i19 = i12 + 6;
                                    if (bArr[i17] < 0) {
                                        i17 = i12 + 7;
                                        if (bArr[i19] < 0) {
                                            i19 = i12 + 8;
                                            if (bArr[i17] < 0) {
                                                i17 = i12 + 9;
                                                if (bArr[i19] < 0) {
                                                    int i23 = i12 + 10;
                                                    if (bArr[i17] >= 0) {
                                                        i15 = i23;
                                                        i11 = i22;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i11 = i22;
                                }
                                i11 = i22;
                            }
                            i15 = i19;
                        }
                        i15 = i17;
                    }
                    this.f37607i = i15;
                    return i11;
                }
            }
            return (int) m45452r();
        }

        /* renamed from: r */
        public long m45452r() throws InvalidProtocolBufferException {
            long j11 = 0;
            for (int i11 = 0; i11 < 64; i11 += 7) {
                j11 |= (r3 & ByteCompanionObject.MAX_VALUE) << i11;
                if ((m45449o() & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j11;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* renamed from: s */
        public final void m45453s() {
            int i11 = this.f37605g + this.f37606h;
            this.f37605g = i11;
            int i12 = i11 - this.f37608j;
            int i13 = this.f37610l;
            if (i12 <= i13) {
                this.f37606h = 0;
                return;
            }
            int i14 = i12 - i13;
            this.f37606h = i14;
            this.f37605g = i11 - i14;
        }

        public b(byte[] bArr, int i11, int i12, boolean z11) {
            super();
            this.f37610l = Integer.MAX_VALUE;
            this.f37603e = bArr;
            this.f37605g = i12 + i11;
            this.f37607i = i11;
            this.f37608j = i11;
            this.f37604f = z11;
        }
    }

    /* renamed from: com.google.protobuf.i$c */
    /* loaded from: classes5.dex */
    public static final class c extends AbstractC12552i {

        /* renamed from: e */
        public final Iterable f37611e;

        /* renamed from: f */
        public final Iterator f37612f;

        /* renamed from: g */
        public ByteBuffer f37613g;

        /* renamed from: h */
        public final boolean f37614h;

        /* renamed from: i */
        public boolean f37615i;

        /* renamed from: j */
        public int f37616j;

        /* renamed from: k */
        public int f37617k;

        /* renamed from: l */
        public int f37618l;

        /* renamed from: m */
        public int f37619m;

        /* renamed from: n */
        public long f37620n;

        /* renamed from: o */
        public long f37621o;

        /* renamed from: p */
        public long f37622p;

        /* renamed from: q */
        public long f37623q;

        @Override // com.google.protobuf.AbstractC12552i
        /* renamed from: j */
        public ByteString mo45444j() throws InvalidProtocolBufferException {
            int iM45458q = m45458q();
            if (iM45458q > 0) {
                long j11 = iM45458q;
                long j12 = this.f37623q;
                long j13 = this.f37620n;
                if (j11 <= j12 - j13) {
                    if (this.f37614h && this.f37615i) {
                        int i11 = (int) (j13 - this.f37622p);
                        ByteString byteStringWrap = ByteString.wrap(m45461t(i11, iM45458q + i11));
                        this.f37620n += j11;
                        return byteStringWrap;
                    }
                    byte[] bArr = new byte[iM45458q];
                    AbstractC12554i1.m45528p(j13, bArr, 0L, j11);
                    this.f37620n += j11;
                    return ByteString.wrap(bArr);
                }
            }
            if (iM45458q <= 0 || iM45458q > m45460s()) {
                if (iM45458q == 0) {
                    return ByteString.EMPTY;
                }
                if (iM45458q < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (!this.f37614h || !this.f37615i) {
                byte[] bArr2 = new byte[iM45458q];
                m45457p(bArr2, 0, iM45458q);
                return ByteString.wrap(bArr2);
            }
            ArrayList arrayList = new ArrayList();
            while (iM45458q > 0) {
                if (m45454m() == 0) {
                    m45455n();
                }
                int iMin = Math.min(iM45458q, (int) m45454m());
                int i12 = (int) (this.f37620n - this.f37622p);
                arrayList.add(ByteString.wrap(m45461t(i12, i12 + iMin)));
                iM45458q -= iMin;
                this.f37620n += iMin;
            }
            return ByteString.copyFrom(arrayList);
        }

        @Override // com.google.protobuf.AbstractC12552i
        /* renamed from: k */
        public String mo45445k() throws InvalidProtocolBufferException {
            int iM45458q = m45458q();
            if (iM45458q > 0) {
                long j11 = iM45458q;
                long j12 = this.f37623q;
                long j13 = this.f37620n;
                if (j11 <= j12 - j13) {
                    byte[] bArr = new byte[iM45458q];
                    AbstractC12554i1.m45528p(j13, bArr, 0L, j11);
                    String str = new String(bArr, AbstractC12579v.f37714b);
                    this.f37620n += j11;
                    return str;
                }
            }
            if (iM45458q > 0 && iM45458q <= m45460s()) {
                byte[] bArr2 = new byte[iM45458q];
                m45457p(bArr2, 0, iM45458q);
                return new String(bArr2, AbstractC12579v.f37714b);
            }
            if (iM45458q == 0) {
                return "";
            }
            if (iM45458q < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.protobuf.AbstractC12552i
        /* renamed from: l */
        public String mo45446l() throws InvalidProtocolBufferException {
            int iM45458q = m45458q();
            if (iM45458q > 0) {
                long j11 = iM45458q;
                long j12 = this.f37623q;
                long j13 = this.f37620n;
                if (j11 <= j12 - j13) {
                    String strM45095g = Utf8.m45095g(this.f37613g, (int) (j13 - this.f37621o), iM45458q);
                    this.f37620n += j11;
                    return strM45095g;
                }
            }
            if (iM45458q >= 0 && iM45458q <= m45460s()) {
                byte[] bArr = new byte[iM45458q];
                m45457p(bArr, 0, iM45458q);
                return Utf8.m45096h(bArr, 0, iM45458q);
            }
            if (iM45458q == 0) {
                return "";
            }
            if (iM45458q <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        /* renamed from: m */
        public final long m45454m() {
            return this.f37623q - this.f37620n;
        }

        /* renamed from: n */
        public final void m45455n() throws InvalidProtocolBufferException {
            if (!this.f37612f.hasNext()) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            m45462u();
        }

        /* renamed from: o */
        public byte m45456o() throws InvalidProtocolBufferException {
            if (m45454m() == 0) {
                m45455n();
            }
            long j11 = this.f37620n;
            this.f37620n = 1 + j11;
            return AbstractC12554i1.m45535w(j11);
        }

        /* renamed from: p */
        public final void m45457p(byte[] bArr, int i11, int i12) throws InvalidProtocolBufferException {
            if (i12 < 0 || i12 > m45460s()) {
                if (i12 > 0) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                if (i12 != 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                return;
            }
            int i13 = i12;
            while (i13 > 0) {
                if (m45454m() == 0) {
                    m45455n();
                }
                int iMin = Math.min(i13, (int) m45454m());
                long j11 = iMin;
                AbstractC12554i1.m45528p(this.f37620n, bArr, (i12 - i13) + i11, j11);
                i13 -= iMin;
                this.f37620n += j11;
            }
        }

        /* renamed from: q */
        public int m45458q() {
            int i11;
            long j11 = this.f37620n;
            if (this.f37623q != j11) {
                long j12 = j11 + 1;
                byte bM45535w = AbstractC12554i1.m45535w(j11);
                if (bM45535w >= 0) {
                    this.f37620n++;
                    return bM45535w;
                }
                if (this.f37623q - this.f37620n >= 10) {
                    long j13 = 2 + j11;
                    int iM45535w = (AbstractC12554i1.m45535w(j12) << 7) ^ bM45535w;
                    if (iM45535w < 0) {
                        i11 = iM45535w ^ (-128);
                    } else {
                        long j14 = 3 + j11;
                        int iM45535w2 = (AbstractC12554i1.m45535w(j13) << 14) ^ iM45535w;
                        if (iM45535w2 >= 0) {
                            i11 = iM45535w2 ^ 16256;
                        } else {
                            long j15 = 4 + j11;
                            int iM45535w3 = iM45535w2 ^ (AbstractC12554i1.m45535w(j14) << 21);
                            if (iM45535w3 < 0) {
                                i11 = (-2080896) ^ iM45535w3;
                            } else {
                                j14 = 5 + j11;
                                byte bM45535w2 = AbstractC12554i1.m45535w(j15);
                                int i12 = (iM45535w3 ^ (bM45535w2 << 28)) ^ 266354560;
                                if (bM45535w2 < 0) {
                                    j15 = 6 + j11;
                                    if (AbstractC12554i1.m45535w(j14) < 0) {
                                        j14 = 7 + j11;
                                        if (AbstractC12554i1.m45535w(j15) < 0) {
                                            j15 = 8 + j11;
                                            if (AbstractC12554i1.m45535w(j14) < 0) {
                                                j14 = 9 + j11;
                                                if (AbstractC12554i1.m45535w(j15) < 0) {
                                                    long j16 = j11 + 10;
                                                    if (AbstractC12554i1.m45535w(j14) >= 0) {
                                                        i11 = i12;
                                                        j13 = j16;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i11 = i12;
                                }
                                i11 = i12;
                            }
                            j13 = j15;
                        }
                        j13 = j14;
                    }
                    this.f37620n = j13;
                    return i11;
                }
            }
            return (int) m45459r();
        }

        /* renamed from: r */
        public long m45459r() throws InvalidProtocolBufferException {
            long j11 = 0;
            for (int i11 = 0; i11 < 64; i11 += 7) {
                j11 |= (r3 & ByteCompanionObject.MAX_VALUE) << i11;
                if ((m45456o() & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j11;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* renamed from: s */
        public final int m45460s() {
            return (int) (((this.f37616j - this.f37618l) - this.f37620n) + this.f37621o);
        }

        /* renamed from: t */
        public final ByteBuffer m45461t(int i11, int i12) {
            int iPosition = this.f37613g.position();
            int iLimit = this.f37613g.limit();
            ByteBuffer byteBuffer = this.f37613g;
            try {
                try {
                    byteBuffer.position(i11);
                    byteBuffer.limit(i12);
                    return this.f37613g.slice();
                } catch (IllegalArgumentException unused) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
            } finally {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
            }
        }

        /* renamed from: u */
        public final void m45462u() {
            ByteBuffer byteBuffer = (ByteBuffer) this.f37612f.next();
            this.f37613g = byteBuffer;
            this.f37618l += (int) (this.f37620n - this.f37621o);
            long jPosition = byteBuffer.position();
            this.f37620n = jPosition;
            this.f37621o = jPosition;
            this.f37623q = this.f37613g.limit();
            long jM45523k = AbstractC12554i1.m45523k(this.f37613g);
            this.f37622p = jM45523k;
            this.f37620n += jM45523k;
            this.f37621o += jM45523k;
            this.f37623q += jM45523k;
        }

        public c(Iterable iterable, int i11, boolean z11) {
            super();
            this.f37617k = Integer.MAX_VALUE;
            this.f37616j = i11;
            this.f37611e = iterable;
            this.f37612f = iterable.iterator();
            this.f37614h = z11;
            this.f37618l = 0;
            this.f37619m = 0;
            if (i11 != 0) {
                m45462u();
                return;
            }
            this.f37613g = AbstractC12579v.f37717e;
            this.f37620n = 0L;
            this.f37621o = 0L;
            this.f37623q = 0L;
            this.f37622p = 0L;
        }
    }

    /* renamed from: com.google.protobuf.i$d */
    /* loaded from: classes5.dex */
    public static final class d extends AbstractC12552i {

        /* renamed from: e */
        public final InputStream f37624e;

        /* renamed from: f */
        public final byte[] f37625f;

        /* renamed from: g */
        public int f37626g;

        /* renamed from: h */
        public int f37627h;

        /* renamed from: i */
        public int f37628i;

        /* renamed from: j */
        public int f37629j;

        /* renamed from: k */
        public int f37630k;

        /* renamed from: m */
        public static int m45463m(InputStream inputStream) throws InvalidProtocolBufferException {
            try {
                return inputStream.available();
            } catch (InvalidProtocolBufferException e11) {
                e11.setThrownFromInputStream();
                throw e11;
            }
        }

        /* renamed from: n */
        public static int m45464n(InputStream inputStream, byte[] bArr, int i11, int i12) throws InvalidProtocolBufferException {
            try {
                return inputStream.read(bArr, i11, i12);
            } catch (InvalidProtocolBufferException e11) {
                e11.setThrownFromInputStream();
                throw e11;
            }
        }

        /* renamed from: v */
        private void m45465v() {
            int i11 = this.f37626g + this.f37627h;
            this.f37626g = i11;
            int i12 = this.f37629j + i11;
            int i13 = this.f37630k;
            if (i12 <= i13) {
                this.f37627h = 0;
                return;
            }
            int i14 = i12 - i13;
            this.f37627h = i14;
            this.f37626g = i11 - i14;
        }

        /* renamed from: x */
        public static long m45466x(InputStream inputStream, long j11) throws InvalidProtocolBufferException {
            try {
                return inputStream.skip(j11);
            } catch (InvalidProtocolBufferException e11) {
                e11.setThrownFromInputStream();
                throw e11;
            }
        }

        /* renamed from: A */
        public final boolean m45467A(int i11) throws InvalidProtocolBufferException {
            int i12 = this.f37628i;
            int i13 = i12 + i11;
            int i14 = this.f37626g;
            if (i13 <= i14) {
                throw new IllegalStateException("refillBuffer() called when " + i11 + " bytes were already available in buffer");
            }
            int i15 = this.f37601b;
            int i16 = this.f37629j;
            if (i11 > (i15 - i16) - i12 || i16 + i12 + i11 > this.f37630k) {
                return false;
            }
            if (i12 > 0) {
                if (i14 > i12) {
                    byte[] bArr = this.f37625f;
                    System.arraycopy(bArr, i12, bArr, 0, i14 - i12);
                }
                this.f37629j += i12;
                this.f37626g -= i12;
                this.f37628i = 0;
            }
            InputStream inputStream = this.f37624e;
            byte[] bArr2 = this.f37625f;
            int i17 = this.f37626g;
            int iM45464n = m45464n(inputStream, bArr2, i17, Math.min(bArr2.length - i17, (this.f37601b - this.f37629j) - i17));
            if (iM45464n == 0 || iM45464n < -1 || iM45464n > this.f37625f.length) {
                throw new IllegalStateException(this.f37624e.getClass() + "#read(byte[]) returned invalid result: " + iM45464n + "\nThe InputStream implementation is buggy.");
            }
            if (iM45464n <= 0) {
                return false;
            }
            this.f37626g += iM45464n;
            m45465v();
            if (this.f37626g >= i11) {
                return true;
            }
            return m45467A(i11);
        }

        @Override // com.google.protobuf.AbstractC12552i
        /* renamed from: j */
        public ByteString mo45444j() throws InvalidProtocolBufferException {
            int iM45473t = m45473t();
            int i11 = this.f37626g;
            int i12 = this.f37628i;
            if (iM45473t <= i11 - i12 && iM45473t > 0) {
                ByteString byteStringCopyFrom = ByteString.copyFrom(this.f37625f, i12, iM45473t);
                this.f37628i += iM45473t;
                return byteStringCopyFrom;
            }
            if (iM45473t == 0) {
                return ByteString.EMPTY;
            }
            if (iM45473t >= 0) {
                return m45468o(iM45473t);
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // com.google.protobuf.AbstractC12552i
        /* renamed from: k */
        public String mo45445k() throws InvalidProtocolBufferException {
            int iM45473t = m45473t();
            if (iM45473t > 0) {
                int i11 = this.f37626g;
                int i12 = this.f37628i;
                if (iM45473t <= i11 - i12) {
                    String str = new String(this.f37625f, i12, iM45473t, AbstractC12579v.f37714b);
                    this.f37628i += iM45473t;
                    return str;
                }
            }
            if (iM45473t == 0) {
                return "";
            }
            if (iM45473t < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (iM45473t > this.f37626g) {
                return new String(m45470q(iM45473t, false), AbstractC12579v.f37714b);
            }
            m45475w(iM45473t);
            String str2 = new String(this.f37625f, this.f37628i, iM45473t, AbstractC12579v.f37714b);
            this.f37628i += iM45473t;
            return str2;
        }

        @Override // com.google.protobuf.AbstractC12552i
        /* renamed from: l */
        public String mo45446l() throws IOException {
            byte[] bArrM45470q;
            int iM45473t = m45473t();
            int i11 = this.f37628i;
            int i12 = this.f37626g;
            if (iM45473t <= i12 - i11 && iM45473t > 0) {
                bArrM45470q = this.f37625f;
                this.f37628i = i11 + iM45473t;
            } else {
                if (iM45473t == 0) {
                    return "";
                }
                if (iM45473t < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                i11 = 0;
                if (iM45473t <= i12) {
                    m45475w(iM45473t);
                    bArrM45470q = this.f37625f;
                    this.f37628i = iM45473t;
                } else {
                    bArrM45470q = m45470q(iM45473t, false);
                }
            }
            return Utf8.m45096h(bArrM45470q, i11, iM45473t);
        }

        /* renamed from: o */
        public final ByteString m45468o(int i11) throws IOException {
            byte[] bArrM45471r = m45471r(i11);
            if (bArrM45471r != null) {
                return ByteString.copyFrom(bArrM45471r);
            }
            int i12 = this.f37628i;
            int i13 = this.f37626g;
            int length = i13 - i12;
            this.f37629j += i13;
            this.f37628i = 0;
            this.f37626g = 0;
            List<byte[]> listM45472s = m45472s(i11 - length);
            byte[] bArr = new byte[i11];
            System.arraycopy(this.f37625f, i12, bArr, 0, length);
            for (byte[] bArr2 : listM45472s) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return ByteString.wrap(bArr);
        }

        /* renamed from: p */
        public byte m45469p() throws InvalidProtocolBufferException {
            if (this.f37628i == this.f37626g) {
                m45475w(1);
            }
            byte[] bArr = this.f37625f;
            int i11 = this.f37628i;
            this.f37628i = i11 + 1;
            return bArr[i11];
        }

        /* renamed from: q */
        public final byte[] m45470q(int i11, boolean z11) throws IOException {
            byte[] bArrM45471r = m45471r(i11);
            if (bArrM45471r != null) {
                return z11 ? (byte[]) bArrM45471r.clone() : bArrM45471r;
            }
            int i12 = this.f37628i;
            int i13 = this.f37626g;
            int length = i13 - i12;
            this.f37629j += i13;
            this.f37628i = 0;
            this.f37626g = 0;
            List<byte[]> listM45472s = m45472s(i11 - length);
            byte[] bArr = new byte[i11];
            System.arraycopy(this.f37625f, i12, bArr, 0, length);
            for (byte[] bArr2 : listM45472s) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        /* renamed from: r */
        public final byte[] m45471r(int i11) throws InvalidProtocolBufferException {
            if (i11 == 0) {
                return AbstractC12579v.f37716d;
            }
            if (i11 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int i12 = this.f37629j;
            int i13 = this.f37628i;
            int i14 = i12 + i13 + i11;
            if (i14 - this.f37601b > 0) {
                throw InvalidProtocolBufferException.sizeLimitExceeded();
            }
            int i15 = this.f37630k;
            if (i14 > i15) {
                m45476y((i15 - i12) - i13);
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            int i16 = this.f37626g - i13;
            int i17 = i11 - i16;
            if (i17 >= 4096 && i17 > m45463m(this.f37624e)) {
                return null;
            }
            byte[] bArr = new byte[i11];
            System.arraycopy(this.f37625f, this.f37628i, bArr, 0, i16);
            this.f37629j += this.f37626g;
            this.f37628i = 0;
            this.f37626g = 0;
            while (i16 < i11) {
                int iM45464n = m45464n(this.f37624e, bArr, i16, i11 - i16);
                if (iM45464n == -1) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.f37629j += iM45464n;
                i16 += iM45464n;
            }
            return bArr;
        }

        /* renamed from: s */
        public final List m45472s(int i11) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i11 > 0) {
                int iMin = Math.min(i11, 4096);
                byte[] bArr = new byte[iMin];
                int i12 = 0;
                while (i12 < iMin) {
                    int i13 = this.f37624e.read(bArr, i12, iMin - i12);
                    if (i13 == -1) {
                        throw InvalidProtocolBufferException.truncatedMessage();
                    }
                    this.f37629j += i13;
                    i12 += i13;
                }
                i11 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        /* renamed from: t */
        public int m45473t() {
            int i11;
            int i12 = this.f37628i;
            int i13 = this.f37626g;
            if (i13 != i12) {
                byte[] bArr = this.f37625f;
                int i14 = i12 + 1;
                byte b11 = bArr[i12];
                if (b11 >= 0) {
                    this.f37628i = i14;
                    return b11;
                }
                if (i13 - i14 >= 9) {
                    int i15 = i12 + 2;
                    int i16 = (bArr[i14] << 7) ^ b11;
                    if (i16 < 0) {
                        i11 = i16 ^ (-128);
                    } else {
                        int i17 = i12 + 3;
                        int i18 = (bArr[i15] << 14) ^ i16;
                        if (i18 >= 0) {
                            i11 = i18 ^ 16256;
                        } else {
                            int i19 = i12 + 4;
                            int i21 = i18 ^ (bArr[i17] << 21);
                            if (i21 < 0) {
                                i11 = (-2080896) ^ i21;
                            } else {
                                i17 = i12 + 5;
                                byte b12 = bArr[i19];
                                int i22 = (i21 ^ (b12 << 28)) ^ 266354560;
                                if (b12 < 0) {
                                    i19 = i12 + 6;
                                    if (bArr[i17] < 0) {
                                        i17 = i12 + 7;
                                        if (bArr[i19] < 0) {
                                            i19 = i12 + 8;
                                            if (bArr[i17] < 0) {
                                                i17 = i12 + 9;
                                                if (bArr[i19] < 0) {
                                                    int i23 = i12 + 10;
                                                    if (bArr[i17] >= 0) {
                                                        i15 = i23;
                                                        i11 = i22;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i11 = i22;
                                }
                                i11 = i22;
                            }
                            i15 = i19;
                        }
                        i15 = i17;
                    }
                    this.f37628i = i15;
                    return i11;
                }
            }
            return (int) m45474u();
        }

        /* renamed from: u */
        public long m45474u() throws InvalidProtocolBufferException {
            long j11 = 0;
            for (int i11 = 0; i11 < 64; i11 += 7) {
                j11 |= (r3 & ByteCompanionObject.MAX_VALUE) << i11;
                if ((m45469p() & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j11;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* renamed from: w */
        public final void m45475w(int i11) throws InvalidProtocolBufferException {
            if (m45467A(i11)) {
                return;
            }
            if (i11 <= (this.f37601b - this.f37629j) - this.f37628i) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.sizeLimitExceeded();
        }

        /* renamed from: y */
        public void m45476y(int i11) throws InvalidProtocolBufferException {
            int i12 = this.f37626g;
            int i13 = this.f37628i;
            if (i11 > i12 - i13 || i11 < 0) {
                m45477z(i11);
            } else {
                this.f37628i = i13 + i11;
            }
        }

        /* renamed from: z */
        public final void m45477z(int i11) throws InvalidProtocolBufferException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int i12 = this.f37629j;
            int i13 = this.f37628i;
            int i14 = i12 + i13 + i11;
            int i15 = this.f37630k;
            if (i14 > i15) {
                m45476y((i15 - i12) - i13);
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f37629j = i12 + i13;
            int i16 = this.f37626g - i13;
            this.f37626g = 0;
            this.f37628i = 0;
            while (i16 < i11) {
                try {
                    long j11 = i11 - i16;
                    long jM45466x = m45466x(this.f37624e, j11);
                    if (jM45466x < 0 || jM45466x > j11) {
                        throw new IllegalStateException(this.f37624e.getClass() + "#skip returned invalid result: " + jM45466x + "\nThe InputStream implementation is buggy.");
                    }
                    if (jM45466x == 0) {
                        break;
                    } else {
                        i16 += (int) jM45466x;
                    }
                } finally {
                    this.f37629j += i16;
                    m45465v();
                }
            }
            if (i16 >= i11) {
                return;
            }
            int i17 = this.f37626g;
            int i18 = i17 - this.f37628i;
            this.f37628i = i17;
            m45475w(1);
            while (true) {
                int i19 = i11 - i18;
                int i21 = this.f37626g;
                if (i19 <= i21) {
                    this.f37628i = i19;
                    return;
                } else {
                    i18 += i21;
                    this.f37628i = i21;
                    m45475w(1);
                }
            }
        }

        public d(InputStream inputStream, int i11) {
            super();
            this.f37630k = Integer.MAX_VALUE;
            AbstractC12579v.m45708b(inputStream, "input");
            this.f37624e = inputStream;
            this.f37625f = new byte[i11];
            this.f37626g = 0;
            this.f37628i = 0;
            this.f37629j = 0;
        }
    }

    /* renamed from: com.google.protobuf.i$e */
    /* loaded from: classes5.dex */
    public static final class e extends AbstractC12552i {

        /* renamed from: e */
        public final ByteBuffer f37631e;

        /* renamed from: f */
        public final boolean f37632f;

        /* renamed from: g */
        public final long f37633g;

        /* renamed from: h */
        public long f37634h;

        /* renamed from: i */
        public long f37635i;

        /* renamed from: j */
        public long f37636j;

        /* renamed from: k */
        public boolean f37637k;

        /* renamed from: l */
        public int f37638l;

        /* renamed from: n */
        public static boolean m45478n() {
            return AbstractC12554i1.m45497J();
        }

        /* renamed from: r */
        private int m45479r() {
            return (int) (this.f37634h - this.f37635i);
        }

        @Override // com.google.protobuf.AbstractC12552i
        /* renamed from: j */
        public ByteString mo45444j() throws InvalidProtocolBufferException {
            int iM45482p = m45482p();
            if (iM45482p <= 0 || iM45482p > m45479r()) {
                if (iM45482p == 0) {
                    return ByteString.EMPTY;
                }
                if (iM45482p < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (this.f37632f && this.f37637k) {
                long j11 = this.f37635i;
                long j12 = iM45482p;
                ByteBuffer byteBufferM45484s = m45484s(j11, j11 + j12);
                this.f37635i += j12;
                return ByteString.wrap(byteBufferM45484s);
            }
            byte[] bArr = new byte[iM45482p];
            long j13 = iM45482p;
            AbstractC12554i1.m45528p(this.f37635i, bArr, 0L, j13);
            this.f37635i += j13;
            return ByteString.wrap(bArr);
        }

        @Override // com.google.protobuf.AbstractC12552i
        /* renamed from: k */
        public String mo45445k() throws InvalidProtocolBufferException {
            int iM45482p = m45482p();
            if (iM45482p <= 0 || iM45482p > m45479r()) {
                if (iM45482p == 0) {
                    return "";
                }
                if (iM45482p < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = new byte[iM45482p];
            long j11 = iM45482p;
            AbstractC12554i1.m45528p(this.f37635i, bArr, 0L, j11);
            String str = new String(bArr, AbstractC12579v.f37714b);
            this.f37635i += j11;
            return str;
        }

        @Override // com.google.protobuf.AbstractC12552i
        /* renamed from: l */
        public String mo45446l() throws InvalidProtocolBufferException {
            int iM45482p = m45482p();
            if (iM45482p > 0 && iM45482p <= m45479r()) {
                String strM45095g = Utf8.m45095g(this.f37631e, m45480m(this.f37635i), iM45482p);
                this.f37635i += iM45482p;
                return strM45095g;
            }
            if (iM45482p == 0) {
                return "";
            }
            if (iM45482p <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        /* renamed from: m */
        public final int m45480m(long j11) {
            return (int) (j11 - this.f37633g);
        }

        /* renamed from: o */
        public byte m45481o() throws InvalidProtocolBufferException {
            long j11 = this.f37635i;
            if (j11 == this.f37634h) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f37635i = 1 + j11;
            return AbstractC12554i1.m45535w(j11);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
        
            if (com.google.protobuf.AbstractC12554i1.m45535w(r3) < 0) goto L34;
         */
        /* renamed from: p */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int m45482p() {
            /*
                r10 = this;
                long r0 = r10.f37635i
                long r2 = r10.f37634h
                int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r4 != 0) goto La
                goto L8e
            La:
                r2 = 1
                long r2 = r2 + r0
                byte r4 = com.google.protobuf.AbstractC12554i1.m45535w(r0)
                if (r4 < 0) goto L16
                r10.f37635i = r2
                return r4
            L16:
                long r5 = r10.f37634h
                long r5 = r5 - r2
                r7 = 9
                int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r9 >= 0) goto L21
                goto L8e
            L21:
                r5 = 2
                long r5 = r5 + r0
                byte r2 = com.google.protobuf.AbstractC12554i1.m45535w(r2)
                int r2 = r2 << 7
                r2 = r2 ^ r4
                if (r2 >= 0) goto L31
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L98
            L31:
                r3 = 3
                long r3 = r3 + r0
                byte r5 = com.google.protobuf.AbstractC12554i1.m45535w(r5)
                int r5 = r5 << 14
                r2 = r2 ^ r5
                if (r2 < 0) goto L41
                r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
            L3f:
                r5 = r3
                goto L98
            L41:
                r5 = 4
                long r5 = r5 + r0
                byte r3 = com.google.protobuf.AbstractC12554i1.m45535w(r3)
                int r3 = r3 << 21
                r2 = r2 ^ r3
                if (r2 >= 0) goto L52
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L98
            L52:
                r3 = 5
                long r3 = r3 + r0
                byte r5 = com.google.protobuf.AbstractC12554i1.m45535w(r5)
                int r6 = r5 << 28
                r2 = r2 ^ r6
                r6 = 266354560(0xfe03f80, float:2.2112565E-29)
                r2 = r2 ^ r6
                if (r5 >= 0) goto L96
                r5 = 6
                long r5 = r5 + r0
                byte r3 = com.google.protobuf.AbstractC12554i1.m45535w(r3)
                if (r3 >= 0) goto L94
                r3 = 7
                long r3 = r3 + r0
                byte r5 = com.google.protobuf.AbstractC12554i1.m45535w(r5)
                if (r5 >= 0) goto L96
                r5 = 8
                long r5 = r5 + r0
                byte r3 = com.google.protobuf.AbstractC12554i1.m45535w(r3)
                if (r3 >= 0) goto L94
                long r3 = r0 + r7
                byte r5 = com.google.protobuf.AbstractC12554i1.m45535w(r5)
                if (r5 >= 0) goto L96
                r5 = 10
                long r5 = r5 + r0
                byte r0 = com.google.protobuf.AbstractC12554i1.m45535w(r3)
                if (r0 >= 0) goto L94
            L8e:
                long r0 = r10.m45483q()
                int r1 = (int) r0
                return r1
            L94:
                r0 = r2
                goto L98
            L96:
                r0 = r2
                goto L3f
            L98:
                r10.f37635i = r5
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.AbstractC12552i.e.m45482p():int");
        }

        /* renamed from: q */
        public long m45483q() throws InvalidProtocolBufferException {
            long j11 = 0;
            for (int i11 = 0; i11 < 64; i11 += 7) {
                j11 |= (r3 & ByteCompanionObject.MAX_VALUE) << i11;
                if ((m45481o() & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j11;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* renamed from: s */
        public final ByteBuffer m45484s(long j11, long j12) {
            int iPosition = this.f37631e.position();
            int iLimit = this.f37631e.limit();
            ByteBuffer byteBuffer = this.f37631e;
            try {
                try {
                    byteBuffer.position(m45480m(j11));
                    byteBuffer.limit(m45480m(j12));
                    return this.f37631e.slice();
                } catch (IllegalArgumentException e11) {
                    InvalidProtocolBufferException invalidProtocolBufferExceptionTruncatedMessage = InvalidProtocolBufferException.truncatedMessage();
                    invalidProtocolBufferExceptionTruncatedMessage.initCause(e11);
                    throw invalidProtocolBufferExceptionTruncatedMessage;
                }
            } finally {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
            }
        }

        public e(ByteBuffer byteBuffer, boolean z11) {
            super();
            this.f37638l = Integer.MAX_VALUE;
            this.f37631e = byteBuffer;
            long jM45523k = AbstractC12554i1.m45523k(byteBuffer);
            this.f37633g = jM45523k;
            this.f37634h = byteBuffer.limit() + jM45523k;
            long jPosition = jM45523k + byteBuffer.position();
            this.f37635i = jPosition;
            this.f37636j = jPosition;
            this.f37632f = z11;
        }
    }

    /* renamed from: a */
    public static int m45435a(int i11) {
        return (-(i11 & 1)) ^ (i11 >>> 1);
    }

    /* renamed from: b */
    public static long m45436b(long j11) {
        return (-(j11 & 1)) ^ (j11 >>> 1);
    }

    /* renamed from: c */
    public static AbstractC12552i m45437c(InputStream inputStream) {
        return m45438d(inputStream, 4096);
    }

    /* renamed from: d */
    public static AbstractC12552i m45438d(InputStream inputStream, int i11) {
        if (i11 > 0) {
            return inputStream == null ? m45441g(AbstractC12579v.f37716d) : new d(inputStream, i11);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    /* renamed from: e */
    public static AbstractC12552i m45439e(Iterable iterable, boolean z11) {
        Iterator it = iterable.iterator();
        int i11 = 0;
        int iRemaining = 0;
        while (it.hasNext()) {
            ByteBuffer byteBuffer = (ByteBuffer) it.next();
            iRemaining += byteBuffer.remaining();
            i11 = byteBuffer.hasArray() ? i11 | 1 : byteBuffer.isDirect() ? i11 | 2 : i11 | 4;
        }
        return i11 == 2 ? new c(iterable, iRemaining, z11) : m45437c(new C12583x(iterable));
    }

    /* renamed from: f */
    public static AbstractC12552i m45440f(ByteBuffer byteBuffer, boolean z11) {
        if (byteBuffer.hasArray()) {
            return m45443i(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), z11);
        }
        if (byteBuffer.isDirect() && e.m45478n()) {
            return new e(byteBuffer, z11);
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.duplicate().get(bArr);
        return m45443i(bArr, 0, iRemaining, true);
    }

    /* renamed from: g */
    public static AbstractC12552i m45441g(byte[] bArr) {
        return m45442h(bArr, 0, bArr.length);
    }

    /* renamed from: h */
    public static AbstractC12552i m45442h(byte[] bArr, int i11, int i12) {
        return m45443i(bArr, i11, i12, false);
    }

    /* renamed from: i */
    public static AbstractC12552i m45443i(byte[] bArr, int i11, int i12, boolean z11) {
        b bVar = new b(bArr, i11, i12, z11);
        try {
            bVar.m45448n(i12);
            return bVar;
        } catch (InvalidProtocolBufferException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    /* renamed from: j */
    public abstract ByteString mo45444j();

    /* renamed from: k */
    public abstract String mo45445k();

    /* renamed from: l */
    public abstract String mo45446l();

    public AbstractC12552i() {
        this.f37600a = f37599d;
        this.f37601b = Integer.MAX_VALUE;
        this.f37602c = false;
    }
}
