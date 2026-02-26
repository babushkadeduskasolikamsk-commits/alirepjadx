package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.W8 */
/* loaded from: classes6.dex */
public final class C16029W8 extends MessageNano {

    /* renamed from: c */
    public static volatile C16029W8[] f47012c;

    /* renamed from: a */
    public String f47013a;

    /* renamed from: b */
    public String f47014b;

    public C16029W8() {
        m54380a();
    }

    /* renamed from: b */
    public static C16029W8[] m54379b() {
        if (f47012c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47012c == null) {
                        f47012c = new C16029W8[0];
                    }
                } finally {
                }
            }
        }
        return f47012c;
    }

    /* renamed from: a */
    public final C16029W8 m54380a() {
        this.f47013a = "";
        this.f47014b = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        return CodedOutputByteBufferNano.computeStringSize(2, this.f47014b) + CodedOutputByteBufferNano.computeStringSize(1, this.f47013a) + super.computeSerializedSize();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeString(1, this.f47013a);
        codedOutputByteBufferNano.writeString(2, this.f47014b);
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16029W8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f47013a = codedInputByteBufferNano.readString();
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f47014b = codedInputByteBufferNano.readString();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16029W8 m54378b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16029W8().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16029W8 m54377a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16029W8) MessageNano.mergeFrom(new C16029W8(), bArr);
    }
}
