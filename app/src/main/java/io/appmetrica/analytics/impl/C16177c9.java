package io.appmetrica.analytics.impl;

import com.alibaba.wireless.security.SecExceptionCode;
import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;
import p764y.C23082f;

/* renamed from: io.appmetrica.analytics.impl.c9 */
/* loaded from: classes6.dex */
public final class C16177c9 extends MessageNano {

    /* renamed from: A */
    public static final int f47424A = 13;

    /* renamed from: B */
    public static final int f47425B = 16;

    /* renamed from: C */
    public static final int f47426C = 17;

    /* renamed from: D */
    public static final int f47427D = 18;

    /* renamed from: E */
    public static final int f47428E = 19;

    /* renamed from: F */
    public static final int f47429F = 20;

    /* renamed from: G */
    public static final int f47430G = 21;

    /* renamed from: H */
    public static final int f47431H = 25;

    /* renamed from: I */
    public static final int f47432I = 26;

    /* renamed from: J */
    public static final int f47433J = 27;

    /* renamed from: K */
    public static final int f47434K = 29;

    /* renamed from: L */
    public static final int f47435L = 35;

    /* renamed from: M */
    public static final int f47436M = 38;

    /* renamed from: N */
    public static final int f47437N = 40;

    /* renamed from: O */
    public static final int f47438O = 42;

    /* renamed from: P */
    public static final int f47439P = 0;

    /* renamed from: Q */
    public static final int f47440Q = 1;

    /* renamed from: R */
    public static final int f47441R = 2;

    /* renamed from: S */
    public static final int f47442S = 0;

    /* renamed from: T */
    public static final int f47443T = 1;

    /* renamed from: U */
    public static volatile C16177c9[] f47444U = null;

    /* renamed from: t */
    public static final int f47445t = 1;

    /* renamed from: u */
    public static final int f47446u = 2;

    /* renamed from: v */
    public static final int f47447v = 3;

    /* renamed from: w */
    public static final int f47448w = 4;

    /* renamed from: x */
    public static final int f47449x = 5;

    /* renamed from: y */
    public static final int f47450y = 6;

    /* renamed from: z */
    public static final int f47451z = 7;

    /* renamed from: a */
    public long f47452a;

    /* renamed from: b */
    public long f47453b;

    /* renamed from: c */
    public int f47454c;

    /* renamed from: d */
    public String f47455d;

    /* renamed from: e */
    public byte[] f47456e;

    /* renamed from: f */
    public C16053X8 f47457f;

    /* renamed from: g */
    public C16152b9 f47458g;

    /* renamed from: h */
    public String f47459h;

    /* renamed from: i */
    public int f47460i;

    /* renamed from: j */
    public int f47461j;

    /* renamed from: k */
    public int f47462k;

    /* renamed from: l */
    public byte[] f47463l;

    /* renamed from: m */
    public int f47464m;

    /* renamed from: n */
    public long f47465n;

    /* renamed from: o */
    public long f47466o;

    /* renamed from: p */
    public int f47467p;

    /* renamed from: q */
    public boolean f47468q;

    /* renamed from: r */
    public long f47469r;

    /* renamed from: s */
    public C16126a9[] f47470s;

    public C16177c9() {
        m54671a();
    }

