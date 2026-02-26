package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.hi */
/* loaded from: classes6.dex */
public final class C16311hi extends MessageNano {

    /* renamed from: d */
    public static volatile C16311hi[] f47838d;

    /* renamed from: a */
    public boolean f47839a;

    /* renamed from: b */
    public C16286gi f47840b;

    /* renamed from: c */
    public C16261fi f47841c;

    public C16311hi() {
        m54934a();
    }

    /* renamed from: b */
    public static C16311hi[] m54933b() {
        if (f47838d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47838d == null) {
                        f47838d = new C16311hi[0];
                    }
                } finally {
                }
            }
        }
        return f47838d;
    }

    /* renamed from: a */
    public final C16311hi m54934a() {
        this.f47839a = false;
        this.f47840b = null;
        this.f47841c = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        boolean z11 = this.f47839a;
        if (z11) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(1, z11);
        }
        C16286gi c16286gi = this.f47840b;
        if (c16286gi != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c16286gi);
        }
        C16261fi c16261fi = this.f47841c;
        return c16261fi != null ? CodedOutputByteBufferNano.computeMessageSize(3, c16261fi) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        boolean z11 = this.f47839a;
        if (z11) {
            codedOutputByteBufferNano.writeBool(1, z11);
        }
        C16286gi c16286gi = this.f47840b;
        if (c16286gi != null) {
            codedOutputByteBufferNano.writeMessage(2, c16286gi);
        }
        C16261fi c16261fi = this.f47841c;
        if (c16261fi != null) {
            codedOutputByteBufferNano.writeMessage(3, c16261fi);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16311hi mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 8) {
                this.f47839a = codedInputByteBufferNano.readBool();
            } else if (tag == 18) {
                if (this.f47840b == null) {
                    this.f47840b = new C16286gi();
                }
                codedInputByteBufferNano.readMessage(this.f47840b);
            } else if (tag != 26) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                if (this.f47841c == null) {
                    this.f47841c = new C16261fi();
                }
                codedInputByteBufferNano.readMessage(this.f47841c);
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16311hi m54932b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16311hi().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16311hi m54931a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16311hi) MessageNano.mergeFrom(new C16311hi(), bArr);
    }
}
