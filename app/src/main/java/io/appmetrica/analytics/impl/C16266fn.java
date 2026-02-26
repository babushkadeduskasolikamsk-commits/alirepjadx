package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.fn */
/* loaded from: classes6.dex */
public final class C16266fn extends MessageNano {

    /* renamed from: c */
    public static volatile C16266fn[] f47699c;

    /* renamed from: a */
    public boolean f47700a;

    /* renamed from: b */
    public boolean f47701b;

    public C16266fn() {
        m54832a();
    }

    /* renamed from: b */
    public static C16266fn[] m54831b() {
        if (f47699c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47699c == null) {
                        f47699c = new C16266fn[0];
                    }
                } finally {
                }
            }
        }
        return f47699c;
    }

    /* renamed from: a */
    public final C16266fn m54832a() {
        this.f47700a = false;
        this.f47701b = false;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        boolean z11 = this.f47700a;
        if (z11) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(1, z11);
        }
        boolean z12 = this.f47701b;
        return z12 ? CodedOutputByteBufferNano.computeBoolSize(2, z12) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        boolean z11 = this.f47700a;
        if (z11) {
            codedOutputByteBufferNano.writeBool(1, z11);
        }
        boolean z12 = this.f47701b;
        if (z12) {
            codedOutputByteBufferNano.writeBool(2, z12);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16266fn mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 8) {
                this.f47700a = codedInputByteBufferNano.readBool();
            } else if (tag != 16) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f47701b = codedInputByteBufferNano.readBool();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16266fn m54830b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16266fn().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16266fn m54829a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16266fn) MessageNano.mergeFrom(new C16266fn(), bArr);
    }
}
