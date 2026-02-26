package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.fi */
/* loaded from: classes6.dex */
public final class C16261fi extends MessageNano {

    /* renamed from: e */
    public static volatile C16261fi[] f47676e;

    /* renamed from: a */
    public long f47677a;

    /* renamed from: b */
    public C16286gi f47678b;

    /* renamed from: c */
    public int f47679c;

    /* renamed from: d */
    public byte[] f47680d;

    public C16261fi() {
        m54816a();
    }

    /* renamed from: b */
    public static C16261fi[] m54815b() {
        if (f47676e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47676e == null) {
                        f47676e = new C16261fi[0];
                    }
                } finally {
                }
            }
        }
        return f47676e;
    }

    /* renamed from: a */
    public final C16261fi m54816a() {
        this.f47677a = 0L;
        this.f47678b = null;
        this.f47679c = 0;
        this.f47680d = WireFormatNano.EMPTY_BYTES;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        long j11 = this.f47677a;
        if (j11 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(1, j11);
        }
        C16286gi c16286gi = this.f47678b;
        if (c16286gi != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c16286gi);
        }
        int i11 = this.f47679c;
        if (i11 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(3, i11);
        }
        return !Arrays.equals(this.f47680d, WireFormatNano.EMPTY_BYTES) ? CodedOutputByteBufferNano.computeBytesSize(4, this.f47680d) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        long j11 = this.f47677a;
        if (j11 != 0) {
            codedOutputByteBufferNano.writeInt64(1, j11);
        }
        C16286gi c16286gi = this.f47678b;
        if (c16286gi != null) {
            codedOutputByteBufferNano.writeMessage(2, c16286gi);
        }
        int i11 = this.f47679c;
        if (i11 != 0) {
            codedOutputByteBufferNano.writeUInt32(3, i11);
        }
        if (!Arrays.equals(this.f47680d, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(4, this.f47680d);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16261fi mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 8) {
                this.f47677a = codedInputByteBufferNano.readInt64();
            } else if (tag == 18) {
                if (this.f47678b == null) {
                    this.f47678b = new C16286gi();
                }
                codedInputByteBufferNano.readMessage(this.f47678b);
            } else if (tag == 24) {
                this.f47679c = codedInputByteBufferNano.readUInt32();
            } else if (tag != 34) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f47680d = codedInputByteBufferNano.readBytes();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16261fi m54814b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16261fi().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16261fi m54813a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16261fi) MessageNano.mergeFrom(new C16261fi(), bArr);
    }
}
