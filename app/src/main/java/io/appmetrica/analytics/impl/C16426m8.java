package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.m8 */
/* loaded from: classes6.dex */
public final class C16426m8 extends MessageNano {

    /* renamed from: b */
    public static volatile C16426m8[] f48151b;

    /* renamed from: a */
    public byte[] f48152a;

    public C16426m8() {
        m55105a();
    }

    /* renamed from: b */
    public static C16426m8[] m55104b() {
        if (f48151b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48151b == null) {
                        f48151b = new C16426m8[0];
                    }
                } finally {
                }
            }
        }
        return f48151b;
    }

    /* renamed from: a */
    public final C16426m8 m55105a() {
        this.f48152a = WireFormatNano.EMPTY_BYTES;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        return !Arrays.equals(this.f48152a, WireFormatNano.EMPTY_BYTES) ? CodedOutputByteBufferNano.computeBytesSize(1, this.f48152a) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!Arrays.equals(this.f48152a, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(1, this.f48152a);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16426m8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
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
                this.f48152a = codedInputByteBufferNano.readBytes();
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C16426m8 m55102a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16426m8) MessageNano.mergeFrom(new C16426m8(), bArr);
    }

    /* renamed from: b */
    public static C16426m8 m55103b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16426m8().mergeFrom(codedInputByteBufferNano);
    }
}
