package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.o7 */
/* loaded from: classes6.dex */
public final class C16475o7 extends MessageNano {

    /* renamed from: k */
    public static volatile C16475o7[] f48274k;

    /* renamed from: a */
    public int f48275a;

    /* renamed from: b */
    public double f48276b;

    /* renamed from: c */
    public double f48277c;

    /* renamed from: d */
    public int f48278d;

    /* renamed from: e */
    public int f48279e;

    /* renamed from: f */
    public int f48280f;

    /* renamed from: g */
    public int f48281g;

    /* renamed from: h */
    public long f48282h;

    /* renamed from: i */
    public String f48283i;

    /* renamed from: j */
    public String f48284j;

    public C16475o7() {
        m55198a();
    }

    /* renamed from: b */
    public static C16475o7[] m55197b() {
        if (f48274k == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48274k == null) {
                        f48274k = new C16475o7[0];
                    }
                } finally {
                }
            }
        }
        return f48274k;
    }

    /* renamed from: a */
    public final C16475o7 m55198a() {
        this.f48275a = -1;
        this.f48276b = -1.0d;
        this.f48277c = -1.0d;
        this.f48278d = -1;
        this.f48279e = -1;
        this.f48280f = -1;
        this.f48281g = -1;
        this.f48282h = -1L;
        this.f48283i = "";
        this.f48284j = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i11 = this.f48275a;
        if (i11 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i11);
        }
        if (Double.doubleToLongBits(this.f48276b) != Double.doubleToLongBits(-1.0d)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeDoubleSize(2, this.f48276b);
        }
        if (Double.doubleToLongBits(this.f48277c) != Double.doubleToLongBits(-1.0d)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeDoubleSize(3, this.f48277c);
        }
        int i12 = this.f48278d;
        if (i12 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i12);
        }
        int i13 = this.f48279e;
        if (i13 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(5, i13);
        }
        int i14 = this.f48280f;
        if (i14 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, i14);
        }
        int i15 = this.f48281g;
        if (i15 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(7, i15);
        }
        long j11 = this.f48282h;
        if (j11 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(8, j11);
        }
        if (!this.f48283i.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(9, this.f48283i);
        }
        return !this.f48284j.equals("") ? CodedOutputByteBufferNano.computeStringSize(10, this.f48284j) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i11 = this.f48275a;
        if (i11 != -1) {
            codedOutputByteBufferNano.writeInt32(1, i11);
        }
        if (Double.doubleToLongBits(this.f48276b) != Double.doubleToLongBits(-1.0d)) {
            codedOutputByteBufferNano.writeDouble(2, this.f48276b);
        }
        if (Double.doubleToLongBits(this.f48277c) != Double.doubleToLongBits(-1.0d)) {
            codedOutputByteBufferNano.writeDouble(3, this.f48277c);
        }
        int i12 = this.f48278d;
        if (i12 != -1) {
            codedOutputByteBufferNano.writeInt32(4, i12);
        }
        int i13 = this.f48279e;
        if (i13 != -1) {
            codedOutputByteBufferNano.writeInt32(5, i13);
        }
        int i14 = this.f48280f;
        if (i14 != -1) {
            codedOutputByteBufferNano.writeInt32(6, i14);
        }
        int i15 = this.f48281g;
        if (i15 != -1) {
            codedOutputByteBufferNano.writeInt32(7, i15);
        }
        long j11 = this.f48282h;
        if (j11 != -1) {
            codedOutputByteBufferNano.writeInt64(8, j11);
        }
        if (!this.f48283i.equals("")) {
            codedOutputByteBufferNano.writeString(9, this.f48283i);
        }
        if (!this.f48284j.equals("")) {
            codedOutputByteBufferNano.writeString(10, this.f48284j);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    /* renamed from: b */
    public static C16475o7 m55196b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16475o7().mergeFrom(codedInputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16475o7 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            switch (tag) {
                case 0:
                    break;
                case 8:
                    int int32 = codedInputByteBufferNano.readInt32();
                    if (int32 != -1 && int32 != 0 && int32 != 1) {
                        break;
                    } else {
                        this.f48275a = int32;
                        break;
                    }
                    break;
                case 17:
                    this.f48276b = codedInputByteBufferNano.readDouble();
                    break;
                case 25:
                    this.f48277c = codedInputByteBufferNano.readDouble();
                    break;
                case 32:
                    this.f48278d = codedInputByteBufferNano.readInt32();
                    break;
                case 40:
                    this.f48279e = codedInputByteBufferNano.readInt32();
                    break;
                case 48:
                    this.f48280f = codedInputByteBufferNano.readInt32();
                    break;
                case 56:
                    this.f48281g = codedInputByteBufferNano.readInt32();
                    break;
                case 64:
                    this.f48282h = codedInputByteBufferNano.readInt64();
                    break;
                case 74:
                    this.f48283i = codedInputByteBufferNano.readString();
                    break;
                case 82:
                    this.f48284j = codedInputByteBufferNano.readString();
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
    public static C16475o7 m55195a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16475o7) MessageNano.mergeFrom(new C16475o7(), bArr);
    }
}
