package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.Hl */
/* loaded from: classes6.dex */
public final class C15681Hl extends MessageNano {

    /* renamed from: b */
    public static volatile C15681Hl[] f46222b;

    /* renamed from: a */
    public long f46223a;

    public C15681Hl() {
        m53872a();
    }

    /* renamed from: b */
    public static C15681Hl[] m53871b() {
        if (f46222b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f46222b == null) {
                        f46222b = new C15681Hl[0];
                    }
                } finally {
                }
            }
        }
        return f46222b;
    }

    /* renamed from: a */
    public final C15681Hl m53872a() {
        this.f46223a = 18000000L;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        return CodedOutputByteBufferNano.computeInt64Size(1, this.f46223a) + super.computeSerializedSize();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeInt64(1, this.f46223a);
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15681Hl mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag != 8) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f46223a = codedInputByteBufferNano.readInt64();
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C15681Hl m53869a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C15681Hl) MessageNano.mergeFrom(new C15681Hl(), bArr);
    }

    /* renamed from: b */
    public static C15681Hl m53870b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C15681Hl().mergeFrom(codedInputByteBufferNano);
    }
}
