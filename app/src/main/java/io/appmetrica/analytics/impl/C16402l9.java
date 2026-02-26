package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.l9 */
/* loaded from: classes6.dex */
public final class C16402l9 extends MessageNano {

    /* renamed from: b */
    public static volatile C16402l9[] f48092b;

    /* renamed from: a */
    public byte[] f48093a;

    public C16402l9() {
        m55085a();
    }

    /* renamed from: b */
    public static C16402l9[] m55084b() {
        if (f48092b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48092b == null) {
                        f48092b = new C16402l9[0];
                    }
                } finally {
                }
            }
        }
        return f48092b;
    }

    /* renamed from: a */
    public final C16402l9 m55085a() {
        this.f48093a = WireFormatNano.EMPTY_BYTES;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        return !Arrays.equals(this.f48093a, WireFormatNano.EMPTY_BYTES) ? CodedOutputByteBufferNano.computeBytesSize(1, this.f48093a) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!Arrays.equals(this.f48093a, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(1, this.f48093a);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16402l9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag != 10) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f48093a = codedInputByteBufferNano.readBytes();
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C16402l9 m55082a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16402l9) MessageNano.mergeFrom(new C16402l9(), bArr);
    }

    /* renamed from: b */
    public static C16402l9 m55083b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16402l9().mergeFrom(codedInputByteBufferNano);
    }
}
