package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.Nf */
/* loaded from: classes6.dex */
public final class C15821Nf extends MessageNano {

    /* renamed from: e */
    public static final int f46591e = 0;

    /* renamed from: f */
    public static final int f46592f = 1;

    /* renamed from: g */
    public static final int f46593g = 2;

    /* renamed from: h */
    public static volatile C15821Nf[] f46594h;

    /* renamed from: a */
    public String f46595a;

    /* renamed from: b */
    public long f46596b;

    /* renamed from: c */
    public long f46597c;

    /* renamed from: d */
    public int f46598d;

    public C15821Nf() {
        m54106a();
    }

    /* renamed from: b */
    public static C15821Nf[] m54105b() {
        if (f46594h == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f46594h == null) {
                        f46594h = new C15821Nf[0];
                    }
                } finally {
                }
            }
        }
        return f46594h;
    }

    /* renamed from: a */
    public final C15821Nf m54106a() {
        this.f46595a = "";
        this.f46596b = 0L;
        this.f46597c = 0L;
        this.f46598d = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.f46595a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f46595a);
        }
        long j11 = this.f46596b;
        if (j11 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt64Size(2, j11);
        }
        long j12 = this.f46597c;
        if (j12 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt64Size(3, j12);
        }
        int i11 = this.f46598d;
        return i11 != 0 ? CodedOutputByteBufferNano.computeInt32Size(4, i11) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f46595a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f46595a);
        }
        long j11 = this.f46596b;
        if (j11 != 0) {
            codedOutputByteBufferNano.writeUInt64(2, j11);
        }
        long j12 = this.f46597c;
        if (j12 != 0) {
            codedOutputByteBufferNano.writeUInt64(3, j12);
        }
        int i11 = this.f46598d;
        if (i11 != 0) {
            codedOutputByteBufferNano.writeInt32(4, i11);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15821Nf mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f46595a = codedInputByteBufferNano.readString();
            } else if (tag == 16) {
                this.f46596b = codedInputByteBufferNano.readUInt64();
            } else if (tag == 24) {
                this.f46597c = codedInputByteBufferNano.readUInt64();
            } else if (tag != 32) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2) {
                    this.f46598d = int32;
                }
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C15821Nf m54104b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C15821Nf().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C15821Nf m54103a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C15821Nf) MessageNano.mergeFrom(new C15821Nf(), bArr);
    }
}
