package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.Z5 */
/* loaded from: classes6.dex */
public final class C16098Z5 extends MessageNano {

    /* renamed from: k */
    public static final int f47201k = 0;

    /* renamed from: l */
    public static final int f47202l = 1;

    /* renamed from: m */
    public static volatile C16098Z5[] f47203m;

    /* renamed from: n */
    public static byte[] f47204n;

    /* renamed from: o */
    public static volatile boolean f47205o;

    /* renamed from: a */
    public C16249f6 f47206a;

    /* renamed from: b */
    public C16002V5 f47207b;

    /* renamed from: c */
    public String f47208c;

    /* renamed from: d */
    public int f47209d;

    /* renamed from: e */
    public C16199d6[] f47210e;

    /* renamed from: f */
    public int f47211f;

    /* renamed from: g */
    public C16074Y5 f47212g;

    /* renamed from: h */
    public byte[] f47213h;

    /* renamed from: i */
    public byte[] f47214i;

    /* renamed from: j */
    public C16050X5[] f47215j;

    public C16098Z5() {
        if (!f47205o) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (!f47205o) {
                        f47204n = InternalNano.bytesDefaultValue("JVM");
                        f47205o = true;
                    }
                } finally {
                }
            }
        }
        m54511a();
    }

    /* renamed from: b */
    public static C16098Z5[] m54510b() {
        if (f47203m == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47203m == null) {
                        f47203m = new C16098Z5[0];
                    }
                } finally {
                }
            }
        }
        return f47203m;
    }

    /* renamed from: a */
    public final C16098Z5 m54511a() {
        this.f47206a = null;
        this.f47207b = null;
        this.f47208c = "";
        this.f47209d = -1;
        this.f47210e = C16199d6.m54692b();
        this.f47211f = 0;
        this.f47212g = null;
        this.f47213h = (byte[]) f47204n.clone();
        this.f47214i = WireFormatNano.EMPTY_BYTES;
        this.f47215j = C16050X5.m54417b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C16249f6 c16249f6 = this.f47206a;
        if (c16249f6 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c16249f6);
        }
        C16002V5 c16002v5 = this.f47207b;
        if (c16002v5 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c16002v5);
        }
        if (!this.f47208c.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.f47208c);
        }
        int i11 = this.f47209d;
        if (i11 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, i11);
        }
        C16199d6[] c16199d6Arr = this.f47210e;
        int i12 = 0;
        if (c16199d6Arr != null && c16199d6Arr.length > 0) {
            int i13 = 0;
            while (true) {
                C16199d6[] c16199d6Arr2 = this.f47210e;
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
        int i14 = this.f47211f;
        if (i14 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(6, i14);
        }
        C16074Y5 c16074y5 = this.f47212g;
        if (c16074y5 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(7, c16074y5);
        }
        if (!Arrays.equals(this.f47213h, f47204n)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(8, this.f47213h);
        }
        if (!Arrays.equals(this.f47214i, WireFormatNano.EMPTY_BYTES)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(9, this.f47214i);
        }
        C16050X5[] c16050x5Arr = this.f47215j;
        if (c16050x5Arr != null && c16050x5Arr.length > 0) {
            while (true) {
                C16050X5[] c16050x5Arr2 = this.f47215j;
                if (i12 >= c16050x5Arr2.length) {
                    break;
                }
                C16050X5 c16050x5 = c16050x5Arr2[i12];
                if (c16050x5 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(10, c16050x5) + iComputeSerializedSize;
                }
                i12++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C16249f6 c16249f6 = this.f47206a;
        if (c16249f6 != null) {
            codedOutputByteBufferNano.writeMessage(1, c16249f6);
        }
        C16002V5 c16002v5 = this.f47207b;
        if (c16002v5 != null) {
            codedOutputByteBufferNano.writeMessage(2, c16002v5);
        }
        if (!this.f47208c.equals("")) {
            codedOutputByteBufferNano.writeString(3, this.f47208c);
        }
        int i11 = this.f47209d;
        if (i11 != -1) {
            codedOutputByteBufferNano.writeInt32(4, i11);
        }
        C16199d6[] c16199d6Arr = this.f47210e;
        int i12 = 0;
        if (c16199d6Arr != null && c16199d6Arr.length > 0) {
            int i13 = 0;
            while (true) {
                C16199d6[] c16199d6Arr2 = this.f47210e;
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
        int i14 = this.f47211f;
        if (i14 != 0) {
            codedOutputByteBufferNano.writeInt32(6, i14);
        }
        C16074Y5 c16074y5 = this.f47212g;
        if (c16074y5 != null) {
            codedOutputByteBufferNano.writeMessage(7, c16074y5);
        }
        if (!Arrays.equals(this.f47213h, f47204n)) {
            codedOutputByteBufferNano.writeBytes(8, this.f47213h);
        }
        if (!Arrays.equals(this.f47214i, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(9, this.f47214i);
        }
        C16050X5[] c16050x5Arr = this.f47215j;
        if (c16050x5Arr != null && c16050x5Arr.length > 0) {
            while (true) {
                C16050X5[] c16050x5Arr2 = this.f47215j;
                if (i12 >= c16050x5Arr2.length) {
                    break;
                }
                C16050X5 c16050x5 = c16050x5Arr2[i12];
                if (c16050x5 != null) {
                    codedOutputByteBufferNano.writeMessage(10, c16050x5);
                }
                i12++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    /* renamed from: b */
    public static C16098Z5 m54509b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16098Z5().mergeFrom(codedInputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16098Z5 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            switch (tag) {
                case 0:
                    break;
                case 10:
                    if (this.f47206a == null) {
                        this.f47206a = new C16249f6();
                    }
                    codedInputByteBufferNano.readMessage(this.f47206a);
                    break;
                case 18:
                    if (this.f47207b == null) {
                        this.f47207b = new C16002V5();
                    }
                    codedInputByteBufferNano.readMessage(this.f47207b);
                    break;
                case 26:
                    this.f47208c = codedInputByteBufferNano.readString();
                    break;
                case 32:
                    int int32 = codedInputByteBufferNano.readInt32();
                    if (int32 != -1 && int32 != 0 && int32 != 1) {
                        break;
                    } else {
                        this.f47209d = int32;
                        break;
                    }
                case C16177c9.f47438O /* 42 */:
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 42);
                    C16199d6[] c16199d6Arr = this.f47210e;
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
                    this.f47210e = c16199d6Arr2;
                    break;
                case 48:
                    int int322 = codedInputByteBufferNano.readInt32();
                    if (int322 != 0 && int322 != 1) {
                        break;
                    } else {
                        this.f47211f = int322;
                        break;
                    }
                    break;
                case 58:
                    if (this.f47212g == null) {
                        this.f47212g = new C16074Y5();
                    }
                    codedInputByteBufferNano.readMessage(this.f47212g);
                    break;
                case 66:
                    this.f47213h = codedInputByteBufferNano.readBytes();
                    break;
                case 74:
                    this.f47214i = codedInputByteBufferNano.readBytes();
                    break;
                case 82:
                    int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 82);
                    C16050X5[] c16050x5Arr = this.f47215j;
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
                    this.f47215j = c16050x5Arr2;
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
    public static C16098Z5 m54508a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16098Z5) MessageNano.mergeFrom(new C16098Z5(), bArr);
    }
}
