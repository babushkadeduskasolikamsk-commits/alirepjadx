package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.Qj */
/* loaded from: classes6.dex */
public final class C15897Qj extends MessageNano {

    /* renamed from: b */
    public static volatile C15897Qj[] f46742b;

    /* renamed from: a */
    public C15920Rj[] f46743a;

    public C15897Qj() {
        m54155a();
    }

    /* renamed from: b */
    public static C15897Qj[] m54154b() {
        if (f46742b == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f46742b == null) {
                        f46742b = new C15897Qj[0];
                    }
                } finally {
                }
            }
        }
        return f46742b;
    }

    /* renamed from: a */
    public final C15897Qj m54155a() {
        this.f46743a = C15920Rj.m54200b();
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        C15920Rj[] c15920RjArr = this.f46743a;
        if (c15920RjArr != null && c15920RjArr.length > 0) {
            int i11 = 0;
            while (true) {
                C15920Rj[] c15920RjArr2 = this.f46743a;
                if (i11 >= c15920RjArr2.length) {
                    break;
                }
                C15920Rj c15920Rj = c15920RjArr2[i11];
                if (c15920Rj != null) {
                    iComputeSerializedSize = CodedOutputByteBufferNano.computeMessageSize(1, c15920Rj) + iComputeSerializedSize;
                }
                i11++;
            }
        }
        return iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        C15920Rj[] c15920RjArr = this.f46743a;
        if (c15920RjArr != null && c15920RjArr.length > 0) {
            int i11 = 0;
            while (true) {
                C15920Rj[] c15920RjArr2 = this.f46743a;
                if (i11 >= c15920RjArr2.length) {
                    break;
                }
                C15920Rj c15920Rj = c15920RjArr2[i11];
                if (c15920Rj != null) {
                    codedOutputByteBufferNano.writeMessage(1, c15920Rj);
                }
                i11++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15897Qj mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag != 10) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 10);
                C15920Rj[] c15920RjArr = this.f46743a;
                int length = c15920RjArr == null ? 0 : c15920RjArr.length;
                int i11 = repeatedFieldArrayLength + length;
                C15920Rj[] c15920RjArr2 = new C15920Rj[i11];
                if (length != 0) {
                    System.arraycopy(c15920RjArr, 0, c15920RjArr2, 0, length);
                }
                while (length < i11 - 1) {
                    C15920Rj c15920Rj = new C15920Rj();
                    c15920RjArr2[length] = c15920Rj;
                    codedInputByteBufferNano.readMessage(c15920Rj);
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                C15920Rj c15920Rj2 = new C15920Rj();
                c15920RjArr2[length] = c15920Rj2;
                codedInputByteBufferNano.readMessage(c15920Rj2);
                this.f46743a = c15920RjArr2;
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C15897Qj m54153b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C15897Qj().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C15897Qj m54152a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C15897Qj) MessageNano.mergeFrom(new C15897Qj(), bArr);
    }
}
