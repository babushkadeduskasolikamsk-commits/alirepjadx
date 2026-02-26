package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.Y5 */
/* loaded from: classes6.dex */
public final class C16074Y5 extends MessageNano {

    /* renamed from: c */
    public static volatile C16074Y5[] f47127c;

    /* renamed from: a */
    public byte[] f47128a;

    /* renamed from: b */
    public C16174c6 f47129b;

    public C16074Y5() {
        m54487a();
    }

    /* renamed from: b */
    public static C16074Y5[] m54486b() {
        if (f47127c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47127c == null) {
                        f47127c = new C16074Y5[0];
                    }
                } finally {
                }
            }
        }
        return f47127c;
    }

    /* renamed from: a */
    public final C16074Y5 m54487a() {
        this.f47128a = WireFormatNano.EMPTY_BYTES;
        this.f47129b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!Arrays.equals(this.f47128a, WireFormatNano.EMPTY_BYTES)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f47128a);
        }
        C16174c6 c16174c6 = this.f47129b;
        return c16174c6 != null ? CodedOutputByteBufferNano.computeMessageSize(2, c16174c6) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!Arrays.equals(this.f47128a, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(1, this.f47128a);
        }
        C16174c6 c16174c6 = this.f47129b;
        if (c16174c6 != null) {
            codedOutputByteBufferNano.writeMessage(2, c16174c6);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16074Y5 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f47128a = codedInputByteBufferNano.readBytes();
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                if (this.f47129b == null) {
                    this.f47129b = new C16174c6();
                }
                codedInputByteBufferNano.readMessage(this.f47129b);
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16074Y5 m54485b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16074Y5().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16074Y5 m54484a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16074Y5) MessageNano.mergeFrom(new C16074Y5(), bArr);
    }
}
