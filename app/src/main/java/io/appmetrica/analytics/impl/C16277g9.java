package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.g9 */
/* loaded from: classes6.dex */
public final class C16277g9 extends MessageNano {

    /* renamed from: e */
    public static volatile C16277g9[] f47723e;

    /* renamed from: a */
    public long f47724a;

    /* renamed from: b */
    public int f47725b;

    /* renamed from: c */
    public long f47726c;

    /* renamed from: d */
    public boolean f47727d;

    public C16277g9() {
        m54852a();
    }

    /* renamed from: b */
    public static C16277g9[] m54851b() {
        if (f47723e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47723e == null) {
                        f47723e = new C16277g9[0];
                    }
                } finally {
                }
            }
        }
        return f47723e;
    }

    /* renamed from: a */
    public final C16277g9 m54852a() {
        this.f47724a = 0L;
        this.f47725b = 0;
        this.f47726c = 0L;
        this.f47727d = false;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSInt32Size = CodedOutputByteBufferNano.computeSInt32Size(2, this.f47725b) + CodedOutputByteBufferNano.computeUInt64Size(1, this.f47724a) + super.computeSerializedSize();
        long j11 = this.f47726c;
        if (j11 != 0) {
            iComputeSInt32Size += CodedOutputByteBufferNano.computeInt64Size(3, j11);
        }
        boolean z11 = this.f47727d;
        return z11 ? CodedOutputByteBufferNano.computeBoolSize(4, z11) + iComputeSInt32Size : iComputeSInt32Size;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeUInt64(1, this.f47724a);
        codedOutputByteBufferNano.writeSInt32(2, this.f47725b);
        long j11 = this.f47726c;
        if (j11 != 0) {
            codedOutputByteBufferNano.writeInt64(3, j11);
        }
        boolean z11 = this.f47727d;
        if (z11) {
            codedOutputByteBufferNano.writeBool(4, z11);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16277g9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 8) {
                this.f47724a = codedInputByteBufferNano.readUInt64();
            } else if (tag == 16) {
                this.f47725b = codedInputByteBufferNano.readSInt32();
            } else if (tag == 24) {
                this.f47726c = codedInputByteBufferNano.readInt64();
            } else if (tag != 32) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f47727d = codedInputByteBufferNano.readBool();
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16277g9 m54850b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16277g9().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16277g9 m54849a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16277g9) MessageNano.mergeFrom(new C16277g9(), bArr);
    }
}
