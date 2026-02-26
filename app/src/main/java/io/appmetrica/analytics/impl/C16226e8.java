package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.e8 */
/* loaded from: classes6.dex */
public final class C16226e8 extends MessageNano {

    /* renamed from: c */
    public static volatile C16226e8[] f47583c;

    /* renamed from: a */
    public long f47584a;

    /* renamed from: b */
    public int f47585b;

    public C16226e8() {
        m54752a();
    }

    /* renamed from: b */
    public static C16226e8[] m54751b() {
        if (f47583c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47583c == null) {
                        f47583c = new C16226e8[0];
                    }
                } finally {
                }
            }
        }
        return f47583c;
    }

    /* renamed from: a */
    public final C16226e8 m54752a() {
        this.f47584a = 0L;
        this.f47585b = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        long j11 = this.f47584a;
        if (j11 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(1, j11);
        }
        int i11 = this.f47585b;
        return i11 != 0 ? CodedOutputByteBufferNano.computeInt32Size(2, i11) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        long j11 = this.f47584a;
        if (j11 != 0) {
            codedOutputByteBufferNano.writeInt64(1, j11);
        }
        int i11 = this.f47585b;
        if (i11 != 0) {
            codedOutputByteBufferNano.writeInt32(2, i11);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16226e8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 8) {
                this.f47584a = codedInputByteBufferNano.readInt64();
            } else if (tag != 16) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f47585b = codedInputByteBufferNano.readInt32();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16226e8 m54750b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16226e8().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16226e8 m54749a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16226e8) MessageNano.mergeFrom(new C16226e8(), bArr);
    }
}
