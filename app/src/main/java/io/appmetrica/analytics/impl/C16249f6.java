package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.f6 */
/* loaded from: classes6.dex */
public final class C16249f6 extends MessageNano {

    /* renamed from: f */
    public static volatile C16249f6[] f47647f;

    /* renamed from: a */
    public String f47648a;

    /* renamed from: b */
    public String f47649b;

    /* renamed from: c */
    public C16199d6[] f47650c;

    /* renamed from: d */
    public C16249f6 f47651d;

    /* renamed from: e */
    public C16249f6[] f47652e;

    public C16249f6() {
        m54793a();
    }

    /* renamed from: b */
    public static C16249f6[] m54792b() {
        if (f47647f == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47647f == null) {
                        f47647f = new C16249f6[0];
                    }
                } finally {
                }
            }
        }
        return f47647f;
    }

    /* renamed from: a */
    public final C16249f6 m54793a() {
        this.f47648a = "";
        this.f47649b = "";
        this.f47650c = C16199d6.m54692b();
        this.f47651d = null;
        this.f47652e = m54792b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeStringSize = CodedOutputByteBufferNano.computeStringSize(1, this.f47648a) + super.computeSerializedSize();
        if (!this.f47649b.equals("")) {
            iComputeStringSize += CodedOutputByteBufferNano.computeStringSize(2, this.f47649b);
        }
        C16199d6[] c16199d6Arr = this.f47650c;
        int i11 = 0;
        if (c16199d6Arr != null && c16199d6Arr.length > 0) {
            int i12 = 0;
            while (true) {
                C16199d6[] c16199d6Arr2 = this.f47650c;
                if (i12 >= c16199d6Arr2.length) {
                    break;
                }
                C16199d6 c16199d6 = c16199d6Arr2[i12];
                if (c16199d6 != null) {
                    iComputeStringSize = CodedOutputByteBufferNano.computeMessageSize(3, c16199d6) + iComputeStringSize;
                }
                i12++;
            }
        }
        C16249f6 c16249f6 = this.f47651d;
        if (c16249f6 != null) {
            iComputeStringSize += CodedOutputByteBufferNano.computeMessageSize(4, c16249f6);
        }
        C16249f6[] c16249f6Arr = this.f47652e;
        if (c16249f6Arr != null && c16249f6Arr.length > 0) {
            while (true) {
                C16249f6[] c16249f6Arr2 = this.f47652e;
                if (i11 >= c16249f6Arr2.length) {
                    break;
                }
                C16249f6 c16249f62 = c16249f6Arr2[i11];
                if (c16249f62 != null) {
                    iComputeStringSize = CodedOutputByteBufferNano.computeMessageSize(5, c16249f62) + iComputeStringSize;
                }
                i11++;
            }
        }
        return iComputeStringSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeString(1, this.f47648a);
        if (!this.f47649b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f47649b);
        }
        C16199d6[] c16199d6Arr = this.f47650c;
        int i11 = 0;
        if (c16199d6Arr != null && c16199d6Arr.length > 0) {
            int i12 = 0;
            while (true) {
                C16199d6[] c16199d6Arr2 = this.f47650c;
                if (i12 >= c16199d6Arr2.length) {
                    break;
                }
                C16199d6 c16199d6 = c16199d6Arr2[i12];
                if (c16199d6 != null) {
                    codedOutputByteBufferNano.writeMessage(3, c16199d6);
                }
                i12++;
            }
        }
        C16249f6 c16249f6 = this.f47651d;
        if (c16249f6 != null) {
            codedOutputByteBufferNano.writeMessage(4, c16249f6);
        }
        C16249f6[] c16249f6Arr = this.f47652e;
        if (c16249f6Arr != null && c16249f6Arr.length > 0) {
            while (true) {
                C16249f6[] c16249f6Arr2 = this.f47652e;
                if (i11 >= c16249f6Arr2.length) {
                    break;
                }
                C16249f6 c16249f62 = c16249f6Arr2[i11];
                if (c16249f62 != null) {
                    codedOutputByteBufferNano.writeMessage(5, c16249f62);
                }
                i11++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    /* renamed from: b */
    public static C16249f6 m54791b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16249f6().mergeFrom(codedInputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16249f6 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f47648a = codedInputByteBufferNano.readString();
            } else if (tag == 18) {
                this.f47649b = codedInputByteBufferNano.readString();
            } else if (tag == 26) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 26);
                C16199d6[] c16199d6Arr = this.f47650c;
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
                this.f47650c = c16199d6Arr2;
            } else if (tag == 34) {
                if (this.f47651d == null) {
                    this.f47651d = new C16249f6();
                }
                codedInputByteBufferNano.readMessage(this.f47651d);
            } else if (tag != 42) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 42);
                C16249f6[] c16249f6Arr = this.f47652e;
                int length2 = c16249f6Arr == null ? 0 : c16249f6Arr.length;
                int i12 = repeatedFieldArrayLength2 + length2;
                C16249f6[] c16249f6Arr2 = new C16249f6[i12];
                if (length2 != 0) {
                    System.arraycopy(c16249f6Arr, 0, c16249f6Arr2, 0, length2);
                }
                while (length2 < i12 - 1) {
                    C16249f6 c16249f6 = new C16249f6();
                    c16249f6Arr2[length2] = c16249f6;
                    codedInputByteBufferNano.readMessage(c16249f6);
                    codedInputByteBufferNano.readTag();
                    length2++;
                }
                C16249f6 c16249f62 = new C16249f6();
                c16249f6Arr2[length2] = c16249f62;
                codedInputByteBufferNano.readMessage(c16249f62);
                this.f47652e = c16249f6Arr2;
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C16249f6 m54790a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16249f6) MessageNano.mergeFrom(new C16249f6(), bArr);
    }
}
