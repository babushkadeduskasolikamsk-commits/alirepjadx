package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaDefaultValues;
import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;
import p764y.C23082f;

/* renamed from: io.appmetrica.analytics.impl.b6 */
/* loaded from: classes6.dex */
public final class C16149b6 extends MessageNano {

    /* renamed from: l */
    public static final int f47364l = 0;

    /* renamed from: m */
    public static final int f47365m = 1;

    /* renamed from: n */
    public static volatile C16149b6[] f47366n;

    /* renamed from: o */
    public static byte[] f47367o;

    /* renamed from: p */
    public static volatile boolean f47368p;

    /* renamed from: a */
    public C16249f6 f47369a;

    /* renamed from: b */
    public C16002V5 f47370b;

    /* renamed from: c */
    public String f47371c;

    /* renamed from: d */
    public int f47372d;

    /* renamed from: e */
    public C16199d6[] f47373e;

    /* renamed from: f */
    public String f47374f;

    /* renamed from: g */
    public int f47375g;

    /* renamed from: h */
    public C16123a6 f47376h;

    /* renamed from: i */
    public byte[] f47377i;

    /* renamed from: j */
    public byte[] f47378j;

    /* renamed from: k */
    public C16050X5[] f47379k;

    public C16149b6() {
        if (!f47368p) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (!f47368p) {
                        f47367o = InternalNano.bytesDefaultValue("JVM");
                        f47368p = true;
                    }
                } finally {
                }
            }
        }
        m54613a();
    }

    /* renamed from: b */
    public static C16149b6[] m54612b() {
        if (f47366n == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47366n == null) {
                        f47366n = new C16149b6[0];
                    }
                } finally {
                }
            }
        }
        return f47366n;
    }

    /* renamed from: a */
    public final C16149b6 m54613a() {
        this.f47369a = null;
        this.f47370b = null;
        this.f47371c = "";
        this.f47372d = -1;
        this.f47373e = C16199d6.m54692b();
        this.f47374f = "";
        this.f47375g = 0;
        this.f47376h = null;
        this.f47377i = (byte[]) f47367o.clone();
        this.f47378j = WireFormatNano.EMPTY_BYTES;
        this.f47379k = C16050X5.m54417b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C16249f6 c16249f6 = this.f47369a;
        if (c16249f6 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c16249f6);
        }
        C16002V5 c16002v5 = this.f47370b;
        if (c16002v5 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c16002v5);
        }
        if (!this.f47371c.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.f47371c);
        }
        int i11 = this.f47372d;
        if (i11 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i11);
        }
        C16199d6[] c16199d6Arr = this.f47373e;
        int i12 = 0;
        if (c16199d6Arr != null && c16199d6Arr.length > 0) {
            int i13 = 0;
            while (true) {
                C16199d6[] c16199d6Arr2 = this.f47373e;
                if (i13 >= c16199d6Arr2.length) {
                    break;
                }
                C16199d6 c16199d6 = c16199d6Arr2[i13];
                if (c16199d6 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(5, c16199d6) + iComputeSerializedSize;
                }
                i13++;
            }
        }
        if (!this.f47374f.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(6, this.f47374f);
        }
        int i14 = this.f47375g;
        if (i14 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(7, i14);
        }
        C16123a6 c16123a6 = this.f47376h;
        if (c16123a6 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(8, c16123a6);
        }
        if (!Arrays.equals(this.f47377i, f47367o)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(9, this.f47377i);
        }
        if (!Arrays.equals(this.f47378j, WireFormatNano.EMPTY_BYTES)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(10, this.f47378j);
        }
        C16050X5[] c16050x5Arr = this.f47379k;
        if (c16050x5Arr != null && c16050x5Arr.length > 0) {
            while (true) {
                C16050X5[] c16050x5Arr2 = this.f47379k;
                if (i12 >= c16050x5Arr2.length) {
                    break;
                }
                C16050X5 c16050x5 = c16050x5Arr2[i12];
                if (c16050x5 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(11, c16050x5) + iComputeSerializedSize;
                }
                i12++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C16249f6 c16249f6 = this.f47369a;
        if (c16249f6 != null) {
            codedOutputByteBufferNano.writeMessage(1, c16249f6);
        }
        C16002V5 c16002v5 = this.f47370b;
        if (c16002v5 != null) {
            codedOutputByteBufferNano.writeMessage(2, c16002v5);
        }
        if (!this.f47371c.equals("")) {
            codedOutputByteBufferNano.writeString(3, this.f47371c);
        }
        int i11 = this.f47372d;
        if (i11 != -1) {
            codedOutputByteBufferNano.writeInt32(4, i11);
        }
        C16199d6[] c16199d6Arr = this.f47373e;
        int i12 = 0;
        if (c16199d6Arr != null && c16199d6Arr.length > 0) {
            int i13 = 0;
            while (true) {
                C16199d6[] c16199d6Arr2 = this.f47373e;
                if (i13 >= c16199d6Arr2.length) {
                    break;
                }
                C16199d6 c16199d6 = c16199d6Arr2[i13];
                if (c16199d6 != null) {
                    codedOutputByteBufferNano.writeMessage(5, c16199d6);
                }
                i13++;
            }
        }
        if (!this.f47374f.equals("")) {
            codedOutputByteBufferNano.writeString(6, this.f47374f);
        }
        int i14 = this.f47375g;
        if (i14 != 0) {
            codedOutputByteBufferNano.writeInt32(7, i14);
        }
        C16123a6 c16123a6 = this.f47376h;
        if (c16123a6 != null) {
            codedOutputByteBufferNano.writeMessage(8, c16123a6);
        }
        if (!Arrays.equals(this.f47377i, f47367o)) {
            codedOutputByteBufferNano.writeBytes(9, this.f47377i);
        }
        if (!Arrays.equals(this.f47378j, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(10, this.f47378j);
        }
        C16050X5[] c16050x5Arr = this.f47379k;
        if (c16050x5Arr != null && c16050x5Arr.length > 0) {
            while (true) {
                C16050X5[] c16050x5Arr2 = this.f47379k;
                if (i12 >= c16050x5Arr2.length) {
                    break;
                }
                C16050X5 c16050x5 = c16050x5Arr2[i12];
                if (c16050x5 != null) {
                    codedOutputByteBufferNano.writeMessage(11, c16050x5);
                }
                i12++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    /* renamed from: b */
    public static C16149b6 m54611b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16149b6().mergeFrom(codedInputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16149b6 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            switch (tag) {
                case 0:
                    break;
                case 10:
                    if (this.f47369a == null) {
                        this.f47369a = new C16249f6();
                    }
                    codedInputByteBufferNano.readMessage(this.f47369a);
                    break;
                case 18:
                    if (this.f47370b == null) {
                        this.f47370b = new C16002V5();
                    }
                    codedInputByteBufferNano.readMessage(this.f47370b);
                    break;
                case 26:
                    this.f47371c = codedInputByteBufferNano.readString();
                    break;
                case 32:
                    int int32 = codedInputByteBufferNano.readInt32();
                    if (int32 != -1 && int32 != 0 && int32 != 1) {
                        break;
                    } else {
                        this.f47372d = int32;
                        break;
                    }
                case C16177c9.f47438O /* 42 */:
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 42);
                    C16199d6[] c16199d6Arr = this.f47373e;
                    int length = c16199d6Arr == null ? 0 : c16199d6Arr.length;
                    int i11 = repeatedFieldArrayLength + length;
                    C16199d6[] c16199d6Arr2 = new C16199d6[i11];
                    if (length != 0) {
                        System.arraycopy(c16199d6Arr, 0, c16199d6Arr2, 0, length);
                    }
                    while (length < i11 - 1) {
                        C16199d6 c16199d6 = new C16199d6();
                        c16199d6Arr2[length] = c16199d6;
                        codedInputByteBufferNano.readMessage(c16199d6);
                        codedInputByteBufferNano.readTag();
                        length++;
                    }
                    C16199d6 c16199d62 = new C16199d6();
                    c16199d6Arr2[length] = c16199d62;
                    codedInputByteBufferNano.readMessage(c16199d62);
                    this.f47373e = c16199d6Arr2;
                    break;
                case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                    this.f47374f = codedInputByteBufferNano.readString();
                    break;
                case 56:
                    int int322 = codedInputByteBufferNano.readInt32();
                    if (int322 != 0 && int322 != 1) {
                        break;
                    } else {
                        this.f47375g = int322;
                        break;
                    }
                case 66:
                    if (this.f47376h == null) {
                        this.f47376h = new C16123a6();
                    }
                    codedInputByteBufferNano.readMessage(this.f47376h);
                    break;
                case 74:
                    this.f47377i = codedInputByteBufferNano.readBytes();
                    break;
                case 82:
                    this.f47378j = codedInputByteBufferNano.readBytes();
                    break;
                case AppMetricaDefaultValues.DEFAULT_DISPATCH_PERIOD_SECONDS /* 90 */:
                    int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 90);
                    C16050X5[] c16050x5Arr = this.f47379k;
                    int length2 = c16050x5Arr == null ? 0 : c16050x5Arr.length;
                    int i12 = repeatedFieldArrayLength2 + length2;
                    C16050X5[] c16050x5Arr2 = new C16050X5[i12];
                    if (length2 != 0) {
                        System.arraycopy(c16050x5Arr, 0, c16050x5Arr2, 0, length2);
                    }
                    while (length2 < i12 - 1) {
                        C16050X5 c16050x5 = new C16050X5();
                        c16050x5Arr2[length2] = c16050x5;
                        codedInputByteBufferNano.readMessage(c16050x5);
                        codedInputByteBufferNano.readTag();
                        length2++;
                    }
                    C16050X5 c16050x52 = new C16050X5();
                    c16050x5Arr2[length2] = c16050x52;
                    codedInputByteBufferNano.readMessage(c16050x52);
                    this.f47379k = c16050x5Arr2;
                    break;
                default:
                    if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                        break;
                    } else {
                        break;
                    }
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C16149b6 m54610a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16149b6) MessageNano.mergeFrom(new C16149b6(), bArr);
    }
}