    /* renamed from: b */
    public static C16177c9[] m54670b() {
        if (f47444U == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47444U == null) {
                        f47444U = new C16177c9[0];
                    }
                } finally {
                }
            }
        }
        return f47444U;
    }

    /* renamed from: a */
    public final C16177c9 m54671a() {
        this.f47452a = 0L;
        this.f47453b = 0L;
        this.f47454c = 0;
        this.f47455d = "";
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f47456e = bArr;
        this.f47457f = null;
        this.f47458g = null;
        this.f47459h = "";
        this.f47460i = 0;
        this.f47461j = 0;
        this.f47462k = -1;
        this.f47463l = bArr;
        this.f47464m = -1;
        this.f47465n = 0L;
        this.f47466o = 0L;
        this.f47467p = 0;
        this.f47468q = false;
        this.f47469r = 1L;
        this.f47470s = C16126a9.m54562b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeUInt32Size = CodedOutputByteBufferNano.computeUInt32Size(3, this.f47454c) + CodedOutputByteBufferNano.computeUInt64Size(2, this.f47453b) + CodedOutputByteBufferNano.computeUInt64Size(1, this.f47452a) + super.computeSerializedSize();
        if (!this.f47455d.equals("")) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeStringSize(4, this.f47455d);
        }
        byte[] bArr = this.f47456e;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeBytesSize(5, this.f47456e);
        }
        C16053X8 c16053x8 = this.f47457f;
        if (c16053x8 != null) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeMessageSize(6, c16053x8);
        }
        C16152b9 c16152b9 = this.f47458g;
        if (c16152b9 != null) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeMessageSize(7, c16152b9);
        }
        if (!this.f47459h.equals("")) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeStringSize(8, this.f47459h);
        }
        int i11 = this.f47460i;
        if (i11 != 0) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeUInt32Size(10, i11);
        }
        int i12 = this.f47461j;
        if (i12 != 0) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeInt32Size(12, i12);
        }
        int i13 = this.f47462k;
        if (i13 != -1) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeInt32Size(13, i13);
        }
        if (!Arrays.equals(this.f47463l, bArr2)) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeBytesSize(14, this.f47463l);
        }
        int i14 = this.f47464m;
        if (i14 != -1) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeInt32Size(15, i14);
        }
        long j11 = this.f47465n;
        if (j11 != 0) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeUInt64Size(16, j11);
        }
        long j12 = this.f47466o;
        if (j12 != 0) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeUInt64Size(17, j12);
        }
        int i15 = this.f47467p;
        if (i15 != 0) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeInt32Size(22, i15);
        }
        boolean z11 = this.f47468q;
        if (z11) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeBoolSize(23, z11);
        }
        long j13 = this.f47469r;
        if (j13 != 1) {
            iComputeUInt32Size += CodedOutputByteBufferNano.computeUInt64Size(24, j13);
        }
        C16126a9[] c16126a9Arr = this.f47470s;
        if (c16126a9Arr != null && c16126a9Arr.length > 0) {
            int i16 = 0;
            while (true) {
                C16126a9[] c16126a9Arr2 = this.f47470s;
                if (i16 >= c16126a9Arr2.length) {
                    break;
                }
                C16126a9 c16126a9 = c16126a9Arr2[i16];
                if (c16126a9 != null) {
                    iComputeUInt32Size = CodedOutputByteBufferNano.computeMessageSize(25, c16126a9) + iComputeUInt32Size;
                }
                i16++;
            }
        }
        return iComputeUInt32Size;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeUInt64(1, this.f47452a);
        codedOutputByteBufferNano.writeUInt64(2, this.f47453b);
        codedOutputByteBufferNano.writeUInt32(3, this.f47454c);
        if (!this.f47455d.equals("")) {
            codedOutputByteBufferNano.writeString(4, this.f47455d);
        }
        byte[] bArr = this.f47456e;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(5, this.f47456e);
        }
        C16053X8 c16053x8 = this.f47457f;
        if (c16053x8 != null) {
            codedOutputByteBufferNano.writeMessage(6, c16053x8);
        }
        C16152b9 c16152b9 = this.f47458g;
        if (c16152b9 != null) {
            codedOutputByteBufferNano.writeMessage(7, c16152b9);
        }
        if (!this.f47459h.equals("")) {
            codedOutputByteBufferNano.writeString(8, this.f47459h);
        }
        int i11 = this.f47460i;
        if (i11 != 0) {
            codedOutputByteBufferNano.writeUInt32(10, i11);
        }
        int i12 = this.f47461j;
        if (i12 != 0) {
            codedOutputByteBufferNano.writeInt32(12, i12);
        }
        int i13 = this.f47462k;
        if (i13 != -1) {
            codedOutputByteBufferNano.writeInt32(13, i13);
        }
        if (!Arrays.equals(this.f47463l, bArr2)) {
            codedOutputByteBufferNano.writeBytes(14, this.f47463l);
        }
        int i14 = this.f47464m;
        if (i14 != -1) {
            codedOutputByteBufferNano.writeInt32(15, i14);
        }
        long j11 = this.f47465n;
        if (j11 != 0) {
            codedOutputByteBufferNano.writeUInt64(16, j11);
        }
        long j12 = this.f47466o;
        if (j12 != 0) {
            codedOutputByteBufferNano.writeUInt64(17, j12);
        }
        int i15 = this.f47467p;
        if (i15 != 0) {
            codedOutputByteBufferNano.writeInt32(22, i15);
        }
        boolean z11 = this.f47468q;
        if (z11) {
            codedOutputByteBufferNano.writeBool(23, z11);
        }
        long j13 = this.f47469r;
        if (j13 != 1) {
            codedOutputByteBufferNano.writeUInt64(24, j13);
        }
        C16126a9[] c16126a9Arr = this.f47470s;
        if (c16126a9Arr != null && c16126a9Arr.length > 0) {
            int i16 = 0;
            while (true) {
                C16126a9[] c16126a9Arr2 = this.f47470s;
                if (i16 >= c16126a9Arr2.length) {
                    break;
                }
                C16126a9 c16126a9 = c16126a9Arr2[i16];
                if (c16126a9 != null) {
                    codedOutputByteBufferNano.writeMessage(25, c16126a9);
                }
                i16++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    /* renamed from: b */
    public static C16177c9 m54669b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16177c9().mergeFrom(codedInputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16177c9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            switch (tag) {
                case 0:
                    break;
                case 8:
                    this.f47452a = codedInputByteBufferNano.readUInt64();
                    break;
                case 16:
                    this.f47453b = codedInputByteBufferNano.readUInt64();
                    break;
                case 24:
                    this.f47454c = codedInputByteBufferNano.readUInt32();
                    break;
                case 34:
                    this.f47455d = codedInputByteBufferNano.readString();
                    break;
                case f47438O /* 42 */:
                    this.f47456e = codedInputByteBufferNano.readBytes();
                    break;
                case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                    if (this.f47457f == null) {
                        this.f47457f = new C16053X8();
                    }
                    codedInputByteBufferNano.readMessage(this.f47457f);
                    break;
                case 58:
                    if (this.f47458g == null) {
                        this.f47458g = new C16152b9();
                    }
                    codedInputByteBufferNano.readMessage(this.f47458g);
                    break;
                case 66:
                    this.f47459h = codedInputByteBufferNano.readString();
                    break;
                case 80:
                    this.f47460i = codedInputByteBufferNano.readUInt32();
                    break;
                case 96:
                    int int32 = codedInputByteBufferNano.readInt32();
                    if (int32 != 0 && int32 != 1 && int32 != 2) {
                        break;
                    } else {
                        this.f47461j = int32;
                        break;
                    }
                    break;
                case 104:
                    int int322 = codedInputByteBufferNano.readInt32();
                    if (int322 != -1 && int322 != 0 && int322 != 1) {
                        break;
                    } else {
                        this.f47462k = int322;
                        break;
                    }
                    break;
                case SecExceptionCode.SEC_ERROR_INIT_EXTRACT_DIR_NOT_EXISTED /* 114 */:
                    this.f47463l = codedInputByteBufferNano.readBytes();
                    break;
                case 120:
                    int int323 = codedInputByteBufferNano.readInt32();
                    if (int323 != -1 && int323 != 0 && int323 != 1) {
                        break;
                    } else {
                        this.f47464m = int323;
                        break;
                    }
                case 128:
                    this.f47465n = codedInputByteBufferNano.readUInt64();
                    break;
                case SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR /* 136 */:
                    this.f47466o = codedInputByteBufferNano.readUInt64();
                    break;
                case 176:
                    int int324 = codedInputByteBufferNano.readInt32();
                    if (int324 != 0 && int324 != 1) {
                        break;
                    } else {
                        this.f47467p = int324;
                        break;
                    }
                    break;
                case 184:
                    this.f47468q = codedInputByteBufferNano.readBool();
                    break;
                case 192:
                    this.f47469r = codedInputByteBufferNano.readUInt64();
                    break;
                case 202:
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 202);
                    C16126a9[] c16126a9Arr = this.f47470s;
                    int length = c16126a9Arr == null ? 0 : c16126a9Arr.length;
                    int i11 = repeatedFieldArrayLength + length;
                    C16126a9[] c16126a9Arr2 = new C16126a9[i11];
                    if (length != 0) {
                        System.arraycopy(c16126a9Arr, 0, c16126a9Arr2, 0, length);
                    }
                    while (length < i11 - 1) {
                        C16126a9 c16126a9 = new C16126a9();
                        c16126a9Arr2[length] = c16126a9;
                        codedInputByteBufferNano.readMessage(c16126a9);
                        codedInputByteBufferNano.readTag();
                        length++;
                    }
                    C16126a9 c16126a92 = new C16126a9();
                    c16126a9Arr2[length] = c16126a92;
                    codedInputByteBufferNano.readMessage(c16126a92);
                    this.f47470s = c16126a9Arr2;
                    break;
                default:
                    if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                        break;
                    } else {
                        break;
                    }
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C16177c9 m54668a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16177c9) MessageNano.mergeFrom(new C16177c9(), bArr);
    }
}
