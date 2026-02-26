package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.q8 */
/* loaded from: classes6.dex */
public final class C16526q8 extends MessageNano {

    /* renamed from: c */
    public static volatile C16526q8[] f48382c;

    /* renamed from: a */
    public C16401l8 f48383a;

    /* renamed from: b */
    public C16451n8 f48384b;

    public C16526q8() {
        m55255a();
    }

    /* renamed from: b */
    public static C16526q8[] m55254b() {
        if (f48382c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48382c == null) {
                        f48382c = new C16526q8[0];
                    }
                } finally {
                }
            }
        }
        return f48382c;
    }

    /* renamed from: a */
    public final C16526q8 m55255a() {
        this.f48383a = null;
        this.f48384b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C16401l8 c16401l8 = this.f48383a;
        if (c16401l8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c16401l8);
        }
        C16451n8 c16451n8 = this.f48384b;
        return c16451n8 != null ? CodedOutputByteBufferNano.computeMessageSize(2, c16451n8) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C16401l8 c16401l8 = this.f48383a;
        if (c16401l8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c16401l8);
        }
        C16451n8 c16451n8 = this.f48384b;
        if (c16451n8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c16451n8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16526q8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                if (this.f48383a == null) {
                    this.f48383a = new C16401l8();
                }
                codedInputByteBufferNano.readMessage(this.f48383a);
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                if (this.f48384b == null) {
                    this.f48384b = new C16451n8();
                }
                codedInputByteBufferNano.readMessage(this.f48384b);
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16526q8 m55253b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16526q8().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16526q8 m55252a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16526q8) MessageNano.mergeFrom(new C16526q8(), bArr);
    }
}
