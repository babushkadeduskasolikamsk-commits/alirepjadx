package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.x9 */
/* loaded from: classes6.dex */
public final class C16702x9 extends MessageNano {

    /* renamed from: c */
    public static final int f48850c = 0;

    /* renamed from: d */
    public static final int f48851d = 1;

    /* renamed from: e */
    public static final int f48852e = 2;

    /* renamed from: f */
    public static final int f48853f = 3;

    /* renamed from: g */
    public static final int f48854g = 4;

    /* renamed from: h */
    public static final int f48855h = 5;

    /* renamed from: i */
    public static volatile C16702x9[] f48856i;

    /* renamed from: a */
    public int f48857a;

    /* renamed from: b */
    public byte[] f48858b;

    public C16702x9() {
        m55564a();
    }

    /* renamed from: b */
    public static C16702x9[] m55563b() {
        if (f48856i == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48856i == null) {
                        f48856i = new C16702x9[0];
                    }
                } finally {
                }
            }
        }
        return f48856i;
    }

    /* renamed from: a */
    public final C16702x9 m55564a() {
        this.f48857a = 0;
        this.f48858b = WireFormatNano.EMPTY_BYTES;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i11 = this.f48857a;
        if (i11 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i11);
        }
        return !Arrays.equals(this.f48858b, WireFormatNano.EMPTY_BYTES) ? CodedOutputByteBufferNano.computeBytesSize(2, this.f48858b) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i11 = this.f48857a;
        if (i11 != 0) {
            codedOutputByteBufferNano.writeInt32(1, i11);
        }
        if (!Arrays.equals(this.f48858b, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(2, this.f48858b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16702x9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 8) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2 || int32 == 3 || int32 == 4 || int32 == 5) {
                    this.f48857a = int32;
                }
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f48858b = codedInputByteBufferNano.readBytes();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16702x9 m55562b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16702x9().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16702x9 m55561a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16702x9) MessageNano.mergeFrom(new C16702x9(), bArr);
    }
}
