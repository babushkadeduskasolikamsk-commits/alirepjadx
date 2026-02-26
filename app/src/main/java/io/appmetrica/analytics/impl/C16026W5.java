package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.W5 */
/* loaded from: classes6.dex */
public final class C16026W5 extends MessageNano {

    /* renamed from: d */
    public static volatile C16026W5[] f47000d;

    /* renamed from: a */
    public C16002V5 f47001a;

    /* renamed from: b */
    public String f47002b;

    /* renamed from: c */
    public int f47003c;

    public C16026W5() {
        m54374a();
    }

    /* renamed from: b */
    public static C16026W5[] m54373b() {
        if (f47000d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47000d == null) {
                        f47000d = new C16026W5[0];
                    }
                } finally {
                }
            }
        }
        return f47000d;
    }

    /* renamed from: a */
    public final C16026W5 m54374a() {
        this.f47001a = null;
        this.f47002b = "";
        this.f47003c = -1;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C16002V5 c16002v5 = this.f47001a;
        if (c16002v5 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c16002v5);
        }
        if (!this.f47002b.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.f47002b);
        }
        int i11 = this.f47003c;
        return i11 != -1 ? CodedOutputByteBufferNano.computeInt32Size(3, i11) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C16002V5 c16002v5 = this.f47001a;
        if (c16002v5 != null) {
            codedOutputByteBufferNano.writeMessage(1, c16002v5);
        }
        if (!this.f47002b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f47002b);
        }
        int i11 = this.f47003c;
        if (i11 != -1) {
            codedOutputByteBufferNano.writeInt32(3, i11);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16026W5 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                if (this.f47001a == null) {
                    this.f47001a = new C16002V5();
                }
                codedInputByteBufferNano.readMessage(this.f47001a);
            } else if (tag == 18) {
                this.f47002b = codedInputByteBufferNano.readString();
            } else if (tag != 24) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == -1 || int32 == 0 || int32 == 1) {
                    this.f47003c = int32;
                }
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16026W5 m54372b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16026W5().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16026W5 m54371a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16026W5) MessageNano.mergeFrom(new C16026W5(), bArr);
    }
}
