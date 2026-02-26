package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.o8 */
/* loaded from: classes6.dex */
public final class C16476o8 extends MessageNano {

    /* renamed from: e */
    public static volatile C16476o8[] f48285e;

    /* renamed from: a */
    public byte[] f48286a;

    /* renamed from: b */
    public C16201d8 f48287b;

    /* renamed from: c */
    public byte[] f48288c;

    /* renamed from: d */
    public C16351j8 f48289d;

    public C16476o8() {
        m55203a();
    }

    /* renamed from: b */
    public static C16476o8[] m55202b() {
        if (f48285e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48285e == null) {
                        f48285e = new C16476o8[0];
                    }
                } finally {
                }
            }
        }
        return f48285e;
    }

    /* renamed from: a */
    public final C16476o8 m55203a() {
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f48286a = bArr;
        this.f48287b = null;
        this.f48288c = bArr;
        this.f48289d = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        byte[] bArr = this.f48286a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f48286a);
        }
        C16201d8 c16201d8 = this.f48287b;
        if (c16201d8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c16201d8);
        }
        if (!Arrays.equals(this.f48288c, bArr2)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(3, this.f48288c);
        }
        C16351j8 c16351j8 = this.f48289d;
        return c16351j8 != null ? CodedOutputByteBufferNano.computeMessageSize(4, c16351j8) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        byte[] bArr = this.f48286a;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(1, this.f48286a);
        }
        C16201d8 c16201d8 = this.f48287b;
        if (c16201d8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c16201d8);
        }
        if (!Arrays.equals(this.f48288c, bArr2)) {
            codedOutputByteBufferNano.writeBytes(3, this.f48288c);
        }
        C16351j8 c16351j8 = this.f48289d;
        if (c16351j8 != null) {
            codedOutputByteBufferNano.writeMessage(4, c16351j8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16476o8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f48286a = codedInputByteBufferNano.readBytes();
            } else if (tag == 18) {
                if (this.f48287b == null) {
                    this.f48287b = new C16201d8();
                }
                codedInputByteBufferNano.readMessage(this.f48287b);
            } else if (tag == 26) {
                this.f48288c = codedInputByteBufferNano.readBytes();
            } else if (tag != 34) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                if (this.f48289d == null) {
                    this.f48289d = new C16351j8();
                }
                codedInputByteBufferNano.readMessage(this.f48289d);
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16476o8 m55201b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16476o8().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16476o8 m55200a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16476o8) MessageNano.mergeFrom(new C16476o8(), bArr);
    }
}
