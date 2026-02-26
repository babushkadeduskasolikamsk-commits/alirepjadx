package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.h9 */
/* loaded from: classes6.dex */
public final class C16302h9 extends MessageNano {

    /* renamed from: f */
    public static final int f47807f = -1;

    /* renamed from: g */
    public static final int f47808g = 0;

    /* renamed from: h */
    public static final int f47809h = 1;

    /* renamed from: i */
    public static volatile C16302h9[] f47810i;

    /* renamed from: a */
    public C16227e9[] f47811a;

    /* renamed from: b */
    public C16101Z8 f47812b;

    /* renamed from: c */
    public C16029W8[] f47813c;

    /* renamed from: d */
    public C16252f9[] f47814d;

    /* renamed from: e */
    public String[] f47815e;

    public C16302h9() {
        m54922a();
    }

    /* renamed from: b */
    public static C16302h9[] m54921b() {
        if (f47810i == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47810i == null) {
                        f47810i = new C16302h9[0];
                    }
                } finally {
                }
            }
        }
        return f47810i;
    }

    /* renamed from: a */
    public final C16302h9 m54922a() {
        this.f47811a = C16227e9.m54756b();
        this.f47812b = null;
        this.f47813c = C16029W8.m54379b();
        this.f47814d = C16252f9.m54807b();
        this.f47815e = WireFormatNano.EMPTY_STRING_ARRAY;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C16227e9[] c16227e9Arr = this.f47811a;
        int i11 = 0;
        if (c16227e9Arr != null && c16227e9Arr.length > 0) {
            int i12 = 0;
            while (true) {
                C16227e9[] c16227e9Arr2 = this.f47811a;
                if (i12 >= c16227e9Arr2.length) {
                    break;
                }
                C16227e9 c16227e9 = c16227e9Arr2[i12];
                if (c16227e9 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(3, c16227e9) + iComputeSerializedSize;
                }
                i12++;
            }
        }
        C16101Z8 c16101z8 = this.f47812b;
        if (c16101z8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(4, c16101z8);
        }
        C16029W8[] c16029w8Arr = this.f47813c;
        if (c16029w8Arr != null && c16029w8Arr.length > 0) {
            int i13 = 0;
            while (true) {
                C16029W8[] c16029w8Arr2 = this.f47813c;
                if (i13 >= c16029w8Arr2.length) {
                    break;
                }
                C16029W8 c16029w8 = c16029w8Arr2[i13];
                if (c16029w8 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(7, c16029w8) + iComputeSerializedSize;
                }
                i13++;
            }
        }
        C16252f9[] c16252f9Arr = this.f47814d;
        if (c16252f9Arr != null && c16252f9Arr.length > 0) {
            int i14 = 0;
            while (true) {
                C16252f9[] c16252f9Arr2 = this.f47814d;
                if (i14 >= c16252f9Arr2.length) {
                    break;
                }
                C16252f9 c16252f9 = c16252f9Arr2[i14];
                if (c16252f9 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(10, c16252f9) + iComputeSerializedSize;
                }
                i14++;
            }
        }
        String[] strArr = this.f47815e;
        if (strArr == null || strArr.length <= 0) {
            return iComputeSerializedSize;
        }
        int iComputeStringSizeNoTag = 0;
        int i15 = 0;
        while (true) {
            String[] strArr2 = this.f47815e;
            if (i11 >= strArr2.length) {
                return iComputeSerializedSize + iComputeStringSizeNoTag + i15;
            }
            String str = strArr2[i11];
            if (str != null) {
                i15++;
                iComputeStringSizeNoTag = CodedOutputByteBufferNano.computeStringSizeNoTag(str) + iComputeStringSizeNoTag;
            }
            i11++;
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C16227e9[] c16227e9Arr = this.f47811a;
        int i11 = 0;
        if (c16227e9Arr != null && c16227e9Arr.length > 0) {
            int i12 = 0;
            while (true) {
                C16227e9[] c16227e9Arr2 = this.f47811a;
                if (i12 >= c16227e9Arr2.length) {
                    break;
                }
                C16227e9 c16227e9 = c16227e9Arr2[i12];
                if (c16227e9 != null) {
                    codedOutputByteBufferNano.writeMessage(3, c16227e9);
                }
                i12++;
            }
        }
        C16101Z8 c16101z8 = this.f47812b;
        if (c16101z8 != null) {
            codedOutputByteBufferNano.writeMessage(4, c16101z8);
        }
        C16029W8[] c16029w8Arr = this.f47813c;
        if (c16029w8Arr != null && c16029w8Arr.length > 0) {
            int i13 = 0;
            while (true) {
                C16029W8[] c16029w8Arr2 = this.f47813c;
                if (i13 >= c16029w8Arr2.length) {
                    break;
                }
                C16029W8 c16029w8 = c16029w8Arr2[i13];
                if (c16029w8 != null) {
                    codedOutputByteBufferNano.writeMessage(7, c16029w8);
                }
                i13++;
            }
        }
        C16252f9[] c16252f9Arr = this.f47814d;
        if (c16252f9Arr != null && c16252f9Arr.length > 0) {
            int i14 = 0;
            while (true) {
                C16252f9[] c16252f9Arr2 = this.f47814d;
                if (i14 >= c16252f9Arr2.length) {
                    break;
                }
                C16252f9 c16252f9 = c16252f9Arr2[i14];
                if (c16252f9 != null) {
                    codedOutputByteBufferNano.writeMessage(10, c16252f9);
                }
                i14++;
            }
        }
        String[] strArr = this.f47815e;
        if (strArr != null && strArr.length > 0) {
            while (true) {
                String[] strArr2 = this.f47815e;
                if (i11 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i11];
                if (str != null) {
                    codedOutputByteBufferNano.writeString(11, str);
                }
                i11++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    /* renamed from: b */
    public static C16302h9 m54920b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16302h9().mergeFrom(codedInputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16302h9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 26) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 26);
                C16227e9[] c16227e9Arr = this.f47811a;
                int length = c16227e9Arr == null ? 0 : c16227e9Arr.length;
                int i11 = repeatedFieldArrayLength + length;
                C16227e9[] c16227e9Arr2 = new C16227e9[i11];
                if (length != 0) {
                    System.arraycopy(c16227e9Arr, 0, c16227e9Arr2, 0, length);
                }
                while (length < i11 - 1) {
                    C16227e9 c16227e9 = new C16227e9();
                    c16227e9Arr2[length] = c16227e9;
                    codedInputByteBufferNano.readMessage(c16227e9);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C16227e9 c16227e92 = new C16227e9();
                c16227e9Arr2[length] = c16227e92;
                codedInputByteBufferNano.readMessage(c16227e92);
                this.f47811a = c16227e9Arr2;
            } else if (tag == 34) {
                if (this.f47812b == null) {
                    this.f47812b = new C16101Z8();
                }
                codedInputByteBufferNano.readMessage(this.f47812b);
            } else if (tag == 58) {
                int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 58);
                C16029W8[] c16029w8Arr = this.f47813c;
                int length2 = c16029w8Arr == null ? 0 : c16029w8Arr.length;
                int i12 = repeatedFieldArrayLength2 + length2;
                C16029W8[] c16029w8Arr2 = new C16029W8[i12];
                if (length2 != 0) {
                    System.arraycopy(c16029w8Arr, 0, c16029w8Arr2, 0, length2);
                }
                while (length2 < i12 - 1) {
                    C16029W8 c16029w8 = new C16029W8();
                    c16029w8Arr2[length2] = c16029w8;
                    codedInputByteBufferNano.readMessage(c16029w8);
                    codedInputByteBufferNano.readTag();
                    length2++;
                }
                C16029W8 c16029w82 = new C16029W8();
                c16029w8Arr2[length2] = c16029w82;
                codedInputByteBufferNano.readMessage(c16029w82);
                this.f47813c = c16029w8Arr2;
            } else if (tag == 82) {
                int repeatedFieldArrayLength3 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 82);
                C16252f9[] c16252f9Arr = this.f47814d;
                int length3 = c16252f9Arr == null ? 0 : c16252f9Arr.length;
                int i13 = repeatedFieldArrayLength3 + length3;
                C16252f9[] c16252f9Arr2 = new C16252f9[i13];
                if (length3 != 0) {
                    System.arraycopy(c16252f9Arr, 0, c16252f9Arr2, 0, length3);
                }
                while (length3 < i13 - 1) {
                    C16252f9 c16252f9 = new C16252f9();
                    c16252f9Arr2[length3] = c16252f9;
                    codedInputByteBufferNano.readMessage(c16252f9);
                    codedInputByteBufferNano.readTag();
                    length3++;
                }
                C16252f9 c16252f92 = new C16252f9();
                c16252f9Arr2[length3] = c16252f92;
                codedInputByteBufferNano.readMessage(c16252f92);
                this.f47814d = c16252f9Arr2;
            } else if (tag != 90) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int repeatedFieldArrayLength4 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 90);
                String[] strArr = this.f47815e;
                int length4 = strArr == null ? 0 : strArr.length;
                int i14 = repeatedFieldArrayLength4 + length4;
                String[] strArr2 = new String[i14];
                if (length4 != 0) {
                    System.arraycopy(strArr, 0, strArr2, 0, length4);
                }
                while (length4 < i14 - 1) {
                    strArr2[length4] = codedInputByteBufferNano.readString();
                    codedInputByteBufferNano.readTag();
                    length4++;
                }
                strArr2[length4] = codedInputByteBufferNano.readString();
                this.f47815e = strArr2;
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C16302h9 m54919a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16302h9) MessageNano.mergeFrom(new C16302h9(), bArr);
    }
}
