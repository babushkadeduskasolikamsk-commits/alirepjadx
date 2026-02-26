package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.c2 */
/* loaded from: classes6.dex */
public final class C16170c2 extends MessageNano {

    /* renamed from: c */
    public static volatile C16170c2[] f47408c;

    /* renamed from: a */
    public String f47409a;

    /* renamed from: b */
    public boolean f47410b;

    public C16170c2() {
        m54649a();
    }

    /* renamed from: b */
    public static C16170c2[] m54648b() {
        if (f47408c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47408c == null) {
                        f47408c = new C16170c2[0];
                    }
                } finally {
                }
            }
        }
        return f47408c;
    }

    /* renamed from: a */
    public final C16170c2 m54649a() {
        this.f47409a = "";
        this.f47410b = false;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        return CodedOutputByteBufferNano.computeBoolSize(2, this.f47410b) + CodedOutputByteBufferNano.computeStringSize(1, this.f47409a) + super.computeSerializedSize();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeString(1, this.f47409a);
        codedOutputByteBufferNano.writeBool(2, this.f47410b);
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16170c2 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f47409a = codedInputByteBufferNano.readString();
            } else if (tag != 16) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f47410b = codedInputByteBufferNano.readBool();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16170c2 m54647b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16170c2().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16170c2 m54646a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16170c2) MessageNano.mergeFrom(new C16170c2(), bArr);
    }
}
