package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.Al */
/* loaded from: classes6.dex */
public final class C15506Al extends MessageNano {

    /* renamed from: b */
    public static volatile C15506Al[] f45895b;

    /* renamed from: a */
    public long f45896a;

    public C15506Al() {
        m53652a();
    }

    /* renamed from: b */
    public static C15506Al[] m53651b() {
        if (f45895b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f45895b == null) {
                        f45895b = new C15506Al[0];
                    }
                } finally {
                }
            }
        }
        return f45895b;
    }

    /* renamed from: a */
    public final C15506Al m53652a() {
        this.f45896a = 10000L;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        long j11 = this.f45896a;
        return j11 != 10000 ? CodedOutputByteBufferNano.computeInt64Size(1, j11) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        long j11 = this.f45896a;
        if (j11 != 10000) {
            codedOutputByteBufferNano.writeInt64(1, j11);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15506Al mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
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
                this.f45896a = codedInputByteBufferNano.readInt64();
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C15506Al m53649a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C15506Al) MessageNano.mergeFrom(new C15506Al(), bArr);
    }

    /* renamed from: b */
    public static C15506Al m53650b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C15506Al().mergeFrom(codedInputByteBufferNano);
    }
}
