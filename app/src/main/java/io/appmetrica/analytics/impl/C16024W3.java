package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.W3 */
/* loaded from: classes6.dex */
public final class C16024W3 extends MessageNano {

    /* renamed from: b */
    public static volatile C16024W3[] f46998b;

    /* renamed from: a */
    public C16000V3[] f46999a;

    public C16024W3() {
        m54368a();
    }

    /* renamed from: b */
    public static C16024W3[] m54367b() {
        if (f46998b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f46998b == null) {
                        f46998b = new C16024W3[0];
                    }
                } finally {
                }
            }
        }
        return f46998b;
    }

    /* renamed from: a */
    public final C16024W3 m54368a() {
        this.f46999a = C16000V3.m54335b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C16000V3[] c16000v3Arr = this.f46999a;
        if (c16000v3Arr != null && c16000v3Arr.length > 0) {
            int i11 = 0;
            while (true) {
                C16000V3[] c16000v3Arr2 = this.f46999a;
                if (i11 >= c16000v3Arr2.length) {
                    break;
                }
                C16000V3 c16000v3 = c16000v3Arr2[i11];
                if (c16000v3 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c16000v3) + iComputeSerializedSize;
                }
                i11++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C16000V3[] c16000v3Arr = this.f46999a;
        if (c16000v3Arr != null && c16000v3Arr.length > 0) {
            int i11 = 0;
            while (true) {
                C16000V3[] c16000v3Arr2 = this.f46999a;
                if (i11 >= c16000v3Arr2.length) {
                    break;
                }
                C16000V3 c16000v3 = c16000v3Arr2[i11];
                if (c16000v3 != null) {
                    codedOutputByteBufferNano.writeMessage(1, c16000v3);
                }
                i11++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16024W3 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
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
                C16000V3[] c16000v3Arr = this.f46999a;
                int length = c16000v3Arr == null ? 0 : c16000v3Arr.length;
                int i11 = repeatedFieldArrayLength + length;
                C16000V3[] c16000v3Arr2 = new C16000V3[i11];
                if (length != 0) {
                    System.arraycopy(c16000v3Arr, 0, c16000v3Arr2, 0, length);
                }
                while (length < i11 - 1) {
                    C16000V3 c16000v3 = new C16000V3();
                    c16000v3Arr2[length] = c16000v3;
                    codedInputByteBufferNano.readMessage(c16000v3);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C16000V3 c16000v32 = new C16000V3();
                c16000v3Arr2[length] = c16000v32;
                codedInputByteBufferNano.readMessage(c16000v32);
                this.f46999a = c16000v3Arr2;
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16024W3 m54366b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16024W3().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16024W3 m54365a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16024W3) MessageNano.mergeFrom(new C16024W3(), bArr);
    }
}
