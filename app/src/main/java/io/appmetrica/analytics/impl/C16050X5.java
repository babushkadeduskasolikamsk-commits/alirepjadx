package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.X5 */
/* loaded from: classes6.dex */
public final class C16050X5 extends MessageNano {

    /* renamed from: c */
    public static volatile C16050X5[] f47062c;

    /* renamed from: a */
    public byte[] f47063a;

    /* renamed from: b */
    public byte[] f47064b;

    public C16050X5() {
        m54418a();
    }

    /* renamed from: b */
    public static C16050X5[] m54417b() {
        if (f47062c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47062c == null) {
                        f47062c = new C16050X5[0];
                    }
                } finally {
                }
            }
        }
        return f47062c;
    }

    /* renamed from: a */
    public final C16050X5 m54418a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f47063a = bArr;
        this.f47064b = bArr;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.f47063a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f47063a);
        }
        return !Arrays.equals(this.f47064b, bArr2) ? CodedOutputByteBufferNano.computeBytesSize(2, this.f47064b) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        byte[] bArr = this.f47063a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.f47063a);
        }
        if (!Arrays.equals(this.f47064b, bArr2)) {
            codedOutputByteBufferNano.writeBytes(2, this.f47064b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16050X5 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f47063a = codedInputByteBufferNano.readBytes();
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f47064b = codedInputByteBufferNano.readBytes();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16050X5 m54416b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16050X5().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16050X5 m54415a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16050X5) MessageNano.mergeFrom(new C16050X5(), bArr);
    }
}
