package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.s8 */
/* loaded from: classes6.dex */
public final class C16576s8 extends MessageNano {

    /* renamed from: g */
    public static final int f48529g = 0;

    /* renamed from: h */
    public static final int f48530h = 1;

    /* renamed from: i */
    public static final int f48531i = 2;

    /* renamed from: j */
    public static final int f48532j = 3;

    /* renamed from: k */
    public static final int f48533k = 4;

    /* renamed from: l */
    public static final int f48534l = 5;

    /* renamed from: m */
    public static final int f48535m = 6;

    /* renamed from: n */
    public static final int f48536n = 7;

    /* renamed from: o */
    public static volatile C16576s8[] f48537o;

    /* renamed from: a */
    public int f48538a;

    /* renamed from: b */
    public C16551r8 f48539b;

    /* renamed from: c */
    public C16501p8 f48540c;

    /* renamed from: d */
    public C16526q8 f48541d;

    /* renamed from: e */
    public C16151b8 f48542e;

    /* renamed from: f */
    public C16301h8 f48543f;

    public C16576s8() {
        m55372a();
    }

    /* renamed from: b */
    public static C16576s8[] m55371b() {
        if (f48537o == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48537o == null) {
                        f48537o = new C16576s8[0];
                    }
                } finally {
                }
            }
        }
        return f48537o;
    }

    /* renamed from: a */
    public final C16576s8 m55372a() {
        this.f48538a = 0;
        this.f48539b = null;
        this.f48540c = null;
        this.f48541d = null;
        this.f48542e = null;
        this.f48543f = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i11 = this.f48538a;
        if (i11 != 0) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i11);
        }
        C16551r8 c16551r8 = this.f48539b;
        if (c16551r8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, c16551r8);
        }
        C16501p8 c16501p8 = this.f48540c;
        if (c16501p8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, c16501p8);
        }
        C16526q8 c16526q8 = this.f48541d;
        if (c16526q8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(4, c16526q8);
        }
        C16151b8 c16151b8 = this.f48542e;
        if (c16151b8 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(5, c16151b8);
        }
        C16301h8 c16301h8 = this.f48543f;
        return c16301h8 != null ? CodedOutputByteBufferNano.computeMessageSize(6, c16301h8) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i11 = this.f48538a;
        if (i11 != 0) {
            codedOutputByteBufferNano.writeInt32(1, i11);
        }
        C16551r8 c16551r8 = this.f48539b;
        if (c16551r8 != null) {
            codedOutputByteBufferNano.writeMessage(2, c16551r8);
        }
        C16501p8 c16501p8 = this.f48540c;
        if (c16501p8 != null) {
            codedOutputByteBufferNano.writeMessage(3, c16501p8);
        }
        C16526q8 c16526q8 = this.f48541d;
        if (c16526q8 != null) {
            codedOutputByteBufferNano.writeMessage(4, c16526q8);
        }
        C16151b8 c16151b8 = this.f48542e;
        if (c16151b8 != null) {
            codedOutputByteBufferNano.writeMessage(5, c16151b8);
        }
        C16301h8 c16301h8 = this.f48543f;
        if (c16301h8 != null) {
            codedOutputByteBufferNano.writeMessage(6, c16301h8);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    /* renamed from: b */
    public static C16576s8 m55370b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16576s8().mergeFrom(codedInputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16576s8 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag != 0) {
                if (tag == 8) {
                    int int32 = codedInputByteBufferNano.readInt32();
                    switch (int32) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                            this.f48538a = int32;
                            break;
                    }
                } else if (tag == 18) {
                    if (this.f48539b == null) {
                        this.f48539b = new C16551r8();
                    }
                    codedInputByteBufferNano.readMessage(this.f48539b);
                } else if (tag == 26) {
                    if (this.f48540c == null) {
                        this.f48540c = new C16501p8();
                    }
                    codedInputByteBufferNano.readMessage(this.f48540c);
                } else if (tag == 34) {
                    if (this.f48541d == null) {
                        this.f48541d = new C16526q8();
                    }
                    codedInputByteBufferNano.readMessage(this.f48541d);
                } else if (tag == 42) {
                    if (this.f48542e == null) {
                        this.f48542e = new C16151b8();
                    }
                    codedInputByteBufferNano.readMessage(this.f48542e);
                } else if (tag != 50) {
                    if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    }
                } else {
                    if (this.f48543f == null) {
                        this.f48543f = new C16301h8();
                    }
                    codedInputByteBufferNano.readMessage(this.f48543f);
                }
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C16576s8 m55369a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16576s8) MessageNano.mergeFrom(new C16576s8(), bArr);
    }
}
