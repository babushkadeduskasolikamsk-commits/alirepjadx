package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.El */
/* loaded from: classes6.dex */
public final class C15606El extends MessageNano {

    /* renamed from: c */
    public static volatile C15606El[] f46071c;

    /* renamed from: a */
    public String f46072a;

    /* renamed from: b */
    public byte[] f46073b;

    public C15606El() {
        m53788a();
    }

    /* renamed from: b */
    public static C15606El[] m53787b() {
        if (f46071c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f46071c == null) {
                        f46071c = new C15606El[0];
                    }
                } finally {
                }
            }
        }
        return f46071c;
    }

    /* renamed from: a */
    public final C15606El m53788a() {
        this.f46072a = "";
        this.f46073b = WireFormatNano.EMPTY_BYTES;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.f46072a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f46072a);
        }
        return !Arrays.equals(this.f46073b, WireFormatNano.EMPTY_BYTES) ? CodedOutputByteBufferNano.computeBytesSize(2, this.f46073b) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f46072a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f46072a);
        }
        if (!Arrays.equals(this.f46073b, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(2, this.f46073b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15606El mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f46072a = codedInputByteBufferNano.readString();
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f46073b = codedInputByteBufferNano.readBytes();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C15606El m53786b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C15606El().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C15606El m53785a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C15606El) MessageNano.mergeFrom(new C15606El(), bArr);
    }
}
