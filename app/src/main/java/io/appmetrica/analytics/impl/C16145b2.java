package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.b2 */
/* loaded from: classes6.dex */
public final class C16145b2 extends MessageNano {

    /* renamed from: c */
    public static final int f47349c = 0;

    /* renamed from: d */
    public static final int f47350d = 1;

    /* renamed from: e */
    public static final int f47351e = 2;

    /* renamed from: f */
    public static final int f47352f = 3;

    /* renamed from: g */
    public static final int f47353g = 4;

    /* renamed from: h */
    public static final int f47354h = 5;

    /* renamed from: i */
    public static final int f47355i = -1;

    /* renamed from: j */
    public static final int f47356j = 0;

    /* renamed from: k */
    public static final int f47357k = 1;

    /* renamed from: l */
    public static volatile C16145b2[] f47358l;

    /* renamed from: a */
    public int f47359a;

    /* renamed from: b */
    public int f47360b;

    public C16145b2() {
        m54608a();
    }

    /* renamed from: b */
    public static C16145b2[] m54607b() {
        if (f47358l == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47358l == null) {
                        f47358l = new C16145b2[0];
                    }
                } finally {
                }
            }
        }
        return f47358l;
    }

    /* renamed from: a */
    public final C16145b2 m54608a() {
        this.f47359a = 0;
        this.f47360b = -1;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        return CodedOutputByteBufferNano.computeInt32Size(3, this.f47360b) + CodedOutputByteBufferNano.computeInt32Size(2, this.f47359a) + super.computeSerializedSize();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeInt32(2, this.f47359a);
        codedOutputByteBufferNano.writeInt32(3, this.f47360b);
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16145b2 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 16) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2 || int32 == 3 || int32 == 4 || int32 == 5) {
                    this.f47359a = int32;
                }
            } else if (tag != 24) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int int322 = codedInputByteBufferNano.readInt32();
                if (int322 == -1 || int322 == 0 || int322 == 1) {
                    this.f47360b = int322;
                }
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16145b2 m54606b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16145b2().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16145b2 m54605a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16145b2) MessageNano.mergeFrom(new C16145b2(), bArr);
    }
}
