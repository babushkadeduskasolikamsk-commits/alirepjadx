package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.a9 */
/* loaded from: classes6.dex */
public final class C16126a9 extends MessageNano {

    /* renamed from: c */
    public static volatile C16126a9[] f47291c;

    /* renamed from: a */
    public byte[] f47292a;

    /* renamed from: b */
    public byte[] f47293b;

    public C16126a9() {
        m54563a();
    }

    /* renamed from: b */
    public static C16126a9[] m54562b() {
        if (f47291c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47291c == null) {
                        f47291c = new C16126a9[0];
                    }
                } finally {
                }
            }
        }
        return f47291c;
    }

    /* renamed from: a */
    public final C16126a9 m54563a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f47292a = bArr;
        this.f47293b = bArr;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.f47292a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f47292a);
        }
        return !Arrays.equals(this.f47293b, bArr2) ? CodedOutputByteBufferNano.computeBytesSize(2, this.f47293b) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        byte[] bArr = this.f47292a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.f47292a);
        }
        if (!Arrays.equals(this.f47293b, bArr2)) {
            codedOutputByteBufferNano.writeBytes(2, this.f47293b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16126a9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f47292a = codedInputByteBufferNano.readBytes();
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f47293b = codedInputByteBufferNano.readBytes();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16126a9 m54561b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16126a9().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16126a9 m54560a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16126a9) MessageNano.mergeFrom(new C16126a9(), bArr);
    }
}
