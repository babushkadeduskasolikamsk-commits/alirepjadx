package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.wl */
/* loaded from: classes6.dex */
public final class C16689wl extends MessageNano {

    /* renamed from: b */
    public static volatile C16689wl[] f48832b;

    /* renamed from: a */
    public String f48833a;

    public C16689wl() {
        m55550a();
    }

    /* renamed from: b */
    public static C16689wl[] m55549b() {
        if (f48832b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48832b == null) {
                        f48832b = new C16689wl[0];
                    }
                } finally {
                }
            }
        }
        return f48832b;
    }

    /* renamed from: a */
    public final C16689wl m55550a() {
        this.f48833a = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        return !this.f48833a.equals("") ? CodedOutputByteBufferNano.computeStringSize(1, this.f48833a) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f48833a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f48833a);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16689wl mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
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
                this.f48833a = codedInputByteBufferNano.readString();
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C16689wl m55547a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16689wl) MessageNano.mergeFrom(new C16689wl(), bArr);
    }

    /* renamed from: b */
    public static C16689wl m55548b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16689wl().mergeFrom(codedInputByteBufferNano);
    }
}
