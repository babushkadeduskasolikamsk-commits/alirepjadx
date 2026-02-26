package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.b9 */
/* loaded from: classes6.dex */
public final class C16152b9 extends MessageNano {

    /* renamed from: c */
    public static volatile C16152b9[] f47384c;

    /* renamed from: a */
    public int f47385a;

    /* renamed from: b */
    public String f47386b;

    public C16152b9() {
        m54623a();
    }

    /* renamed from: b */
    public static C16152b9[] m54622b() {
        if (f47384c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47384c == null) {
                        f47384c = new C16152b9[0];
                    }
                } finally {
                }
            }
        }
        return f47384c;
    }

    /* renamed from: a */
    public final C16152b9 m54623a() {
        this.f47385a = 2;
        this.f47386b = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i11 = this.f47385a;
        if (i11 != 2) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, i11);
        }
        return !this.f47386b.equals("") ? CodedOutputByteBufferNano.computeStringSize(4, this.f47386b) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i11 = this.f47385a;
        if (i11 != 2) {
            codedOutputByteBufferNano.writeInt32(3, i11);
        }
        if (!this.f47386b.equals("")) {
            codedOutputByteBufferNano.writeString(4, this.f47386b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16152b9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag != 0) {
                if (tag == 24) {
                    int int32 = codedInputByteBufferNano.readInt32();
                    switch (int32) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                            this.f47385a = int32;
                            break;
                    }
                } else if (tag != 34) {
                    if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    }
                } else {
                    this.f47386b = codedInputByteBufferNano.readString();
                }
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16152b9 m54621b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16152b9().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16152b9 m54620a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16152b9) MessageNano.mergeFrom(new C16152b9(), bArr);
    }
}
