package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.d9 */
/* loaded from: classes6.dex */
public final class C16202d9 extends MessageNano {

    /* renamed from: d */
    public static final int f47521d = 0;

    /* renamed from: e */
    public static final int f47522e = 1;

    /* renamed from: f */
    public static final int f47523f = 2;

    /* renamed from: g */
    public static volatile C16202d9[] f47524g;

    /* renamed from: a */
    public C16277g9 f47525a;

    /* renamed from: b */
    public String f47526b;

    /* renamed from: c */
    public int f47527c;

    public C16202d9() {
        m54705a();
    }

    /* renamed from: b */
    public static C16202d9[] m54704b() {
        if (f47524g == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47524g == null) {
                        f47524g = new C16202d9[0];
                    }
                } finally {
                }
            }
        }
        return f47524g;
    }

    /* renamed from: a */
    public final C16202d9 m54705a() {
        this.f47525a = null;
        this.f47526b = "";
        this.f47527c = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C16277g9 c16277g9 = this.f47525a;
        if (c16277g9 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c16277g9);
        }
        int iComputeStringSize = CodedOutputByteBufferNano.computeStringSize(2, this.f47526b) + iComputeSerializedSize;
        int i11 = this.f47527c;
        return i11 != 0 ? CodedOutputByteBufferNano.computeInt32Size(5, i11) + iComputeStringSize : iComputeStringSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C16277g9 c16277g9 = this.f47525a;
        if (c16277g9 != null) {
            codedOutputByteBufferNano.writeMessage(1, c16277g9);
        }
        codedOutputByteBufferNano.writeString(2, this.f47526b);
        int i11 = this.f47527c;
        if (i11 != 0) {
            codedOutputByteBufferNano.writeInt32(5, i11);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16202d9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                if (this.f47525a == null) {
                    this.f47525a = new C16277g9();
                }
                codedInputByteBufferNano.readMessage(this.f47525a);
            } else if (tag == 18) {
                this.f47526b = codedInputByteBufferNano.readString();
            } else if (tag != 40) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2) {
                    this.f47527c = int32;
                }
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16202d9 m54703b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16202d9().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16202d9 m54702a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16202d9) MessageNano.mergeFrom(new C16202d9(), bArr);
    }
}
