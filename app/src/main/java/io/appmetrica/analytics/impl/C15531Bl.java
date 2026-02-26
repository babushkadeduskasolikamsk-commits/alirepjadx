package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.Bl */
/* loaded from: classes6.dex */
public final class C15531Bl extends MessageNano {

    /* renamed from: c */
    public static volatile C15531Bl[] f45935c;

    /* renamed from: a */
    public String f45936a;

    /* renamed from: b */
    public String[] f45937b;

    public C15531Bl() {
        m53693a();
    }

    /* renamed from: b */
    public static C15531Bl[] m53692b() {
        if (f45935c == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f45935c == null) {
                        f45935c = new C15531Bl[0];
                    }
                } finally {
                }
            }
        }
        return f45935c;
    }

    /* renamed from: a */
    public final C15531Bl m53693a() {
        this.f45936a = "";
        this.f45937b = WireFormatNano.EMPTY_STRING_ARRAY;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.f45936a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f45936a);
        }
        String[] strArr = this.f45937b;
        if (strArr == null || strArr.length <= 0) {
            return iComputeSerializedSize;
        }
        int i11 = 0;
        int iComputeStringSizeNoTag = 0;
        int i12 = 0;
        while (true) {
            String[] strArr2 = this.f45937b;
            if (i11 >= strArr2.length) {
                return iComputeSerializedSize + iComputeStringSizeNoTag + i12;
            }
            String str = strArr2[i11];
            if (str != null) {
                i12++;
                iComputeStringSizeNoTag = CodedOutputByteBufferNano.computeStringSizeNoTag(str) + iComputeStringSizeNoTag;
            }
            i11++;
        }
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f45936a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f45936a);
        }
        String[] strArr = this.f45937b;
        if (strArr != null && strArr.length > 0) {
            int i11 = 0;
            while (true) {
                String[] strArr2 = this.f45937b;
                if (i11 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i11];
                if (str != null) {
                    codedOutputByteBufferNano.writeString(2, str);
                }
                i11++;
            }
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15531Bl mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == 10) {
                this.f45936a = codedInputByteBufferNano.readString();
            } else if (tag != 18) {
                if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                    break;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 18);
                String[] strArr = this.f45937b;
                int length = strArr == null ? 0 : strArr.length;
                int i11 = repeatedFieldArrayLength + length;
                String[] strArr2 = new String[i11];
                if (length != 0) {
                    System.arraycopy(strArr, 0, strArr2, 0, length);
                }
                while (length < i11 - 1) {
                    strArr2[length] = codedInputByteBufferNano.readString();
                    codedInputByteBufferNano.readTag();
                    length++;
                }
                strArr2[length] = codedInputByteBufferNano.readString();
                this.f45937b = strArr2;
            }
        }
        return this;
    }

    /* renamed from: b */
    public static C15531Bl m53691b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C15531Bl().mergeFrom(codedInputByteBufferNano);
    }

    /* renamed from: a */
    public static C15531Bl m53690a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C15531Bl) MessageNano.mergeFrom(new C15531Bl(), bArr);
    }
}
