package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.V5 */
/* loaded from: classes6.dex */
public final class C16002V5 extends MessageNano {

    /* renamed from: d */
    public static volatile C16002V5[] f46957d;

    /* renamed from: a */
    public C16224e6 f46958a;

    /* renamed from: b */
    public C16224e6[] f46959b;

    /* renamed from: c */
    public String f46960c;

    public C16002V5() {
        m54342a();
    }

    /* renamed from: b */
    public static C16002V5[] m54341b() {
        if (f46957d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f46957d == null) {
                        f46957d = new C16002V5[0];
                    }
                } finally {
                }
            }
        }
        return f46957d;
    }

    /* renamed from: a */
    public final C16002V5 m54342a() {
        this.f46958a = null;
        this.f46959b = C16224e6.m54730b();
        this.f46960c = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C16224e6 c16224e6 = this.f46958a;
        if (c16224e6 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c16224e6);
        }
        C16224e6[] c16224e6Arr = this.f46959b;
        if (c16224e6Arr != null && c16224e6Arr.length > 0) {
            int i11 = 0;
            while (true) {
                C16224e6[] c16224e6Arr2 = this.f46959b;
                if (i11 >= c16224e6Arr2.length) {
                    break;
                }
                C16224e6 c16224e62 = c16224e6Arr2[i11];
                if (c16224e62 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(2, c16224e62) + iComputeSerializedSize;
                }
                i11++;
            }
        }
        return !this.f46960c.equals("") ? CodedOutputByteBufferNano.computeStringSize(3, this.f46960c) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C16224e6 c16224e6 = this.f46958a;
        if (c16224e6 != null) {
            codedOutputByteBufferNano.writeMessage(1, c16224e6);
        }
        C16224e6[] c16224e6Arr = this.f46959b;
        if (c16224e6Arr != null && c16224e6Arr.length > 0) {
            int i11 = 0;
            while (true) {
                C16224e6[] c16224e6Arr2 = this.f46959b;
                if (i11 >= c16224e6Arr2.length) {
                    break;
                }
                C16224e6 c16224e62 = c16224e6Arr2[i11];
                if (c16224e62 != null) {
                    codedOutputByteBufferNano.writeMessage(2, c16224e62);
                }
                i11++;
            }
        }
        if (!this.f46960c.equals("")) {
            codedOutputByteBufferNano.writeString(3, this.f46960c);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16002V5 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                if (this.f46958a == null) {
                    this.f46958a = new C16224e6();
                }
                codedInputByteBufferNano.readMessage(this.f46958a);
            } else if (tag == 18) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                C16224e6[] c16224e6Arr = this.f46959b;
                int length = c16224e6Arr == null ? 0 : c16224e6Arr.length;
                int i11 = repeatedFieldArrayLength + length;
                C16224e6[] c16224e6Arr2 = new C16224e6[i11];
                if (length != 0) {
                    System.arraycopy(c16224e6Arr, 0, c16224e6Arr2, 0, length);
                }
                while (length < i11 - 1) {
                    C16224e6 c16224e6 = new C16224e6();
                    c16224e6Arr2[length] = c16224e6;
                    codedInputByteBufferNano.readMessage(c16224e6);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C16224e6 c16224e62 = new C16224e6();
                c16224e6Arr2[length] = c16224e62;
                codedInputByteBufferNano.readMessage(c16224e62);
                this.f46959b = c16224e6Arr2;
            } else if (tag != 26) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f46960c = codedInputByteBufferNano.readString();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16002V5 m54340b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16002V5().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16002V5 m54339a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16002V5) MessageNano.mergeFrom(new C16002V5(), bArr);
    }
}
