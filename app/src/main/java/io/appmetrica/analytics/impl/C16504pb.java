package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.pb */
/* loaded from: classes6.dex */
public final class C16504pb extends MessageNano {

    /* renamed from: f */
    public static volatile C16504pb[] f48349f;

    /* renamed from: a */
    public String f48350a;

    /* renamed from: b */
    public String f48351b;

    /* renamed from: c */
    public boolean f48352c;

    /* renamed from: d */
    public String f48353d;

    /* renamed from: e */
    public String f48354e;

    public C16504pb() {
        m55235a();
    }

    /* renamed from: b */
    public static C16504pb[] m55234b() {
        if (f48349f == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48349f == null) {
                        f48349f = new C16504pb[0];
                    }
                } finally {
                }
            }
        }
        return f48349f;
    }

    /* renamed from: a */
    public final C16504pb m55235a() {
        this.f48350a = "";
        this.f48351b = "";
        this.f48352c = false;
        this.f48353d = "";
        this.f48354e = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.f48350a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f48350a);
        }
        if (!this.f48351b.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(19, this.f48351b);
        }
        boolean z11 = this.f48352c;
        if (z11) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(22, z11);
        }
        if (!this.f48353d.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(25, this.f48353d);
        }
        return !this.f48354e.equals("") ? CodedOutputByteBufferNano.computeStringSize(26, this.f48354e) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f48350a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f48350a);
        }
        if (!this.f48351b.equals("")) {
            codedOutputByteBufferNano.writeString(19, this.f48351b);
        }
        boolean z11 = this.f48352c;
        if (z11) {
            codedOutputByteBufferNano.writeBool(22, z11);
        }
        if (!this.f48353d.equals("")) {
            codedOutputByteBufferNano.writeString(25, this.f48353d);
        }
        if (!this.f48354e.equals("")) {
            codedOutputByteBufferNano.writeString(26, this.f48354e);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    /* renamed from: b */
    public static C16504pb m55233b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16504pb().mergeFrom(codedInputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16504pb mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f48350a = codedInputByteBufferNano.readString();
            } else if (tag == 154) {
                this.f48351b = codedInputByteBufferNano.readString();
            } else if (tag == 176) {
                this.f48352c = codedInputByteBufferNano.readBool();
            } else if (tag == 202) {
                this.f48353d = codedInputByteBufferNano.readString();
            } else if (tag != 210) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                this.f48354e = codedInputByteBufferNano.readString();
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C16504pb m55232a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16504pb) MessageNano.mergeFrom(new C16504pb(), bArr);
    }
}
