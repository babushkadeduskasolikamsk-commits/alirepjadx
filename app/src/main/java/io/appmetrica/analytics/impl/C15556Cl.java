package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.Cl */
/* loaded from: classes6.dex */
public final class C15556Cl extends MessageNano {

    /* renamed from: b */
    public static volatile C15556Cl[] f45972b;

    /* renamed from: a */
    public long f45973a;

    public C15556Cl() {
        m53720a();
    }

    /* renamed from: b */
    public static C15556Cl[] m53719b() {
        if (f45972b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f45972b == null) {
                        f45972b = new C15556Cl[0];
                    }
                } finally {
                }
            }
        }
        return f45972b;
    }

    /* renamed from: a */
    public final C15556Cl m53720a() {
        this.f45973a = 864000000L;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        long j11 = this.f45973a;
        return j11 != 864000000 ? CodedOutputByteBufferNano.computeInt64Size(1, j11) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        long j11 = this.f45973a;
        if (j11 != 864000000) {
            codedOutputByteBufferNano.writeInt64(1, j11);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15556Cl mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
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
                this.f45973a = codedInputByteBufferNano.readInt64();
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C15556Cl m53717a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C15556Cl) MessageNano.mergeFrom(new C15556Cl(), bArr);
    }

    /* renamed from: b */
    public static C15556Cl m53718b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C15556Cl().mergeFrom(codedInputByteBufferNano);
    }
}
