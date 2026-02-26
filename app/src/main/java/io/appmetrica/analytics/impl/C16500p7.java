package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.p7 */
/* loaded from: classes6.dex */
public final class C16500p7 extends MessageNano {

    /* renamed from: d */
    public static volatile C16500p7[] f48340d;

    /* renamed from: a */
    public long f48341a;

    /* renamed from: b */
    public long f48342b;

    /* renamed from: c */
    public int f48343c;

    public C16500p7() {
        m55225a();
    }

    /* renamed from: b */
    public static C16500p7[] m55224b() {
        if (f48340d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48340d == null) {
                        f48340d = new C16500p7[0];
                    }
                } finally {
                }
            }
        }
        return f48340d;
    }

    /* renamed from: a */
    public final C16500p7 m55225a() {
        this.f48341a = -1L;
        this.f48342b = -1L;
        this.f48343c = -1;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        long j11 = this.f48341a;
        if (j11 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(1, j11);
        }
        long j12 = this.f48342b;
        if (j12 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(2, j12);
        }
        int i11 = this.f48343c;
        return i11 != -1 ? CodedOutputByteBufferNano.computeInt32Size(3, i11) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        long j11 = this.f48341a;
        if (j11 != -1) {
            codedOutputByteBufferNano.writeInt64(1, j11);
        }
        long j12 = this.f48342b;
        if (j12 != -1) {
            codedOutputByteBufferNano.writeInt64(2, j12);
        }
        int i11 = this.f48343c;
        if (i11 != -1) {
            codedOutputByteBufferNano.writeInt32(3, i11);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16500p7 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 8) {
                this.f48341a = codedInputByteBufferNano.readInt64();
            } else if (tag == 16) {
                this.f48342b = codedInputByteBufferNano.readInt64();
            } else if (tag != 24) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == -1 || int32 == 0 || int32 == 1) {
                    this.f48343c = int32;
                }
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16500p7 m55223b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16500p7().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16500p7 m55222a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16500p7) MessageNano.mergeFrom(new C16500p7(), bArr);
    }
}
