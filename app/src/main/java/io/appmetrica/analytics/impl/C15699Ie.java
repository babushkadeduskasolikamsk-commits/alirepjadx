package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.Ie */
/* loaded from: classes6.dex */
public final class C15699Ie extends MessageNano {

    /* renamed from: d */
    public static volatile C15699Ie[] f46241d;

    /* renamed from: a */
    public String f46242a;

    /* renamed from: b */
    public String f46243b;

    /* renamed from: c */
    public int f46244c;

    public C15699Ie() {
        m53893a();
    }

    /* renamed from: b */
    public static C15699Ie[] m53892b() {
        if (f46241d == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f46241d == null) {
                        f46241d = new C15699Ie[0];
                    }
                } finally {
                }
            }
        }
        return f46241d;
    }

    /* renamed from: a */
    public final C15699Ie m53893a() {
        this.f46242a = "";
        this.f46243b = "";
        this.f46244c = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.f46242a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f46242a);
        }
        if (!this.f46243b.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.f46243b);
        }
        return CodedOutputByteBufferNano.computeInt32Size(3, this.f46244c) + iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f46242a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f46242a);
        }
        if (!this.f46243b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f46243b);
        }
        codedOutputByteBufferNano.writeInt32(3, this.f46244c);
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15699Ie mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f46242a = codedInputByteBufferNano.readString();
            } else if (tag == 18) {
                this.f46243b = codedInputByteBufferNano.readString();
            } else if (tag != 24) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2 || int32 == 3) {
                    this.f46244c = int32;
                }
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C15699Ie m53891b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C15699Ie().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C15699Ie m53890a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C15699Ie) MessageNano.mergeFrom(new C15699Ie(), bArr);
    }
}
