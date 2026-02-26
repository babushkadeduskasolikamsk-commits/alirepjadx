package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.a6 */
/* loaded from: classes6.dex */
public final class C16123a6 extends MessageNano {

    /* renamed from: b */
    public static volatile C16123a6[] f47283b;

    /* renamed from: a */
    public String f47284a;

    public C16123a6() {
        m54551a();
    }

    /* renamed from: b */
    public static C16123a6[] m54550b() {
        if (f47283b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47283b == null) {
                        f47283b = new C16123a6[0];
                    }
                } finally {
                }
            }
        }
        return f47283b;
    }

    /* renamed from: a */
    public final C16123a6 m54551a() {
        this.f47284a = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        return CodedOutputByteBufferNano.computeStringSize(1, this.f47284a) + super.computeSerializedSize();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeString(1, this.f47284a);
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16123a6 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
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
                this.f47284a = codedInputByteBufferNano.readString();
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C16123a6 m54548a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16123a6) MessageNano.mergeFrom(new C16123a6(), bArr);
    }

    /* renamed from: b */
    public static C16123a6 m54549b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16123a6().mergeFrom(codedInputByteBufferNano);
    }
}
