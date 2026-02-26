package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.b8 */
/* loaded from: classes6.dex */
public final class C16151b8 extends MessageNano {

    /* renamed from: b */
    public static volatile C16151b8[] f47382b;

    /* renamed from: a */
    public C16176c8 f47383a;

    public C16151b8() {
        m54618a();
    }

    /* renamed from: b */
    public static C16151b8[] m54617b() {
        if (f47382b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47382b == null) {
                        f47382b = new C16151b8[0];
                    }
                } finally {
                }
            }
        }
        return f47382b;
    }

    /* renamed from: a */
    public final C16151b8 m54618a() {
        this.f47383a = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C16176c8 c16176c8 = this.f47383a;
        return c16176c8 != null ? CodedOutputByteBufferNano.computeMessageSize(1, c16176c8) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C16176c8 c16176c8 = this.f47383a;
        if (c16176c8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c16176c8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16151b8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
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
                if (this.f47383a == null) {
                    this.f47383a = new C16176c8();
                }
                codedInputByteBufferNano.readMessage(this.f47383a);
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16151b8 m54616b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16151b8().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16151b8 m54615a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16151b8) MessageNano.mergeFrom(new C16151b8(), bArr);
    }
}
