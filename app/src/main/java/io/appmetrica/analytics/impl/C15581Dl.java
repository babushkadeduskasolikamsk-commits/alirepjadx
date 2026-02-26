package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.Dl */
/* loaded from: classes6.dex */
public final class C15581Dl extends MessageNano {

    /* renamed from: g */
    public static volatile C15581Dl[] f46027g;

    /* renamed from: a */
    public boolean f46028a;

    /* renamed from: b */
    public boolean f46029b;

    /* renamed from: c */
    public boolean f46030c;

    /* renamed from: d */
    public boolean f46031d;

    /* renamed from: e */
    public boolean f46032e;

    /* renamed from: f */
    public int f46033f;

    public C15581Dl() {
        m53752a();
    }

    /* renamed from: b */
    public static C15581Dl[] m53751b() {
        if (f46027g == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f46027g == null) {
                        f46027g = new C15581Dl[0];
                    }
                } finally {
                }
            }
        }
        return f46027g;
    }

    /* renamed from: a */
    public final C15581Dl m53752a() {
        this.f46028a = false;
        this.f46029b = false;
        this.f46030c = false;
        this.f46031d = false;
        this.f46032e = false;
        this.f46033f = -1;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeBoolSize = CodedOutputByteBufferNano.computeBoolSize(4, this.f46031d) + CodedOutputByteBufferNano.computeBoolSize(3, this.f46030c) + CodedOutputByteBufferNano.computeBoolSize(2, this.f46029b) + CodedOutputByteBufferNano.computeBoolSize(1, this.f46028a) + super.computeSerializedSize();
        boolean z11 = this.f46032e;
        if (z11) {
            iComputeBoolSize += CodedOutputByteBufferNano.computeBoolSize(5, z11);
        }
        int i11 = this.f46033f;
        return i11 != -1 ? CodedOutputByteBufferNano.computeInt32Size(6, i11) + iComputeBoolSize : iComputeBoolSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeBool(1, this.f46028a);
        codedOutputByteBufferNano.writeBool(2, this.f46029b);
        codedOutputByteBufferNano.writeBool(3, this.f46030c);
        codedOutputByteBufferNano.writeBool(4, this.f46031d);
        boolean z11 = this.f46032e;
        if (z11) {
            codedOutputByteBufferNano.writeBool(5, z11);
        }
        int i11 = this.f46033f;
        if (i11 != -1) {
            codedOutputByteBufferNano.writeInt32(6, i11);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    /* renamed from: b */
    public static C15581Dl m53750b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C15581Dl().mergeFrom(codedInputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15581Dl mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 8) {
                this.f46028a = codedInputByteBufferNano.readBool();
            } else if (tag == 16) {
                this.f46029b = codedInputByteBufferNano.readBool();
            } else if (tag == 24) {
                this.f46030c = codedInputByteBufferNano.readBool();
            } else if (tag == 32) {
                this.f46031d = codedInputByteBufferNano.readBool();
            } else if (tag == 40) {
                this.f46032e = codedInputByteBufferNano.readBool();
            } else if (tag != 48) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == -1 || int32 == 0 || int32 == 1) {
                    this.f46033f = int32;
                }
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C15581Dl m53749a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C15581Dl) MessageNano.mergeFrom(new C15581Dl(), bArr);
    }
}
