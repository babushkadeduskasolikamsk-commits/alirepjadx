package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.Rj */
/* loaded from: classes6.dex */
public final class C15920Rj extends MessageNano {

    /* renamed from: c */
    public static volatile C15920Rj[] f46785c;

    /* renamed from: a */
    public byte[] f46786a;

    /* renamed from: b */
    public byte[] f46787b;

    public C15920Rj() {
        m54201a();
    }

    /* renamed from: b */
    public static C15920Rj[] m54200b() {
        if (f46785c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f46785c == null) {
                        f46785c = new C15920Rj[0];
                    }
                } finally {
                }
            }
        }
        return f46785c;
    }

    /* renamed from: a */
    public final C15920Rj m54201a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f46786a = bArr;
        this.f46787b = bArr;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.f46786a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f46786a);
        }
        return !Arrays.equals(this.f46787b, bArr2) ? CodedOutputByteBufferNano.computeBytesSize(2, this.f46787b) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        byte[] bArr = this.f46786a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.f46786a);
        }
        if (!Arrays.equals(this.f46787b, bArr2)) {
            codedOutputByteBufferNano.writeBytes(2, this.f46787b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15920Rj mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f46786a = codedInputByteBufferNano.readBytes();
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f46787b = codedInputByteBufferNano.readBytes();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C15920Rj m54199b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C15920Rj().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C15920Rj m54198a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C15920Rj) MessageNano.mergeFrom(new C15920Rj(), bArr);
    }
}
