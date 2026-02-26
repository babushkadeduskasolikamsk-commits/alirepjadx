package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.f9 */
/* loaded from: classes6.dex */
public final class C16252f9 extends MessageNano {

    /* renamed from: e */
    public static volatile C16252f9[] f47666e;

    /* renamed from: a */
    public int f47667a;

    /* renamed from: b */
    public int f47668b;

    /* renamed from: c */
    public String f47669c;

    /* renamed from: d */
    public boolean f47670d;

    public C16252f9() {
        m54808a();
    }

    /* renamed from: b */
    public static C16252f9[] m54807b() {
        if (f47666e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47666e == null) {
                        f47666e = new C16252f9[0];
                    }
                } finally {
                }
            }
        }
        return f47666e;
    }

    /* renamed from: a */
    public final C16252f9 m54808a() {
        this.f47667a = 0;
        this.f47668b = 0;
        this.f47669c = "";
        this.f47670d = false;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i11 = this.f47667a;
        if (i11 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(1, i11);
        }
        int i12 = this.f47668b;
        if (i12 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(2, i12);
        }
        if (!this.f47669c.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.f47669c);
        }
        boolean z11 = this.f47670d;
        return z11 ? CodedOutputByteBufferNano.computeBoolSize(4, z11) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i11 = this.f47667a;
        if (i11 != 0) {
            codedOutputByteBufferNano.writeUInt32(1, i11);
        }
        int i12 = this.f47668b;
        if (i12 != 0) {
            codedOutputByteBufferNano.writeUInt32(2, i12);
        }
        if (!this.f47669c.equals("")) {
            codedOutputByteBufferNano.writeString(3, this.f47669c);
        }
        boolean z11 = this.f47670d;
        if (z11) {
            codedOutputByteBufferNano.writeBool(4, z11);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16252f9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 8) {
                this.f47667a = codedInputByteBufferNano.readUInt32();
            } else if (tag == 16) {
                this.f47668b = codedInputByteBufferNano.readUInt32();
            } else if (tag == 26) {
                this.f47669c = codedInputByteBufferNano.readString();
            } else if (tag != 32) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f47670d = codedInputByteBufferNano.readBool();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16252f9 m54806b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16252f9().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16252f9 m54805a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16252f9) MessageNano.mergeFrom(new C16252f9(), bArr);
    }
}
