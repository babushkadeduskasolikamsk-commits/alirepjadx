package io.appmetrica.analytics.impl;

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

/* renamed from: io.appmetrica.analytics.impl.ji */
/* loaded from: classes6.dex */
public final class C16361ji extends MessageNano {

    /* renamed from: l */
    public static final int f47999l = 0;

    /* renamed from: m */
    public static final int f48000m = 1;

    /* renamed from: n */
    public static final int f48001n = 2;

    /* renamed from: o */
    public static final int f48002o = 1;

    /* renamed from: p */
    public static final int f48003p = 2;

    /* renamed from: q */
    public static volatile C16361ji[] f48004q;

    /* renamed from: a */
    public int f48005a;

    /* renamed from: b */
    public byte[] f48006b;

    /* renamed from: c */
    public byte[] f48007c;

    /* renamed from: d */
    public byte[] f48008d;

    /* renamed from: e */
    public C16236ei f48009e;

    /* renamed from: f */
    public long f48010f;

    /* renamed from: g */
    public boolean f48011g;

    /* renamed from: h */
    public int f48012h;

    /* renamed from: i */
    public int f48013i;

    /* renamed from: j */
    public C16336ii f48014j;

    /* renamed from: k */
    public C16311hi f48015k;

    public C16361ji() {
        m55029a();
    }

    /* renamed from: b */
    public static C16361ji[] m55028b() {
        if (f48004q == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f48004q == null) {
                        f48004q = new C16361ji[0];
                    }
                } finally {
                }
            }
        }
        return f48004q;
    }

    /* renamed from: a */
    public final C16361ji m55029a() {
        this.f48005a = 1;
        byte[] bArr = WireFormatNano.EMPTY_BYTES;
        this.f48006b = bArr;
        this.f48007c = bArr;
        this.f48008d = bArr;
        this.f48009e = null;
        this.f48010f = 0L;
        this.f48011g = false;
        this.f48012h = 0;
        this.f48013i = 1;
        this.f48014j = null;
        this.f48015k = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i11 = this.f48005a;
        if (i11 != 1) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeUInt32Size(1, i11);
        }
        int iComputeBytesSize = CodedOutputByteBufferNano.computeBytesSize(3, this.f48006b) + iComputeSerializedSize;
        byte[] bArr = this.f48007c;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            iComputeBytesSize += CodedOutputByteBufferNano.computeBytesSize(4, this.f48007c);
        }
        if (!Arrays.equals(this.f48008d, bArr2)) {
            iComputeBytesSize += CodedOutputByteBufferNano.computeBytesSize(5, this.f48008d);
        }
        C16236ei c16236ei = this.f48009e;
        if (c16236ei != null) {
            iComputeBytesSize += CodedOutputByteBufferNano.computeMessageSize(6, c16236ei);
        }
        long j11 = this.f48010f;
        if (j11 != 0) {
            iComputeBytesSize += CodedOutputByteBufferNano.computeInt64Size(7, j11);
        }
        boolean z11 = this.f48011g;
        if (z11) {
            iComputeBytesSize += CodedOutputByteBufferNano.computeBoolSize(8, z11);
        }
        int i12 = this.f48012h;
        if (i12 != 0) {
            iComputeBytesSize += CodedOutputByteBufferNano.computeInt32Size(9, i12);
        }
        int i13 = this.f48013i;
        if (i13 != 1) {
            iComputeBytesSize += CodedOutputByteBufferNano.computeInt32Size(10, i13);
        }
        C16336ii c16336ii = this.f48014j;
        if (c16336ii != null) {
            iComputeBytesSize += CodedOutputByteBufferNano.computeMessageSize(11, c16336ii);
        }
        C16311hi c16311hi = this.f48015k;
        return c16311hi != null ? CodedOutputByteBufferNano.computeMessageSize(12, c16311hi) + iComputeBytesSize : iComputeBytesSize;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        int i11 = this.f48005a;
        if (i11 != 1) {
            codedOutputByteBufferNano.writeUInt32(1, i11);
        }
        codedOutputByteBufferNano.writeBytes(3, this.f48006b);
        byte[] bArr = this.f48007c;
        byte[] bArr2 = WireFormatNano.EMPTY_BYTES;
        if (!Arrays.equals(bArr, bArr2)) {
            codedOutputByteBufferNano.writeBytes(4, this.f48007c);
        }
        if (!Arrays.equals(this.f48008d, bArr2)) {
            codedOutputByteBufferNano.writeBytes(5, this.f48008d);
        }
        C16236ei c16236ei = this.f48009e;
        if (c16236ei != null) {
            codedOutputByteBufferNano.writeMessage(6, c16236ei);
        }
        long j11 = this.f48010f;
        if (j11 != 0) {
            codedOutputByteBufferNano.writeInt64(7, j11);
        }
        boolean z11 = this.f48011g;
        if (z11) {
            codedOutputByteBufferNano.writeBool(8, z11);
        }
        int i12 = this.f48012h;
        if (i12 != 0) {
            codedOutputByteBufferNano.writeInt32(9, i12);
        }
        int i13 = this.f48013i;
        if (i13 != 1) {
            codedOutputByteBufferNano.writeInt32(10, i13);
        }
        C16336ii c16336ii = this.f48014j;
        if (c16336ii != null) {
            codedOutputByteBufferNano.writeMessage(11, c16336ii);
        }
        C16311hi c16311hi = this.f48015k;
        if (c16311hi != null) {
            codedOutputByteBufferNano.writeMessage(12, c16311hi);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    /* renamed from: b */
    public static C16361ji m55027b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C16361ji().mergeFrom(codedInputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16361ji mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            switch (tag) {
                case 0:
                    break;
                case 8:
                    this.f48005a = codedInputByteBufferNano.readUInt32();
                    break;
                case 26:
                    this.f48006b = codedInputByteBufferNano.readBytes();
                    break;
                case 34:
                    this.f48007c = codedInputByteBufferNano.readBytes();
                    break;
                case C16177c9.f47438O /* 42 */:
                    this.f48008d = codedInputByteBufferNano.readBytes();
                    break;
                case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                    if (this.f48009e == null) {
                        this.f48009e = new C16236ei();
                    }
                    codedInputByteBufferNano.readMessage(this.f48009e);
                    break;
                case 56:
                    this.f48010f = codedInputByteBufferNano.readInt64();
                    break;
                case 64:
                    this.f48011g = codedInputByteBufferNano.readBool();
                    break;
                case InterfaceC20330q.FROM_UC_WEBVIEW_PAGECACHE /* 72 */:
                    int int32 = codedInputByteBufferNano.readInt32();
                    if (int32 != 0 && int32 != 1 && int32 != 2) {
                        break;
                    } else {
                        this.f48012h = int32;
                        break;
                    }
                    break;
                case 80:
                    int int322 = codedInputByteBufferNano.readInt32();
                    if (int322 != 1 && int322 != 2) {
                        break;
                    } else {
                        this.f48013i = int322;
                        break;
                    }
                    break;
                case AppMetricaDefaultValues.DEFAULT_DISPATCH_PERIOD_SECONDS /* 90 */:
                    if (this.f48014j == null) {
                        this.f48014j = new C16336ii();
                    }
                    codedInputByteBufferNano.readMessage(this.f48014j);
                    break;
                case 98:
                    if (this.f48015k == null) {
                        this.f48015k = new C16311hi();
                    }
                    codedInputByteBufferNano.readMessage(this.f48015k);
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
    public static C16361ji m55026a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C16361ji) MessageNano.mergeFrom(new C16361ji(), bArr);
    }
}
