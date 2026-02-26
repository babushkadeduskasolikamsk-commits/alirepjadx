package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.U3 */
/* loaded from: classes6.dex */
public final class C15976U3 extends MessageNano {

    /* renamed from: c */
    public static volatile C15976U3[] f46921c;

    /* renamed from: a */
    public C16024W3 f46922a;

    /* renamed from: b */
    public int f46923b;

    public C15976U3() {
        m54316a();
    }

    /* renamed from: b */
    public static C15976U3[] m54315b() {
        if (f46921c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f46921c == null) {
                        f46921c = new C15976U3[0];
                    }
                } finally {
                }
            }
        }
        return f46921c;
    }

    /* renamed from: a */
    public final C15976U3 m54316a() {
        this.f46922a = null;
        this.f46923b = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C16024W3 c16024w3 = this.f46922a;
        if (c16024w3 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c16024w3);
        }
        int i11 = this.f46923b;
        return i11 != 0 ? CodedOutputByteBufferNano.computeInt32Size(2, i11) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C16024W3 c16024w3 = this.f46922a;
        if (c16024w3 != null) {
            codedOutputByteBufferNano.writeMessage(1, c16024w3);
        }
        int i11 = this.f46923b;
        if (i11 != 0) {
            codedOutputByteBufferNano.writeInt32(2, i11);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15976U3 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                if (this.f46922a == null) {
                    this.f46922a = new C16024W3();
                }
                codedInputByteBufferNano.readMessage(this.f46922a);
            } else if (tag != 16) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2 || int32 == 3) {
                    this.f46923b = int32;
                }
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C15976U3 m54314b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C15976U3().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C15976U3 m54313a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C15976U3) MessageNano.mergeFrom(new C15976U3(), bArr);
    }
}
