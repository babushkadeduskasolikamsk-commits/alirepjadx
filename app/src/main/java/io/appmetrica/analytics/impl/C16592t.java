package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.t */
/* loaded from: classes6.dex */
public final class C16592t extends MessageNano {

    /* renamed from: c */
    public static volatile C16592t[] f48593c;

    /* renamed from: a */
    public long f48594a;

    /* renamed from: b */
    public int f48595b;

    public C16592t() {
        m55409a();
    }

    /* renamed from: b */
    public static C16592t[] m55408b() {
        if (f48593c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48593c == null) {
                        f48593c = new C16592t[0];
                    }
                } finally {
                }
            }
        }
        return f48593c;
    }

    /* renamed from: a */
    public final C16592t m55409a() {
        this.f48594a = 0L;
        this.f48595b = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        long j11 = this.f48594a;
        if (j11 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(1, j11);
        }
        int i11 = this.f48595b;
        return i11 != 0 ? CodedOutputByteBufferNano.computeInt32Size(2, i11) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        long j11 = this.f48594a;
        if (j11 != 0) {
            codedOutputByteBufferNano.writeInt64(1, j11);
        }
        int i11 = this.f48595b;
        if (i11 != 0) {
            codedOutputByteBufferNano.writeInt32(2, i11);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16592t mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 8) {
                this.f48594a = codedInputByteBufferNano.readInt64();
            } else if (tag != 16) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f48595b = codedInputByteBufferNano.readInt32();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16592t m55407b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16592t().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16592t m55406a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16592t) MessageNano.mergeFrom(new C16592t(), bArr);
    }
}
