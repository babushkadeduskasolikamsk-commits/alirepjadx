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
import p764y.C23082f;

/* renamed from: io.appmetrica.analytics.impl.Il */
/* loaded from: classes6.dex */
public final class C15706Il extends MessageNano {

    /* renamed from: E */
    public static final int f46264E = -1;

    /* renamed from: F */
    public static final int f46265F = 0;

    /* renamed from: G */
    public static final int f46266G = 1;

    /* renamed from: H */
    public static volatile C15706Il[] f46267H;

    /* renamed from: A */
    public C16739yl f46268A;

    /* renamed from: B */
    public C15656Gl f46269B;

    /* renamed from: C */
    public C15606El[] f46270C;

    /* renamed from: D */
    public C15556Cl f46271D;

    /* renamed from: a */
    public String f46272a;

    /* renamed from: b */
    public long f46273b;

    /* renamed from: c */
    public String[] f46274c;

    /* renamed from: d */
    public String f46275d;

    /* renamed from: e */
    public String f46276e;

    /* renamed from: f */
    public String[] f46277f;

    /* renamed from: g */
    public String[] f46278g;

    /* renamed from: h */
    public C15531Bl[] f46279h;

    /* renamed from: i */
    public C15581Dl f46280i;

    /* renamed from: j */
    public String f46281j;

    /* renamed from: k */
    public String f46282k;

    /* renamed from: l */
    public String f46283l;

    /* renamed from: m */
    public boolean f46284m;

    /* renamed from: n */
    public String f46285n;

    /* renamed from: o */
    public String[] f46286o;

    /* renamed from: p */
    public C15681Hl f46287p;

    /* renamed from: q */
    public boolean f46288q;

    /* renamed from: r */
    public String f46289r;

    /* renamed from: s */
    public long f46290s;

    /* renamed from: t */
    public long f46291t;

    /* renamed from: u */
    public boolean f46292u;

    /* renamed from: v */
    public C15631Fl f46293v;

    /* renamed from: w */
    public int f46294w;

    /* renamed from: x */
    public int f46295x;

    /* renamed from: y */
    public C15506Al f46296y;

    /* renamed from: z */
    public C16764zl f46297z;

    public C15706Il() {
        m53910a();
    }

