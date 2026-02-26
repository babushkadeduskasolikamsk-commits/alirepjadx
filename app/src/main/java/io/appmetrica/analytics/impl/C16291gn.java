package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: io.appmetrica.analytics.impl.gn */
/* loaded from: classes6.dex */
public final class C16291gn extends MessageNano {

    /* renamed from: e */
    public static volatile C16291gn[] f47783e;

    /* renamed from: a */
    public byte[] f47784a;

    /* renamed from: b */
    public double f47785b;

    /* renamed from: c */
    public double f47786c;

    /* renamed from: d */
    public boolean f47787d;

    public C16291gn() {
        m54903a();
    }

    /* renamed from: b */
    public static C16291gn[] m54902b() {
        if (f47783e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47783e == null) {
                        f47783e = new C16291gn[0];
                    }
                } finally {
                }
            }
        }
        return f47783e;
    }

    /* renamed from: a */
    public final C16291gn m54903a() {
        this.f47784a = WireFormatNano.EMPTY_BYTES;
        this.f47785b = 0.0d;
        this.f47786c = 0.0d;
        this.f47787d = false;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!Arrays.equals(this.f47784a, WireFormatNano.EMPTY_BYTES)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(1, this.f47784a);
        }
        if (Double.doubleToLongBits(this.f47785b) != Double.doubleToLongBits(0.0d)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeDoubleSize(2, this.f47785b);
        }
        if (Double.doubleToLongBits(this.f47786c) != Double.doubleToLongBits(0.0d)) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeDoubleSize(3, this.f47786c);
        }
        boolean z11 = this.f47787d;
        return z11 ? CodedOutputByteBufferNano.computeBoolSize(4, z11) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!Arrays.equals(this.f47784a, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(1, this.f47784a);
        }
        if (Double.doubleToLongBits(this.f47785b) != Double.doubleToLongBits(0.0d)) {
            codedOutputByteBufferNano.writeDouble(2, this.f47785b);
        }
        if (Double.doubleToLongBits(this.f47786c) != Double.doubleToLongBits(0.0d)) {
            codedOutputByteBufferNano.writeDouble(3, this.f47786c);
        }
        boolean z11 = this.f47787d;
        if (z11) {
            codedOutputByteBufferNano.writeBool(4, z11);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16291gn mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f47784a = codedInputByteBufferNano.readBytes();
            } else if (tag == 17) {
                this.f47785b = codedInputByteBufferNano.readDouble();
            } else if (tag == 25) {
                this.f47786c = codedInputByteBufferNano.readDouble();
            } else if (tag != 32) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f47787d = codedInputByteBufferNano.readBool();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16291gn m54901b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16291gn().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16291gn m54900a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16291gn) MessageNano.mergeFrom(new C16291gn(), bArr);
    }
}
