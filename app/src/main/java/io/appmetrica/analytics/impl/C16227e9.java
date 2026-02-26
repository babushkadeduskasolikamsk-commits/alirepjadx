package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.e9 */
/* loaded from: classes6.dex */
public final class C16227e9 extends MessageNano {

    /* renamed from: d */
    public static final int f47586d = 0;

    /* renamed from: e */
    public static final int f47587e = 1;

    /* renamed from: f */
    public static final int f47588f = 2;

    /* renamed from: g */
    public static final int f47589g = 3;

    /* renamed from: h */
    public static final int f47590h = 4;

    /* renamed from: i */
    public static final int f47591i = 5;

    /* renamed from: j */
    public static final int f47592j = 6;

    /* renamed from: k */
    public static final int f47593k = 7;

    /* renamed from: l */
    public static final int f47594l = 8;

    /* renamed from: m */
    public static final int f47595m = 9;

    /* renamed from: n */
    public static final int f47596n = 10;

    /* renamed from: o */
    public static final int f47597o = 11;

    /* renamed from: p */
    public static final int f47598p = 12;

    /* renamed from: q */
    public static volatile C16227e9[] f47599q;

    /* renamed from: a */
    public long f47600a;

    /* renamed from: b */
    public C16202d9 f47601b;

    /* renamed from: c */
    public C16177c9[] f47602c;

    public C16227e9() {
        m54757a();
    }

    /* renamed from: b */
    public static C16227e9[] m54756b() {
        if (f47599q == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47599q == null) {
                        f47599q = new C16227e9[0];
                    }
                } finally {
                }
            }
        }
        return f47599q;
    }

    /* renamed from: a */
    public final C16227e9 m54757a() {
        this.f47600a = 0L;
        this.f47601b = null;
        this.f47602c = C16177c9.m54670b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeUInt64Size = CodedOutputByteBufferNano.computeUInt64Size(1, this.f47600a) + super.computeSerializedSize();
        C16202d9 c16202d9 = this.f47601b;
        if (c16202d9 != null) {
            iComputeUInt64Size += CodedOutputByteBufferNano.computeMessageSize(2, c16202d9);
        }
        C16177c9[] c16177c9Arr = this.f47602c;
        if (c16177c9Arr != null && c16177c9Arr.length > 0) {
            int i11 = 0;
            while (true) {
                C16177c9[] c16177c9Arr2 = this.f47602c;
                if (i11 >= c16177c9Arr2.length) {
                    break;
                }
                C16177c9 c16177c9 = c16177c9Arr2[i11];
                if (c16177c9 != null) {
                    iComputeUInt64Size = CodedOutputByteBufferNano.computeMessageSize(3, c16177c9) + iComputeUInt64Size;
                }
                i11++;
            }
        }
        return iComputeUInt64Size;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeUInt64(1, this.f47600a);
        C16202d9 c16202d9 = this.f47601b;
        if (c16202d9 != null) {
            codedOutputByteBufferNano.writeMessage(2, c16202d9);
        }
        C16177c9[] c16177c9Arr = this.f47602c;
        if (c16177c9Arr != null && c16177c9Arr.length > 0) {
            int i11 = 0;
            while (true) {
                C16177c9[] c16177c9Arr2 = this.f47602c;
                if (i11 >= c16177c9Arr2.length) {
                    break;
                }
                C16177c9 c16177c9 = c16177c9Arr2[i11];
                if (c16177c9 != null) {
                    codedOutputByteBufferNano.writeMessage(3, c16177c9);
                }
                i11++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16227e9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 8) {
                this.f47600a = codedInputByteBufferNano.readUInt64();
            } else if (tag == 18) {
                if (this.f47601b == null) {
                    this.f47601b = new C16202d9();
                }
                codedInputByteBufferNano.readMessage(this.f47601b);
            } else if (tag != 26) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 26);
                C16177c9[] c16177c9Arr = this.f47602c;
                int length = c16177c9Arr == null ? 0 : c16177c9Arr.length;
                int i11 = repeatedFieldArrayLength + length;
                C16177c9[] c16177c9Arr2 = new C16177c9[i11];
                if (length != 0) {
                    System.arraycopy(c16177c9Arr, 0, c16177c9Arr2, 0, length);
                }
                while (length < i11 - 1) {
                    C16177c9 c16177c9 = new C16177c9();
                    c16177c9Arr2[length] = c16177c9;
                    codedInputByteBufferNano.readMessage(c16177c9);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C16177c9 c16177c92 = new C16177c9();
                c16177c9Arr2[length] = c16177c92;
                codedInputByteBufferNano.readMessage(c16177c92);
                this.f47602c = c16177c9Arr2;
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16227e9 m54755b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16227e9().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16227e9 m54754a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16227e9) MessageNano.mergeFrom(new C16227e9(), bArr);
    }
}
