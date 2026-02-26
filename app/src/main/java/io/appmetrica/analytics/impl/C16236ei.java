package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.ei */
/* loaded from: classes6.dex */
public final class C16236ei extends MessageNano {

    /* renamed from: c */
    public static volatile C16236ei[] f47614c;

    /* renamed from: a */
    public byte[] f47615a;

    /* renamed from: b */
    public byte[] f47616b;

    public C16236ei() {
        m54768a();
    }

    /* renamed from: b */
    public static C16236ei[] m54767b() {
        if (f47614c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47614c == null) {
                        f47614c = new C16236ei[0];
                    }
                } finally {
                }
            }
        }
        return f47614c;
    }

    /* renamed from: a */
    public final C16236ei m54768a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f47615a = bArr;
        this.f47616b = bArr;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.f47615a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f47615a);
        }
        return !Arrays.equals(this.f47616b, bArr2) ? CodedOutputByteBufferNano.computeBytesSize(2, this.f47616b) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        byte[] bArr = this.f47615a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.f47615a);
        }
        if (!Arrays.equals(this.f47616b, bArr2)) {
            codedOutputByteBufferNano.writeBytes(2, this.f47616b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16236ei mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f47615a = codedInputByteBufferNano.readBytes();
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f47616b = codedInputByteBufferNano.readBytes();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16236ei m54766b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16236ei().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16236ei m54765a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16236ei) MessageNano.mergeFrom(new C16236ei(), bArr);
    }
}
