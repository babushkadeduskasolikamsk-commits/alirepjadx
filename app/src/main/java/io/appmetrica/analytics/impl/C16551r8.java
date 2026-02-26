package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.r8 */
/* loaded from: classes6.dex */
public final class C16551r8 extends MessageNano {

    /* renamed from: b */
    public static volatile C16551r8[] f48468b;

    /* renamed from: a */
    public C16476o8 f48469a;

    public C16551r8() {
        m55309a();
    }

    /* renamed from: b */
    public static C16551r8[] m55308b() {
        if (f48468b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48468b == null) {
                        f48468b = new C16551r8[0];
                    }
                } finally {
                }
            }
        }
        return f48468b;
    }

    /* renamed from: a */
    public final C16551r8 m55309a() {
        this.f48469a = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C16476o8 c16476o8 = this.f48469a;
        return c16476o8 != null ? CodedOutputByteBufferNano.computeMessageSize(1, c16476o8) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C16476o8 c16476o8 = this.f48469a;
        if (c16476o8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c16476o8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16551r8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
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
                if (this.f48469a == null) {
                    this.f48469a = new C16476o8();
                }
                codedInputByteBufferNano.readMessage(this.f48469a);
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16551r8 m55307b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16551r8().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16551r8 m55306a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16551r8) MessageNano.mergeFrom(new C16551r8(), bArr);
    }
}
