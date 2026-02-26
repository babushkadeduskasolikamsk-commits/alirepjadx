package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.g8 */
/* loaded from: classes6.dex */
public final class C16276g8 extends MessageNano {

    /* renamed from: c */
    public static volatile C16276g8[] f47720c;

    /* renamed from: a */
    public int f47721a;

    /* renamed from: b */
    public C16176c8 f47722b;

    public C16276g8() {
        m54847a();
    }

    /* renamed from: b */
    public static C16276g8[] m54846b() {
        if (f47720c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47720c == null) {
                        f47720c = new C16276g8[0];
                    }
                } finally {
                }
            }
        }
        return f47720c;
    }

    /* renamed from: a */
    public final C16276g8 m54847a() {
        this.f47721a = 0;
        this.f47722b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i11 = this.f47721a;
        if (i11 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(1, i11);
        }
        C16176c8 c16176c8 = this.f47722b;
        return c16176c8 != null ? CodedOutputByteBufferNano.computeMessageSize(2, c16176c8) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i11 = this.f47721a;
        if (i11 != 0) {
            codedOutputByteBufferNano.writeUInt32(1, i11);
        }
        C16176c8 c16176c8 = this.f47722b;
        if (c16176c8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c16176c8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16276g8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 8) {
                this.f47721a = codedInputByteBufferNano.readUInt32();
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                if (this.f47722b == null) {
                    this.f47722b = new C16176c8();
                }
                codedInputByteBufferNano.readMessage(this.f47722b);
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16276g8 m54845b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16276g8().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16276g8 m54844a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16276g8) MessageNano.mergeFrom(new C16276g8(), bArr);
    }
}
