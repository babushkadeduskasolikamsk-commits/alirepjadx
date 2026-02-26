package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.yl */
/* loaded from: classes6.dex */
public final class C16739yl extends MessageNano {

    /* renamed from: b */
    public static volatile C16739yl[] f48912b;

    /* renamed from: a */
    public C16714xl[] f48913a;

    public C16739yl() {
        m55591a();
    }

    /* renamed from: b */
    public static C16739yl[] m55590b() {
        if (f48912b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48912b == null) {
                        f48912b = new C16739yl[0];
                    }
                } finally {
                }
            }
        }
        return f48912b;
    }

    /* renamed from: a */
    public final C16739yl m55591a() {
        this.f48913a = C16714xl.m55572b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C16714xl[] c16714xlArr = this.f48913a;
        if (c16714xlArr != null && c16714xlArr.length > 0) {
            int i11 = 0;
            while (true) {
                C16714xl[] c16714xlArr2 = this.f48913a;
                if (i11 >= c16714xlArr2.length) {
                    break;
                }
                C16714xl c16714xl = c16714xlArr2[i11];
                if (c16714xl != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c16714xl) + iComputeSerializedSize;
                }
                i11++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C16714xl[] c16714xlArr = this.f48913a;
        if (c16714xlArr != null && c16714xlArr.length > 0) {
            int i11 = 0;
            while (true) {
                C16714xl[] c16714xlArr2 = this.f48913a;
                if (i11 >= c16714xlArr2.length) {
                    break;
                }
                C16714xl c16714xl = c16714xlArr2[i11];
                if (c16714xl != null) {
                    codedOutputByteBufferNano.writeMessage(1, c16714xl);
                }
                i11++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16739yl mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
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
                C16714xl[] c16714xlArr = this.f48913a;
                int length = c16714xlArr == null ? 0 : c16714xlArr.length;
                int i11 = repeatedFieldArrayLength + length;
                C16714xl[] c16714xlArr2 = new C16714xl[i11];
                if (length != 0) {
                    System.arraycopy(c16714xlArr, 0, c16714xlArr2, 0, length);
                }
                while (length < i11 - 1) {
                    C16714xl c16714xl = new C16714xl();
                    c16714xlArr2[length] = c16714xl;
                    codedInputByteBufferNano.readMessage(c16714xl);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C16714xl c16714xl2 = new C16714xl();
                c16714xlArr2[length] = c16714xl2;
                codedInputByteBufferNano.readMessage(c16714xl2);
                this.f48913a = c16714xlArr2;
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16739yl m55589b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16739yl().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16739yl m55588a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16739yl) MessageNano.mergeFrom(new C16739yl(), bArr);
    }
}
