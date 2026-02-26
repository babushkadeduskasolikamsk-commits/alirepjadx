package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.V3 */
/* loaded from: classes6.dex */
public final class C16000V3 extends MessageNano {

    /* renamed from: c */
    public static volatile C16000V3[] f46954c;

    /* renamed from: a */
    public String f46955a;

    /* renamed from: b */
    public String f46956b;

    public C16000V3() {
        m54336a();
    }

    /* renamed from: b */
    public static C16000V3[] m54335b() {
        if (f46954c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f46954c == null) {
                        f46954c = new C16000V3[0];
                    }
                } finally {
                }
            }
        }
        return f46954c;
    }

    /* renamed from: a */
    public final C16000V3 m54336a() {
        this.f46955a = "";
        this.f46956b = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.f46955a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f46955a);
        }
        return !this.f46956b.equals("") ? CodedOutputByteBufferNano.computeStringSize(2, this.f46956b) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f46955a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f46955a);
        }
        if (!this.f46956b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f46956b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16000V3 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f46955a = codedInputByteBufferNano.readString();
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f46956b = codedInputByteBufferNano.readString();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16000V3 m54334b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16000V3().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16000V3 m54333a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16000V3) MessageNano.mergeFrom(new C16000V3(), bArr);
    }
}
