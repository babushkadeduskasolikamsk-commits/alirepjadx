package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.Fl */
/* loaded from: classes6.dex */
public final class C15631Fl extends MessageNano {

    /* renamed from: c */
    public static volatile C15631Fl[] f46118c;

    /* renamed from: a */
    public long f46119a;

    /* renamed from: b */
    public long f46120b;

    public C15631Fl() {
        m53814a();
    }

    /* renamed from: b */
    public static C15631Fl[] m53813b() {
        if (f46118c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f46118c == null) {
                        f46118c = new C15631Fl[0];
                    }
                } finally {
                }
            }
        }
        return f46118c;
    }

    /* renamed from: a */
    public final C15631Fl m53814a() {
        this.f46119a = 86400L;
        this.f46120b = 432000L;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        return CodedOutputByteBufferNano.computeInt64Size(2, this.f46120b) + CodedOutputByteBufferNano.computeInt64Size(1, this.f46119a) + super.computeSerializedSize();
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeInt64(1, this.f46119a);
        codedOutputByteBufferNano.writeInt64(2, this.f46120b);
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15631Fl mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 8) {
                this.f46119a = codedInputByteBufferNano.readInt64();
            } else if (tag != 16) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f46120b = codedInputByteBufferNano.readInt64();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C15631Fl m53812b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C15631Fl().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C15631Fl m53811a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C15631Fl) MessageNano.mergeFrom(new C15631Fl(), bArr);
    }
}
