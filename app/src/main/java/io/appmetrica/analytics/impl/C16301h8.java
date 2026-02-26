package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.h8 */
/* loaded from: classes6.dex */
public final class C16301h8 extends MessageNano {

    /* renamed from: b */
    public static volatile C16301h8[] f47805b;

    /* renamed from: a */
    public C16251f8 f47806a;

    public C16301h8() {
        m54917a();
    }

    /* renamed from: b */
    public static C16301h8[] m54916b() {
        if (f47805b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47805b == null) {
                        f47805b = new C16301h8[0];
                    }
                } finally {
                }
            }
        }
        return f47805b;
    }

    /* renamed from: a */
    public final C16301h8 m54917a() {
        this.f47806a = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C16251f8 c16251f8 = this.f47806a;
        return c16251f8 != null ? CodedOutputByteBufferNano.computeMessageSize(1, c16251f8) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C16251f8 c16251f8 = this.f47806a;
        if (c16251f8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c16251f8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16301h8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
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
                if (this.f47806a == null) {
                    this.f47806a = new C16251f8();
                }
                codedInputByteBufferNano.readMessage(this.f47806a);
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16301h8 m54915b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16301h8().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16301h8 m54914a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16301h8) MessageNano.mergeFrom(new C16301h8(), bArr);
    }
}
