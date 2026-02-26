package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.ii */
/* loaded from: classes6.dex */
public final class C16336ii extends MessageNano {

    /* renamed from: f */
    public static final int f47918f = 0;

    /* renamed from: g */
    public static final int f47919g = 1;

    /* renamed from: h */
    public static final int f47920h = 2;

    /* renamed from: i */
    public static volatile C16336ii[] f47921i;

    /* renamed from: a */
    public byte[] f47922a;

    /* renamed from: b */
    public long f47923b;

    /* renamed from: c */
    public int f47924c;

    /* renamed from: d */
    public byte[] f47925d;

    /* renamed from: e */
    public long f47926e;

    public C16336ii() {
        m54960a();
    }

    /* renamed from: b */
    public static C16336ii[] m54959b() {
        if (f47921i == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47921i == null) {
                        f47921i = new C16336ii[0];
                    }
                } finally {
                }
            }
        }
        return f47921i;
    }

    /* renamed from: a */
    public final C16336ii m54960a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f47922a = bArr;
        this.f47923b = 0L;
        this.f47924c = 0;
        this.f47925d = bArr;
        this.f47926e = 0L;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.f47922a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f47922a);
        }
        long j11 = this.f47923b;
        if (j11 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt64Size(2, j11);
        }
        int i11 = this.f47924c;
        if (i11 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i11);
        }
        if (!Arrays.equals(this.f47925d, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(4, this.f47925d);
        }
        long j12 = this.f47926e;
        return j12 != 0 ? CodedOutputByteBufferNano.computeUInt64Size(5, j12) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        byte[] bArr = this.f47922a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.f47922a);
        }
        long j11 = this.f47923b;
        if (j11 != 0) {
            codedOutputByteBufferNano.writeUInt64(2, j11);
        }
        int i11 = this.f47924c;
        if (i11 != 0) {
            codedOutputByteBufferNano.writeInt32(3, i11);
        }
        if (!Arrays.equals(this.f47925d, bArr2)) {
            codedOutputByteBufferNano.writeBytes(4, this.f47925d);
        }
        long j12 = this.f47926e;
        if (j12 != 0) {
            codedOutputByteBufferNano.writeUInt64(5, j12);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    /* renamed from: b */
    public static C16336ii m54958b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16336ii().mergeFrom(codedInputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16336ii mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f47922a = codedInputByteBufferNano.readBytes();
            } else if (tag == 16) {
                this.f47923b = codedInputByteBufferNano.readUInt64();
            } else if (tag == 24) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2) {
                    this.f47924c = int32;
                }
            } else if (tag == 34) {
                this.f47925d = codedInputByteBufferNano.readBytes();
            } else if (tag != 40) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f47926e = codedInputByteBufferNano.readUInt64();
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C16336ii m54957a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16336ii) MessageNano.mergeFrom(new C16336ii(), bArr);
    }
}
