package io.appmetrica.analytics.impl;

import com.alibaba.wireless.security.SecExceptionCode;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import io.appmetrica.analytics.protobuf.nano.CodedInputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import io.appmetrica.analytics.protobuf.nano.InternalNano;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import io.appmetrica.analytics.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;
import p502q.InterfaceC20330q;
import p764y.C23082f;

/* renamed from: io.appmetrica.analytics.impl.n7 */
/* loaded from: classes6.dex */
public final class C16450n7 extends MessageNano {

    /* renamed from: s */
    public static volatile C16450n7[] f48213s;

    /* renamed from: a */
    public int f48214a;

    /* renamed from: b */
    public String f48215b;

    /* renamed from: c */
    public String f48216c;

    /* renamed from: d */
    public long f48217d;

    /* renamed from: e */
    public C16475o7 f48218e;

    /* renamed from: f */
    public String f48219f;

    /* renamed from: g */
    public String f48220g;

    /* renamed from: h */
    public long f48221h;

    /* renamed from: i */
    public int f48222i;

    /* renamed from: j */
    public int f48223j;

    /* renamed from: k */
    public String f48224k;

    /* renamed from: l */
    public int f48225l;

    /* renamed from: m */
    public String f48226m;

    /* renamed from: n */
    public int f48227n;

    /* renamed from: o */
    public int f48228o;

    /* renamed from: p */
    public int f48229p;

    /* renamed from: q */
    public int f48230q;

    /* renamed from: r */
    public byte[] f48231r;

    public C16450n7() {
        m55156a();
    }

