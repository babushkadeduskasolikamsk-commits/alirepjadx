package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaDefaultValues;
import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;
import p764y.C23082f;

/* renamed from: io.appmetrica.analytics.impl.u */
/* loaded from: classes6.dex */
public final class C16617u extends MessageNano {

    /* renamed from: l */
    public static final int f48656l = 0;

    /* renamed from: m */
    public static final int f48657m = 1;

    /* renamed from: n */
    public static final int f48658n = 2;

    /* renamed from: o */
    public static final int f48659o = 3;

    /* renamed from: p */
    public static final int f48660p = 4;

    /* renamed from: q */
    public static final int f48661q = 5;

    /* renamed from: r */
    public static final int f48662r = 6;

    /* renamed from: s */
    public static volatile C16617u[] f48663s;

    /* renamed from: t */
    public static byte[] f48664t;

    /* renamed from: u */
    public static volatile boolean f48665u;

    /* renamed from: a */
    public byte[] f48666a;

    /* renamed from: b */
    public C16592t f48667b;

    /* renamed from: c */
    public byte[] f48668c;

    /* renamed from: d */
    public int f48669d;

    /* renamed from: e */
    public byte[] f48670e;

    /* renamed from: f */
    public byte[] f48671f;

    /* renamed from: g */
    public byte[] f48672g;

    /* renamed from: h */
    public byte[] f48673h;

    /* renamed from: i */
    public byte[] f48674i;

    /* renamed from: j */
    public byte[] f48675j;

    /* renamed from: k */
    public byte[] f48676k;

    public C16617u() {
        if (!f48665u) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (!f48665u) {
                        f48664t = InternalNano.bytesDefaultValue("manual");
                        f48665u = true;
                    }
                } finally {
                }
            }
        }
        m55456a();
    }

    /* renamed from: b */
    public static C16617u[] m55455b() {
        if (f48663s == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48663s == null) {
                        f48663s = new C16617u[0];
                    }
                } finally {
                }
            }
        }
        return f48663s;
    }

    /* renamed from: a */
    public final C16617u m55456a() {
        this.f48666a = (byte[]) f48664t.clone();
        this.f48667b = null;
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f48668c = bArr;
        this.f48669d = 0;
        this.f48670e = bArr;
        this.f48671f = bArr;
        this.f48672g = bArr;
        this.f48673h = bArr;
        this.f48674i = bArr;
        this.f48675j = bArr;
        this.f48676k = bArr;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!Arrays.equals(this.f48666a, f48664t)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f48666a);
        }
        C16592t c16592t = this.f48667b;
        if (c16592t != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c16592t);
        }
        byte[] bArr = this.f48668c;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(3, this.f48668c);
        }
        int i11 = this.f48669d;
        if (i11 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i11);
        }
        if (!Arrays.equals(this.f48670e, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(5, this.f48670e);
        }
        if (!Arrays.equals(this.f48671f, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(6, this.f48671f);
        }
        if (!Arrays.equals(this.f48672g, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(7, this.f48672g);
        }
        if (!Arrays.equals(this.f48673h, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(8, this.f48673h);
        }
        if (!Arrays.equals(this.f48674i, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(9, this.f48674i);
        }
        if (!Arrays.equals(this.f48675j, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(10, this.f48675j);
        }
        return !Arrays.equals(this.f48676k, bArr2) ? CodedOutputByteBufferNano.computeBytesSize(11, this.f48676k) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!Arrays.equals(this.f48666a, f48664t)) {
            codedOutputByteBufferNano.writeBytes(1, this.f48666a);
        }
        C16592t c16592t = this.f48667b;
        if (c16592t != null) {
            codedOutputByteBufferNano.writeMessage(2, c16592t);
        }
        byte[] bArr = this.f48668c;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(3, this.f48668c);
        }
        int i11 = this.f48669d;
        if (i11 != 0) {
            codedOutputByteBufferNano.writeInt32(4, i11);
        }
        if (!Arrays.equals(this.f48670e, bArr2)) {
            codedOutputByteBufferNano.writeBytes(5, this.f48670e);
        }
        if (!Arrays.equals(this.f48671f, bArr2)) {
            codedOutputByteBufferNano.writeBytes(6, this.f48671f);
        }
        if (!Arrays.equals(this.f48672g, bArr2)) {
            codedOutputByteBufferNano.writeBytes(7, this.f48672g);
        }
        if (!Arrays.equals(this.f48673h, bArr2)) {
            codedOutputByteBufferNano.writeBytes(8, this.f48673h);
        }
        if (!Arrays.equals(this.f48674i, bArr2)) {
            codedOutputByteBufferNano.writeBytes(9, this.f48674i);
        }
        if (!Arrays.equals(this.f48675j, bArr2)) {
            codedOutputByteBufferNano.writeBytes(10, this.f48675j);
        }
        if (!Arrays.equals(this.f48676k, bArr2)) {
            codedOutputByteBufferNano.writeBytes(11, this.f48676k);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    /* renamed from: b */
    public static C16617u m55454b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16617u().mergeFrom(codedInputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16617u mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            switch (tag) {
                case 0:
                    break;
                case 10:
                    this.f48666a = codedInputByteBufferNano.readBytes();
                    break;
                case 18:
                    if (this.f48667b == null) {
                        this.f48667b = new C16592t();
                    }
                    codedInputByteBufferNano.readMessage(this.f48667b);
                    break;
                case 26:
                    this.f48668c = codedInputByteBufferNano.readBytes();
                    break;
                case 32:
                    int int32 = codedInputByteBufferNano.readInt32();
                    switch (int32) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            this.f48669d = int32;
                            break;
                    }
                case C16177c9.f47438O /* 42 */:
                    this.f48670e = codedInputByteBufferNano.readBytes();
                    break;
                case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                    this.f48671f = codedInputByteBufferNano.readBytes();
                    break;
                case 58:
                    this.f48672g = codedInputByteBufferNano.readBytes();
                    break;
                case 66:
                    this.f48673h = codedInputByteBufferNano.readBytes();
                    break;
                case 74:
                    this.f48674i = codedInputByteBufferNano.readBytes();
                    break;
                case 82:
                    this.f48675j = codedInputByteBufferNano.readBytes();
                    break;
                case AppMetricaDefaultValues.DEFAULT_DISPATCH_PERIOD_SECONDS /* 90 */:
                    this.f48676k = codedInputByteBufferNano.readBytes();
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
    public static C16617u m55453a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16617u) MessageNano.mergeFrom(new C16617u(), bArr);
    }
}
