package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.He */
/* loaded from: classes6.dex */
public final class C15674He extends MessageNano {

    /* renamed from: f */
    public static volatile C15674He[] f46201f;

    /* renamed from: a */
    public String f46202a;

    /* renamed from: b */
    public String f46203b;

    /* renamed from: c */
    public boolean f46204c;

    /* renamed from: d */
    public boolean f46205d;

    /* renamed from: e */
    public int f46206e;

    public C15674He() {
        m53860a();
    }

    /* renamed from: b */
    public static C15674He[] m53859b() {
        if (f46201f == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f46201f == null) {
                        f46201f = new C15674He[0];
                    }
                } finally {
                }
            }
        }
        return f46201f;
    }

    /* renamed from: a */
    public final C15674He m53860a() {
        this.f46202a = "";
        this.f46203b = "";
        this.f46204c = false;
        this.f46205d = false;
        this.f46206e = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.f46202a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f46202a);
        }
        if (!this.f46203b.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.f46203b);
        }
        boolean z11 = this.f46204c;
        if (z11) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(3, z11);
        }
        boolean z12 = this.f46205d;
        if (z12) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(4, z12);
        }
        return CodedOutputByteBufferNano.computeInt32Size(5, this.f46206e) + iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f46202a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f46202a);
        }
        if (!this.f46203b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f46203b);
        }
        boolean z11 = this.f46204c;
        if (z11) {
            codedOutputByteBufferNano.writeBool(3, z11);
        }
        boolean z12 = this.f46205d;
        if (z12) {
            codedOutputByteBufferNano.writeBool(4, z12);
        }
        codedOutputByteBufferNano.writeInt32(5, this.f46206e);
        super.writeTo(codedOutputByteBufferNano);
    }

    /* renamed from: b */
    public static C15674He m53858b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C15674He().mergeFrom(codedInputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15674He mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f46202a = codedInputByteBufferNano.readString();
            } else if (tag == 18) {
                this.f46203b = codedInputByteBufferNano.readString();
            } else if (tag == 24) {
                this.f46204c = codedInputByteBufferNano.readBool();
            } else if (tag == 32) {
                this.f46205d = codedInputByteBufferNano.readBool();
            } else if (tag != 40) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2 || int32 == 3) {
                    this.f46206e = int32;
                }
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C15674He m53857a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C15674He) MessageNano.mergeFrom(new C15674He(), bArr);
    }
}