    /* renamed from: b */
    public static C16450n7[] m55155b() {
        if (f48213s == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48213s == null) {
                        f48213s = new C16450n7[0];
                    }
                } finally {
                }
            }
        }
        return f48213s;
    }

    /* renamed from: a */
    public final C16450n7 m55156a() {
        this.f48214a = -1;
        this.f48215b = "";
        this.f48216c = "";
        this.f48217d = -1L;
        this.f48218e = null;
        this.f48219f = "";
        this.f48220g = "";
        this.f48221h = -1L;
        this.f48222i = -1;
        this.f48223j = -1;
        this.f48224k = "";
        this.f48225l = -1;
        this.f48226m = "";
        this.f48227n = -1;
        this.f48228o = -1;
        this.f48229p = -1;
        this.f48230q = -1;
        this.f48231r = WireFormatNano.EMPTY_BYTES;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i11 = this.f48214a;
        if (i11 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(1, i11);
        }
        if (!this.f48215b.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.f48215b);
        }
        if (!this.f48216c.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.f48216c);
        }
        long j11 = this.f48217d;
        if (j11 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(4, j11);
        }
        C16475o7 c16475o7 = this.f48218e;
        if (c16475o7 != null) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(5, c16475o7);
        }
        if (!this.f48219f.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(6, this.f48219f);
        }
        if (!this.f48220g.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(7, this.f48220g);
        }
        long j12 = this.f48221h;
        if (j12 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(8, j12);
        }
        int i12 = this.f48222i;
        if (i12 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(9, i12);
        }
        int i13 = this.f48223j;
        if (i13 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(10, i13);
        }
        if (!this.f48224k.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(11, this.f48224k);
        }
        int i14 = this.f48225l;
        if (i14 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(12, i14);
        }
        if (!this.f48226m.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(13, this.f48226m);
        }
        int i15 = this.f48227n;
        if (i15 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(14, i15);
        }
        int i16 = this.f48228o;
        if (i16 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(15, i16);
        }
        int i17 = this.f48229p;
        if (i17 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(16, i17);
        }
        int i18 = this.f48230q;
        if (i18 != -1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(17, i18);
        }
        return !Arrays.equals(this.f48231r, WireFormatNano.EMPTY_BYTES) ? CodedOutputByteBufferNano.computeBytesSize(18, this.f48231r) + iComputeSerializedSize : iComputeSerializedSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i11 = this.f48214a;
        if (i11 != -1) {
            codedOutputByteBufferNano.writeInt32(1, i11);
        }
        if (!this.f48215b.equals("")) {
            codedOutputByteBufferNano.writeString(2, this.f48215b);
        }
        if (!this.f48216c.equals("")) {
            codedOutputByteBufferNano.writeString(3, this.f48216c);
        }
        long j11 = this.f48217d;
        if (j11 != -1) {
            codedOutputByteBufferNano.writeInt64(4, j11);
        }
        C16475o7 c16475o7 = this.f48218e;
        if (c16475o7 != null) {
            codedOutputByteBufferNano.writeMessage(5, c16475o7);
        }
        if (!this.f48219f.equals("")) {
            codedOutputByteBufferNano.writeString(6, this.f48219f);
        }
        if (!this.f48220g.equals("")) {
            codedOutputByteBufferNano.writeString(7, this.f48220g);
        }
        long j12 = this.f48221h;
        if (j12 != -1) {
            codedOutputByteBufferNano.writeInt64(8, j12);
        }
        int i12 = this.f48222i;
        if (i12 != -1) {
            codedOutputByteBufferNano.writeInt32(9, i12);
        }
        int i13 = this.f48223j;
        if (i13 != -1) {
            codedOutputByteBufferNano.writeInt32(10, i13);
        }
        if (!this.f48224k.equals("")) {
            codedOutputByteBufferNano.writeString(11, this.f48224k);
        }
        int i14 = this.f48225l;
        if (i14 != -1) {
            codedOutputByteBufferNano.writeInt32(12, i14);
        }
        if (!this.f48226m.equals("")) {
            codedOutputByteBufferNano.writeString(13, this.f48226m);
        }
        int i15 = this.f48227n;
        if (i15 != -1) {
            codedOutputByteBufferNano.writeInt32(14, i15);
        }
        int i16 = this.f48228o;
        if (i16 != -1) {
            codedOutputByteBufferNano.writeInt32(15, i16);
        }
        int i17 = this.f48229p;
        if (i17 != -1) {
            codedOutputByteBufferNano.writeInt32(16, i17);
        }
        int i18 = this.f48230q;
        if (i18 != -1) {
            codedOutputByteBufferNano.writeInt32(17, i18);
        }
        if (!Arrays.equals(this.f48231r, WireFormatNano.EMPTY_BYTES)) {
            codedOutputByteBufferNano.writeBytes(18, this.f48231r);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    /* renamed from: b */
    public static C16450n7 m55154b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16450n7().mergeFrom(codedInputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16450n7 mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            switch (tag) {
                case 0:
                    break;
                case 8:
                    this.f48214a = codedInputByteBufferNano.readInt32();
                    break;
                case 18:
                    this.f48215b = codedInputByteBufferNano.readString();
                    break;
                case 26:
                    this.f48216c = codedInputByteBufferNano.readString();
                    break;
                case 32:
                    this.f48217d = codedInputByteBufferNano.readInt64();
                    break;
                case C16177c9.f47438O /* 42 */:
                    if (this.f48218e == null) {
                        this.f48218e = new C16475o7();
                    }
                    codedInputByteBufferNano.readMessage(this.f48218e);
                    break;
                case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                    this.f48219f = codedInputByteBufferNano.readString();
                    break;
                case 58:
                    this.f48220g = codedInputByteBufferNano.readString();
                    break;
                case 64:
                    this.f48221h = codedInputByteBufferNano.readInt64();
                    break;
                case InterfaceC20330q.FROM_UC_WEBVIEW_PAGECACHE /* 72 */:
                    this.f48222i = codedInputByteBufferNano.readInt32();
                    break;
                case 80:
                    this.f48223j = codedInputByteBufferNano.readInt32();
                    break;
                case AppMetricaDefaultValues.DEFAULT_DISPATCH_PERIOD_SECONDS /* 90 */:
                    this.f48224k = codedInputByteBufferNano.readString();
                    break;
                case 96:
                    this.f48225l = codedInputByteBufferNano.readInt32();
                    break;
                case 106:
                    this.f48226m = codedInputByteBufferNano.readString();
                    break;
                case SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED /* 112 */:
                    this.f48227n = codedInputByteBufferNano.readInt32();
                    break;
                case 120:
                    this.f48228o = codedInputByteBufferNano.readInt32();
                    break;
                case 128:
                    int int32 = codedInputByteBufferNano.readInt32();
                    if (int32 != -1 && int32 != 0 && int32 != 1) {
                        break;
                    } else {
                        this.f48229p = int32;
                        break;
                    }
                    break;
                case SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR /* 136 */:
                    this.f48230q = codedInputByteBufferNano.readInt32();
                    break;
                case 146:
                    this.f48231r = codedInputByteBufferNano.readBytes();
                    break;
                default:
                    if (!WireFormatNano.parseUnknownField(codedInputByteBufferNano, tag)) {
                        break;
                    } else {
                        break;
                    }
            }
        }
        return this;
    }

    /* renamed from: a */
    public static C16450n7 m55153a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16450n7) MessageNano.mergeFrom(new C16450n7(), bArr);
    }
}
