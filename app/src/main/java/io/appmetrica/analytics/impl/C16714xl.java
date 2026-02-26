package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.xl */
/* loaded from: classes6.dex */
public final class C16714xl extends MessageNano {

    /* renamed from: c */
    public static volatile C16714xl[] f48870c;

    /* renamed from: a */
    public String f48871a;

    /* renamed from: b */
    public C16689wl f48872b;

    public C16714xl() {
        m55573a();
    }

    /* renamed from: b */
    public static C16714xl[] m55572b() {
        if (f48870c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48870c == null) {
                        f48870c = new C16714xl[0];
                    }
                } finally {
                }
            }
        }
        return f48870c;
    }

    /* renamed from: a */
    public final C16714xl m55573a() {
        this.f48871a = "";
        this.f48872b = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.f48871a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f48871a);
        }
        C16689wl c16689wl = this.f48872b;
        return c16689wl != null ? CodedOutputByteBufferNano.computeMessageSize(2, c16689wl) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f48871a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f48871a);
        }
        C16689wl c16689wl = this.f48872b;
        if (c16689wl != null) {
            codedOutputByteBufferNano.writeMessage(2, c16689wl);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16714xl mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f48871a = codedInputByteBufferNano.readString();
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                if (this.f48872b == null) {
                    this.f48872b = new C16689wl();
                }
                codedInputByteBufferNano.readMessage(this.f48872b);
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16714xl m55571b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16714xl().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16714xl m55570a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16714xl) MessageNano.mergeFrom(new C16714xl(), bArr);
    }
}
