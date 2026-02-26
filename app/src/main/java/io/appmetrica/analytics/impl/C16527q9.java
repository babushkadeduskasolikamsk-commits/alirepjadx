package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.q9 */
/* loaded from: classes6.dex */
public final class C16527q9 extends MessageNano {

    /* renamed from: e */
    public static volatile C16527q9[] f48385e;

    /* renamed from: a */
    public boolean f48386a;

    /* renamed from: b */
    public int f48387b;

    /* renamed from: c */
    public int f48388c;

    /* renamed from: d */
    public int[] f48389d;

    public C16527q9() {
        m55260a();
    }

    /* renamed from: b */
    public static C16527q9[] m55259b() {
        if (f48385e == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48385e == null) {
                        f48385e = new C16527q9[0];
                    }
                } finally {
                }
            }
        }
        return f48385e;
    }

    /* renamed from: a */
    public final C16527q9 m55260a() {
        this.f48386a = false;
        this.f48387b = 0;
        this.f48388c = 0;
        this.f48389d = WireFormatNano.EMPTY_INT_ARRAY;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeUInt32Size = CodedOutputByteBufferNano.computeUInt32Size(3, this.f48388c) + CodedOutputByteBufferNano.computeUInt32Size(2, this.f48387b) + CodedOutputByteBufferNano.computeBoolSize(1, this.f48386a) + super.computeSerializedSize();
        int[] iArr = this.f48389d;
        if (iArr == null || iArr.length <= 0) {
            return iComputeUInt32Size;
        }
        int i11 = 0;
        int iComputeInt32SizeNoTag = 0;
        while (true) {
            int[] iArr2 = this.f48389d;
            if (i11 >= iArr2.length) {
                return iComputeUInt32Size + iComputeInt32SizeNoTag + iArr2.length;
            }
            iComputeInt32SizeNoTag += CodedOutputByteBufferNano.computeInt32SizeNoTag(iArr2[i11]);
            i11++;
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        codedOutputByteBufferNano.writeBool(1, this.f48386a);
        codedOutputByteBufferNano.writeUInt32(2, this.f48387b);
        codedOutputByteBufferNano.writeUInt32(3, this.f48388c);
        int[] iArr = this.f48389d;
        if (iArr != null && iArr.length > 0) {
            int i11 = 0;
            while (true) {
                int[] iArr2 = this.f48389d;
                if (i11 >= iArr2.length) {
                    break;
                }
                codedOutputByteBufferNano.writeInt32(4, iArr2[i11]);
                i11++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16527q9 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 8) {
                this.f48386a = codedInputByteBufferNano.readBool();
            } else if (tag == 16) {
                this.f48387b = codedInputByteBufferNano.readUInt32();
            } else if (tag == 24) {
                this.f48388c = codedInputByteBufferNano.readUInt32();
            } else if (tag == 32) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 32);
                int[] iArr = this.f48389d;
                int length = iArr == null ? 0 : iArr.length;
                int i11 = repeatedFieldArrayLength + length;
                int[] iArr2 = new int[i11];
                if (length != 0) {
                    System.arraycopy(iArr, 0, iArr2, 0, length);
                }
                while (length < i11 - 1) {
                    iArr2[length] = codedInputByteBufferNano.readInt32();
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                iArr2[length] = codedInputByteBufferNano.readInt32();
                this.f48389d = iArr2;
            } else if (tag != 34) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int iPushLimit = codedInputByteBufferNano.pushLimit(codedInputByteBufferNano.readRawVarint32());
                int position = codedInputByteBufferNano.getPosition();
                int i12 = 0;
                while (codedInputByteBufferNano.getBytesUntilLimit() > 0) {
                    codedInputByteBufferNano.readInt32();
                    i12++;
                }
                codedInputByteBufferNano.rewindToPosition(position);
                int[] iArr3 = this.f48389d;
                int length2 = iArr3 == null ? 0 : iArr3.length;
                int i13 = i12 + length2;
                int[] iArr4 = new int[i13];
                if (length2 != 0) {
                    System.arraycopy(iArr3, 0, iArr4, 0, length2);
                }
                while (length2 < i13) {
                    iArr4[length2] = codedInputByteBufferNano.readInt32();
                    length2++;
                }
                this.f48389d = iArr4;
                codedInputByteBufferNano.popLimit(iPushLimit);
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C16527q9 m55258b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16527q9().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C16527q9 m55257a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16527q9) MessageNano.mergeFrom(new C16527q9(), bArr);
    }
}
