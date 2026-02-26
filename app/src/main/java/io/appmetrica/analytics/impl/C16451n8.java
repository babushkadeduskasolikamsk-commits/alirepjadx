package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.n8 */
/* loaded from: classes6.dex */
public final class C16451n8 extends MessageNano {

    /* renamed from: d */
    public static volatile C16451n8[] f48232d;

    /* renamed from: a */
    public byte[] f48233a;

    /* renamed from: b */
    public byte[] f48234b;

    /* renamed from: c */
    public C16476o8 f48235c;

    public C16451n8() {
        m55161a();
    }

    /* renamed from: b */
    public static C16451n8[] m55160b() {
        if (f48232d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48232d == null) {
                        f48232d = new C16451n8[0];
                    }
                } finally {
                }
            }
        }
        return f48232d;
    }

    /* renamed from: a */
    public final C16451n8 m55161a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f48233a = bArr;
        this.f48234b = bArr;
        this.f48235c = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.f48233a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f48233a);
        }
        if (!Arrays.equals(this.f48234b, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(2, this.f48234b);
        }
        C16476o8 c16476o8 = this.f48235c;
        return c16476o8 != null ? CodedOutputByteBufferNano.computeMessageSize(3, c16476o8) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        byte[] bArr = this.f48233a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.f48233a);
        }
        if (!Arrays.equals(this.f48234b, bArr2)) {
            codedOutputByteBufferNano.writeBytes(2, this.f48234b);
        }
        C16476o8 c16476o8 = this.f48235c;
        if (c16476o8 != null) {
            codedOutputByteBufferNano.writeMessage(3, c16476o8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16451n8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f48233a = codedInputByteBufferNano.readBytes();
            } else if (tag == 18) {
                this.f48234b = codedInputByteBufferNano.readBytes();
            } else if (tag != 26) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                if (this.f48235c == null) {
                    this.f48235c = new C16476o8();
                }
                codedInputByteBufferNano.readMessage(this.f48235c);
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16451n8 m55159b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16451n8().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16451n8 m55158a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16451n8) MessageNano.mergeFrom(new C16451n8(), bArr);
    }
}
