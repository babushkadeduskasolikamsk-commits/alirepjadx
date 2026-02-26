package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.G8 */
/* loaded from: classes6.dex */
public final class C15643G8 extends MessageNano {

    /* renamed from: c */
    public static volatile C15643G8[] f46145c;

    /* renamed from: a */
    public String f46146a;

    /* renamed from: b */
    public byte[] f46147b;

    public C15643G8() {
        m53820a();
    }

    /* renamed from: b */
    public static C15643G8[] m53819b() {
        if (f46145c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f46145c == null) {
                        f46145c = new C15643G8[0];
                    }
                } finally {
                }
            }
        }
        return f46145c;
    }

    /* renamed from: a */
    public final C15643G8 m53820a() {
        this.f46146a = "";
        this.f46147b = WireFormatNano.EMPTY_BYTES;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.f46146a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f46146a);
        }
        return !Arrays.equals(this.f46147b, WireFormatNano.EMPTY_BYTES) ? CodedOutputByteBufferNano.computeBytesSize(2, this.f46147b) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f46146a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f46146a);
        }
        if (!Arrays.equals(this.f46147b, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(2, this.f46147b);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15643G8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f46146a = codedInputByteBufferNano.readString();
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f46147b = codedInputByteBufferNano.readBytes();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C15643G8 m53818b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C15643G8().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C15643G8 m53817a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C15643G8) MessageNano.mergeFrom(new C15643G8(), bArr);
    }
}
