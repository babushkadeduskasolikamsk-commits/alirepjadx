package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.j8 */
/* loaded from: classes6.dex */
public final class C16351j8 extends MessageNano {

    /* renamed from: c */
    public static volatile C16351j8[] f47985c;

    /* renamed from: a */
    public C16326i8[] f47986a;

    /* renamed from: b */
    public int f47987b;

    public C16351j8() {
        m55017a();
    }

    /* renamed from: b */
    public static C16351j8[] m55016b() {
        if (f47985c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47985c == null) {
                        f47985c = new C16351j8[0];
                    }
                } finally {
                }
            }
        }
        return f47985c;
    }

    /* renamed from: a */
    public final C16351j8 m55017a() {
        this.f47986a = C16326i8.m54952b();
        this.f47987b = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C16326i8[] c16326i8Arr = this.f47986a;
        if (c16326i8Arr != null && c16326i8Arr.length > 0) {
            int i11 = 0;
            while (true) {
                C16326i8[] c16326i8Arr2 = this.f47986a;
                if (i11 >= c16326i8Arr2.length) {
                    break;
                }
                C16326i8 c16326i8 = c16326i8Arr2[i11];
                if (c16326i8 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c16326i8) + iComputeSerializedSize;
                }
                i11++;
            }
        }
        int i12 = this.f47987b;
        return i12 != 0 ? CodedOutputByteBufferNano.computeUInt32Size(2, i12) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C16326i8[] c16326i8Arr = this.f47986a;
        if (c16326i8Arr != null && c16326i8Arr.length > 0) {
            int i11 = 0;
            while (true) {
                C16326i8[] c16326i8Arr2 = this.f47986a;
                if (i11 >= c16326i8Arr2.length) {
                    break;
                }
                C16326i8 c16326i8 = c16326i8Arr2[i11];
                if (c16326i8 != null) {
                    codedOutputByteBufferNano.writeMessage(1, c16326i8);
                }
                i11++;
            }
        }
        int i12 = this.f47987b;
        if (i12 != 0) {
            codedOutputByteBufferNano.writeUInt32(2, i12);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16351j8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                C16326i8[] c16326i8Arr = this.f47986a;
                int length = c16326i8Arr == null ? 0 : c16326i8Arr.length;
                int i11 = repeatedFieldArrayLength + length;
                C16326i8[] c16326i8Arr2 = new C16326i8[i11];
                if (length != 0) {
                    System.arraycopy(c16326i8Arr, 0, c16326i8Arr2, 0, length);
                }
                while (length < i11 - 1) {
                    C16326i8 c16326i8 = new C16326i8();
                    c16326i8Arr2[length] = c16326i8;
                    codedInputByteBufferNano.readMessage(c16326i8);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C16326i8 c16326i82 = new C16326i8();
                c16326i8Arr2[length] = c16326i82;
                codedInputByteBufferNano.readMessage(c16326i82);
                this.f47986a = c16326i8Arr2;
            } else if (tag != 16) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f47987b = codedInputByteBufferNano.readUInt32();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16351j8 m55015b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16351j8().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16351j8 m55014a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16351j8) MessageNano.mergeFrom(new C16351j8(), bArr);
    }
}
