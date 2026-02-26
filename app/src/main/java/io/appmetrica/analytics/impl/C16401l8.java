package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.l8 */
/* loaded from: classes6.dex */
public final class C16401l8 extends MessageNano {

    /* renamed from: h */
    public static volatile C16401l8[] f48084h;

    /* renamed from: a */
    public byte[] f48085a;

    /* renamed from: b */
    public byte[] f48086b;

    /* renamed from: c */
    public C16201d8 f48087c;

    /* renamed from: d */
    public C16351j8 f48088d;

    /* renamed from: e */
    public C16376k8 f48089e;

    /* renamed from: f */
    public C16376k8 f48090f;

    /* renamed from: g */
    public C16426m8[] f48091g;

    public C16401l8() {
        m55080a();
    }

    /* renamed from: b */
    public static C16401l8[] m55079b() {
        if (f48084h == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48084h == null) {
                        f48084h = new C16401l8[0];
                    }
                } finally {
                }
            }
        }
        return f48084h;
    }

    /* renamed from: a */
    public final C16401l8 m55080a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f48085a = bArr;
        this.f48086b = bArr;
        this.f48087c = null;
        this.f48088d = null;
        this.f48089e = null;
        this.f48090f = null;
        this.f48091g = C16426m8.m55104b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.f48085a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f48085a);
        }
        if (!Arrays.equals(this.f48086b, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(2, this.f48086b);
        }
        C16201d8 c16201d8 = this.f48087c;
        if (c16201d8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, c16201d8);
        }
        C16351j8 c16351j8 = this.f48088d;
        if (c16351j8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(4, c16351j8);
        }
        C16376k8 c16376k8 = this.f48089e;
        if (c16376k8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(5, c16376k8);
        }
        C16376k8 c16376k82 = this.f48090f;
        if (c16376k82 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(6, c16376k82);
        }
        C16426m8[] c16426m8Arr = this.f48091g;
        if (c16426m8Arr != null && c16426m8Arr.length > 0) {
            int i11 = 0;
            while (true) {
                C16426m8[] c16426m8Arr2 = this.f48091g;
                if (i11 >= c16426m8Arr2.length) {
                    break;
                }
                C16426m8 c16426m8 = c16426m8Arr2[i11];
                if (c16426m8 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(7, c16426m8) + iComputeSerializedSize;
                }
                i11++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        byte[] bArr = this.f48085a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.f48085a);
        }
        if (!Arrays.equals(this.f48086b, bArr2)) {
            codedOutputByteBufferNano.writeBytes(2, this.f48086b);
        }
        C16201d8 c16201d8 = this.f48087c;
        if (c16201d8 != null) {
            codedOutputByteBufferNano.writeMessage(3, c16201d8);
        }
        C16351j8 c16351j8 = this.f48088d;
        if (c16351j8 != null) {
            codedOutputByteBufferNano.writeMessage(4, c16351j8);
        }
        C16376k8 c16376k8 = this.f48089e;
        if (c16376k8 != null) {
            codedOutputByteBufferNano.writeMessage(5, c16376k8);
        }
        C16376k8 c16376k82 = this.f48090f;
        if (c16376k82 != null) {
            codedOutputByteBufferNano.writeMessage(6, c16376k82);
        }
        C16426m8[] c16426m8Arr = this.f48091g;
        if (c16426m8Arr != null && c16426m8Arr.length > 0) {
            int i11 = 0;
            while (true) {
                C16426m8[] c16426m8Arr2 = this.f48091g;
                if (i11 >= c16426m8Arr2.length) {
                    break;
                }
                C16426m8 c16426m8 = c16426m8Arr2[i11];
                if (c16426m8 != null) {
                    codedOutputByteBufferNano.writeMessage(7, c16426m8);
                }
                i11++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    /* renamed from: b */
    public static C16401l8 m55078b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16401l8().mergeFrom(codedInputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16401l8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f48085a = codedInputByteBufferNano.readBytes();
            } else if (tag == 18) {
                this.f48086b = codedInputByteBufferNano.readBytes();
            } else if (tag == 26) {
                if (this.f48087c == null) {
                    this.f48087c = new C16201d8();
                }
                codedInputByteBufferNano.readMessage(this.f48087c);
            } else if (tag == 34) {
                if (this.f48088d == null) {
                    this.f48088d = new C16351j8();
                }
                codedInputByteBufferNano.readMessage(this.f48088d);
            } else if (tag == 42) {
                if (this.f48089e == null) {
                    this.f48089e = new C16376k8();
                }
                codedInputByteBufferNano.readMessage(this.f48089e);
            } else if (tag == 50) {
                if (this.f48090f == null) {
                    this.f48090f = new C16376k8();
                }
                codedInputByteBufferNano.readMessage(this.f48090f);
            } else if (tag != 58) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 58);
                C16426m8[] c16426m8Arr = this.f48091g;
                int length = c16426m8Arr == null ? 0 : c16426m8Arr.length;
                int i11 = repeatedFieldArrayLength + length;
                C16426m8[] c16426m8Arr2 = new C16426m8[i11];
                if (length != 0) {
                    System.arraycopy(c16426m8Arr, 0, c16426m8Arr2, 0, length);
                }
                while (length < i11 - 1) {
                    C16426m8 c16426m8 = new C16426m8();
                    c16426m8Arr2[length] = c16426m8;
                    codedInputByteBufferNano.readMessage(c16426m8);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C16426m8 c16426m82 = new C16426m8();
                c16426m8Arr2[length] = c16426m82;
                codedInputByteBufferNano.readMessage(c16426m82);
                this.f48091g = c16426m8Arr2;
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C16401l8 m55077a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16401l8) MessageNano.mergeFrom(new C16401l8(), bArr);
    }
}
