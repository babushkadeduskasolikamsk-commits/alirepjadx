package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.f8 */
/* loaded from: classes6.dex */
public final class C16251f8 extends MessageNano {

    /* renamed from: f */
    public static volatile C16251f8[] f47660f;

    /* renamed from: a */
    public byte[] f47661a;

    /* renamed from: b */
    public byte[] f47662b;

    /* renamed from: c */
    public C16351j8 f47663c;

    /* renamed from: d */
    public C16276g8[] f47664d;

    /* renamed from: e */
    public int f47665e;

    public C16251f8() {
        m54803a();
    }

    /* renamed from: b */
    public static C16251f8[] m54802b() {
        if (f47660f == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47660f == null) {
                        f47660f = new C16251f8[0];
                    }
                } finally {
                }
            }
        }
        return f47660f;
    }

    /* renamed from: a */
    public final C16251f8 m54803a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f47661a = bArr;
        this.f47662b = bArr;
        this.f47663c = null;
        this.f47664d = C16276g8.m54846b();
        this.f47665e = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.f47661a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f47661a);
        }
        if (!Arrays.equals(this.f47662b, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(2, this.f47662b);
        }
        C16351j8 c16351j8 = this.f47663c;
        if (c16351j8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, c16351j8);
        }
        C16276g8[] c16276g8Arr = this.f47664d;
        if (c16276g8Arr != null && c16276g8Arr.length > 0) {
            int i11 = 0;
            while (true) {
                C16276g8[] c16276g8Arr2 = this.f47664d;
                if (i11 >= c16276g8Arr2.length) {
                    break;
                }
                C16276g8 c16276g8 = c16276g8Arr2[i11];
                if (c16276g8 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(4, c16276g8) + iComputeSerializedSize;
                }
                i11++;
            }
        }
        int i12 = this.f47665e;
        return i12 != 0 ? CodedOutputByteBufferNano.computeUInt32Size(5, i12) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        byte[] bArr = this.f47661a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.f47661a);
        }
        if (!Arrays.equals(this.f47662b, bArr2)) {
            codedOutputByteBufferNano.writeBytes(2, this.f47662b);
        }
        C16351j8 c16351j8 = this.f47663c;
        if (c16351j8 != null) {
            codedOutputByteBufferNano.writeMessage(3, c16351j8);
        }
        C16276g8[] c16276g8Arr = this.f47664d;
        if (c16276g8Arr != null && c16276g8Arr.length > 0) {
            int i11 = 0;
            while (true) {
                C16276g8[] c16276g8Arr2 = this.f47664d;
                if (i11 >= c16276g8Arr2.length) {
                    break;
                }
                C16276g8 c16276g8 = c16276g8Arr2[i11];
                if (c16276g8 != null) {
                    codedOutputByteBufferNano.writeMessage(4, c16276g8);
                }
                i11++;
            }
        }
        int i12 = this.f47665e;
        if (i12 != 0) {
            codedOutputByteBufferNano.writeUInt32(5, i12);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    /* renamed from: b */
    public static C16251f8 m54801b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16251f8().mergeFrom(codedInputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16251f8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f47661a = codedInputByteBufferNano.readBytes();
            } else if (tag == 18) {
                this.f47662b = codedInputByteBufferNano.readBytes();
            } else if (tag == 26) {
                if (this.f47663c == null) {
                    this.f47663c = new C16351j8();
                }
                codedInputByteBufferNano.readMessage(this.f47663c);
            } else if (tag == 34) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 34);
                C16276g8[] c16276g8Arr = this.f47664d;
                int length = c16276g8Arr == null ? 0 : c16276g8Arr.length;
                int i11 = repeatedFieldArrayLength + length;
                C16276g8[] c16276g8Arr2 = new C16276g8[i11];
                if (length != 0) {
                    System.arraycopy(c16276g8Arr, 0, c16276g8Arr2, 0, length);
                }
                while (length < i11 - 1) {
                    C16276g8 c16276g8 = new C16276g8();
                    c16276g8Arr2[length] = c16276g8;
                    codedInputByteBufferNano.readMessage(c16276g8);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C16276g8 c16276g82 = new C16276g8();
                c16276g8Arr2[length] = c16276g82;
                codedInputByteBufferNano.readMessage(c16276g82);
                this.f47664d = c16276g8Arr2;
            } else if (tag != 40) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f47665e = codedInputByteBufferNano.readUInt32();
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C16251f8 m54800a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16251f8) MessageNano.mergeFrom(new C16251f8(), bArr);
    }
}
