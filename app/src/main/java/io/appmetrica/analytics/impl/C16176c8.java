package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.c8 */
/* loaded from: classes6.dex */
public final class C16176c8 extends MessageNano {

    /* renamed from: e */
    public static volatile C16176c8[] f47419e;

    /* renamed from: a */
    public C16401l8 f47420a;

    /* renamed from: b */
    public C16451n8 f47421b;

    /* renamed from: c */
    public C16226e8 f47422c;

    /* renamed from: d */
    public C16376k8 f47423d;

    public C16176c8() {
        m54666a();
    }

    /* renamed from: b */
    public static C16176c8[] m54665b() {
        if (f47419e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47419e == null) {
                        f47419e = new C16176c8[0];
                    }
                } finally {
                }
            }
        }
        return f47419e;
    }

    /* renamed from: a */
    public final C16176c8 m54666a() {
        this.f47420a = null;
        this.f47421b = null;
        this.f47422c = null;
        this.f47423d = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C16401l8 c16401l8 = this.f47420a;
        if (c16401l8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c16401l8);
        }
        C16451n8 c16451n8 = this.f47421b;
        if (c16451n8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c16451n8);
        }
        C16226e8 c16226e8 = this.f47422c;
        if (c16226e8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, c16226e8);
        }
        C16376k8 c16376k8 = this.f47423d;
        return c16376k8 != null ? CodedOutputByteBufferNano.computeMessageSize(4, c16376k8) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C16401l8 c16401l8 = this.f47420a;
        if (c16401l8 != null) {
            codedOutputByteBufferNano.writeMessage(1, c16401l8);
        }
        C16451n8 c16451n8 = this.f47421b;
        if (c16451n8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c16451n8);
        }
        C16226e8 c16226e8 = this.f47422c;
        if (c16226e8 != null) {
            codedOutputByteBufferNano.writeMessage(3, c16226e8);
        }
        C16376k8 c16376k8 = this.f47423d;
        if (c16376k8 != null) {
            codedOutputByteBufferNano.writeMessage(4, c16376k8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16176c8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                if (this.f47420a == null) {
                    this.f47420a = new C16401l8();
                }
                codedInputByteBufferNano.readMessage(this.f47420a);
            } else if (tag == 18) {
                if (this.f47421b == null) {
                    this.f47421b = new C16451n8();
                }
                codedInputByteBufferNano.readMessage(this.f47421b);
            } else if (tag == 26) {
                if (this.f47422c == null) {
                    this.f47422c = new C16226e8();
                }
                codedInputByteBufferNano.readMessage(this.f47422c);
            } else if (tag != 34) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                if (this.f47423d == null) {
                    this.f47423d = new C16376k8();
                }
                codedInputByteBufferNano.readMessage(this.f47423d);
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16176c8 m54664b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16176c8().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16176c8 m54663a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16176c8) MessageNano.mergeFrom(new C16176c8(), bArr);
    }
}
