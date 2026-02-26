package io.appmetrica.analytics.impl;

import com.alibaba.wireless.security.SecExceptionCode;
import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.Z8 */
/* loaded from: classes6.dex */
public final class C16101Z8 extends MessageNano {

    /* renamed from: n */
    public static volatile C16101Z8[] f47234n;

    /* renamed from: a */
    public String f47235a;

    /* renamed from: b */
    public String f47236b;

    /* renamed from: c */
    public String f47237c;

    /* renamed from: d */
    public int f47238d;

    /* renamed from: e */
    public String f47239e;

    /* renamed from: f */
    public String f47240f;

    /* renamed from: g */
    public boolean f47241g;

    /* renamed from: h */
    public int f47242h;

    /* renamed from: i */
    public String f47243i;

    /* renamed from: j */
    public String f47244j;

    /* renamed from: k */
    public int f47245k;

    /* renamed from: l */
    public C16077Y8[] f47246l;

    /* renamed from: m */
    public String f47247m;

    public C16101Z8() {
        m54528a();
    }

    /* renamed from: b */
    public static C16101Z8[] m54527b() {
        if (f47234n == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47234n == null) {
                        f47234n = new C16101Z8[0];
                    }
                } finally {
                }
            }
        }
        return f47234n;
    }

    /* renamed from: a */
    public final C16101Z8 m54528a() {
        this.f47235a = "";
        this.f47236b = "";
        this.f47237c = "";
        this.f47238d = 0;
        this.f47239e = "";
        this.f47240f = "";
        this.f47241g = false;
        this.f47242h = 0;
        this.f47243i = "";
        this.f47244j = "";
        this.f47245k = 0;
        this.f47246l = C16077Y8.m54491b();
        this.f47247m = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.f47235a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f47235a);
        }
        if (!this.f47236b.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.f47236b);
        }
        if (!this.f47237c.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(4, this.f47237c);
        }
        int i11 = this.f47238d;
        if (i11 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(5, i11);
        }
        if (!this.f47239e.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(10, this.f47239e);
        }
        if (!this.f47240f.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(15, this.f47240f);
        }
        boolean z11 = this.f47241g;
        if (z11) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(17, z11);
        }
        int i12 = this.f47242h;
        if (i12 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(18, i12);
        }
        if (!this.f47243i.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(19, this.f47243i);
        }
        if (!this.f47244j.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(21, this.f47244j);
        }
        int i13 = this.f47245k;
        if (i13 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(22, i13);
        }
        C16077Y8[] c16077y8Arr = this.f47246l;
        if (c16077y8Arr != null && c16077y8Arr.length > 0) {
            int i14 = 0;
            while (true) {
                C16077Y8[] c16077y8Arr2 = this.f47246l;
                if (i14 >= c16077y8Arr2.length) {
                    break;
                }
                C16077Y8 c16077y8 = c16077y8Arr2[i14];
                if (c16077y8 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(23, c16077y8) + iComputeSerializedSize;
                }
                i14++;
            }
        }
        return !this.f47247m.equals("") ? CodedOutputByteBufferNano.computeStringSize(24, this.f47247m) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f47235a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f47235a);
        }
        if (!this.f47236b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f47236b);
        }
        if (!this.f47237c.equals("")) {
            codedOutputByteBufferNano.writeString(4, this.f47237c);
        }
        int i11 = this.f47238d;
        if (i11 != 0) {
            codedOutputByteBufferNano.writeUInt32(5, i11);
        }
        if (!this.f47239e.equals("")) {
            codedOutputByteBufferNano.writeString(10, this.f47239e);
        }
        if (!this.f47240f.equals("")) {
            codedOutputByteBufferNano.writeString(15, this.f47240f);
        }
        boolean z11 = this.f47241g;
        if (z11) {
            codedOutputByteBufferNano.writeBool(17, z11);
        }
        int i12 = this.f47242h;
        if (i12 != 0) {
            codedOutputByteBufferNano.writeUInt32(18, i12);
        }
        if (!this.f47243i.equals("")) {
            codedOutputByteBufferNano.writeString(19, this.f47243i);
        }
        if (!this.f47244j.equals("")) {
            codedOutputByteBufferNano.writeString(21, this.f47244j);
        }
        int i13 = this.f47245k;
        if (i13 != 0) {
            codedOutputByteBufferNano.writeUInt32(22, i13);
        }
        C16077Y8[] c16077y8Arr = this.f47246l;
        if (c16077y8Arr != null && c16077y8Arr.length > 0) {
            int i14 = 0;
            while (true) {
                C16077Y8[] c16077y8Arr2 = this.f47246l;
                if (i14 >= c16077y8Arr2.length) {
                    break;
                }
                C16077Y8 c16077y8 = c16077y8Arr2[i14];
                if (c16077y8 != null) {
                    codedOutputByteBufferNano.writeMessage(23, c16077y8);
                }
                i14++;
            }
        }
        if (!this.f47247m.equals("")) {
            codedOutputByteBufferNano.writeString(24, this.f47247m);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    /* renamed from: b */
    public static C16101Z8 m54526b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16101Z8().mergeFrom(codedInputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16101Z8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            switch (tag) {
                case 0:
                    break;
                case 10:
                    this.f47235a = codedInputByteBufferNano.readString();
                    break;
                case 18:
                    this.f47236b = codedInputByteBufferNano.readString();
                    break;
                case 34:
                    this.f47237c = codedInputByteBufferNano.readString();
                    break;
                case 40:
                    this.f47238d = codedInputByteBufferNano.readUInt32();
                    break;
                case 82:
                    this.f47239e = codedInputByteBufferNano.readString();
                    break;
                case SecExceptionCode.SEC_ERROR_INIT_NO_DATA_FILE /* 122 */:
                    this.f47240f = codedInputByteBufferNano.readString();
                    break;
                case SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR /* 136 */:
                    this.f47241g = codedInputByteBufferNano.readBool();
                    break;
                case 144:
                    this.f47242h = codedInputByteBufferNano.readUInt32();
                    break;
                case 154:
                    this.f47243i = codedInputByteBufferNano.readString();
                    break;
                case 170:
                    this.f47244j = codedInputByteBufferNano.readString();
                    break;
                case 176:
                    this.f47245k = codedInputByteBufferNano.readUInt32();
                    break;
                case 186:
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 186);
                    C16077Y8[] c16077y8Arr = this.f47246l;
                    int length = c16077y8Arr == null ? 0 : c16077y8Arr.length;
                    int i11 = repeatedFieldArrayLength + length;
                    C16077Y8[] c16077y8Arr2 = new C16077Y8[i11];
                    if (length != 0) {
                        System.arraycopy(c16077y8Arr, 0, c16077y8Arr2, 0, length);
                    }
                    while (length < i11 - 1) {
                        C16077Y8 c16077y8 = new C16077Y8();
                        c16077y8Arr2[length] = c16077y8;
                        codedInputByteBufferNano.readMessage(c16077y8);
                        codedInputByteBufferNano.readTag();
                        length++;
                    }
                    C16077Y8 c16077y82 = new C16077Y8();
                    c16077y8Arr2[length] = c16077y82;
                    codedInputByteBufferNano.readMessage(c16077y82);
                    this.f47246l = c16077y8Arr2;
                    break;
                case 194:
                    this.f47247m = codedInputByteBufferNano.readString();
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
    public static C16101Z8 m54525a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16101Z8) MessageNano.mergeFrom(new C16101Z8(), bArr);
    }
}
