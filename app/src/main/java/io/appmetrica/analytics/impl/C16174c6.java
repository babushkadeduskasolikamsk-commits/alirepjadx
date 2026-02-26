package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.c6 */
/* loaded from: classes6.dex */
public final class C16174c6 extends MessageNano {

    /* renamed from: c */
    public static volatile C16174c6[] f47414c;

    /* renamed from: a */
    public int f47415a;

    /* renamed from: b */
    public String f47416b;

    public C16174c6() {
        m54659a();
    }

    /* renamed from: b */
    public static C16174c6[] m54658b() {
        if (f47414c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47414c == null) {
                        f47414c = new C16174c6[0];
                    }
                } finally {
                }
            }
        }
        return f47414c;
    }

    /* renamed from: a */
    public final C16174c6 m54659a() {
        this.f47415a = 0;
        this.f47416b = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i11 = this.f47415a;
        if (i11 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i11);
        }
        return !this.f47416b.equals("") ? CodedOutputByteBufferNano.computeStringSize(2, this.f47416b) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i11 = this.f47415a;
        if (i11 != 0) {
            codedOutputByteBufferNano.writeInt32(1, i11);
        }
        if (!this.f47416b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f47416b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16174c6 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 8) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 3) {
                    this.f47415a = int32;
                }
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f47416b = codedInputByteBufferNano.readString();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16174c6 m54657b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16174c6().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16174c6 m54656a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16174c6) MessageNano.mergeFrom(new C16174c6(), bArr);
    }
}
