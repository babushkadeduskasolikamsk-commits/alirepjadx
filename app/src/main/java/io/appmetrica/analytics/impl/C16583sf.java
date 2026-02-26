package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.sf */
/* loaded from: classes6.dex */
public final class C16583sf extends MessageNano {

    /* renamed from: e */
    public static final int f48573e = 0;

    /* renamed from: f */
    public static final int f48574f = 1;

    /* renamed from: g */
    public static final int f48575g = 2;

    /* renamed from: h */
    public static volatile C16583sf[] f48576h;

    /* renamed from: a */
    public byte[] f48577a;

    /* renamed from: b */
    public long f48578b;

    /* renamed from: c */
    public long f48579c;

    /* renamed from: d */
    public int f48580d;

    public C16583sf() {
        m55396a();
    }

    /* renamed from: b */
    public static C16583sf[] m55395b() {
        if (f48576h == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48576h == null) {
                        f48576h = new C16583sf[0];
                    }
                } finally {
                }
            }
        }
        return f48576h;
    }

    /* renamed from: a */
    public final C16583sf m55396a() {
        this.f48577a = WireFormatNano.EMPTY_BYTES;
        this.f48578b = 0L;
        this.f48579c = 0L;
        this.f48580d = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeBytesSize = CodedOutputByteBufferNano.computeBytesSize(1, this.f48577a) + super.computeSerializedSize();
        long j11 = this.f48578b;
        if (j11 != 0) {
            iComputeBytesSize += CodedOutputByteBufferNano.computeUInt64Size(2, j11);
        }
        long j12 = this.f48579c;
        if (j12 != 0) {
            iComputeBytesSize += CodedOutputByteBufferNano.computeUInt64Size(3, j12);
        }
        int i11 = this.f48580d;
        return i11 != 0 ? CodedOutputByteBufferNano.computeInt32Size(4, i11) + iComputeBytesSize : iComputeBytesSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeBytes(1, this.f48577a);
        long j11 = this.f48578b;
        if (j11 != 0) {
            codedOutputByteBufferNano.writeUInt64(2, j11);
        }
        long j12 = this.f48579c;
        if (j12 != 0) {
            codedOutputByteBufferNano.writeUInt64(3, j12);
        }
        int i11 = this.f48580d;
        if (i11 != 0) {
            codedOutputByteBufferNano.writeInt32(4, i11);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16583sf mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f48577a = codedInputByteBufferNano.readBytes();
            } else if (tag == 16) {
                this.f48578b = codedInputByteBufferNano.readUInt64();
            } else if (tag == 24) {
                this.f48579c = codedInputByteBufferNano.readUInt64();
            } else if (tag != 32) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2) {
                    this.f48580d = int32;
                }
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16583sf m55394b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16583sf().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16583sf m55393a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16583sf) MessageNano.mergeFrom(new C16583sf(), bArr);
    }
}
