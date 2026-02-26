package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.p8 */
/* loaded from: classes6.dex */
public final class C16501p8 extends MessageNano {

    /* renamed from: c */
    public static volatile C16501p8[] f48344c;

    /* renamed from: a */
    public C16401l8 f48345a;

    /* renamed from: b */
    public C16476o8 f48346b;

    public C16501p8() {
        m55230a();
    }

    /* renamed from: b */
    public static C16501p8[] m55229b() {
        if (f48344c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48344c == null) {
                        f48344c = new C16501p8[0];
                    }
                } finally {
                }
            }
        }
        return f48344c;
    }

    /* renamed from: a */
    public final C16501p8 m55230a() {
        this.f48345a = null;
        this.f48346b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C16401l8 c16401l8 = this.f48345a;
        if (c16401l8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c16401l8);
        }
        C16476o8 c16476o8 = this.f48346b;
        return c16476o8 != null ? CodedOutputByteBufferNano.computeMessageSize(2, c16476o8) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C16401l8 c16401l8 = this.f48345a;
        if (c16401l8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c16401l8);
        }
        C16476o8 c16476o8 = this.f48346b;
        if (c16476o8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c16476o8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16501p8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                if (this.f48345a == null) {
                    this.f48345a = new C16401l8();
                }
                codedInputByteBufferNano.readMessage(this.f48345a);
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                if (this.f48346b == null) {
                    this.f48346b = new C16476o8();
                }
                codedInputByteBufferNano.readMessage(this.f48346b);
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16501p8 m55228b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16501p8().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16501p8 m55227a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16501p8) MessageNano.mergeFrom(new C16501p8(), bArr);
    }
}
