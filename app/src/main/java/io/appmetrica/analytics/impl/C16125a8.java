package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.a8 */
/* loaded from: classes6.dex */
public final class C16125a8 extends MessageNano {

    /* renamed from: c */
    public static volatile C16125a8[] f47288c;

    /* renamed from: a */
    public byte[] f47289a;

    /* renamed from: b */
    public C16226e8 f47290b;

    public C16125a8() {
        m54558a();
    }

    /* renamed from: b */
    public static C16125a8[] m54557b() {
        if (f47288c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47288c == null) {
                        f47288c = new C16125a8[0];
                    }
                } finally {
                }
            }
        }
        return f47288c;
    }

    /* renamed from: a */
    public final C16125a8 m54558a() {
        this.f47289a = WireFormatNano.EMPTY_BYTES;
        this.f47290b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!Arrays.equals(this.f47289a, WireFormatNano.EMPTY_BYTES)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f47289a);
        }
        C16226e8 c16226e8 = this.f47290b;
        return c16226e8 != null ? CodedOutputByteBufferNano.computeMessageSize(2, c16226e8) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!Arrays.equals(this.f47289a, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(1, this.f47289a);
        }
        C16226e8 c16226e8 = this.f47290b;
        if (c16226e8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c16226e8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16125a8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f47289a = codedInputByteBufferNano.readBytes();
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                if (this.f47290b == null) {
                    this.f47290b = new C16226e8();
                }
                codedInputByteBufferNano.readMessage(this.f47290b);
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16125a8 m54556b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16125a8().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16125a8 m54555a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16125a8) MessageNano.mergeFrom(new C16125a8(), bArr);
    }
}
