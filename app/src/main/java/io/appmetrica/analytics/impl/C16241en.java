package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.en */
/* loaded from: classes6.dex */
public final class C16241en extends MessageNano {

    /* renamed from: e */
    public static final int f47620e = 0;

    /* renamed from: f */
    public static final int f47621f = 1;

    /* renamed from: g */
    public static final int f47622g = 2;

    /* renamed from: h */
    public static final int f47623h = 3;

    /* renamed from: i */
    public static volatile C16241en[] f47624i;

    /* renamed from: a */
    public byte[] f47625a;

    /* renamed from: b */
    public int f47626b;

    /* renamed from: c */
    public C16266fn f47627c;

    /* renamed from: d */
    public C16291gn f47628d;

    public C16241en() {
        m54776a();
    }

    /* renamed from: b */
    public static C16241en[] m54775b() {
        if (f47624i == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47624i == null) {
                        f47624i = new C16241en[0];
                    }
                } finally {
                }
            }
        }
        return f47624i;
    }

    /* renamed from: a */
    public final C16241en m54776a() {
        this.f47625a = WireFormatNano.EMPTY_BYTES;
        this.f47626b = 0;
        this.f47627c = null;
        this.f47628d = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeInt32Size = CodedOutputByteBufferNano.computeInt32Size(2, this.f47626b) + CodedOutputByteBufferNano.computeBytesSize(1, this.f47625a) + super.computeSerializedSize();
        C16266fn c16266fn = this.f47627c;
        if (c16266fn != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(3, c16266fn);
        }
        C16291gn c16291gn = this.f47628d;
        return c16291gn != null ? CodedOutputByteBufferNano.computeMessageSize(4, c16291gn) + iComputeInt32Size : iComputeInt32Size;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeBytes(1, this.f47625a);
        codedOutputByteBufferNano.writeInt32(2, this.f47626b);
        C16266fn c16266fn = this.f47627c;
        if (c16266fn != null) {
            codedOutputByteBufferNano.writeMessage(3, c16266fn);
        }
        C16291gn c16291gn = this.f47628d;
        if (c16291gn != null) {
            codedOutputByteBufferNano.writeMessage(4, c16291gn);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16241en mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f47625a = codedInputByteBufferNano.readBytes();
            } else if (tag == 16) {
                int int32 = codedInputByteBufferNano.readInt32();
                if (int32 == 0 || int32 == 1 || int32 == 2 || int32 == 3) {
                    this.f47626b = int32;
                }
            } else if (tag == 26) {
                if (this.f47627c == null) {
                    this.f47627c = new C16266fn();
                }
                codedInputByteBufferNano.readMessage(this.f47627c);
            } else if (tag != 34) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                if (this.f47628d == null) {
                    this.f47628d = new C16291gn();
                }
                codedInputByteBufferNano.readMessage(this.f47628d);
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16241en m54774b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16241en().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16241en m54773a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16241en) MessageNano.mergeFrom(new C16241en(), bArr);
    }
}
