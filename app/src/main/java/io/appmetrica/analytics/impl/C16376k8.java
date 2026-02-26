package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.k8 */
/* loaded from: classes6.dex */
public final class C16376k8 extends MessageNano {

    /* renamed from: c */
    public static volatile C16376k8[] f48039c;

    /* renamed from: a */
    public C16125a8 f48040a;

    /* renamed from: b */
    public C16125a8[] f48041b;

    public C16376k8() {
        m55042a();
    }

    /* renamed from: b */
    public static C16376k8[] m55041b() {
        if (f48039c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48039c == null) {
                        f48039c = new C16376k8[0];
                    }
                } finally {
                }
            }
        }
        return f48039c;
    }

    /* renamed from: a */
    public final C16376k8 m55042a() {
        this.f48040a = null;
        this.f48041b = C16125a8.m54557b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C16125a8 c16125a8 = this.f48040a;
        if (c16125a8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c16125a8);
        }
        C16125a8[] c16125a8Arr = this.f48041b;
        if (c16125a8Arr != null && c16125a8Arr.length > 0) {
            int i11 = 0;
            while (true) {
                C16125a8[] c16125a8Arr2 = this.f48041b;
                if (i11 >= c16125a8Arr2.length) {
                    break;
                }
                C16125a8 c16125a82 = c16125a8Arr2[i11];
                if (c16125a82 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(2, c16125a82) + iComputeSerializedSize;
                }
                i11++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C16125a8 c16125a8 = this.f48040a;
        if (c16125a8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c16125a8);
        }
        C16125a8[] c16125a8Arr = this.f48041b;
        if (c16125a8Arr != null && c16125a8Arr.length > 0) {
            int i11 = 0;
            while (true) {
                C16125a8[] c16125a8Arr2 = this.f48041b;
                if (i11 >= c16125a8Arr2.length) {
                    break;
                }
                C16125a8 c16125a82 = c16125a8Arr2[i11];
                if (c16125a82 != null) {
                    codedOutputByteBufferNano.writeMessage(2, c16125a82);
                }
                i11++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16376k8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                if (this.f48040a == null) {
                    this.f48040a = new C16125a8();
                }
                codedInputByteBufferNano.readMessage(this.f48040a);
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                C16125a8[] c16125a8Arr = this.f48041b;
                int length = c16125a8Arr == null ? 0 : c16125a8Arr.length;
                int i11 = repeatedFieldArrayLength + length;
                C16125a8[] c16125a8Arr2 = new C16125a8[i11];
                if (length != 0) {
                    System.arraycopy(c16125a8Arr, 0, c16125a8Arr2, 0, length);
                }
                while (length < i11 - 1) {
                    C16125a8 c16125a8 = new C16125a8();
                    c16125a8Arr2[length] = c16125a8;
                    codedInputByteBufferNano.readMessage(c16125a8);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C16125a8 c16125a82 = new C16125a8();
                c16125a8Arr2[length] = c16125a82;
                codedInputByteBufferNano.readMessage(c16125a82);
                this.f48041b = c16125a8Arr2;
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16376k8 m55040b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16376k8().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16376k8 m55039a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16376k8) MessageNano.mergeFrom(new C16376k8(), bArr);
    }
}
