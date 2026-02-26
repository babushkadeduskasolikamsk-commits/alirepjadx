package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.d2 */
/* loaded from: classes6.dex */
public final class C16195d2 extends MessageNano {

    /* renamed from: d */
    public static volatile C16195d2[] f47503d;

    /* renamed from: a */
    public C16170c2[] f47504a;

    /* renamed from: b */
    public C16145b2 f47505b;

    /* renamed from: c */
    public String[] f47506c;

    public C16195d2() {
        m54684a();
    }

    /* renamed from: b */
    public static C16195d2[] m54683b() {
        if (f47503d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47503d == null) {
                        f47503d = new C16195d2[0];
                    }
                } finally {
                }
            }
        }
        return f47503d;
    }

    /* renamed from: a */
    public final C16195d2 m54684a() {
        this.f47504a = C16170c2.m54648b();
        this.f47505b = null;
        this.f47506c = WireFormatNano.EMPTY_STRING_ARRAY;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C16170c2[] c16170c2Arr = this.f47504a;
        int i11 = 0;
        if (c16170c2Arr != null && c16170c2Arr.length > 0) {
            int i12 = 0;
            while (true) {
                C16170c2[] c16170c2Arr2 = this.f47504a;
                if (i12 >= c16170c2Arr2.length) {
                    break;
                }
                C16170c2 c16170c2 = c16170c2Arr2[i12];
                if (c16170c2 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c16170c2) + iComputeSerializedSize;
                }
                i12++;
            }
        }
        C16145b2 c16145b2 = this.f47505b;
        if (c16145b2 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c16145b2);
        }
        String[] strArr = this.f47506c;
        if (strArr == null || strArr.length <= 0) {
            return iComputeSerializedSize;
        }
        int iComputeStringSizeNoTag = 0;
        int i13 = 0;
        while (true) {
            String[] strArr2 = this.f47506c;
            if (i11 >= strArr2.length) {
                return iComputeSerializedSize + iComputeStringSizeNoTag + i13;
            }
            String str = strArr2[i11];
            if (str != null) {
                i13++;
                iComputeStringSizeNoTag = CodedOutputByteBufferNano.computeStringSizeNoTag(str) + iComputeStringSizeNoTag;
            }
            i11++;
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C16170c2[] c16170c2Arr = this.f47504a;
        int i11 = 0;
        if (c16170c2Arr != null && c16170c2Arr.length > 0) {
            int i12 = 0;
            while (true) {
                C16170c2[] c16170c2Arr2 = this.f47504a;
                if (i12 >= c16170c2Arr2.length) {
                    break;
                }
                C16170c2 c16170c2 = c16170c2Arr2[i12];
                if (c16170c2 != null) {
                    codedOutputByteBufferNano.writeMessage(1, c16170c2);
                }
                i12++;
            }
        }
        C16145b2 c16145b2 = this.f47505b;
        if (c16145b2 != null) {
            codedOutputByteBufferNano.writeMessage(2, c16145b2);
        }
        String[] strArr = this.f47506c;
        if (strArr != null && strArr.length > 0) {
            while (true) {
                String[] strArr2 = this.f47506c;
                if (i11 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i11];
                if (str != null) {
                    codedOutputByteBufferNano.writeString(3, str);
                }
                i11++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16195d2 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                C16170c2[] c16170c2Arr = this.f47504a;
                int length = c16170c2Arr == null ? 0 : c16170c2Arr.length;
                int i11 = repeatedFieldArrayLength + length;
                C16170c2[] c16170c2Arr2 = new C16170c2[i11];
                if (length != 0) {
                    System.arraycopy(c16170c2Arr, 0, c16170c2Arr2, 0, length);
                }
                while (length < i11 - 1) {
                    C16170c2 c16170c2 = new C16170c2();
                    c16170c2Arr2[length] = c16170c2;
                    codedInputByteBufferNano.readMessage(c16170c2);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C16170c2 c16170c22 = new C16170c2();
                c16170c2Arr2[length] = c16170c22;
                codedInputByteBufferNano.readMessage(c16170c22);
                this.f47504a = c16170c2Arr2;
            } else if (tag == 18) {
                if (this.f47505b == null) {
                    this.f47505b = new C16145b2();
                }
                codedInputByteBufferNano.readMessage(this.f47505b);
            } else if (tag != 26) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 26);
                String[] strArr = this.f47506c;
                int length2 = strArr == null ? 0 : strArr.length;
                int i12 = repeatedFieldArrayLength2 + length2;
                String[] strArr2 = new String[i12];
                if (length2 != 0) {
                    System.arraycopy(strArr, 0, strArr2, 0, length2);
                }
                while (length2 < i12 - 1) {
                    strArr2[length2] = codedInputByteBufferNano.readString();
                    codedInputByteBufferNano.readTag();
                    length2++;
                }
                strArr2[length2] = codedInputByteBufferNano.readString();
                this.f47506c = strArr2;
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16195d2 m54682b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16195d2().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16195d2 m54681a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16195d2) MessageNano.mergeFrom(new C16195d2(), bArr);
    }
}
