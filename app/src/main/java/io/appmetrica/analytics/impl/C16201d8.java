package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.d8 */
/* loaded from: classes6.dex */
public final class C16201d8 extends MessageNano {

    /* renamed from: b */
    public static volatile C16201d8[] f47519b;

    /* renamed from: a */
    public byte[][] f47520a;

    public C16201d8() {
        m54700a();
    }

    /* renamed from: b */
    public static C16201d8[] m54699b() {
        if (f47519b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47519b == null) {
                        f47519b = new C16201d8[0];
                    }
                } finally {
                }
            }
        }
        return f47519b;
    }

    /* renamed from: a */
    public final C16201d8 m54700a() {
        this.f47520a = WireFormatNano.EMPTY_BYTES_ARRAY;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[][] bArr = this.f47520a;
        if (bArr == null || bArr.length <= 0) {
            return iComputeSerializedSize;
        }
        int i11 = 0;
        int iComputeBytesSizeNoTag = 0;
        int i12 = 0;
        while (true) {
            byte[][] bArr2 = this.f47520a;
            if (i11 >= bArr2.length) {
                return iComputeSerializedSize + iComputeBytesSizeNoTag + i12;
            }
            byte[] bArr3 = bArr2[i11];
            if (bArr3 != null) {
                i12++;
                iComputeBytesSizeNoTag = CodedOutputByteBufferNano.computeBytesSizeNoTag(bArr3) + iComputeBytesSizeNoTag;
            }
            i11++;
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        byte[][] bArr = this.f47520a;
        if (bArr != null && bArr.length > 0) {
            int i11 = 0;
            while (true) {
                byte[][] bArr2 = this.f47520a;
                if (i11 >= bArr2.length) {
                    break;
                }
                byte[] bArr3 = bArr2[i11];
                if (bArr3 != null) {
                    codedOutputByteBufferNano.writeBytes(1, bArr3);
                }
                i11++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16201d8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag != 10) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                byte[][] bArr = this.f47520a;
                int length = bArr == null ? 0 : bArr.length;
                int i11 = repeatedFieldArrayLength + length;
                byte[][] bArr2 = new byte[i11][];
                if (length != 0) {
                    System.arraycopy(bArr, 0, bArr2, 0, length);
                }
                while (length < i11 - 1) {
                    bArr2[length] = codedInputByteBufferNano.readBytes();
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                bArr2[length] = codedInputByteBufferNano.readBytes();
                this.f47520a = bArr2;
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16201d8 m54698b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16201d8().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16201d8 m54697a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16201d8) MessageNano.mergeFrom(new C16201d8(), bArr);
    }
}
