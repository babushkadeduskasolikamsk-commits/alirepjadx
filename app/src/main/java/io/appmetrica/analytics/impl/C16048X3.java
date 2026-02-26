package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.X3 */
/* loaded from: classes6.dex */
public final class C16048X3 extends MessageNano {

    /* renamed from: c */
    public static final int f47055c = 0;

    /* renamed from: d */
    public static final int f47056d = 1;

    /* renamed from: e */
    public static final int f47057e = 2;

    /* renamed from: f */
    public static final int f47058f = 3;

    /* renamed from: g */
    public static volatile C16048X3[] f47059g;

    /* renamed from: a */
    public C15976U3 f47060a;

    /* renamed from: b */
    public C15976U3[] f47061b;

    public C16048X3() {
        m54412a();
    }

    /* renamed from: b */
    public static C16048X3[] m54411b() {
        if (f47059g == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f47059g == null) {
                        f47059g = new C16048X3[0];
                    }
                } finally {
                }
            }
        }
        return f47059g;
    }

    /* renamed from: a */
    public final C16048X3 m54412a() {
        this.f47060a = null;
        this.f47061b = C15976U3.m54315b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C15976U3 c15976u3 = this.f47060a;
        if (c15976u3 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c15976u3);
        }
        C15976U3[] c15976u3Arr = this.f47061b;
        if (c15976u3Arr != null && c15976u3Arr.length > 0) {
            int i11 = 0;
            while (true) {
                C15976U3[] c15976u3Arr2 = this.f47061b;
                if (i11 >= c15976u3Arr2.length) {
                    break;
                }
                C15976U3 c15976u32 = c15976u3Arr2[i11];
                if (c15976u32 != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(2, c15976u32) + iComputeSerializedSize;
                }
                i11++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C15976U3 c15976u3 = this.f47060a;
        if (c15976u3 != null) {
            codedOutputByteBufferNano.writeMessage(1, c15976u3);
        }
        C15976U3[] c15976u3Arr = this.f47061b;
        if (c15976u3Arr != null && c15976u3Arr.length > 0) {
            int i11 = 0;
            while (true) {
                C15976U3[] c15976u3Arr2 = this.f47061b;
                if (i11 >= c15976u3Arr2.length) {
                    break;
                }
                C15976U3 c15976u32 = c15976u3Arr2[i11];
                if (c15976u32 != null) {
                    codedOutputByteBufferNano.writeMessage(2, c15976u32);
                }
                i11++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16048X3 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                if (this.f47060a == null) {
                    this.f47060a = new C15976U3();
                }
                codedInputByteBufferNano.readMessage(this.f47060a);
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                C15976U3[] c15976u3Arr = this.f47061b;
                int length = c15976u3Arr == null ? 0 : c15976u3Arr.length;
                int i11 = repeatedFieldArrayLength + length;
                C15976U3[] c15976u3Arr2 = new C15976U3[i11];
                if (length != 0) {
                    System.arraycopy(c15976u3Arr, 0, c15976u3Arr2, 0, length);
                }
                while (length < i11 - 1) {
                    C15976U3 c15976u3 = new C15976U3();
                    c15976u3Arr2[length] = c15976u3;
                    codedInputByteBufferNano.readMessage(c15976u3);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C15976U3 c15976u32 = new C15976U3();
                c15976u3Arr2[length] = c15976u32;
                codedInputByteBufferNano.readMessage(c15976u32);
                this.f47061b = c15976u3Arr2;
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16048X3 m54410b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16048X3().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16048X3 m54409a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16048X3) MessageNano.mergeFrom(new C16048X3(), bArr);
    }
}
