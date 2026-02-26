package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.B2 */
/* loaded from: classes6.dex */
public final class C15512B2 extends MessageNano {

    /* renamed from: c */
    public static final int f45904c = 1;

    /* renamed from: d */
    public static final int f45905d = 2;

    /* renamed from: e */
    public static final int f45906e = 3;

    /* renamed from: f */
    public static volatile C15512B2[] f45907f;

    /* renamed from: a */
    public C15487A2[] f45908a;

    /* renamed from: b */
    public boolean f45909b;

    public C15512B2() {
        m53658a();
    }

    /* renamed from: b */
    public static C15512B2[] m53657b() {
        if (f45907f == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f45907f == null) {
                        f45907f = new C15512B2[0];
                    }
                } finally {
                }
            }
        }
        return f45907f;
    }

    /* renamed from: a */
    public final C15512B2 m53658a() {
        this.f45908a = C15487A2.m53618b();
        this.f45909b = false;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C15487A2[] c15487a2Arr = this.f45908a;
        if (c15487a2Arr != null && c15487a2Arr.length > 0) {
            int i11 = 0;
            while (true) {
                C15487A2[] c15487a2Arr2 = this.f45908a;
                if (i11 >= c15487a2Arr2.length) {
                    break;
                }
                C15487A2 c15487a2 = c15487a2Arr2[i11];
                if (c15487a2 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c15487a2) + iComputeSerializedSize;
                }
                i11++;
            }
        }
        return CodedOutputByteBufferNano.computeBoolSize(2, this.f45909b) + iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C15487A2[] c15487a2Arr = this.f45908a;
        if (c15487a2Arr != null && c15487a2Arr.length > 0) {
            int i11 = 0;
            while (true) {
                C15487A2[] c15487a2Arr2 = this.f45908a;
                if (i11 >= c15487a2Arr2.length) {
                    break;
                }
                C15487A2 c15487a2 = c15487a2Arr2[i11];
                if (c15487a2 != null) {
                    codedOutputByteBufferNano.writeMessage(1, c15487a2);
                }
                i11++;
            }
        }
        codedOutputByteBufferNano.writeBool(2, this.f45909b);
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15512B2 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                C15487A2[] c15487a2Arr = this.f45908a;
                int length = c15487a2Arr == null ? 0 : c15487a2Arr.length;
                int i11 = repeatedFieldArrayLength + length;
                C15487A2[] c15487a2Arr2 = new C15487A2[i11];
                if (length != 0) {
                    System.arraycopy(c15487a2Arr, 0, c15487a2Arr2, 0, length);
                }
                while (length < i11 - 1) {
                    C15487A2 c15487a2 = new C15487A2();
                    c15487a2Arr2[length] = c15487a2;
                    codedInputByteBufferNano.readMessage(c15487a2);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C15487A2 c15487a22 = new C15487A2();
                c15487a2Arr2[length] = c15487a22;
                codedInputByteBufferNano.readMessage(c15487a22);
                this.f45908a = c15487a2Arr2;
            } else if (tag != 16) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f45909b = codedInputByteBufferNano.readBool();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C15512B2 m53656b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C15512B2().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C15512B2 m53655a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C15512B2) MessageNano.mergeFrom(new C15512B2(), bArr);
    }
}
