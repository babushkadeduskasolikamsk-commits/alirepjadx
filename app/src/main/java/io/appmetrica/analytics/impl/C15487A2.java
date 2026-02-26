package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.A2 */
/* loaded from: classes6.dex */
public final class C15487A2 extends MessageNano {

    /* renamed from: f */
    public static volatile C15487A2[] f45857f;

    /* renamed from: a */
    public int f45858a;

    /* renamed from: b */
    public String f45859b;

    /* renamed from: c */
    public String f45860c;

    /* renamed from: d */
    public long f45861d;

    /* renamed from: e */
    public long f45862e;

    public C15487A2() {
        m53619a();
    }

    /* renamed from: b */
    public static C15487A2[] m53618b() {
        if (f45857f == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f45857f == null) {
                        f45857f = new C15487A2[0];
                    }
                } finally {
                }
            }
        }
        return f45857f;
    }

    /* renamed from: a */
    public final C15487A2 m53619a() {
        this.f45858a = 1;
        this.f45859b = "";
        this.f45860c = "";
        this.f45861d = 0L;
        this.f45862e = 0L;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        return CodedOutputByteBufferNano.computeUInt64Size(5, this.f45862e) + CodedOutputByteBufferNano.computeUInt64Size(4, this.f45861d) + CodedOutputByteBufferNano.computeStringSize(3, this.f45860c) + CodedOutputByteBufferNano.computeStringSize(2, this.f45859b) + CodedOutputByteBufferNano.computeInt32Size(1, this.f45858a) + super.computeSerializedSize();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeInt32(1, this.f45858a);
        codedOutputByteBufferNano.writeString(2, this.f45859b);
        codedOutputByteBufferNano.writeString(3, this.f45860c);
        codedOutputByteBufferNano.writeUInt64(4, this.f45861d);
        codedOutputByteBufferNano.writeUInt64(5, this.f45862e);
        super.writeTo(codedOutputByteBufferNano);
    }

    /* renamed from: b */
    public static C15487A2 m53617b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C15487A2().mergeFrom(codedInputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15487A2 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 8) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 1 || int32 == 2 || int32 == 3) {
                    this.f45858a = int32;
                }
            } else if (tag == 18) {
                this.f45859b = codedInputByteBufferNano.readString();
            } else if (tag == 26) {
                this.f45860c = codedInputByteBufferNano.readString();
            } else if (tag == 32) {
                this.f45861d = codedInputByteBufferNano.readUInt64();
            } else if (tag != 40) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f45862e = codedInputByteBufferNano.readUInt64();
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C15487A2 m53616a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C15487A2) MessageNano.mergeFrom(new C15487A2(), bArr);
    }
}
