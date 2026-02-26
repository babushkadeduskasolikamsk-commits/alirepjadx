package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.hn */
/* loaded from: classes6.dex */
public final class C16316hn extends MessageNano {

    /* renamed from: b */
    public static volatile C16316hn[] f47855b;

    /* renamed from: a */
    public C16241en[] f47856a;

    public C16316hn() {
        m54941a();
    }

    /* renamed from: b */
    public static C16316hn[] m54940b() {
        if (f47855b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47855b == null) {
                        f47855b = new C16316hn[0];
                    }
                } finally {
                }
            }
        }
        return f47855b;
    }

    /* renamed from: a */
    public final C16316hn m54941a() {
        this.f47856a = C16241en.m54775b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C16241en[] c16241enArr = this.f47856a;
        if (c16241enArr != null && c16241enArr.length > 0) {
            int i11 = 0;
            while (true) {
                C16241en[] c16241enArr2 = this.f47856a;
                if (i11 >= c16241enArr2.length) {
                    break;
                }
                C16241en c16241en = c16241enArr2[i11];
                if (c16241en != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c16241en) + iComputeSerializedSize;
                }
                i11++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C16241en[] c16241enArr = this.f47856a;
        if (c16241enArr != null && c16241enArr.length > 0) {
            int i11 = 0;
            while (true) {
                C16241en[] c16241enArr2 = this.f47856a;
                if (i11 >= c16241enArr2.length) {
                    break;
                }
                C16241en c16241en = c16241enArr2[i11];
                if (c16241en != null) {
                    codedOutputByteBufferNano.writeMessage(1, c16241en);
                }
                i11++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16316hn mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag != 10) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                C16241en[] c16241enArr = this.f47856a;
                int length = c16241enArr == null ? 0 : c16241enArr.length;
                int i11 = repeatedFieldArrayLength + length;
                C16241en[] c16241enArr2 = new C16241en[i11];
                if (length != 0) {
                    System.arraycopy(c16241enArr, 0, c16241enArr2, 0, length);
                }
                while (length < i11 - 1) {
                    C16241en c16241en = new C16241en();
                    c16241enArr2[length] = c16241en;
                    codedInputByteBufferNano.readMessage(c16241en);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C16241en c16241en2 = new C16241en();
                c16241enArr2[length] = c16241en2;
                codedInputByteBufferNano.readMessage(c16241en2);
                this.f47856a = c16241enArr2;
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16316hn m54939b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16316hn().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16316hn m54938a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16316hn) MessageNano.mergeFrom(new C16316hn(), bArr);
    }
}
