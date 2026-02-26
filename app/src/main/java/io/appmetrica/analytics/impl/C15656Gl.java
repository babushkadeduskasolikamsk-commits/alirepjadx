package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.Gl */
/* loaded from: classes6.dex */
public final class C15656Gl extends MessageNano {

    /* renamed from: b */
    public static volatile C15656Gl[] f46160b;

    /* renamed from: a */
    public int f46161a;

    public C15656Gl() {
        m53835a();
    }

    /* renamed from: b */
    public static C15656Gl[] m53834b() {
        if (f46160b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f46160b == null) {
                        f46160b = new C15656Gl[0];
                    }
                } finally {
                }
            }
        }
        return f46160b;
    }

    /* renamed from: a */
    public final C15656Gl m53835a() {
        this.f46161a = 86400;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i11 = this.f46161a;
        return i11 != 86400 ? CodedOutputByteBufferNano.computeUInt32Size(1, i11) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i11 = this.f46161a;
        if (i11 != 86400) {
            codedOutputByteBufferNano.writeUInt32(1, i11);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15656Gl mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag != 8) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f46161a = codedInputByteBufferNano.readUInt32();
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C15656Gl m53832a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C15656Gl) MessageNano.mergeFrom(new C15656Gl(), bArr);
    }

    /* renamed from: b */
    public static C15656Gl m53833b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C15656Gl().mergeFrom(codedInputByteBufferNano);
    }
}
