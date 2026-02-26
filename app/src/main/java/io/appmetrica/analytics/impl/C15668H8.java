package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.H8 */
/* loaded from: classes6.dex */
public final class C15668H8 extends MessageNano {

    /* renamed from: b */
    public static volatile C15668H8[] f46195b;

    /* renamed from: a */
    public C15643G8[] f46196a;

    public C15668H8() {
        m53848a();
    }

    /* renamed from: b */
    public static C15668H8[] m53847b() {
        if (f46195b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f46195b == null) {
                        f46195b = new C15668H8[0];
                    }
                } finally {
                }
            }
        }
        return f46195b;
    }

    /* renamed from: a */
    public final C15668H8 m53848a() {
        this.f46196a = C15643G8.m53819b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C15643G8[] c15643g8Arr = this.f46196a;
        if (c15643g8Arr != null && c15643g8Arr.length > 0) {
            int i11 = 0;
            while (true) {
                C15643G8[] c15643g8Arr2 = this.f46196a;
                if (i11 >= c15643g8Arr2.length) {
                    break;
                }
                C15643G8 c15643g8 = c15643g8Arr2[i11];
                if (c15643g8 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c15643g8) + iComputeSerializedSize;
                }
                i11++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C15643G8[] c15643g8Arr = this.f46196a;
        if (c15643g8Arr != null && c15643g8Arr.length > 0) {
            int i11 = 0;
            while (true) {
                C15643G8[] c15643g8Arr2 = this.f46196a;
                if (i11 >= c15643g8Arr2.length) {
                    break;
                }
                C15643G8 c15643g8 = c15643g8Arr2[i11];
                if (c15643g8 != null) {
                    codedOutputByteBufferNano.writeMessage(1, c15643g8);
                }
                i11++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15668H8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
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
                C15643G8[] c15643g8Arr = this.f46196a;
                int length = c15643g8Arr == null ? 0 : c15643g8Arr.length;
                int i11 = repeatedFieldArrayLength + length;
                C15643G8[] c15643g8Arr2 = new C15643G8[i11];
                if (length != 0) {
                    System.arraycopy(c15643g8Arr, 0, c15643g8Arr2, 0, length);
                }
                while (length < i11 - 1) {
                    C15643G8 c15643g8 = new C15643G8();
                    c15643g8Arr2[length] = c15643g8;
                    codedInputByteBufferNano.readMessage(c15643g8);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C15643G8 c15643g82 = new C15643G8();
                c15643g8Arr2[length] = c15643g82;
                codedInputByteBufferNano.readMessage(c15643g82);
                this.f46196a = c15643g8Arr2;
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C15668H8 m53846b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C15668H8().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C15668H8 m53845a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C15668H8) MessageNano.mergeFrom(new C15668H8(), bArr);
    }
}
