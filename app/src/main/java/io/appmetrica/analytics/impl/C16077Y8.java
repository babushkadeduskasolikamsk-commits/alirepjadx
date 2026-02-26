package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.Y8 */
/* loaded from: classes6.dex */
public final class C16077Y8 extends MessageNano {

    /* renamed from: c */
    public static volatile C16077Y8[] f47133c;

    /* renamed from: a */
    public String f47134a;

    /* renamed from: b */
    public long f47135b;

    public C16077Y8() {
        m54492a();
    }

    /* renamed from: b */
    public static C16077Y8[] m54491b() {
        if (f47133c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47133c == null) {
                        f47133c = new C16077Y8[0];
                    }
                } finally {
                }
            }
        }
        return f47133c;
    }

    /* renamed from: a */
    public final C16077Y8 m54492a() {
        this.f47134a = "";
        this.f47135b = 0L;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        return CodedOutputByteBufferNano.computeUInt64Size(2, this.f47135b) + CodedOutputByteBufferNano.computeStringSize(1, this.f47134a) + super.computeSerializedSize();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeString(1, this.f47134a);
        codedOutputByteBufferNano.writeUInt64(2, this.f47135b);
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16077Y8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f47134a = codedInputByteBufferNano.readString();
            } else if (tag != 16) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f47135b = codedInputByteBufferNano.readUInt64();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16077Y8 m54490b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16077Y8().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16077Y8 m54489a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16077Y8) MessageNano.mergeFrom(new C16077Y8(), bArr);
    }
}
