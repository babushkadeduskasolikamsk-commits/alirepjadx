package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.e6 */
/* loaded from: classes6.dex */
public final class C16224e6 extends MessageNano {

    /* renamed from: g */
    public static volatile C16224e6[] f47558g;

    /* renamed from: a */
    public String f47559a;

    /* renamed from: b */
    public int f47560b;

    /* renamed from: c */
    public long f47561c;

    /* renamed from: d */
    public String f47562d;

    /* renamed from: e */
    public int f47563e;

    /* renamed from: f */
    public C16199d6[] f47564f;

    public C16224e6() {
        m54731a();
    }

    /* renamed from: b */
    public static C16224e6[] m54730b() {
        if (f47558g == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47558g == null) {
                        f47558g = new C16224e6[0];
                    }
                } finally {
                }
            }
        }
        return f47558g;
    }

    /* renamed from: a */
    public final C16224e6 m54731a() {
        this.f47559a = "";
        this.f47560b = 0;
        this.f47561c = 0L;
        this.f47562d = "";
        this.f47563e = 0;
        this.f47564f = C16199d6.m54692b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSInt64Size = CodedOutputByteBufferNano.computeSInt64Size(3, this.f47561c) + CodedOutputByteBufferNano.computeSInt32Size(2, this.f47560b) + CodedOutputByteBufferNano.computeStringSize(1, this.f47559a) + super.computeSerializedSize();
        if (!this.f47562d.equals("")) {
            iComputeSInt64Size += CodedOutputByteBufferNano.computeStringSize(4, this.f47562d);
        }
        int i11 = this.f47563e;
        if (i11 != 0) {
            iComputeSInt64Size += CodedOutputByteBufferNano.computeUInt32Size(5, i11);
        }
        C16199d6[] c16199d6Arr = this.f47564f;
        if (c16199d6Arr != null && c16199d6Arr.length > 0) {
            int i12 = 0;
            while (true) {
                C16199d6[] c16199d6Arr2 = this.f47564f;
                if (i12 >= c16199d6Arr2.length) {
                    break;
                }
                C16199d6 c16199d6 = c16199d6Arr2[i12];
                if (c16199d6 != null) {
                    iComputeSInt64Size = CodedOutputByteBufferNano.computeMessageSize(6, c16199d6) + iComputeSInt64Size;
                }
                i12++;
            }
        }
        return iComputeSInt64Size;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeString(1, this.f47559a);
        codedOutputByteBufferNano.writeSInt32(2, this.f47560b);
        codedOutputByteBufferNano.writeSInt64(3, this.f47561c);
        if (!this.f47562d.equals("")) {
            codedOutputByteBufferNano.writeString(4, this.f47562d);
        }
        int i11 = this.f47563e;
        if (i11 != 0) {
            codedOutputByteBufferNano.writeUInt32(5, i11);
        }
        C16199d6[] c16199d6Arr = this.f47564f;
        if (c16199d6Arr != null && c16199d6Arr.length > 0) {
            int i12 = 0;
            while (true) {
                C16199d6[] c16199d6Arr2 = this.f47564f;
                if (i12 >= c16199d6Arr2.length) {
                    break;
                }
                C16199d6 c16199d6 = c16199d6Arr2[i12];
                if (c16199d6 != null) {
                    codedOutputByteBufferNano.writeMessage(6, c16199d6);
                }
                i12++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    /* renamed from: b */
    public static C16224e6 m54729b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16224e6().mergeFrom(codedInputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16224e6 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f47559a = codedInputByteBufferNano.readString();
            } else if (tag == 16) {
                this.f47560b = codedInputByteBufferNano.readSInt32();
            } else if (tag == 24) {
                this.f47561c = codedInputByteBufferNano.readSInt64();
            } else if (tag == 34) {
                this.f47562d = codedInputByteBufferNano.readString();
            } else if (tag == 40) {
                this.f47563e = codedInputByteBufferNano.readUInt32();
            } else if (tag != 50) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 50);
                C16199d6[] c16199d6Arr = this.f47564f;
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
                this.f47564f = c16199d6Arr2;
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C16224e6 m54728a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16224e6) MessageNano.mergeFrom(new C16224e6(), bArr);
    }
}
