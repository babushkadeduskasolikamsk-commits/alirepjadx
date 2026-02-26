package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.X8 */
/* loaded from: classes6.dex */
public final class C16053X8 extends MessageNano {

    /* renamed from: j */
    public static final int f47065j = 0;

    /* renamed from: k */
    public static final int f47066k = 1;

    /* renamed from: l */
    public static final int f47067l = 2;

    /* renamed from: m */
    public static volatile C16053X8[] f47068m;

    /* renamed from: a */
    public double f47069a;

    /* renamed from: b */
    public double f47070b;

    /* renamed from: c */
    public long f47071c;

    /* renamed from: d */
    public int f47072d;

    /* renamed from: e */
    public int f47073e;

    /* renamed from: f */
    public int f47074f;

    /* renamed from: g */
    public int f47075g;

    /* renamed from: h */
    public int f47076h;

    /* renamed from: i */
    public String f47077i;

    public C16053X8() {
        m54423a();
    }

    /* renamed from: b */
    public static C16053X8[] m54422b() {
        if (f47068m == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47068m == null) {
                        f47068m = new C16053X8[0];
                    }
                } finally {
                }
            }
        }
        return f47068m;
    }

    /* renamed from: a */
    public final C16053X8 m54423a() {
        this.f47069a = 0.0d;
        this.f47070b = 0.0d;
        this.f47071c = 0L;
        this.f47072d = 0;
        this.f47073e = 0;
        this.f47074f = 0;
        this.f47075g = 0;
        this.f47076h = 0;
        this.f47077i = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeDoubleSize = CodedOutputByteBufferNano.computeDoubleSize(2, this.f47070b) + CodedOutputByteBufferNano.computeDoubleSize(1, this.f47069a) + super.computeSerializedSize();
        long j11 = this.f47071c;
        if (j11 != 0) {
            iComputeDoubleSize += CodedOutputByteBufferNano.computeUInt64Size(3, j11);
        }
        int i11 = this.f47072d;
        if (i11 != 0) {
            iComputeDoubleSize += CodedOutputByteBufferNano.computeUInt32Size(4, i11);
        }
        int i12 = this.f47073e;
        if (i12 != 0) {
            iComputeDoubleSize += CodedOutputByteBufferNano.computeUInt32Size(5, i12);
        }
        int i13 = this.f47074f;
        if (i13 != 0) {
            iComputeDoubleSize += CodedOutputByteBufferNano.computeUInt32Size(6, i13);
        }
        int i14 = this.f47075g;
        if (i14 != 0) {
            iComputeDoubleSize += CodedOutputByteBufferNano.computeInt32Size(7, i14);
        }
        int i15 = this.f47076h;
        if (i15 != 0) {
            iComputeDoubleSize += CodedOutputByteBufferNano.computeInt32Size(8, i15);
        }
        return !this.f47077i.equals("") ? CodedOutputByteBufferNano.computeStringSize(9, this.f47077i) + iComputeDoubleSize : iComputeDoubleSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeDouble(1, this.f47069a);
        codedOutputByteBufferNano.writeDouble(2, this.f47070b);
        long j11 = this.f47071c;
        if (j11 != 0) {
            codedOutputByteBufferNano.writeUInt64(3, j11);
        }
        int i11 = this.f47072d;
        if (i11 != 0) {
            codedOutputByteBufferNano.writeUInt32(4, i11);
        }
        int i12 = this.f47073e;
        if (i12 != 0) {
            codedOutputByteBufferNano.writeUInt32(5, i12);
        }
        int i13 = this.f47074f;
        if (i13 != 0) {
            codedOutputByteBufferNano.writeUInt32(6, i13);
        }
        int i14 = this.f47075g;
        if (i14 != 0) {
            codedOutputByteBufferNano.writeInt32(7, i14);
        }
        int i15 = this.f47076h;
        if (i15 != 0) {
            codedOutputByteBufferNano.writeInt32(8, i15);
        }
        if (!this.f47077i.equals("")) {
            codedOutputByteBufferNano.writeString(9, this.f47077i);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    /* renamed from: b */
    public static C16053X8 m54421b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16053X8().mergeFrom(codedInputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16053X8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 9) {
                this.f47069a = codedInputByteBufferNano.readDouble();
            } else if (tag == 17) {
                this.f47070b = codedInputByteBufferNano.readDouble();
            } else if (tag == 24) {
                this.f47071c = codedInputByteBufferNano.readUInt64();
            } else if (tag == 32) {
                this.f47072d = codedInputByteBufferNano.readUInt32();
            } else if (tag == 40) {
                this.f47073e = codedInputByteBufferNano.readUInt32();
            } else if (tag == 48) {
                this.f47074f = codedInputByteBufferNano.readUInt32();
            } else if (tag == 56) {
                this.f47075g = codedInputByteBufferNano.readInt32();
            } else if (tag == 64) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2) {
                    this.f47076h = int32;
                }
            } else if (tag != 74) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f47077i = codedInputByteBufferNano.readString();
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C16053X8 m54420a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16053X8) MessageNano.mergeFrom(new C16053X8(), bArr);
    }
}
