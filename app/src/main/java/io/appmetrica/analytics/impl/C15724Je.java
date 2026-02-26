package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.Je */
/* loaded from: classes6.dex */
public final class C15724Je extends MessageNano {

    /* renamed from: c */
    public static final int f46343c = 0;

    /* renamed from: d */
    public static final int f46344d = 1;

    /* renamed from: e */
    public static final int f46345e = 2;

    /* renamed from: f */
    public static final int f46346f = 3;

    /* renamed from: g */
    public static volatile C15724Je[] f46347g;

    /* renamed from: a */
    public C15674He f46348a;

    /* renamed from: b */
    public C15699Ie[] f46349b;

    public C15724Je() {
        m53929a();
    }

    /* renamed from: b */
    public static C15724Je[] m53928b() {
        if (f46347g == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f46347g == null) {
                        f46347g = new C15724Je[0];
                    }
                } finally {
                }
            }
        }
        return f46347g;
    }

    /* renamed from: a */
    public final C15724Je m53929a() {
        this.f46348a = null;
        this.f46349b = C15699Ie.m53892b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C15674He c15674He = this.f46348a;
        if (c15674He != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, c15674He);
        }
        C15699Ie[] c15699IeArr = this.f46349b;
        if (c15699IeArr != null && c15699IeArr.length > 0) {
            int i11 = 0;
            while (true) {
                C15699Ie[] c15699IeArr2 = this.f46349b;
                if (i11 >= c15699IeArr2.length) {
                    break;
                }
                C15699Ie c15699Ie = c15699IeArr2[i11];
                if (c15699Ie != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(2, c15699Ie) + iComputeSerializedSize;
                }
                i11++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C15674He c15674He = this.f46348a;
        if (c15674He != null) {
            codedOutputByteBufferNano.writeMessage(1, c15674He);
        }
        C15699Ie[] c15699IeArr = this.f46349b;
        if (c15699IeArr != null && c15699IeArr.length > 0) {
            int i11 = 0;
            while (true) {
                C15699Ie[] c15699IeArr2 = this.f46349b;
                if (i11 >= c15699IeArr2.length) {
                    break;
                }
                C15699Ie c15699Ie = c15699IeArr2[i11];
                if (c15699Ie != null) {
                    codedOutputByteBufferNano.writeMessage(2, c15699Ie);
                }
                i11++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15724Je mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                if (this.f46348a == null) {
                    this.f46348a = new C15674He();
                }
                codedInputByteBufferNano.readMessage(this.f46348a);
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                C15699Ie[] c15699IeArr = this.f46349b;
                int length = c15699IeArr == null ? 0 : c15699IeArr.length;
                int i11 = repeatedFieldArrayLength + length;
                C15699Ie[] c15699IeArr2 = new C15699Ie[i11];
                if (length != 0) {
                    System.arraycopy(c15699IeArr, 0, c15699IeArr2, 0, length);
                }
                while (length < i11 - 1) {
                    C15699Ie c15699Ie = new C15699Ie();
                    c15699IeArr2[length] = c15699Ie;
                    codedInputByteBufferNano.readMessage(c15699Ie);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C15699Ie c15699Ie2 = new C15699Ie();
                c15699IeArr2[length] = c15699Ie2;
                codedInputByteBufferNano.readMessage(c15699Ie2);
                this.f46349b = c15699IeArr2;
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C15724Je m53927b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C15724Je().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C15724Je m53926a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C15724Je) MessageNano.mergeFrom(new C15724Je(), bArr);
    }
}
