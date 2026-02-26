package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.gi */
/* loaded from: classes6.dex */
public final class C16286gi extends MessageNano {

    /* renamed from: c */
    public static final int f47767c = 0;

    /* renamed from: d */
    public static final int f47768d = 1;

    /* renamed from: e */
    public static final int f47769e = 2;

    /* renamed from: f */
    public static final int f47770f = 3;

    /* renamed from: g */
    public static final int f47771g = 4;

    /* renamed from: h */
    public static volatile C16286gi[] f47772h;

    /* renamed from: a */
    public int f47773a;

    /* renamed from: b */
    public int f47774b;

    public C16286gi() {
        m54893a();
    }

    /* renamed from: b */
    public static C16286gi[] m54892b() {
        if (f47772h == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47772h == null) {
                        f47772h = new C16286gi[0];
                    }
                } finally {
                }
            }
        }
        return f47772h;
    }

    /* renamed from: a */
    public final C16286gi m54893a() {
        this.f47773a = 0;
        this.f47774b = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i11 = this.f47773a;
        if (i11 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(1, i11);
        }
        int i12 = this.f47774b;
        return i12 != 0 ? CodedOutputByteBufferNano.computeInt32Size(2, i12) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i11 = this.f47773a;
        if (i11 != 0) {
            codedOutputByteBufferNano.writeUInt32(1, i11);
        }
        int i12 = this.f47774b;
        if (i12 != 0) {
            codedOutputByteBufferNano.writeInt32(2, i12);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16286gi mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 8) {
                this.f47773a = codedInputByteBufferNano.readUInt32();
            } else if (tag != 16) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2 || int32 == 3 || int32 == 4) {
                    this.f47774b = int32;
                }
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16286gi m54891b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16286gi().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16286gi m54890a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16286gi) MessageNano.mergeFrom(new C16286gi(), bArr);
    }
}
