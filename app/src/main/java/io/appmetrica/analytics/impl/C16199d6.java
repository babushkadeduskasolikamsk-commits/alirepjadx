package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.d6 */
/* loaded from: classes6.dex */
public final class C16199d6 extends MessageNano {

    /* renamed from: g */
    public static volatile C16199d6[] f47511g;

    /* renamed from: a */
    public String f47512a;

    /* renamed from: b */
    public String f47513b;

    /* renamed from: c */
    public int f47514c;

    /* renamed from: d */
    public String f47515d;

    /* renamed from: e */
    public boolean f47516e;

    /* renamed from: f */
    public int f47517f;

    public C16199d6() {
        m54693a();
    }

    /* renamed from: b */
    public static C16199d6[] m54692b() {
        if (f47511g == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47511g == null) {
                        f47511g = new C16199d6[0];
                    }
                } finally {
                }
            }
        }
        return f47511g;
    }

    /* renamed from: a */
    public final C16199d6 m54693a() {
        this.f47512a = "";
        this.f47513b = "";
        this.f47514c = -1;
        this.f47515d = "";
        this.f47516e = false;
        this.f47517f = -1;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.f47512a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f47512a);
        }
        if (!this.f47513b.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.f47513b);
        }
        int i11 = this.f47514c;
        if (i11 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeSInt32Size(3, i11);
        }
        if (!this.f47515d.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(4, this.f47515d);
        }
        boolean z11 = this.f47516e;
        if (z11) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(5, z11);
        }
        int i12 = this.f47517f;
        return i12 != -1 ? CodedOutputByteBufferNano.computeSInt32Size(6, i12) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f47512a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f47512a);
        }
        if (!this.f47513b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f47513b);
        }
        int i11 = this.f47514c;
        if (i11 != -1) {
            codedOutputByteBufferNano.writeSInt32(3, i11);
        }
        if (!this.f47515d.equals("")) {
            codedOutputByteBufferNano.writeString(4, this.f47515d);
        }
        boolean z11 = this.f47516e;
        if (z11) {
            codedOutputByteBufferNano.writeBool(5, z11);
        }
        int i12 = this.f47517f;
        if (i12 != -1) {
            codedOutputByteBufferNano.writeSInt32(6, i12);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    /* renamed from: b */
    public static C16199d6 m54691b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16199d6().mergeFrom(codedInputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16199d6 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f47512a = codedInputByteBufferNano.readString();
            } else if (tag == 18) {
                this.f47513b = codedInputByteBufferNano.readString();
            } else if (tag == 24) {
                this.f47514c = codedInputByteBufferNano.readSInt32();
            } else if (tag == 34) {
                this.f47515d = codedInputByteBufferNano.readString();
            } else if (tag == 40) {
                this.f47516e = codedInputByteBufferNano.readBool();
            } else if (tag != 48) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f47517f = codedInputByteBufferNano.readSInt32();
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C16199d6 m54690a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16199d6) MessageNano.mergeFrom(new C16199d6(), bArr);
    }
}
