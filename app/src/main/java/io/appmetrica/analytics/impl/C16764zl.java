package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.zl */
/* loaded from: classes6.dex */
public final class C16764zl extends MessageNano {

    /* renamed from: c */
    public static volatile C16764zl[] f48936c;

    /* renamed from: a */
    public int f48937a;

    /* renamed from: b */
    public int f48938b;

    public C16764zl() {
        m55619a();
    }

    /* renamed from: b */
    public static C16764zl[] m55618b() {
        if (f48936c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48936c == null) {
                        f48936c = new C16764zl[0];
                    }
                } finally {
                }
            }
        }
        return f48936c;
    }

    /* renamed from: a */
    public final C16764zl m55619a() {
        this.f48937a = 86400;
        this.f48938b = 86400;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i11 = this.f48937a;
        if (i11 != 86400) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i11);
        }
        int i12 = this.f48938b;
        return i12 != 86400 ? CodedOutputByteBufferNano.computeInt32Size(2, i12) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i11 = this.f48937a;
        if (i11 != 86400) {
            codedOutputByteBufferNano.writeInt32(1, i11);
        }
        int i12 = this.f48938b;
        if (i12 != 86400) {
            codedOutputByteBufferNano.writeInt32(2, i12);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16764zl mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 8) {
                this.f48937a = codedInputByteBufferNano.readInt32();
            } else if (tag != 16) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f48938b = codedInputByteBufferNano.readInt32();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16764zl m55617b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16764zl().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16764zl m55616a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16764zl) MessageNano.mergeFrom(new C16764zl(), bArr);
    }
}