    /* renamed from: b */
    public static C15706Il[] m53909b() {
        if (f46267H == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                try {
                    if (f46267H == null) {
                        f46267H = new C15706Il[0];
                    }
                } finally {
                }
            }
        }
        return f46267H;
    }

    /* renamed from: a */
    public final C15706Il m53910a() {
        this.f46272a = "";
        this.f46273b = 0L;
        String[] strArr = WireFormatNano.EMPTY_STRING_ARRAY;
        this.f46274c = strArr;
        this.f46275d = "";
        this.f46276e = "";
        this.f46277f = strArr;
        this.f46278g = strArr;
        this.f46279h = C15531Bl.m53692b();
        this.f46280i = null;
        this.f46281j = "";
        this.f46282k = "";
        this.f46283l = "";
        this.f46284m = false;
        this.f46285n = "";
        this.f46286o = strArr;
        this.f46287p = null;
        this.f46288q = false;
        this.f46289r = "";
        this.f46290s = 0L;
        this.f46291t = 0L;
        this.f46292u = false;
        this.f46293v = null;
        this.f46294w = 600;
        this.f46295x = 1;
        this.f46296y = null;
        this.f46297z = null;
        this.f46268A = null;
        this.f46269B = null;
        this.f46270C = C15606El.m53787b();
        this.f46271D = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.f46272a.equals("")) {
            iComputeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.f46272a);
        }
        int iComputeInt64Size = CodedOutputByteBufferNano.computeInt64Size(2, this.f46273b) + iComputeSerializedSize;
        String[] strArr = this.f46274c;
        int i11 = 0;
        if (strArr != null && strArr.length > 0) {
            int i12 = 0;
            int iComputeStringSizeNoTag = 0;
            int i13 = 0;
            while (true) {
                String[] strArr2 = this.f46274c;
                if (i12 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i12];
                if (str != null) {
                    i13++;
                    iComputeStringSizeNoTag += CodedOutputByteBufferNano.computeStringSizeNoTag(str);
                }
                i12++;
            }
            iComputeInt64Size = iComputeInt64Size + iComputeStringSizeNoTag + i13;
        }
        if (!this.f46275d.equals("")) {
            iComputeInt64Size += CodedOutputByteBufferNano.computeStringSize(4, this.f46275d);
        }
        if (!this.f46276e.equals("")) {
            iComputeInt64Size += CodedOutputByteBufferNano.computeStringSize(5, this.f46276e);
        }
        String[] strArr3 = this.f46277f;
        if (strArr3 != null && strArr3.length > 0) {
            int i14 = 0;
            int iComputeStringSizeNoTag2 = 0;
            int i15 = 0;
            while (true) {
                String[] strArr4 = this.f46277f;
                if (i14 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i14];
                if (str2 != null) {
                    i15++;
                    iComputeStringSizeNoTag2 += CodedOutputByteBufferNano.computeStringSizeNoTag(str2);
                }
                i14++;
            }
            iComputeInt64Size = iComputeInt64Size + iComputeStringSizeNoTag2 + i15;
        }
        String[] strArr5 = this.f46278g;
        if (strArr5 != null && strArr5.length > 0) {
            int i16 = 0;
            int iComputeStringSizeNoTag3 = 0;
            int i17 = 0;
            while (true) {
                String[] strArr6 = this.f46278g;
                if (i16 >= strArr6.length) {
                    break;
                }
                String str3 = strArr6[i16];
                if (str3 != null) {
                    i17++;
                    iComputeStringSizeNoTag3 += CodedOutputByteBufferNano.computeStringSizeNoTag(str3);
                }
                i16++;
            }
            iComputeInt64Size = iComputeInt64Size + iComputeStringSizeNoTag3 + i17;
        }
        C15531Bl[] c15531BlArr = this.f46279h;
        if (c15531BlArr != null && c15531BlArr.length > 0) {
            int i18 = 0;
            while (true) {
                C15531Bl[] c15531BlArr2 = this.f46279h;
                if (i18 >= c15531BlArr2.length) {
                    break;
                }
                C15531Bl c15531Bl = c15531BlArr2[i18];
                if (c15531Bl != null) {
                    iComputeInt64Size = CodedOutputByteBufferNano.computeMessageSize(8, c15531Bl) + iComputeInt64Size;
                }
                i18++;
            }
        }
        C15581Dl c15581Dl = this.f46280i;
        if (c15581Dl != null) {
            iComputeInt64Size += CodedOutputByteBufferNano.computeMessageSize(9, c15581Dl);
        }
        if (!this.f46281j.equals("")) {
            iComputeInt64Size += CodedOutputByteBufferNano.computeStringSize(10, this.f46281j);
        }
        if (!this.f46282k.equals("")) {
            iComputeInt64Size += CodedOutputByteBufferNano.computeStringSize(11, this.f46282k);
        }
        if (!this.f46283l.equals("")) {
            iComputeInt64Size += CodedOutputByteBufferNano.computeStringSize(12, this.f46283l);
        }
        int iComputeBoolSize = CodedOutputByteBufferNano.computeBoolSize(13, this.f46284m) + iComputeInt64Size;
        if (!this.f46285n.equals("")) {
            iComputeBoolSize += CodedOutputByteBufferNano.computeStringSize(14, this.f46285n);
        }
        String[] strArr7 = this.f46286o;
        if (strArr7 != null && strArr7.length > 0) {
            int i19 = 0;
            int iComputeStringSizeNoTag4 = 0;
            int i21 = 0;
            while (true) {
                String[] strArr8 = this.f46286o;
                if (i19 >= strArr8.length) {
                    break;
                }
                String str4 = strArr8[i19];
                if (str4 != null) {
                    i21++;
                    iComputeStringSizeNoTag4 += CodedOutputByteBufferNano.computeStringSizeNoTag(str4);
                }
                i19++;
            }
            iComputeBoolSize = iComputeBoolSize + iComputeStringSizeNoTag4 + i21;
        }
        C15681Hl c15681Hl = this.f46287p;
        if (c15681Hl != null) {
            iComputeBoolSize += CodedOutputByteBufferNano.computeMessageSize(16, c15681Hl);
        }
        boolean z11 = this.f46288q;
        if (z11) {
            iComputeBoolSize += CodedOutputByteBufferNano.computeBoolSize(17, z11);
        }
        if (!this.f46289r.equals("")) {
            iComputeBoolSize += CodedOutputByteBufferNano.computeStringSize(20, this.f46289r);
        }
        int iComputeInt64Size2 = CodedOutputByteBufferNano.computeInt64Size(22, this.f46291t) + CodedOutputByteBufferNano.computeInt64Size(21, this.f46290s) + iComputeBoolSize;
        boolean z12 = this.f46292u;
        if (z12) {
            iComputeInt64Size2 += CodedOutputByteBufferNano.computeBoolSize(23, z12);
        }
        C15631Fl c15631Fl = this.f46293v;
        if (c15631Fl != null) {
            iComputeInt64Size2 += CodedOutputByteBufferNano.computeMessageSize(24, c15631Fl);
        }
        int iComputeInt32Size = CodedOutputByteBufferNano.computeInt32Size(26, this.f46295x) + CodedOutputByteBufferNano.computeInt32Size(25, this.f46294w) + iComputeInt64Size2;
        C15506Al c15506Al = this.f46296y;
        if (c15506Al != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(27, c15506Al);
        }
        C16764zl c16764zl = this.f46297z;
        if (c16764zl != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(28, c16764zl);
        }
        C16739yl c16739yl = this.f46268A;
        if (c16739yl != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(29, c16739yl);
        }
        C15656Gl c15656Gl = this.f46269B;
        if (c15656Gl != null) {
            iComputeInt32Size += CodedOutputByteBufferNano.computeMessageSize(30, c15656Gl);
        }
        C15606El[] c15606ElArr = this.f46270C;
        if (c15606ElArr != null && c15606ElArr.length > 0) {
            while (true) {
                C15606El[] c15606ElArr2 = this.f46270C;
                if (i11 >= c15606ElArr2.length) {
                    break;
                }
                C15606El c15606El = c15606ElArr2[i11];
                if (c15606El != null) {
                    iComputeInt32Size = CodedOutputByteBufferNano.computeMessageSize(31, c15606El) + iComputeInt32Size;
                }
                i11++;
            }
        }
        C15556Cl c15556Cl = this.f46271D;
        return c15556Cl != null ? CodedOutputByteBufferNano.computeMessageSize(32, c15556Cl) + iComputeInt32Size : iComputeInt32Size;
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    public final void writeTo(CodedOutputByteBufferNano codedOutputByteBufferNano) throws IOException {
        if (!this.f46272a.equals("")) {
            codedOutputByteBufferNano.writeString(1, this.f46272a);
        }
        codedOutputByteBufferNano.writeInt64(2, this.f46273b);
        String[] strArr = this.f46274c;
        int i11 = 0;
        if (strArr != null && strArr.length > 0) {
            int i12 = 0;
            while (true) {
                String[] strArr2 = this.f46274c;
                if (i12 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i12];
                if (str != null) {
                    codedOutputByteBufferNano.writeString(3, str);
                }
                i12++;
            }
        }
        if (!this.f46275d.equals("")) {
            codedOutputByteBufferNano.writeString(4, this.f46275d);
        }
        if (!this.f46276e.equals("")) {
            codedOutputByteBufferNano.writeString(5, this.f46276e);
        }
        String[] strArr3 = this.f46277f;
        if (strArr3 != null && strArr3.length > 0) {
            int i13 = 0;
            while (true) {
                String[] strArr4 = this.f46277f;
                if (i13 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i13];
                if (str2 != null) {
                    codedOutputByteBufferNano.writeString(6, str2);
                }
                i13++;
            }
        }
        String[] strArr5 = this.f46278g;
        if (strArr5 != null && strArr5.length > 0) {
            int i14 = 0;
            while (true) {
                String[] strArr6 = this.f46278g;
                if (i14 >= strArr6.length) {
                    break;
                }
                String str3 = strArr6[i14];
                if (str3 != null) {
                    codedOutputByteBufferNano.writeString(7, str3);
                }
                i14++;
            }
        }
        C15531Bl[] c15531BlArr = this.f46279h;
        if (c15531BlArr != null && c15531BlArr.length > 0) {
            int i15 = 0;
            while (true) {
                C15531Bl[] c15531BlArr2 = this.f46279h;
                if (i15 >= c15531BlArr2.length) {
                    break;
                }
                C15531Bl c15531Bl = c15531BlArr2[i15];
                if (c15531Bl != null) {
                    codedOutputByteBufferNano.writeMessage(8, c15531Bl);
                }
                i15++;
            }
        }
        C15581Dl c15581Dl = this.f46280i;
        if (c15581Dl != null) {
            codedOutputByteBufferNano.writeMessage(9, c15581Dl);
        }
        if (!this.f46281j.equals("")) {
            codedOutputByteBufferNano.writeString(10, this.f46281j);
        }
        if (!this.f46282k.equals("")) {
            codedOutputByteBufferNano.writeString(11, this.f46282k);
        }
        if (!this.f46283l.equals("")) {
            codedOutputByteBufferNano.writeString(12, this.f46283l);
        }
        codedOutputByteBufferNano.writeBool(13, this.f46284m);
        if (!this.f46285n.equals("")) {
            codedOutputByteBufferNano.writeString(14, this.f46285n);
        }
        String[] strArr7 = this.f46286o;
        if (strArr7 != null && strArr7.length > 0) {
            int i16 = 0;
            while (true) {
                String[] strArr8 = this.f46286o;
                if (i16 >= strArr8.length) {
                    break;
                }
                String str4 = strArr8[i16];
                if (str4 != null) {
                    codedOutputByteBufferNano.writeString(15, str4);
                }
                i16++;
            }
        }
        C15681Hl c15681Hl = this.f46287p;
        if (c15681Hl != null) {
            codedOutputByteBufferNano.writeMessage(16, c15681Hl);
        }
        boolean z11 = this.f46288q;
        if (z11) {
            codedOutputByteBufferNano.writeBool(17, z11);
        }
        if (!this.f46289r.equals("")) {
            codedOutputByteBufferNano.writeString(20, this.f46289r);
        }
        codedOutputByteBufferNano.writeInt64(21, this.f46290s);
        codedOutputByteBufferNano.writeInt64(22, this.f46291t);
        boolean z12 = this.f46292u;
        if (z12) {
            codedOutputByteBufferNano.writeBool(23, z12);
        }
        C15631Fl c15631Fl = this.f46293v;
        if (c15631Fl != null) {
            codedOutputByteBufferNano.writeMessage(24, c15631Fl);
        }
        codedOutputByteBufferNano.writeInt32(25, this.f46294w);
        codedOutputByteBufferNano.writeInt32(26, this.f46295x);
        C15506Al c15506Al = this.f46296y;
        if (c15506Al != null) {
            codedOutputByteBufferNano.writeMessage(27, c15506Al);
        }
        C16764zl c16764zl = this.f46297z;
        if (c16764zl != null) {
            codedOutputByteBufferNano.writeMessage(28, c16764zl);
        }
        C16739yl c16739yl = this.f46268A;
        if (c16739yl != null) {
            codedOutputByteBufferNano.writeMessage(29, c16739yl);
        }
        C15656Gl c15656Gl = this.f46269B;
        if (c15656Gl != null) {
            codedOutputByteBufferNano.writeMessage(30, c15656Gl);
        }
        C15606El[] c15606ElArr = this.f46270C;
        if (c15606ElArr != null && c15606ElArr.length > 0) {
            while (true) {
                C15606El[] c15606ElArr2 = this.f46270C;
                if (i11 >= c15606ElArr2.length) {
                    break;
                }
                C15606El c15606El = c15606ElArr2[i11];
                if (c15606El != null) {
                    codedOutputByteBufferNano.writeMessage(31, c15606El);
                }
                i11++;
            }
        }
        C15556Cl c15556Cl = this.f46271D;
        if (c15556Cl != null) {
            codedOutputByteBufferNano.writeMessage(32, c15556Cl);
        }
        super.writeTo(codedOutputByteBufferNano);
    }

    /* renamed from: b */
    public static C15706Il m53908b(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        return new C15706Il().mergeFrom(codedInputByteBufferNano);
    }

    @Override // io.appmetrica.analytics.protobuf.nano.MessageNano
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15706Il mergeFrom(CodedInputByteBufferNano codedInputByteBufferNano) throws IOException {
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            switch (tag) {
                case 0:
                    break;
                case 10:
                    this.f46272a = codedInputByteBufferNano.readString();
                    break;
                case 16:
                    this.f46273b = codedInputByteBufferNano.readInt64();
                    break;
                case 26:
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 26);
                    String[] strArr = this.f46274c;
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
                    this.f46274c = strArr2;
                    break;
                case 34:
                    this.f46275d = codedInputByteBufferNano.readString();
                    break;
                case C16177c9.f47438O /* 42 */:
                    this.f46276e = codedInputByteBufferNano.readString();
                    break;
                case C23082f.MEDIUM_LIMITED_APP_NUM /* 50 */:
                    int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 50);
                    String[] strArr3 = this.f46277f;
                    int length2 = strArr3 == null ? 0 : strArr3.length;
                    int i12 = repeatedFieldArrayLength2 + length2;
                    String[] strArr4 = new String[i12];
                    if (length2 != 0) {
                        System.arraycopy(strArr3, 0, strArr4, 0, length2);
                    }
                    while (length2 < i12 - 1) {
                        strArr4[length2] = codedInputByteBufferNano.readString();
                        codedInputByteBufferNano.readTag();
                        length2++;
                    }
                    strArr4[length2] = codedInputByteBufferNano.readString();
                    this.f46277f = strArr4;
                    break;
                case 58:
                    int repeatedFieldArrayLength3 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 58);
                    String[] strArr5 = this.f46278g;
                    int length3 = strArr5 == null ? 0 : strArr5.length;
                    int i13 = repeatedFieldArrayLength3 + length3;
                    String[] strArr6 = new String[i13];
                    if (length3 != 0) {
                        System.arraycopy(strArr5, 0, strArr6, 0, length3);
                    }
                    while (length3 < i13 - 1) {
                        strArr6[length3] = codedInputByteBufferNano.readString();
                        codedInputByteBufferNano.readTag();
                        length3++;
                    }
                    strArr6[length3] = codedInputByteBufferNano.readString();
                    this.f46278g = strArr6;
                    break;
                case 66:
                    int repeatedFieldArrayLength4 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 66);
                    C15531Bl[] c15531BlArr = this.f46279h;
                    int length4 = c15531BlArr == null ? 0 : c15531BlArr.length;
                    int i14 = repeatedFieldArrayLength4 + length4;
                    C15531Bl[] c15531BlArr2 = new C15531Bl[i14];
                    if (length4 != 0) {
                        System.arraycopy(c15531BlArr, 0, c15531BlArr2, 0, length4);
                    }
                    while (length4 < i14 - 1) {
                        C15531Bl c15531Bl = new C15531Bl();
                        c15531BlArr2[length4] = c15531Bl;
                        codedInputByteBufferNano.readMessage(c15531Bl);
                        codedInputByteBufferNano.readTag();
                        length4++;
                    }
                    C15531Bl c15531Bl2 = new C15531Bl();
                    c15531BlArr2[length4] = c15531Bl2;
                    codedInputByteBufferNano.readMessage(c15531Bl2);
                    this.f46279h = c15531BlArr2;
                    break;
                case 74:
                    if (this.f46280i == null) {
                        this.f46280i = new C15581Dl();
                    }
                    codedInputByteBufferNano.readMessage(this.f46280i);
                    break;
                case 82:
                    this.f46281j = codedInputByteBufferNano.readString();
                    break;
                case AppMetricaDefaultValues.DEFAULT_DISPATCH_PERIOD_SECONDS /* 90 */:
                    this.f46282k = codedInputByteBufferNano.readString();
                    break;
                case 98:
                    this.f46283l = codedInputByteBufferNano.readString();
                    break;
                case 104:
                    this.f46284m = codedInputByteBufferNano.readBool();
                    break;
                case SecExceptionCode.SEC_ERROR_INIT_EXTRACT_DIR_NOT_EXISTED /* 114 */:
                    this.f46285n = codedInputByteBufferNano.readString();
                    break;
                case SecExceptionCode.SEC_ERROR_INIT_NO_DATA_FILE /* 122 */:
                    int repeatedFieldArrayLength5 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, SecExceptionCode.SEC_ERROR_INIT_NO_DATA_FILE);
                    String[] strArr7 = this.f46286o;
                    int length5 = strArr7 == null ? 0 : strArr7.length;
                    int i15 = repeatedFieldArrayLength5 + length5;
                    String[] strArr8 = new String[i15];
                    if (length5 != 0) {
                        System.arraycopy(strArr7, 0, strArr8, 0, length5);
                    }
                    while (length5 < i15 - 1) {
                        strArr8[length5] = codedInputByteBufferNano.readString();
                        codedInputByteBufferNano.readTag();
                        length5++;
                    }
                    strArr8[length5] = codedInputByteBufferNano.readString();
                    this.f46286o = strArr8;
                    break;
                case 130:
                    if (this.f46287p == null) {
                        this.f46287p = new C15681Hl();
                    }
                    codedInputByteBufferNano.readMessage(this.f46287p);
                    break;
                case SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR /* 136 */:
                    this.f46288q = codedInputByteBufferNano.readBool();
                    break;
                case 162:
                    this.f46289r = codedInputByteBufferNano.readString();
                    break;
                case 168:
                    this.f46290s = codedInputByteBufferNano.readInt64();
                    break;
                case 176:
                    this.f46291t = codedInputByteBufferNano.readInt64();
                    break;
                case 184:
                    this.f46292u = codedInputByteBufferNano.readBool();
                    break;
                case 194:
                    if (this.f46293v == null) {
                        this.f46293v = new C15631Fl();
                    }
                    codedInputByteBufferNano.readMessage(this.f46293v);
                    break;
                case 200:
                    this.f46294w = codedInputByteBufferNano.readInt32();
                    break;
                case SecExceptionCode.SEC_ERROR_STA_STORE_NO_MEMORY /* 208 */:
                    this.f46295x = codedInputByteBufferNano.readInt32();
                    break;
                case 218:
                    if (this.f46296y == null) {
                        this.f46296y = new C15506Al();
                    }
                    codedInputByteBufferNano.readMessage(this.f46296y);
                    break;
                case 226:
                    if (this.f46297z == null) {
                        this.f46297z = new C16764zl();
                    }
                    codedInputByteBufferNano.readMessage(this.f46297z);
                    break;
                case 234:
                    if (this.f46268A == null) {
                        this.f46268A = new C16739yl();
                    }
                    codedInputByteBufferNano.readMessage(this.f46268A);
                    break;
                case 242:
                    if (this.f46269B == null) {
                        this.f46269B = new C15656Gl();
                    }
                    codedInputByteBufferNano.readMessage(this.f46269B);
                    break;
                case 250:
                    int repeatedFieldArrayLength6 = WireFormatNano.getRepeatedFieldArrayLength(codedInputByteBufferNano, 250);
                    C15606El[] c15606ElArr = this.f46270C;
                    int length6 = c15606ElArr == null ? 0 : c15606ElArr.length;
                    int i16 = repeatedFieldArrayLength6 + length6;
                    C15606El[] c15606ElArr2 = new C15606El[i16];
                    if (length6 != 0) {
                        System.arraycopy(c15606ElArr, 0, c15606ElArr2, 0, length6);
                    }
                    while (length6 < i16 - 1) {
                        C15606El c15606El = new C15606El();
                        c15606ElArr2[length6] = c15606El;
                        codedInputByteBufferNano.readMessage(c15606El);
                        codedInputByteBufferNano.readTag();
                        length6++;
                    }
                    C15606El c15606El2 = new C15606El();
                    c15606ElArr2[length6] = c15606El2;
                    codedInputByteBufferNano.readMessage(c15606El2);
                    this.f46270C = c15606ElArr2;
                    break;
                case 258:
                    if (this.f46271D == null) {
                        this.f46271D = new C15556Cl();
                    }
                    codedInputByteBufferNano.readMessage(this.f46271D);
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
    public static C15706Il m53907a(byte[] bArr) throws InvalidProtocolBufferNanoException {
        return (C15706Il) MessageNano.mergeFrom(new C15706Il(), bArr);
    }
}
