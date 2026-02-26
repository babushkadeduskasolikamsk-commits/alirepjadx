package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* renamed from: com.google.crypto.tink.shaded.protobuf.i */
/* loaded from: classes.dex */
public abstract class AbstractC11881i {

    /* renamed from: f */
    public static volatile int f35915f = 100;

    /* renamed from: a */
    public int f35916a;

    /* renamed from: b */
    public int f35917b;

    /* renamed from: c */
    public int f35918c;

    /* renamed from: d */
    public C11883j f35919d;

    /* renamed from: e */
    public boolean f35920e;

    /* renamed from: com.google.crypto.tink.shaded.protobuf.i$b */
    public static final class b extends AbstractC11881i {

        /* renamed from: g */
        public final byte[] f35921g;

        /* renamed from: h */
        public final boolean f35922h;

        /* renamed from: i */
        public int f35923i;

        /* renamed from: j */
        public int f35924j;

        /* renamed from: k */
        public int f35925k;

        /* renamed from: l */
        public int f35926l;

        /* renamed from: m */
        public int f35927m;

        /* renamed from: n */
        public boolean f35928n;

        /* renamed from: o */
        public int f35929o;

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: A */
        public long mo42558A() {
            return AbstractC11881i.m42550c(m42587M());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: B */
        public String mo42559B() throws InvalidProtocolBufferException {
            int iM42586L = m42586L();
            if (iM42586L > 0) {
                int i11 = this.f35923i;
                int i12 = this.f35925k;
                if (iM42586L <= i11 - i12) {
                    String str = new String(this.f35921g, i12, iM42586L, AbstractC11909w.f36015b);
                    this.f35925k += iM42586L;
                    return str;
                }
            }
            if (iM42586L == 0) {
                return "";
            }
            if (iM42586L < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: C */
        public String mo42560C() throws InvalidProtocolBufferException {
            int iM42586L = m42586L();
            if (iM42586L > 0) {
                int i11 = this.f35923i;
                int i12 = this.f35925k;
                if (iM42586L <= i11 - i12) {
                    String strM42213h = Utf8.m42213h(this.f35921g, i12, iM42586L);
                    this.f35925k += iM42586L;
                    return strM42213h;
                }
            }
            if (iM42586L == 0) {
                return "";
            }
            if (iM42586L <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: D */
        public int mo42561D() throws InvalidProtocolBufferException {
            if (mo42567e()) {
                this.f35927m = 0;
                return 0;
            }
            int iM42586L = m42586L();
            this.f35927m = iM42586L;
            if (WireFormat.m42267a(iM42586L) != 0) {
                return this.f35927m;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: E */
        public int mo42562E() {
            return m42586L();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: F */
        public long mo42563F() {
            return m42587M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: G */
        public boolean mo42564G(int i11) throws InvalidProtocolBufferException {
            int iM42268b = WireFormat.m42268b(i11);
            if (iM42268b == 0) {
                m42592R();
                return true;
            }
            if (iM42268b == 1) {
                m42591Q(8);
                return true;
            }
            if (iM42268b == 2) {
                m42591Q(m42586L());
                return true;
            }
            if (iM42268b == 3) {
                m42590P();
                mo42565a(WireFormat.m42269c(WireFormat.m42267a(i11), 4));
                return true;
            }
            if (iM42268b == 4) {
                return false;
            }
            if (iM42268b != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            m42591Q(4);
            return true;
        }

        /* renamed from: H */
        public byte m42582H() throws InvalidProtocolBufferException {
            int i11 = this.f35925k;
            if (i11 == this.f35923i) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f35921g;
            this.f35925k = i11 + 1;
            return bArr[i11];
        }

        /* renamed from: I */
        public byte[] m42583I(int i11) throws InvalidProtocolBufferException {
            if (i11 > 0) {
                int i12 = this.f35923i;
                int i13 = this.f35925k;
                if (i11 <= i12 - i13) {
                    int i14 = i11 + i13;
                    this.f35925k = i14;
                    return Arrays.copyOfRange(this.f35921g, i13, i14);
                }
            }
            if (i11 > 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i11 == 0) {
                return AbstractC11909w.f36017d;
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        /* renamed from: J */
        public int m42584J() throws InvalidProtocolBufferException {
            int i11 = this.f35925k;
            if (this.f35923i - i11 < 4) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f35921g;
            this.f35925k = i11 + 4;
            return ((bArr[i11 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i11] & UByte.MAX_VALUE) | ((bArr[i11 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i11 + 2] & UByte.MAX_VALUE) << 16);
        }

        /* renamed from: K */
        public long m42585K() throws InvalidProtocolBufferException {
            int i11 = this.f35925k;
            if (this.f35923i - i11 < 8) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f35921g;
            this.f35925k = i11 + 8;
            return ((bArr[i11 + 7] & 255) << 56) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16) | ((bArr[i11 + 3] & 255) << 24) | ((bArr[i11 + 4] & 255) << 32) | ((bArr[i11 + 5] & 255) << 40) | ((bArr[i11 + 6] & 255) << 48);
        }

        /* renamed from: L */
        public int m42586L() {
            int i11;
            int i12 = this.f35925k;
            int i13 = this.f35923i;
            if (i13 != i12) {
                byte[] bArr = this.f35921g;
                int i14 = i12 + 1;
                byte b11 = bArr[i12];
                if (b11 >= 0) {
                    this.f35925k = i14;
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
                    this.f35925k = i15;
                    return i11;
                }
            }
            return (int) m42588N();
        }

        /* renamed from: M */
        public long m42587M() {
            long j11;
            long j12;
            long j13;
            long j14;
            int i11 = this.f35925k;
            int i12 = this.f35923i;
            if (i12 != i11) {
                byte[] bArr = this.f35921g;
                int i13 = i11 + 1;
                byte b11 = bArr[i11];
                if (b11 >= 0) {
                    this.f35925k = i13;
                    return b11;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b11;
                    if (i15 < 0) {
                        j11 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            j11 = i17 ^ 16256;
                            i14 = i16;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                j14 = (-2080896) ^ i19;
                            } else {
                                long j15 = i19;
                                i14 = i11 + 5;
                                long j16 = j15 ^ (bArr[i18] << 28);
                                if (j16 >= 0) {
                                    j13 = 266354560;
                                } else {
                                    i18 = i11 + 6;
                                    long j17 = j16 ^ (bArr[i14] << 35);
                                    if (j17 < 0) {
                                        j12 = -34093383808L;
                                    } else {
                                        i14 = i11 + 7;
                                        j16 = j17 ^ (bArr[i18] << 42);
                                        if (j16 >= 0) {
                                            j13 = 4363953127296L;
                                        } else {
                                            i18 = i11 + 8;
                                            j17 = j16 ^ (bArr[i14] << 49);
                                            if (j17 < 0) {
                                                j12 = -558586000294016L;
                                            } else {
                                                i14 = i11 + 9;
                                                long j18 = (j17 ^ (bArr[i18] << 56)) ^ 71499008037633920L;
                                                if (j18 < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i14] >= 0) {
                                                        i14 = i21;
                                                    }
                                                }
                                                j11 = j18;
                                            }
                                        }
                                    }
                                    j14 = j12 ^ j17;
                                }
                                j11 = j13 ^ j16;
                            }
                            i14 = i18;
                            j11 = j14;
                        }
                    }
                    this.f35925k = i14;
                    return j11;
                }
            }
            return m42588N();
        }

        /* renamed from: N */
        public long m42588N() throws InvalidProtocolBufferException {
            long j11 = 0;
            for (int i11 = 0; i11 < 64; i11 += 7) {
                j11 |= (r3 & ByteCompanionObject.MAX_VALUE) << i11;
                if ((m42582H() & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j11;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* renamed from: O */
        public final void m42589O() {
            int i11 = this.f35923i + this.f35924j;
            this.f35923i = i11;
            int i12 = i11 - this.f35926l;
            int i13 = this.f35929o;
            if (i12 <= i13) {
                this.f35924j = 0;
                return;
            }
            int i14 = i12 - i13;
            this.f35924j = i14;
            this.f35923i = i11 - i14;
        }

        /* renamed from: P */
        public void m42590P() throws InvalidProtocolBufferException {
            int iMo42561D;
            do {
                iMo42561D = mo42561D();
                if (iMo42561D == 0) {
                    return;
                }
            } while (mo42564G(iMo42561D));
        }

        /* renamed from: Q */
        public void m42591Q(int i11) throws InvalidProtocolBufferException {
            if (i11 >= 0) {
                int i12 = this.f35923i;
                int i13 = this.f35925k;
                if (i11 <= i12 - i13) {
                    this.f35925k = i13 + i11;
                    return;
                }
            }
            if (i11 >= 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        /* renamed from: R */
        public final void m42592R() throws InvalidProtocolBufferException {
            if (this.f35923i - this.f35925k >= 10) {
                m42593S();
            } else {
                m42594T();
            }
        }

        /* renamed from: S */
        public final void m42593S() throws InvalidProtocolBufferException {
            for (int i11 = 0; i11 < 10; i11++) {
                byte[] bArr = this.f35921g;
                int i12 = this.f35925k;
                this.f35925k = i12 + 1;
                if (bArr[i12] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* renamed from: T */
        public final void m42594T() throws InvalidProtocolBufferException {
            for (int i11 = 0; i11 < 10; i11++) {
                if (m42582H() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: a */
        public void mo42565a(int i11) throws InvalidProtocolBufferException {
            if (this.f35927m != i11) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: d */
        public int mo42566d() {
            return this.f35925k - this.f35926l;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: e */
        public boolean mo42567e() {
            return this.f35925k == this.f35923i;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: m */
        public void mo42568m(int i11) {
            this.f35929o = i11;
            m42589O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: n */
        public int mo42569n(int i11) throws InvalidProtocolBufferException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int iMo42566d = i11 + mo42566d();
            if (iMo42566d < 0) {
                throw InvalidProtocolBufferException.parseFailure();
            }
            int i12 = this.f35929o;
            if (iMo42566d > i12) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f35929o = iMo42566d;
            m42589O();
            return i12;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: o */
        public boolean mo42570o() {
            return m42587M() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: p */
        public ByteString mo42571p() {
            int iM42586L = m42586L();
            if (iM42586L > 0) {
                int i11 = this.f35923i;
                int i12 = this.f35925k;
                if (iM42586L <= i11 - i12) {
                    ByteString byteStringWrap = (this.f35922h && this.f35928n) ? ByteString.wrap(this.f35921g, i12, iM42586L) : ByteString.copyFrom(this.f35921g, i12, iM42586L);
                    this.f35925k += iM42586L;
                    return byteStringWrap;
                }
            }
            return iM42586L == 0 ? ByteString.EMPTY : ByteString.wrap(m42583I(iM42586L));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: q */
        public double mo42572q() {
            return Double.longBitsToDouble(m42585K());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: r */
        public int mo42573r() {
            return m42586L();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: s */
        public int mo42574s() {
            return m42584J();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: t */
        public long mo42575t() {
            return m42585K();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: u */
        public float mo42576u() {
            return Float.intBitsToFloat(m42584J());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: v */
        public int mo42577v() {
            return m42586L();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: w */
        public long mo42578w() {
            return m42587M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: x */
        public int mo42579x() {
            return m42584J();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: y */
        public long mo42580y() {
            return m42585K();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: z */
        public int mo42581z() {
            return AbstractC11881i.m42549b(m42586L());
        }

        public b(byte[] bArr, int i11, int i12, boolean z11) {
            super();
            this.f35929o = Integer.MAX_VALUE;
            this.f35921g = bArr;
            this.f35923i = i12 + i11;
            this.f35925k = i11;
            this.f35926l = i11;
            this.f35922h = z11;
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.i$c */
    /* loaded from: classes5.dex */
    public static final class c extends AbstractC11881i {

        /* renamed from: g */
        public final Iterable f35930g;

        /* renamed from: h */
        public final Iterator f35931h;

        /* renamed from: i */
        public ByteBuffer f35932i;

        /* renamed from: j */
        public final boolean f35933j;

        /* renamed from: k */
        public boolean f35934k;

        /* renamed from: l */
        public int f35935l;

        /* renamed from: m */
        public int f35936m;

        /* renamed from: n */
        public int f35937n;

        /* renamed from: o */
        public int f35938o;

        /* renamed from: p */
        public int f35939p;

        /* renamed from: q */
        public int f35940q;

        /* renamed from: r */
        public long f35941r;

        /* renamed from: s */
        public long f35942s;

        /* renamed from: t */
        public long f35943t;

        /* renamed from: u */
        public long f35944u;

        /* renamed from: Q */
        private void m42595Q() {
            int i11 = this.f35935l + this.f35936m;
            this.f35935l = i11;
            int i12 = i11 - this.f35940q;
            int i13 = this.f35937n;
            if (i12 <= i13) {
                this.f35936m = 0;
                return;
            }
            int i14 = i12 - i13;
            this.f35936m = i14;
            this.f35935l = i11 - i14;
        }

        /* renamed from: U */
        private void m42596U() throws InvalidProtocolBufferException {
            for (int i11 = 0; i11 < 10; i11++) {
                if (m42599J() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: A */
        public long mo42558A() {
            return AbstractC11881i.m42550c(m42604O());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: B */
        public String mo42559B() throws InvalidProtocolBufferException {
            int iM42603N = m42603N();
            if (iM42603N > 0) {
                long j11 = iM42603N;
                long j12 = this.f35944u;
                long j13 = this.f35941r;
                if (j11 <= j12 - j13) {
                    byte[] bArr = new byte[iM42603N];
                    AbstractC11878g1.m42512p(j13, bArr, 0L, j11);
                    String str = new String(bArr, AbstractC11909w.f36015b);
                    this.f35941r += j11;
                    return str;
                }
            }
            if (iM42603N > 0 && iM42603N <= m42606R()) {
                byte[] bArr2 = new byte[iM42603N];
                m42600K(bArr2, 0, iM42603N);
                return new String(bArr2, AbstractC11909w.f36015b);
            }
            if (iM42603N == 0) {
                return "";
            }
            if (iM42603N < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: C */
        public String mo42560C() throws InvalidProtocolBufferException {
            int iM42603N = m42603N();
            if (iM42603N > 0) {
                long j11 = iM42603N;
                long j12 = this.f35944u;
                long j13 = this.f35941r;
                if (j11 <= j12 - j13) {
                    String strM42212g = Utf8.m42212g(this.f35932i, (int) (j13 - this.f35942s), iM42603N);
                    this.f35941r += j11;
                    return strM42212g;
                }
            }
            if (iM42603N >= 0 && iM42603N <= m42606R()) {
                byte[] bArr = new byte[iM42603N];
                m42600K(bArr, 0, iM42603N);
                return Utf8.m42213h(bArr, 0, iM42603N);
            }
            if (iM42603N == 0) {
                return "";
            }
            if (iM42603N <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: D */
        public int mo42561D() throws InvalidProtocolBufferException {
            if (mo42567e()) {
                this.f35938o = 0;
                return 0;
            }
            int iM42603N = m42603N();
            this.f35938o = iM42603N;
            if (WireFormat.m42267a(iM42603N) != 0) {
                return this.f35938o;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: E */
        public int mo42562E() {
            return m42603N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: F */
        public long mo42563F() {
            return m42604O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: G */
        public boolean mo42564G(int i11) throws InvalidProtocolBufferException {
            int iM42268b = WireFormat.m42268b(i11);
            if (iM42268b == 0) {
                m42596U();
                return true;
            }
            if (iM42268b == 1) {
                m42608T(8);
                return true;
            }
            if (iM42268b == 2) {
                m42608T(m42603N());
                return true;
            }
            if (iM42268b == 3) {
                m42607S();
                mo42565a(WireFormat.m42269c(WireFormat.m42267a(i11), 4));
                return true;
            }
            if (iM42268b == 4) {
                return false;
            }
            if (iM42268b != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            m42608T(4);
            return true;
        }

        /* renamed from: H */
        public final long m42597H() {
            return this.f35944u - this.f35941r;
        }

        /* renamed from: I */
        public final void m42598I() throws InvalidProtocolBufferException {
            if (!this.f35931h.hasNext()) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            m42610W();
        }

        /* renamed from: J */
        public byte m42599J() throws InvalidProtocolBufferException {
            if (m42597H() == 0) {
                m42598I();
            }
            long j11 = this.f35941r;
            this.f35941r = 1 + j11;
            return AbstractC11878g1.m42519w(j11);
        }

        /* renamed from: K */
        public final void m42600K(byte[] bArr, int i11, int i12) throws InvalidProtocolBufferException {
            if (i12 < 0 || i12 > m42606R()) {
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
                if (m42597H() == 0) {
                    m42598I();
                }
                int iMin = Math.min(i13, (int) m42597H());
                long j11 = iMin;
                AbstractC11878g1.m42512p(this.f35941r, bArr, (i12 - i13) + i11, j11);
                i13 -= iMin;
                this.f35941r += j11;
            }
        }

        /* renamed from: L */
        public int m42601L() {
            if (m42597H() < 4) {
                return (m42599J() & UByte.MAX_VALUE) | ((m42599J() & UByte.MAX_VALUE) << 8) | ((m42599J() & UByte.MAX_VALUE) << 16) | ((m42599J() & UByte.MAX_VALUE) << 24);
            }
            long j11 = this.f35941r;
            this.f35941r = 4 + j11;
            return ((AbstractC11878g1.m42519w(j11 + 3) & UByte.MAX_VALUE) << 24) | (AbstractC11878g1.m42519w(j11) & UByte.MAX_VALUE) | ((AbstractC11878g1.m42519w(1 + j11) & UByte.MAX_VALUE) << 8) | ((AbstractC11878g1.m42519w(2 + j11) & UByte.MAX_VALUE) << 16);
        }

        /* renamed from: M */
        public long m42602M() {
            if (m42597H() < 8) {
                return (m42599J() & 255) | ((m42599J() & 255) << 8) | ((m42599J() & 255) << 16) | ((m42599J() & 255) << 24) | ((m42599J() & 255) << 32) | ((m42599J() & 255) << 40) | ((m42599J() & 255) << 48) | ((m42599J() & 255) << 56);
            }
            this.f35941r = 8 + this.f35941r;
            return ((AbstractC11878g1.m42519w(r0 + 7) & 255) << 56) | ((AbstractC11878g1.m42519w(6 + r0) & 255) << 48) | ((AbstractC11878g1.m42519w(4 + r0) & 255) << 32) | ((AbstractC11878g1.m42519w(2 + r0) & 255) << 16) | (AbstractC11878g1.m42519w(r0) & 255) | ((AbstractC11878g1.m42519w(1 + r0) & 255) << 8) | ((AbstractC11878g1.m42519w(3 + r0) & 255) << 24) | ((AbstractC11878g1.m42519w(5 + r0) & 255) << 40);
        }

        /* renamed from: N */
        public int m42603N() {
            int i11;
            long j11 = this.f35941r;
            if (this.f35944u != j11) {
                long j12 = j11 + 1;
                byte bM42519w = AbstractC11878g1.m42519w(j11);
                if (bM42519w >= 0) {
                    this.f35941r++;
                    return bM42519w;
                }
                if (this.f35944u - this.f35941r >= 10) {
                    long j13 = 2 + j11;
                    int iM42519w = (AbstractC11878g1.m42519w(j12) << 7) ^ bM42519w;
                    if (iM42519w < 0) {
                        i11 = iM42519w ^ (-128);
                    } else {
                        long j14 = 3 + j11;
                        int iM42519w2 = (AbstractC11878g1.m42519w(j13) << 14) ^ iM42519w;
                        if (iM42519w2 >= 0) {
                            i11 = iM42519w2 ^ 16256;
                        } else {
                            long j15 = 4 + j11;
                            int iM42519w3 = iM42519w2 ^ (AbstractC11878g1.m42519w(j14) << 21);
                            if (iM42519w3 < 0) {
                                i11 = (-2080896) ^ iM42519w3;
                            } else {
                                j14 = 5 + j11;
                                byte bM42519w2 = AbstractC11878g1.m42519w(j15);
                                int i12 = (iM42519w3 ^ (bM42519w2 << 28)) ^ 266354560;
                                if (bM42519w2 < 0) {
                                    j15 = 6 + j11;
                                    if (AbstractC11878g1.m42519w(j14) < 0) {
                                        j14 = 7 + j11;
                                        if (AbstractC11878g1.m42519w(j15) < 0) {
                                            j15 = 8 + j11;
                                            if (AbstractC11878g1.m42519w(j14) < 0) {
                                                j14 = 9 + j11;
                                                if (AbstractC11878g1.m42519w(j15) < 0) {
                                                    long j16 = j11 + 10;
                                                    if (AbstractC11878g1.m42519w(j14) >= 0) {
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
                    this.f35941r = j13;
                    return i11;
                }
            }
            return (int) m42605P();
        }

        /* renamed from: O */
        public long m42604O() {
            long j11;
            long j12;
            long j13;
            long j14 = this.f35941r;
            if (this.f35944u != j14) {
                long j15 = j14 + 1;
                byte bM42519w = AbstractC11878g1.m42519w(j14);
                if (bM42519w >= 0) {
                    this.f35941r++;
                    return bM42519w;
                }
                if (this.f35944u - this.f35941r >= 10) {
                    long j16 = 2 + j14;
                    int iM42519w = (AbstractC11878g1.m42519w(j15) << 7) ^ bM42519w;
                    if (iM42519w < 0) {
                        j11 = iM42519w ^ (-128);
                    } else {
                        long j17 = 3 + j14;
                        int iM42519w2 = (AbstractC11878g1.m42519w(j16) << 14) ^ iM42519w;
                        if (iM42519w2 >= 0) {
                            j11 = iM42519w2 ^ 16256;
                            j16 = j17;
                        } else {
                            long j18 = 4 + j14;
                            int iM42519w3 = iM42519w2 ^ (AbstractC11878g1.m42519w(j17) << 21);
                            if (iM42519w3 < 0) {
                                j11 = (-2080896) ^ iM42519w3;
                                j16 = j18;
                            } else {
                                long j19 = 5 + j14;
                                long jM42519w = (AbstractC11878g1.m42519w(j18) << 28) ^ iM42519w3;
                                if (jM42519w >= 0) {
                                    j13 = 266354560;
                                } else {
                                    long j21 = 6 + j14;
                                    long jM42519w2 = jM42519w ^ (AbstractC11878g1.m42519w(j19) << 35);
                                    if (jM42519w2 < 0) {
                                        j12 = -34093383808L;
                                    } else {
                                        j19 = 7 + j14;
                                        jM42519w = jM42519w2 ^ (AbstractC11878g1.m42519w(j21) << 42);
                                        if (jM42519w >= 0) {
                                            j13 = 4363953127296L;
                                        } else {
                                            j21 = 8 + j14;
                                            jM42519w2 = jM42519w ^ (AbstractC11878g1.m42519w(j19) << 49);
                                            if (jM42519w2 < 0) {
                                                j12 = -558586000294016L;
                                            } else {
                                                j19 = 9 + j14;
                                                long jM42519w3 = (jM42519w2 ^ (AbstractC11878g1.m42519w(j21) << 56)) ^ 71499008037633920L;
                                                if (jM42519w3 < 0) {
                                                    long j22 = j14 + 10;
                                                    if (AbstractC11878g1.m42519w(j19) >= 0) {
                                                        j16 = j22;
                                                        j11 = jM42519w3;
                                                    }
                                                } else {
                                                    j11 = jM42519w3;
                                                    j16 = j19;
                                                }
                                            }
                                        }
                                    }
                                    j11 = j12 ^ jM42519w2;
                                    j16 = j21;
                                }
                                j11 = j13 ^ jM42519w;
                                j16 = j19;
                            }
                        }
                    }
                    this.f35941r = j16;
                    return j11;
                }
            }
            return m42605P();
        }

        /* renamed from: P */
        public long m42605P() throws InvalidProtocolBufferException {
            long j11 = 0;
            for (int i11 = 0; i11 < 64; i11 += 7) {
                j11 |= (r3 & ByteCompanionObject.MAX_VALUE) << i11;
                if ((m42599J() & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j11;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* renamed from: R */
        public final int m42606R() {
            return (int) (((this.f35935l - this.f35939p) - this.f35941r) + this.f35942s);
        }

        /* renamed from: S */
        public void m42607S() throws InvalidProtocolBufferException {
            int iMo42561D;
            do {
                iMo42561D = mo42561D();
                if (iMo42561D == 0) {
                    return;
                }
            } while (mo42564G(iMo42561D));
        }

        /* renamed from: T */
        public void m42608T(int i11) throws InvalidProtocolBufferException {
            if (i11 < 0 || i11 > ((this.f35935l - this.f35939p) - this.f35941r) + this.f35942s) {
                if (i11 >= 0) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                throw InvalidProtocolBufferException.negativeSize();
            }
            while (i11 > 0) {
                if (m42597H() == 0) {
                    m42598I();
                }
                int iMin = Math.min(i11, (int) m42597H());
                i11 -= iMin;
                this.f35941r += iMin;
            }
        }

        /* renamed from: V */
        public final ByteBuffer m42609V(int i11, int i12) {
            int iPosition = this.f35932i.position();
            int iLimit = this.f35932i.limit();
            ByteBuffer byteBuffer = this.f35932i;
            try {
                try {
                    byteBuffer.position(i11);
                    byteBuffer.limit(i12);
                    return this.f35932i.slice();
                } catch (IllegalArgumentException unused) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
            } finally {
                byteBuffer.position(iPosition);
                byteBuffer.limit(iLimit);
            }
        }

        /* renamed from: W */
        public final void m42610W() {
            ByteBuffer byteBuffer = (ByteBuffer) this.f35931h.next();
            this.f35932i = byteBuffer;
            this.f35939p += (int) (this.f35941r - this.f35942s);
            long jPosition = byteBuffer.position();
            this.f35941r = jPosition;
            this.f35942s = jPosition;
            this.f35944u = this.f35932i.limit();
            long jM42507k = AbstractC11878g1.m42507k(this.f35932i);
            this.f35943t = jM42507k;
            this.f35941r += jM42507k;
            this.f35942s += jM42507k;
            this.f35944u += jM42507k;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: a */
        public void mo42565a(int i11) throws InvalidProtocolBufferException {
            if (this.f35938o != i11) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: d */
        public int mo42566d() {
            return (int) (((this.f35939p - this.f35940q) + this.f35941r) - this.f35942s);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: e */
        public boolean mo42567e() {
            return (((long) this.f35939p) + this.f35941r) - this.f35942s == ((long) this.f35935l);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: m */
        public void mo42568m(int i11) {
            this.f35937n = i11;
            m42595Q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: n */
        public int mo42569n(int i11) throws InvalidProtocolBufferException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int iMo42566d = i11 + mo42566d();
            int i12 = this.f35937n;
            if (iMo42566d > i12) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f35937n = iMo42566d;
            m42595Q();
            return i12;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: o */
        public boolean mo42570o() {
            return m42604O() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: p */
        public ByteString mo42571p() throws InvalidProtocolBufferException {
            int iM42603N = m42603N();
            if (iM42603N > 0) {
                long j11 = iM42603N;
                long j12 = this.f35944u;
                long j13 = this.f35941r;
                if (j11 <= j12 - j13) {
                    if (this.f35933j && this.f35934k) {
                        int i11 = (int) (j13 - this.f35943t);
                        ByteString byteStringWrap = ByteString.wrap(m42609V(i11, iM42603N + i11));
                        this.f35941r += j11;
                        return byteStringWrap;
                    }
                    byte[] bArr = new byte[iM42603N];
                    AbstractC11878g1.m42512p(j13, bArr, 0L, j11);
                    this.f35941r += j11;
                    return ByteString.wrap(bArr);
                }
            }
            if (iM42603N <= 0 || iM42603N > m42606R()) {
                if (iM42603N == 0) {
                    return ByteString.EMPTY;
                }
                if (iM42603N < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (!this.f35933j || !this.f35934k) {
                byte[] bArr2 = new byte[iM42603N];
                m42600K(bArr2, 0, iM42603N);
                return ByteString.wrap(bArr2);
            }
            ArrayList arrayList = new ArrayList();
            while (iM42603N > 0) {
                if (m42597H() == 0) {
                    m42598I();
                }
                int iMin = Math.min(iM42603N, (int) m42597H());
                int i12 = (int) (this.f35941r - this.f35943t);
                arrayList.add(ByteString.wrap(m42609V(i12, i12 + iMin)));
                iM42603N -= iMin;
                this.f35941r += iMin;
            }
            return ByteString.copyFrom(arrayList);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: q */
        public double mo42572q() {
            return Double.longBitsToDouble(m42602M());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: r */
        public int mo42573r() {
            return m42603N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: s */
        public int mo42574s() {
            return m42601L();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: t */
        public long mo42575t() {
            return m42602M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: u */
        public float mo42576u() {
            return Float.intBitsToFloat(m42601L());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: v */
        public int mo42577v() {
            return m42603N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: w */
        public long mo42578w() {
            return m42604O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: x */
        public int mo42579x() {
            return m42601L();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: y */
        public long mo42580y() {
            return m42602M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: z */
        public int mo42581z() {
            return AbstractC11881i.m42549b(m42603N());
        }

        public c(Iterable iterable, int i11, boolean z11) {
            super();
            this.f35937n = Integer.MAX_VALUE;
            this.f35935l = i11;
            this.f35930g = iterable;
            this.f35931h = iterable.iterator();
            this.f35933j = z11;
            this.f35939p = 0;
            this.f35940q = 0;
            if (i11 != 0) {
                m42610W();
                return;
            }
            this.f35932i = AbstractC11909w.f36018e;
            this.f35941r = 0L;
            this.f35942s = 0L;
            this.f35944u = 0L;
            this.f35943t = 0L;
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.i$d */
    /* loaded from: classes5.dex */
    public static final class d extends AbstractC11881i {

        /* renamed from: g */
        public final InputStream f35945g;

        /* renamed from: h */
        public final byte[] f35946h;

        /* renamed from: i */
        public int f35947i;

        /* renamed from: j */
        public int f35948j;

        /* renamed from: k */
        public int f35949k;

        /* renamed from: l */
        public int f35950l;

        /* renamed from: m */
        public int f35951m;

        /* renamed from: n */
        public int f35952n;

        /* renamed from: H */
        public static int m42611H(InputStream inputStream) throws InvalidProtocolBufferException {
            try {
                return inputStream.available();
            } catch (InvalidProtocolBufferException e11) {
                e11.setThrownFromInputStream();
                throw e11;
            }
        }

        /* renamed from: I */
        public static int m42612I(InputStream inputStream, byte[] bArr, int i11, int i12) throws InvalidProtocolBufferException {
            try {
                return inputStream.read(bArr, i11, i12);
            } catch (InvalidProtocolBufferException e11) {
                e11.setThrownFromInputStream();
                throw e11;
            }
        }

        /* renamed from: T */
        private void m42613T() {
            int i11 = this.f35947i + this.f35948j;
            this.f35947i = i11;
            int i12 = this.f35951m + i11;
            int i13 = this.f35952n;
            if (i12 <= i13) {
                this.f35948j = 0;
                return;
            }
            int i14 = i12 - i13;
            this.f35948j = i14;
            this.f35947i = i11 - i14;
        }

        /* renamed from: V */
        public static long m42614V(InputStream inputStream, long j11) throws InvalidProtocolBufferException {
            try {
                return inputStream.skip(j11);
            } catch (InvalidProtocolBufferException e11) {
                e11.setThrownFromInputStream();
                throw e11;
            }
        }

        /* renamed from: Z */
        private void m42615Z() throws InvalidProtocolBufferException {
            if (this.f35947i - this.f35949k >= 10) {
                m42616a0();
            } else {
                m42617b0();
            }
        }

        /* renamed from: a0 */
        private void m42616a0() throws InvalidProtocolBufferException {
            for (int i11 = 0; i11 < 10; i11++) {
                byte[] bArr = this.f35946h;
                int i12 = this.f35949k;
                this.f35949k = i12 + 1;
                if (bArr[i12] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* renamed from: b0 */
        private void m42617b0() throws InvalidProtocolBufferException {
            for (int i11 = 0; i11 < 10; i11++) {
                if (m42619K() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: A */
        public long mo42558A() {
            return AbstractC11881i.m42550c(m42626R());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: B */
        public String mo42559B() throws InvalidProtocolBufferException {
            int iM42625Q = m42625Q();
            if (iM42625Q > 0) {
                int i11 = this.f35947i;
                int i12 = this.f35949k;
                if (iM42625Q <= i11 - i12) {
                    String str = new String(this.f35946h, i12, iM42625Q, AbstractC11909w.f36015b);
                    this.f35949k += iM42625Q;
                    return str;
                }
            }
            if (iM42625Q == 0) {
                return "";
            }
            if (iM42625Q > this.f35947i) {
                return new String(m42620L(iM42625Q, false), AbstractC11909w.f36015b);
            }
            m42628U(iM42625Q);
            String str2 = new String(this.f35946h, this.f35949k, iM42625Q, AbstractC11909w.f36015b);
            this.f35949k += iM42625Q;
            return str2;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: C */
        public String mo42560C() throws IOException {
            byte[] bArrM42620L;
            int iM42625Q = m42625Q();
            int i11 = this.f35949k;
            int i12 = this.f35947i;
            if (iM42625Q <= i12 - i11 && iM42625Q > 0) {
                bArrM42620L = this.f35946h;
                this.f35949k = i11 + iM42625Q;
            } else {
                if (iM42625Q == 0) {
                    return "";
                }
                i11 = 0;
                if (iM42625Q <= i12) {
                    m42628U(iM42625Q);
                    bArrM42620L = this.f35946h;
                    this.f35949k = iM42625Q;
                } else {
                    bArrM42620L = m42620L(iM42625Q, false);
                }
            }
            return Utf8.m42213h(bArrM42620L, i11, iM42625Q);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: D */
        public int mo42561D() throws InvalidProtocolBufferException {
            if (mo42567e()) {
                this.f35950l = 0;
                return 0;
            }
            int iM42625Q = m42625Q();
            this.f35950l = iM42625Q;
            if (WireFormat.m42267a(iM42625Q) != 0) {
                return this.f35950l;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: E */
        public int mo42562E() {
            return m42625Q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: F */
        public long mo42563F() {
            return m42626R();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: G */
        public boolean mo42564G(int i11) throws InvalidProtocolBufferException {
            int iM42268b = WireFormat.m42268b(i11);
            if (iM42268b == 0) {
                m42615Z();
                return true;
            }
            if (iM42268b == 1) {
                m42630X(8);
                return true;
            }
            if (iM42268b == 2) {
                m42630X(m42625Q());
                return true;
            }
            if (iM42268b == 3) {
                m42629W();
                mo42565a(WireFormat.m42269c(WireFormat.m42267a(i11), 4));
                return true;
            }
            if (iM42268b == 4) {
                return false;
            }
            if (iM42268b != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            m42630X(4);
            return true;
        }

        /* renamed from: J */
        public final ByteString m42618J(int i11) throws IOException {
            byte[] bArrM42621M = m42621M(i11);
            if (bArrM42621M != null) {
                return ByteString.copyFrom(bArrM42621M);
            }
            int i12 = this.f35949k;
            int i13 = this.f35947i;
            int length = i13 - i12;
            this.f35951m += i13;
            this.f35949k = 0;
            this.f35947i = 0;
            List<byte[]> listM42622N = m42622N(i11 - length);
            byte[] bArr = new byte[i11];
            System.arraycopy(this.f35946h, i12, bArr, 0, length);
            for (byte[] bArr2 : listM42622N) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return ByteString.wrap(bArr);
        }

        /* renamed from: K */
        public byte m42619K() throws InvalidProtocolBufferException {
            if (this.f35949k == this.f35947i) {
                m42628U(1);
            }
            byte[] bArr = this.f35946h;
            int i11 = this.f35949k;
            this.f35949k = i11 + 1;
            return bArr[i11];
        }

        /* renamed from: L */
        public final byte[] m42620L(int i11, boolean z11) throws IOException {
            byte[] bArrM42621M = m42621M(i11);
            if (bArrM42621M != null) {
                return z11 ? (byte[]) bArrM42621M.clone() : bArrM42621M;
            }
            int i12 = this.f35949k;
            int i13 = this.f35947i;
            int length = i13 - i12;
            this.f35951m += i13;
            this.f35949k = 0;
            this.f35947i = 0;
            List<byte[]> listM42622N = m42622N(i11 - length);
            byte[] bArr = new byte[i11];
            System.arraycopy(this.f35946h, i12, bArr, 0, length);
            for (byte[] bArr2 : listM42622N) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        /* renamed from: M */
        public final byte[] m42621M(int i11) throws InvalidProtocolBufferException {
            if (i11 == 0) {
                return AbstractC11909w.f36017d;
            }
            if (i11 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int i12 = this.f35951m;
            int i13 = this.f35949k;
            int i14 = i12 + i13 + i11;
            if (i14 - this.f35918c > 0) {
                throw InvalidProtocolBufferException.sizeLimitExceeded();
            }
            int i15 = this.f35952n;
            if (i14 > i15) {
                m42630X((i15 - i12) - i13);
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            int i16 = this.f35947i - i13;
            int i17 = i11 - i16;
            if (i17 >= 4096 && i17 > m42611H(this.f35945g)) {
                return null;
            }
            byte[] bArr = new byte[i11];
            System.arraycopy(this.f35946h, this.f35949k, bArr, 0, i16);
            this.f35951m += this.f35947i;
            this.f35949k = 0;
            this.f35947i = 0;
            while (i16 < i11) {
                int iM42612I = m42612I(this.f35945g, bArr, i16, i11 - i16);
                if (iM42612I == -1) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.f35951m += iM42612I;
                i16 += iM42612I;
            }
            return bArr;
        }

        /* renamed from: N */
        public final List m42622N(int i11) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i11 > 0) {
                int iMin = Math.min(i11, 4096);
                byte[] bArr = new byte[iMin];
                int i12 = 0;
                while (i12 < iMin) {
                    int i13 = this.f35945g.read(bArr, i12, iMin - i12);
                    if (i13 == -1) {
                        throw InvalidProtocolBufferException.truncatedMessage();
                    }
                    this.f35951m += i13;
                    i12 += i13;
                }
                i11 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        /* renamed from: O */
        public int m42623O() throws InvalidProtocolBufferException {
            int i11 = this.f35949k;
            if (this.f35947i - i11 < 4) {
                m42628U(4);
                i11 = this.f35949k;
            }
            byte[] bArr = this.f35946h;
            this.f35949k = i11 + 4;
            return ((bArr[i11 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i11] & UByte.MAX_VALUE) | ((bArr[i11 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i11 + 2] & UByte.MAX_VALUE) << 16);
        }

        /* renamed from: P */
        public long m42624P() throws InvalidProtocolBufferException {
            int i11 = this.f35949k;
            if (this.f35947i - i11 < 8) {
                m42628U(8);
                i11 = this.f35949k;
            }
            byte[] bArr = this.f35946h;
            this.f35949k = i11 + 8;
            return ((bArr[i11 + 7] & 255) << 56) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16) | ((bArr[i11 + 3] & 255) << 24) | ((bArr[i11 + 4] & 255) << 32) | ((bArr[i11 + 5] & 255) << 40) | ((bArr[i11 + 6] & 255) << 48);
        }

        /* renamed from: Q */
        public int m42625Q() {
            int i11;
            int i12 = this.f35949k;
            int i13 = this.f35947i;
            if (i13 != i12) {
                byte[] bArr = this.f35946h;
                int i14 = i12 + 1;
                byte b11 = bArr[i12];
                if (b11 >= 0) {
                    this.f35949k = i14;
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
                    this.f35949k = i15;
                    return i11;
                }
            }
            return (int) m42627S();
        }

        /* renamed from: R */
        public long m42626R() {
            long j11;
            long j12;
            long j13;
            long j14;
            int i11 = this.f35949k;
            int i12 = this.f35947i;
            if (i12 != i11) {
                byte[] bArr = this.f35946h;
                int i13 = i11 + 1;
                byte b11 = bArr[i11];
                if (b11 >= 0) {
                    this.f35949k = i13;
                    return b11;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b11;
                    if (i15 < 0) {
                        j11 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            j11 = i17 ^ 16256;
                            i14 = i16;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                j14 = (-2080896) ^ i19;
                            } else {
                                long j15 = i19;
                                i14 = i11 + 5;
                                long j16 = j15 ^ (bArr[i18] << 28);
                                if (j16 >= 0) {
                                    j13 = 266354560;
                                } else {
                                    i18 = i11 + 6;
                                    long j17 = j16 ^ (bArr[i14] << 35);
                                    if (j17 < 0) {
                                        j12 = -34093383808L;
                                    } else {
                                        i14 = i11 + 7;
                                        j16 = j17 ^ (bArr[i18] << 42);
                                        if (j16 >= 0) {
                                            j13 = 4363953127296L;
                                        } else {
                                            i18 = i11 + 8;
                                            j17 = j16 ^ (bArr[i14] << 49);
                                            if (j17 < 0) {
                                                j12 = -558586000294016L;
                                            } else {
                                                i14 = i11 + 9;
                                                long j18 = (j17 ^ (bArr[i18] << 56)) ^ 71499008037633920L;
                                                if (j18 < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i14] >= 0) {
                                                        i14 = i21;
                                                    }
                                                }
                                                j11 = j18;
                                            }
                                        }
                                    }
                                    j14 = j12 ^ j17;
                                }
                                j11 = j13 ^ j16;
                            }
                            i14 = i18;
                            j11 = j14;
                        }
                    }
                    this.f35949k = i14;
                    return j11;
                }
            }
            return m42627S();
        }

        /* renamed from: S */
        public long m42627S() throws InvalidProtocolBufferException {
            long j11 = 0;
            for (int i11 = 0; i11 < 64; i11 += 7) {
                j11 |= (r3 & ByteCompanionObject.MAX_VALUE) << i11;
                if ((m42619K() & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j11;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* renamed from: U */
        public final void m42628U(int i11) throws InvalidProtocolBufferException {
            if (m42632c0(i11)) {
                return;
            }
            if (i11 <= (this.f35918c - this.f35951m) - this.f35949k) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.sizeLimitExceeded();
        }

        /* renamed from: W */
        public void m42629W() throws InvalidProtocolBufferException {
            int iMo42561D;
            do {
                iMo42561D = mo42561D();
                if (iMo42561D == 0) {
                    return;
                }
            } while (mo42564G(iMo42561D));
        }

        /* renamed from: X */
        public void m42630X(int i11) throws InvalidProtocolBufferException {
            int i12 = this.f35947i;
            int i13 = this.f35949k;
            if (i11 > i12 - i13 || i11 < 0) {
                m42631Y(i11);
            } else {
                this.f35949k = i13 + i11;
            }
        }

        /* renamed from: Y */
        public final void m42631Y(int i11) throws InvalidProtocolBufferException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int i12 = this.f35951m;
            int i13 = this.f35949k;
            int i14 = i12 + i13 + i11;
            int i15 = this.f35952n;
            if (i14 > i15) {
                m42630X((i15 - i12) - i13);
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f35951m = i12 + i13;
            int i16 = this.f35947i - i13;
            this.f35947i = 0;
            this.f35949k = 0;
            while (i16 < i11) {
                try {
                    long j11 = i11 - i16;
                    long jM42614V = m42614V(this.f35945g, j11);
                    if (jM42614V < 0 || jM42614V > j11) {
                        throw new IllegalStateException(this.f35945g.getClass() + "#skip returned invalid result: " + jM42614V + "\nThe InputStream implementation is buggy.");
                    }
                    if (jM42614V == 0) {
                        break;
                    } else {
                        i16 += (int) jM42614V;
                    }
                } finally {
                    this.f35951m += i16;
                    m42613T();
                }
            }
            if (i16 >= i11) {
                return;
            }
            int i17 = this.f35947i;
            int i18 = i17 - this.f35949k;
            this.f35949k = i17;
            m42628U(1);
            while (true) {
                int i19 = i11 - i18;
                int i21 = this.f35947i;
                if (i19 <= i21) {
                    this.f35949k = i19;
                    return;
                } else {
                    i18 += i21;
                    this.f35949k = i21;
                    m42628U(1);
                }
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: a */
        public void mo42565a(int i11) throws InvalidProtocolBufferException {
            if (this.f35950l != i11) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        /* renamed from: c0 */
        public final boolean m42632c0(int i11) throws InvalidProtocolBufferException {
            int i12 = this.f35949k;
            int i13 = i12 + i11;
            int i14 = this.f35947i;
            if (i13 <= i14) {
                throw new IllegalStateException("refillBuffer() called when " + i11 + " bytes were already available in buffer");
            }
            int i15 = this.f35918c;
            int i16 = this.f35951m;
            if (i11 > (i15 - i16) - i12 || i16 + i12 + i11 > this.f35952n) {
                return false;
            }
            if (i12 > 0) {
                if (i14 > i12) {
                    byte[] bArr = this.f35946h;
                    System.arraycopy(bArr, i12, bArr, 0, i14 - i12);
                }
                this.f35951m += i12;
                this.f35947i -= i12;
                this.f35949k = 0;
            }
            InputStream inputStream = this.f35945g;
            byte[] bArr2 = this.f35946h;
            int i17 = this.f35947i;
            int iM42612I = m42612I(inputStream, bArr2, i17, Math.min(bArr2.length - i17, (this.f35918c - this.f35951m) - i17));
            if (iM42612I == 0 || iM42612I < -1 || iM42612I > this.f35946h.length) {
                throw new IllegalStateException(this.f35945g.getClass() + "#read(byte[]) returned invalid result: " + iM42612I + "\nThe InputStream implementation is buggy.");
            }
            if (iM42612I <= 0) {
                return false;
            }
            this.f35947i += iM42612I;
            m42613T();
            if (this.f35947i >= i11) {
                return true;
            }
            return m42632c0(i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: d */
        public int mo42566d() {
            return this.f35951m + this.f35949k;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: e */
        public boolean mo42567e() {
            return this.f35949k == this.f35947i && !m42632c0(1);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: m */
        public void mo42568m(int i11) {
            this.f35952n = i11;
            m42613T();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: n */
        public int mo42569n(int i11) throws InvalidProtocolBufferException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int i12 = i11 + this.f35951m + this.f35949k;
            int i13 = this.f35952n;
            if (i12 > i13) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f35952n = i12;
            m42613T();
            return i13;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: o */
        public boolean mo42570o() {
            return m42626R() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: p */
        public ByteString mo42571p() {
            int iM42625Q = m42625Q();
            int i11 = this.f35947i;
            int i12 = this.f35949k;
            if (iM42625Q > i11 - i12 || iM42625Q <= 0) {
                return iM42625Q == 0 ? ByteString.EMPTY : m42618J(iM42625Q);
            }
            ByteString byteStringCopyFrom = ByteString.copyFrom(this.f35946h, i12, iM42625Q);
            this.f35949k += iM42625Q;
            return byteStringCopyFrom;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: q */
        public double mo42572q() {
            return Double.longBitsToDouble(m42624P());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: r */
        public int mo42573r() {
            return m42625Q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: s */
        public int mo42574s() {
            return m42623O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: t */
        public long mo42575t() {
            return m42624P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: u */
        public float mo42576u() {
            return Float.intBitsToFloat(m42623O());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: v */
        public int mo42577v() {
            return m42625Q();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: w */
        public long mo42578w() {
            return m42626R();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: x */
        public int mo42579x() {
            return m42623O();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: y */
        public long mo42580y() {
            return m42624P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: z */
        public int mo42581z() {
            return AbstractC11881i.m42549b(m42625Q());
        }

        public d(InputStream inputStream, int i11) {
            super();
            this.f35952n = Integer.MAX_VALUE;
            AbstractC11909w.m42833b(inputStream, "input");
            this.f35945g = inputStream;
            this.f35946h = new byte[i11];
            this.f35947i = 0;
            this.f35949k = 0;
            this.f35951m = 0;
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.i$e */
    /* loaded from: classes5.dex */
    public static final class e extends AbstractC11881i {

        /* renamed from: g */
        public final ByteBuffer f35953g;

        /* renamed from: h */
        public final boolean f35954h;

        /* renamed from: i */
        public final long f35955i;

        /* renamed from: j */
        public long f35956j;

        /* renamed from: k */
        public long f35957k;

        /* renamed from: l */
        public long f35958l;

        /* renamed from: m */
        public int f35959m;

        /* renamed from: n */
        public int f35960n;

        /* renamed from: o */
        public boolean f35961o;

        /* renamed from: p */
        public int f35962p;

        /* renamed from: I */
        public static boolean m42633I() {
            return AbstractC11878g1.m42481J();
        }

        /* renamed from: P */
        private void m42634P() {
            long j11 = this.f35956j + this.f35959m;
            this.f35956j = j11;
            int i11 = (int) (j11 - this.f35958l);
            int i12 = this.f35962p;
            if (i11 <= i12) {
                this.f35959m = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f35959m = i13;
            this.f35956j = j11 - i13;
        }

        /* renamed from: Q */
        private int m42635Q() {
            return (int) (this.f35956j - this.f35957k);
        }

        /* renamed from: T */
        private void m42636T() throws InvalidProtocolBufferException {
            if (m42635Q() >= 10) {
                m42637U();
            } else {
                m42638V();
            }
        }

        /* renamed from: U */
        private void m42637U() throws InvalidProtocolBufferException {
            for (int i11 = 0; i11 < 10; i11++) {
                long j11 = this.f35957k;
                this.f35957k = 1 + j11;
                if (AbstractC11878g1.m42519w(j11) >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* renamed from: V */
        private void m42638V() throws InvalidProtocolBufferException {
            for (int i11 = 0; i11 < 10; i11++) {
                if (m42640J() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: A */
        public long mo42558A() {
            return AbstractC11881i.m42550c(m42644N());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: B */
        public String mo42559B() throws InvalidProtocolBufferException {
            int iM42643M = m42643M();
            if (iM42643M <= 0 || iM42643M > m42635Q()) {
                if (iM42643M == 0) {
                    return "";
                }
                if (iM42643M < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = new byte[iM42643M];
            long j11 = iM42643M;
            AbstractC11878g1.m42512p(this.f35957k, bArr, 0L, j11);
            String str = new String(bArr, AbstractC11909w.f36015b);
            this.f35957k += j11;
            return str;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: C */
        public String mo42560C() throws InvalidProtocolBufferException {
            int iM42643M = m42643M();
            if (iM42643M > 0 && iM42643M <= m42635Q()) {
                String strM42212g = Utf8.m42212g(this.f35953g, m42639H(this.f35957k), iM42643M);
                this.f35957k += iM42643M;
                return strM42212g;
            }
            if (iM42643M == 0) {
                return "";
            }
            if (iM42643M <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: D */
        public int mo42561D() throws InvalidProtocolBufferException {
            if (mo42567e()) {
                this.f35960n = 0;
                return 0;
            }
            int iM42643M = m42643M();
            this.f35960n = iM42643M;
            if (WireFormat.m42267a(iM42643M) != 0) {
                return this.f35960n;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: E */
        public int mo42562E() {
            return m42643M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: F */
        public long mo42563F() {
            return m42644N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: G */
        public boolean mo42564G(int i11) throws InvalidProtocolBufferException {
            int iM42268b = WireFormat.m42268b(i11);
            if (iM42268b == 0) {
                m42636T();
                return true;
            }
            if (iM42268b == 1) {
                m42647S(8);
                return true;
            }
            if (iM42268b == 2) {
                m42647S(m42643M());
                return true;
            }
            if (iM42268b == 3) {
                m42646R();
                mo42565a(WireFormat.m42269c(WireFormat.m42267a(i11), 4));
                return true;
            }
            if (iM42268b == 4) {
                return false;
            }
            if (iM42268b != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            m42647S(4);
            return true;
        }

        /* renamed from: H */
        public final int m42639H(long j11) {
            return (int) (j11 - this.f35955i);
        }

        /* renamed from: J */
        public byte m42640J() throws InvalidProtocolBufferException {
            long j11 = this.f35957k;
            if (j11 == this.f35956j) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f35957k = 1 + j11;
            return AbstractC11878g1.m42519w(j11);
        }

        /* renamed from: K */
        public int m42641K() throws InvalidProtocolBufferException {
            long j11 = this.f35957k;
            if (this.f35956j - j11 < 4) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f35957k = 4 + j11;
            return ((AbstractC11878g1.m42519w(j11 + 3) & UByte.MAX_VALUE) << 24) | (AbstractC11878g1.m42519w(j11) & UByte.MAX_VALUE) | ((AbstractC11878g1.m42519w(1 + j11) & UByte.MAX_VALUE) << 8) | ((AbstractC11878g1.m42519w(2 + j11) & UByte.MAX_VALUE) << 16);
        }

        /* renamed from: L */
        public long m42642L() throws InvalidProtocolBufferException {
            long j11 = this.f35957k;
            if (this.f35956j - j11 < 8) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f35957k = 8 + j11;
            return ((AbstractC11878g1.m42519w(j11 + 7) & 255) << 56) | (AbstractC11878g1.m42519w(j11) & 255) | ((AbstractC11878g1.m42519w(1 + j11) & 255) << 8) | ((AbstractC11878g1.m42519w(2 + j11) & 255) << 16) | ((AbstractC11878g1.m42519w(3 + j11) & 255) << 24) | ((AbstractC11878g1.m42519w(4 + j11) & 255) << 32) | ((AbstractC11878g1.m42519w(5 + j11) & 255) << 40) | ((AbstractC11878g1.m42519w(6 + j11) & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42519w(r3) < 0) goto L34;
         */
        /* renamed from: M */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int m42643M() {
            /*
                r10 = this;
                long r0 = r10.f35957k
                long r2 = r10.f35956j
                int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r4 != 0) goto La
                goto L8e
            La:
                r2 = 1
                long r2 = r2 + r0
                byte r4 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42519w(r0)
                if (r4 < 0) goto L16
                r10.f35957k = r2
                return r4
            L16:
                long r5 = r10.f35956j
                long r5 = r5 - r2
                r7 = 9
                int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r9 >= 0) goto L21
                goto L8e
            L21:
                r5 = 2
                long r5 = r5 + r0
                byte r2 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42519w(r2)
                int r2 = r2 << 7
                r2 = r2 ^ r4
                if (r2 >= 0) goto L31
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L98
            L31:
                r3 = 3
                long r3 = r3 + r0
                byte r5 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42519w(r5)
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
                byte r3 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42519w(r3)
                int r3 = r3 << 21
                r2 = r2 ^ r3
                if (r2 >= 0) goto L52
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L98
            L52:
                r3 = 5
                long r3 = r3 + r0
                byte r5 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42519w(r5)
                int r6 = r5 << 28
                r2 = r2 ^ r6
                r6 = 266354560(0xfe03f80, float:2.2112565E-29)
                r2 = r2 ^ r6
                if (r5 >= 0) goto L96
                r5 = 6
                long r5 = r5 + r0
                byte r3 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42519w(r3)
                if (r3 >= 0) goto L94
                r3 = 7
                long r3 = r3 + r0
                byte r5 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42519w(r5)
                if (r5 >= 0) goto L96
                r5 = 8
                long r5 = r5 + r0
                byte r3 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42519w(r3)
                if (r3 >= 0) goto L94
                long r3 = r0 + r7
                byte r5 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42519w(r5)
                if (r5 >= 0) goto L96
                r5 = 10
                long r5 = r5 + r0
                byte r0 = com.google.crypto.tink.shaded.protobuf.AbstractC11878g1.m42519w(r3)
                if (r0 >= 0) goto L94
            L8e:
                long r0 = r10.m42645O()
                int r1 = (int) r0
                return r1
            L94:
                r0 = r2
                goto L98
            L96:
                r0 = r2
                goto L3f
            L98:
                r10.f35957k = r5
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.AbstractC11881i.e.m42643M():int");
        }

        /* renamed from: N */
        public long m42644N() {
            long j11;
            long j12;
            long j13;
            int i11;
            long j14 = this.f35957k;
            if (this.f35956j != j14) {
                long j15 = 1 + j14;
                byte bM42519w = AbstractC11878g1.m42519w(j14);
                if (bM42519w >= 0) {
                    this.f35957k = j15;
                    return bM42519w;
                }
                if (this.f35956j - j15 >= 9) {
                    long j16 = 2 + j14;
                    int iM42519w = (AbstractC11878g1.m42519w(j15) << 7) ^ bM42519w;
                    if (iM42519w >= 0) {
                        long j17 = 3 + j14;
                        int iM42519w2 = iM42519w ^ (AbstractC11878g1.m42519w(j16) << 14);
                        if (iM42519w2 >= 0) {
                            j11 = iM42519w2 ^ 16256;
                            j16 = j17;
                        } else {
                            j16 = 4 + j14;
                            int iM42519w3 = iM42519w2 ^ (AbstractC11878g1.m42519w(j17) << 21);
                            if (iM42519w3 < 0) {
                                i11 = (-2080896) ^ iM42519w3;
                            } else {
                                long j18 = 5 + j14;
                                long jM42519w = iM42519w3 ^ (AbstractC11878g1.m42519w(j16) << 28);
                                if (jM42519w >= 0) {
                                    j13 = 266354560;
                                } else {
                                    long j19 = 6 + j14;
                                    long jM42519w2 = jM42519w ^ (AbstractC11878g1.m42519w(j18) << 35);
                                    if (jM42519w2 < 0) {
                                        j12 = -34093383808L;
                                    } else {
                                        j18 = 7 + j14;
                                        jM42519w = jM42519w2 ^ (AbstractC11878g1.m42519w(j19) << 42);
                                        if (jM42519w >= 0) {
                                            j13 = 4363953127296L;
                                        } else {
                                            j19 = 8 + j14;
                                            jM42519w2 = jM42519w ^ (AbstractC11878g1.m42519w(j18) << 49);
                                            if (jM42519w2 < 0) {
                                                j12 = -558586000294016L;
                                            } else {
                                                long j21 = 9 + j14;
                                                long jM42519w3 = (jM42519w2 ^ (AbstractC11878g1.m42519w(j19) << 56)) ^ 71499008037633920L;
                                                if (jM42519w3 < 0) {
                                                    long j22 = j14 + 10;
                                                    if (AbstractC11878g1.m42519w(j21) >= 0) {
                                                        j16 = j22;
                                                        j11 = jM42519w3;
                                                    }
                                                } else {
                                                    j11 = jM42519w3;
                                                    j16 = j21;
                                                }
                                            }
                                        }
                                    }
                                    j11 = j12 ^ jM42519w2;
                                    j16 = j19;
                                }
                                j11 = j13 ^ jM42519w;
                                j16 = j18;
                            }
                        }
                        this.f35957k = j16;
                        return j11;
                    }
                    i11 = iM42519w ^ (-128);
                    j11 = i11;
                    this.f35957k = j16;
                    return j11;
                }
            }
            return m42645O();
        }

        /* renamed from: O */
        public long m42645O() throws InvalidProtocolBufferException {
            long j11 = 0;
            for (int i11 = 0; i11 < 64; i11 += 7) {
                j11 |= (r3 & ByteCompanionObject.MAX_VALUE) << i11;
                if ((m42640J() & ByteCompanionObject.MIN_VALUE) == 0) {
                    return j11;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        /* renamed from: R */
        public void m42646R() throws InvalidProtocolBufferException {
            int iMo42561D;
            do {
                iMo42561D = mo42561D();
                if (iMo42561D == 0) {
                    return;
                }
            } while (mo42564G(iMo42561D));
        }

        /* renamed from: S */
        public void m42647S(int i11) throws InvalidProtocolBufferException {
            if (i11 >= 0 && i11 <= m42635Q()) {
                this.f35957k += i11;
            } else {
                if (i11 >= 0) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                throw InvalidProtocolBufferException.negativeSize();
            }
        }

        /* renamed from: W */
        public final ByteBuffer m42648W(long j11, long j12) {
            int iPosition = this.f35953g.position();
            int iLimit = this.f35953g.limit();
            ByteBuffer byteBuffer = this.f35953g;
            try {
                try {
                    byteBuffer.position(m42639H(j11));
                    byteBuffer.limit(m42639H(j12));
                    return this.f35953g.slice();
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

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: a */
        public void mo42565a(int i11) throws InvalidProtocolBufferException {
            if (this.f35960n != i11) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: d */
        public int mo42566d() {
            return (int) (this.f35957k - this.f35958l);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: e */
        public boolean mo42567e() {
            return this.f35957k == this.f35956j;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: m */
        public void mo42568m(int i11) {
            this.f35962p = i11;
            m42634P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: n */
        public int mo42569n(int i11) throws InvalidProtocolBufferException {
            if (i11 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int iMo42566d = i11 + mo42566d();
            int i12 = this.f35962p;
            if (iMo42566d > i12) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f35962p = iMo42566d;
            m42634P();
            return i12;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: o */
        public boolean mo42570o() {
            return m42644N() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: p */
        public ByteString mo42571p() throws InvalidProtocolBufferException {
            int iM42643M = m42643M();
            if (iM42643M <= 0 || iM42643M > m42635Q()) {
                if (iM42643M == 0) {
                    return ByteString.EMPTY;
                }
                if (iM42643M < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (this.f35954h && this.f35961o) {
                long j11 = this.f35957k;
                long j12 = iM42643M;
                ByteBuffer byteBufferM42648W = m42648W(j11, j11 + j12);
                this.f35957k += j12;
                return ByteString.wrap(byteBufferM42648W);
            }
            byte[] bArr = new byte[iM42643M];
            long j13 = iM42643M;
            AbstractC11878g1.m42512p(this.f35957k, bArr, 0L, j13);
            this.f35957k += j13;
            return ByteString.wrap(bArr);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: q */
        public double mo42572q() {
            return Double.longBitsToDouble(m42642L());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: r */
        public int mo42573r() {
            return m42643M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: s */
        public int mo42574s() {
            return m42641K();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: t */
        public long mo42575t() {
            return m42642L();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: u */
        public float mo42576u() {
            return Float.intBitsToFloat(m42641K());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: v */
        public int mo42577v() {
            return m42643M();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: w */
        public long mo42578w() {
            return m42644N();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: x */
        public int mo42579x() {
            return m42641K();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: y */
        public long mo42580y() {
            return m42642L();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11881i
        /* renamed from: z */
        public int mo42581z() {
            return AbstractC11881i.m42549b(m42643M());
        }

        public e(ByteBuffer byteBuffer, boolean z11) {
            super();
            this.f35962p = Integer.MAX_VALUE;
            this.f35953g = byteBuffer;
            long jM42507k = AbstractC11878g1.m42507k(byteBuffer);
            this.f35955i = jM42507k;
            this.f35956j = byteBuffer.limit() + jM42507k;
            long jPosition = jM42507k + byteBuffer.position();
            this.f35957k = jPosition;
            this.f35958l = jPosition;
            this.f35954h = z11;
        }
    }

    /* renamed from: b */
    public static int m42549b(int i11) {
        return (-(i11 & 1)) ^ (i11 >>> 1);
    }

    /* renamed from: c */
    public static long m42550c(long j11) {
        return (-(j11 & 1)) ^ (j11 >>> 1);
    }

    /* renamed from: f */
    public static AbstractC11881i m42551f(InputStream inputStream) {
        return m42552g(inputStream, 4096);
    }

    /* renamed from: g */
    public static AbstractC11881i m42552g(InputStream inputStream, int i11) {
        if (i11 > 0) {
            return inputStream == null ? m42555j(AbstractC11909w.f36017d) : new d(inputStream, i11);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    /* renamed from: h */
    public static AbstractC11881i m42553h(Iterable iterable, boolean z11) {
        Iterator it = iterable.iterator();
        int i11 = 0;
        int iRemaining = 0;
        while (it.hasNext()) {
            ByteBuffer byteBuffer = (ByteBuffer) it.next();
            iRemaining += byteBuffer.remaining();
            i11 = byteBuffer.hasArray() ? i11 | 1 : byteBuffer.isDirect() ? i11 | 2 : i11 | 4;
        }
        return i11 == 2 ? new c(iterable, iRemaining, z11) : m42551f(new C11911x(iterable));
    }

    /* renamed from: i */
    public static AbstractC11881i m42554i(ByteBuffer byteBuffer, boolean z11) {
        if (byteBuffer.hasArray()) {
            return m42557l(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), z11);
        }
        if (byteBuffer.isDirect() && e.m42633I()) {
            return new e(byteBuffer, z11);
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.duplicate().get(bArr);
        return m42557l(bArr, 0, iRemaining, true);
    }

    /* renamed from: j */
    public static AbstractC11881i m42555j(byte[] bArr) {
        return m42556k(bArr, 0, bArr.length);
    }

    /* renamed from: k */
    public static AbstractC11881i m42556k(byte[] bArr, int i11, int i12) {
        return m42557l(bArr, i11, i12, false);
    }

    /* renamed from: l */
    public static AbstractC11881i m42557l(byte[] bArr, int i11, int i12, boolean z11) {
        b bVar = new b(bArr, i11, i12, z11);
        try {
            bVar.mo42569n(i12);
            return bVar;
        } catch (InvalidProtocolBufferException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    /* renamed from: A */
    public abstract long mo42558A();

    /* renamed from: B */
    public abstract String mo42559B();

    /* renamed from: C */
    public abstract String mo42560C();

    /* renamed from: D */
    public abstract int mo42561D();

    /* renamed from: E */
    public abstract int mo42562E();

    /* renamed from: F */
    public abstract long mo42563F();

    /* renamed from: G */
    public abstract boolean mo42564G(int i11);

    /* renamed from: a */
    public abstract void mo42565a(int i11);

    /* renamed from: d */
    public abstract int mo42566d();

    /* renamed from: e */
    public abstract boolean mo42567e();

    /* renamed from: m */
    public abstract void mo42568m(int i11);

    /* renamed from: n */
    public abstract int mo42569n(int i11);

    /* renamed from: o */
    public abstract boolean mo42570o();

    /* renamed from: p */
    public abstract ByteString mo42571p();

    /* renamed from: q */
    public abstract double mo42572q();

    /* renamed from: r */
    public abstract int mo42573r();

    /* renamed from: s */
    public abstract int mo42574s();

    /* renamed from: t */
    public abstract long mo42575t();

    /* renamed from: u */
    public abstract float mo42576u();

    /* renamed from: v */
    public abstract int mo42577v();

    /* renamed from: w */
    public abstract long mo42578w();

    /* renamed from: x */
    public abstract int mo42579x();

    /* renamed from: y */
    public abstract long mo42580y();

    /* renamed from: z */
    public abstract int mo42581z();

    public AbstractC11881i() {
        this.f35917b = f35915f;
        this.f35918c = Integer.MAX_VALUE;
        this.f35920e = false;
    }
}
