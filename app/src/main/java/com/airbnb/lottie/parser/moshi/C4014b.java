package com.airbnb.lottie.parser.moshi;

import com.airbnb.lottie.parser.moshi.JsonReader;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.EOFException;
import okio.ByteString;
import okio.C19781e;
import okio.InterfaceC19785g;

/* renamed from: com.airbnb.lottie.parser.moshi.b */
/* loaded from: classes3.dex */
public final class C4014b extends JsonReader {

    /* renamed from: n */
    public static final ByteString f13567n = ByteString.encodeUtf8("'\\");

    /* renamed from: o */
    public static final ByteString f13568o = ByteString.encodeUtf8("\"\\");

    /* renamed from: p */
    public static final ByteString f13569p = ByteString.encodeUtf8("{}[]:, \n\t\r\f/\\;#=");

    /* renamed from: q */
    public static final ByteString f13570q = ByteString.encodeUtf8("\n\r");

    /* renamed from: r */
    public static final ByteString f13571r = ByteString.encodeUtf8("*/");

    /* renamed from: h */
    public final InterfaceC19785g f13572h;

    /* renamed from: i */
    public final C19781e f13573i;

    /* renamed from: j */
    public int f13574j = 0;

    /* renamed from: k */
    public long f13575k;

    /* renamed from: l */
    public int f13576l;

    /* renamed from: m */
    public String f13577m;

    public C4014b(InterfaceC19785g interfaceC19785g) {
        if (interfaceC19785g == null) {
            throw new NullPointerException("source == null");
        }
        this.f13572h = interfaceC19785g;
        this.f13573i = interfaceC19785g.mo63775A();
        m16733E(6);
    }

    /* renamed from: D0 */
    public final boolean m16761D0() throws EOFException {
        long jMo63787J = this.f13572h.mo63787J(f13571r);
        boolean z11 = jMo63787J != -1;
        C19781e c19781e = this.f13573i;
        c19781e.skip(z11 ? jMo63787J + r1.size() : c19781e.size());
        return z11;
    }

    /* renamed from: F0 */
    public final void m16762F0() throws EOFException {
        long jMo63795P = this.f13572h.mo63795P(f13570q);
        C19781e c19781e = this.f13573i;
        c19781e.skip(jMo63795P != -1 ? jMo63795P + 1 : c19781e.size());
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: G */
    public int mo16734G(JsonReader.C4005a c4005a) throws JsonEncodingException, EOFException {
        int iM16765c0 = this.f13574j;
        if (iM16765c0 == 0) {
            iM16765c0 = m16765c0();
        }
        if (iM16765c0 < 12 || iM16765c0 > 15) {
            return -1;
        }
        if (iM16765c0 == 15) {
            return m16766d0(this.f13577m, c4005a);
        }
        int iMo63813d2 = this.f13572h.mo63813d2(c4005a.f13544b);
        if (iMo63813d2 != -1) {
            this.f13574j = 0;
            this.f13539c[this.f13537a - 1] = c4005a.f13543a[iMo63813d2];
            return iMo63813d2;
        }
        String str = this.f13539c[this.f13537a - 1];
        String strMo16746m = mo16746m();
        int iM16766d0 = m16766d0(strMo16746m, c4005a);
        if (iM16766d0 == -1) {
            this.f13574j = 15;
            this.f13577m = strMo16746m;
            this.f13539c[this.f13537a - 1] = str;
        }
        return iM16766d0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: I */
    public void mo16735I() throws JsonEncodingException, EOFException {
        if (this.f13542f) {
            throw new JsonDataException("Cannot skip unexpected " + mo16748t() + " at " + getPath());
        }
        int iM16765c0 = this.f13574j;
        if (iM16765c0 == 0) {
            iM16765c0 = m16765c0();
        }
        if (iM16765c0 == 14) {
            m16763L0();
        } else if (iM16765c0 == 13) {
            m16774x0(f13568o);
        } else if (iM16765c0 == 12) {
            m16774x0(f13567n);
        } else if (iM16765c0 != 15) {
            throw new JsonDataException("Expected a name but was " + mo16748t() + " at path " + getPath());
        }
        this.f13574j = 0;
        this.f13539c[this.f13537a - 1] = "null";
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: K */
    public void mo16736K() throws JsonEncodingException, EOFException {
        if (this.f13542f) {
            throw new JsonDataException("Cannot skip unexpected " + mo16748t() + " at " + getPath());
        }
        int i11 = 0;
        do {
            int iM16765c0 = this.f13574j;
            if (iM16765c0 == 0) {
                iM16765c0 = m16765c0();
            }
            if (iM16765c0 == 3) {
                m16733E(1);
            } else if (iM16765c0 == 1) {
                m16733E(3);
            } else {
                if (iM16765c0 == 4) {
                    i11--;
                    if (i11 < 0) {
                        throw new JsonDataException("Expected a value but was " + mo16748t() + " at path " + getPath());
                    }
                    this.f13537a--;
                } else if (iM16765c0 == 2) {
                    i11--;
                    if (i11 < 0) {
                        throw new JsonDataException("Expected a value but was " + mo16748t() + " at path " + getPath());
                    }
                    this.f13537a--;
                } else if (iM16765c0 == 14 || iM16765c0 == 10) {
                    m16763L0();
                } else if (iM16765c0 == 9 || iM16765c0 == 13) {
                    m16774x0(f13568o);
                } else if (iM16765c0 == 8 || iM16765c0 == 12) {
                    m16774x0(f13567n);
                } else if (iM16765c0 == 17) {
                    this.f13573i.skip(this.f13576l);
                } else if (iM16765c0 == 18) {
                    throw new JsonDataException("Expected a value but was " + mo16748t() + " at path " + getPath());
                }
                this.f13574j = 0;
            }
            i11++;
            this.f13574j = 0;
        } while (i11 != 0);
        int[] iArr = this.f13540d;
        int i12 = this.f13537a;
        int i13 = i12 - 1;
        iArr[i13] = iArr[i13] + 1;
        this.f13539c[i12 - 1] = "null";
    }

    /* renamed from: L0 */
    public final void m16763L0() throws EOFException {
        long jMo63795P = this.f13572h.mo63795P(f13569p);
        C19781e c19781e = this.f13573i;
        if (jMo63795P == -1) {
            jMo63795P = c19781e.size();
        }
        c19781e.skip(jMo63795P);
    }

    /* renamed from: U */
    public final void m16764U() throws JsonEncodingException {
        if (!this.f13541e) {
            throw m16737S("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: b */
    public void mo16738b() throws JsonEncodingException, EOFException {
        int iM16765c0 = this.f13574j;
        if (iM16765c0 == 0) {
            iM16765c0 = m16765c0();
        }
        if (iM16765c0 == 3) {
            m16733E(1);
            this.f13540d[this.f13537a - 1] = 0;
            this.f13574j = 0;
        } else {
            throw new JsonDataException("Expected BEGIN_ARRAY but was " + mo16748t() + " at path " + getPath());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: c */
    public void mo16739c() throws JsonEncodingException, EOFException {
        int iM16765c0 = this.f13574j;
        if (iM16765c0 == 0) {
            iM16765c0 = m16765c0();
        }
        if (iM16765c0 == 1) {
            m16733E(3);
            this.f13574j = 0;
            return;
        }
        throw new JsonDataException("Expected BEGIN_OBJECT but was " + mo16748t() + " at path " + getPath());
    }

    /* renamed from: c0 */
    public final int m16765c0() throws JsonEncodingException, EOFException {
        int[] iArr = this.f13538b;
        int i11 = this.f13537a;
        int i12 = iArr[i11 - 1];
        if (i12 == 1) {
            iArr[i11 - 1] = 2;
        } else if (i12 == 2) {
            int iM16768q0 = m16768q0(true);
            this.f13573i.readByte();
            if (iM16768q0 != 44) {
                if (iM16768q0 != 59) {
                    if (iM16768q0 != 93) {
                        throw m16737S("Unterminated array");
                    }
                    this.f13574j = 4;
                    return 4;
                }
                m16764U();
            }
        } else {
            if (i12 == 3 || i12 == 5) {
                iArr[i11 - 1] = 4;
                if (i12 == 5) {
                    int iM16768q02 = m16768q0(true);
                    this.f13573i.readByte();
                    if (iM16768q02 != 44) {
                        if (iM16768q02 != 59) {
                            if (iM16768q02 != 125) {
                                throw m16737S("Unterminated object");
                            }
                            this.f13574j = 2;
                            return 2;
                        }
                        m16764U();
                    }
                }
                int iM16768q03 = m16768q0(true);
                if (iM16768q03 == 34) {
                    this.f13573i.readByte();
                    this.f13574j = 13;
                    return 13;
                }
                if (iM16768q03 == 39) {
                    this.f13573i.readByte();
                    m16764U();
                    this.f13574j = 12;
                    return 12;
                }
                if (iM16768q03 != 125) {
                    m16764U();
                    if (!m16767i0((char) iM16768q03)) {
                        throw m16737S("Expected name");
                    }
                    this.f13574j = 14;
                    return 14;
                }
                if (i12 == 5) {
                    throw m16737S("Expected name");
                }
                this.f13573i.readByte();
                this.f13574j = 2;
                return 2;
            }
            if (i12 == 4) {
                iArr[i11 - 1] = 5;
                int iM16768q04 = m16768q0(true);
                this.f13573i.readByte();
                if (iM16768q04 != 58) {
                    if (iM16768q04 != 61) {
                        throw m16737S("Expected ':'");
                    }
                    m16764U();
                    if (this.f13572h.request(1L) && this.f13573i.m63825n(0L) == 62) {
                        this.f13573i.readByte();
                    }
                }
            } else if (i12 == 6) {
                iArr[i11 - 1] = 7;
            } else if (i12 == 7) {
                if (m16768q0(false) == -1) {
                    this.f13574j = 18;
                    return 18;
                }
                m16764U();
            } else if (i12 == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        int iM16768q05 = m16768q0(true);
        if (iM16768q05 == 34) {
            this.f13573i.readByte();
            this.f13574j = 9;
            return 9;
        }
        if (iM16768q05 == 39) {
            m16764U();
            this.f13573i.readByte();
            this.f13574j = 8;
            return 8;
        }
        if (iM16768q05 != 44 && iM16768q05 != 59) {
            if (iM16768q05 == 91) {
                this.f13573i.readByte();
                this.f13574j = 3;
                return 3;
            }
            if (iM16768q05 != 93) {
                if (iM16768q05 == 123) {
                    this.f13573i.readByte();
                    this.f13574j = 1;
                    return 1;
                }
                int iM16771t0 = m16771t0();
                if (iM16771t0 != 0) {
                    return iM16771t0;
                }
                int iM16772v0 = m16772v0();
                if (iM16772v0 != 0) {
                    return iM16772v0;
                }
                if (!m16767i0(this.f13573i.m63825n(0L))) {
                    throw m16737S("Expected value");
                }
                m16764U();
                this.f13574j = 10;
                return 10;
            }
            if (i12 == 1) {
                this.f13573i.readByte();
                this.f13574j = 4;
                return 4;
            }
        }
        if (i12 != 1 && i12 != 2) {
            throw m16737S("Unexpected value");
        }
        m16764U();
        this.f13574j = 7;
        return 7;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f13574j = 0;
        this.f13538b[0] = 8;
        this.f13537a = 1;
        this.f13573i.m63806a();
        this.f13572h.close();
    }

    /* renamed from: d0 */
    public final int m16766d0(String str, JsonReader.C4005a c4005a) {
        int length = c4005a.f13543a.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (str.equals(c4005a.f13543a[i11])) {
                this.f13574j = 0;
                this.f13539c[this.f13537a - 1] = str;
                return i11;
            }
        }
        return -1;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: e */
    public void mo16740e() throws JsonEncodingException, EOFException {
        int iM16765c0 = this.f13574j;
        if (iM16765c0 == 0) {
            iM16765c0 = m16765c0();
        }
        if (iM16765c0 != 4) {
            throw new JsonDataException("Expected END_ARRAY but was " + mo16748t() + " at path " + getPath());
        }
        int i11 = this.f13537a;
        this.f13537a = i11 - 1;
        int[] iArr = this.f13540d;
        int i12 = i11 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f13574j = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: g */
    public void mo16741g() throws JsonEncodingException, EOFException {
        int iM16765c0 = this.f13574j;
        if (iM16765c0 == 0) {
            iM16765c0 = m16765c0();
        }
        if (iM16765c0 != 2) {
            throw new JsonDataException("Expected END_OBJECT but was " + mo16748t() + " at path " + getPath());
        }
        int i11 = this.f13537a;
        int i12 = i11 - 1;
        this.f13537a = i12;
        this.f13539c[i12] = null;
        int[] iArr = this.f13540d;
        int i13 = i11 - 2;
        iArr[i13] = iArr[i13] + 1;
        this.f13574j = 0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: h */
    public boolean mo16742h() throws JsonEncodingException, EOFException {
        int iM16765c0 = this.f13574j;
        if (iM16765c0 == 0) {
            iM16765c0 = m16765c0();
        }
        return (iM16765c0 == 2 || iM16765c0 == 4 || iM16765c0 == 18) ? false : true;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: i */
    public boolean mo16743i() throws JsonEncodingException, EOFException {
        int iM16765c0 = this.f13574j;
        if (iM16765c0 == 0) {
            iM16765c0 = m16765c0();
        }
        if (iM16765c0 == 5) {
            this.f13574j = 0;
            int[] iArr = this.f13540d;
            int i11 = this.f13537a - 1;
            iArr[i11] = iArr[i11] + 1;
            return true;
        }
        if (iM16765c0 == 6) {
            this.f13574j = 0;
            int[] iArr2 = this.f13540d;
            int i12 = this.f13537a - 1;
            iArr2[i12] = iArr2[i12] + 1;
            return false;
        }
        throw new JsonDataException("Expected a boolean but was " + mo16748t() + " at path " + getPath());
    }

    /* renamed from: i0 */
    public final boolean m16767i0(int i11) throws JsonEncodingException {
        if (i11 == 9 || i11 == 10 || i11 == 12 || i11 == 13 || i11 == 32) {
            return false;
        }
        if (i11 != 35) {
            if (i11 == 44) {
                return false;
            }
            if (i11 != 47 && i11 != 61) {
                if (i11 == 123 || i11 == 125 || i11 == 58) {
                    return false;
                }
                if (i11 != 59) {
                    switch (i11) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m16764U();
        return false;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: j */
    public double mo16744j() throws JsonEncodingException, NumberFormatException, EOFException {
        int iM16765c0 = this.f13574j;
        if (iM16765c0 == 0) {
            iM16765c0 = m16765c0();
        }
        if (iM16765c0 == 16) {
            this.f13574j = 0;
            int[] iArr = this.f13540d;
            int i11 = this.f13537a - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f13575k;
        }
        if (iM16765c0 == 17) {
            this.f13577m = this.f13573i.mo63791M0(this.f13576l);
        } else if (iM16765c0 == 9) {
            this.f13577m = m16769r0(f13568o);
        } else if (iM16765c0 == 8) {
            this.f13577m = m16769r0(f13567n);
        } else if (iM16765c0 == 10) {
            this.f13577m = m16770s0();
        } else if (iM16765c0 != 11) {
            throw new JsonDataException("Expected a double but was " + mo16748t() + " at path " + getPath());
        }
        this.f13574j = 11;
        try {
            double d11 = Double.parseDouble(this.f13577m);
            if (this.f13541e || !(Double.isNaN(d11) || Double.isInfinite(d11))) {
                this.f13577m = null;
                this.f13574j = 0;
                int[] iArr2 = this.f13540d;
                int i12 = this.f13537a - 1;
                iArr2[i12] = iArr2[i12] + 1;
                return d11;
            }
            throw new JsonEncodingException("JSON forbids NaN and infinities: " + d11 + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.f13577m + " at path " + getPath());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: k */
    public int mo16745k() throws JsonEncodingException, NumberFormatException, EOFException {
        int iM16765c0 = this.f13574j;
        if (iM16765c0 == 0) {
            iM16765c0 = m16765c0();
        }
        if (iM16765c0 == 16) {
            long j11 = this.f13575k;
            int i11 = (int) j11;
            if (j11 == i11) {
                this.f13574j = 0;
                int[] iArr = this.f13540d;
                int i12 = this.f13537a - 1;
                iArr[i12] = iArr[i12] + 1;
                return i11;
            }
            throw new JsonDataException("Expected an int but was " + this.f13575k + " at path " + getPath());
        }
        if (iM16765c0 == 17) {
            this.f13577m = this.f13573i.mo63791M0(this.f13576l);
        } else if (iM16765c0 == 9 || iM16765c0 == 8) {
            String strM16769r0 = iM16765c0 == 9 ? m16769r0(f13568o) : m16769r0(f13567n);
            this.f13577m = strM16769r0;
            try {
                int i13 = Integer.parseInt(strM16769r0);
                this.f13574j = 0;
                int[] iArr2 = this.f13540d;
                int i14 = this.f13537a - 1;
                iArr2[i14] = iArr2[i14] + 1;
                return i13;
            } catch (NumberFormatException unused) {
            }
        } else if (iM16765c0 != 11) {
            throw new JsonDataException("Expected an int but was " + mo16748t() + " at path " + getPath());
        }
        this.f13574j = 11;
        try {
            double d11 = Double.parseDouble(this.f13577m);
            int i15 = (int) d11;
            if (i15 == d11) {
                this.f13577m = null;
                this.f13574j = 0;
                int[] iArr3 = this.f13540d;
                int i16 = this.f13537a - 1;
                iArr3[i16] = iArr3[i16] + 1;
                return i15;
            }
            throw new JsonDataException("Expected an int but was " + this.f13577m + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.f13577m + " at path " + getPath());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: m */
    public String mo16746m() throws JsonEncodingException, EOFException {
        String strM16769r0;
        int iM16765c0 = this.f13574j;
        if (iM16765c0 == 0) {
            iM16765c0 = m16765c0();
        }
        if (iM16765c0 == 14) {
            strM16769r0 = m16770s0();
        } else if (iM16765c0 == 13) {
            strM16769r0 = m16769r0(f13568o);
        } else if (iM16765c0 == 12) {
            strM16769r0 = m16769r0(f13567n);
        } else {
            if (iM16765c0 != 15) {
                throw new JsonDataException("Expected a name but was " + mo16748t() + " at path " + getPath());
            }
            strM16769r0 = this.f13577m;
        }
        this.f13574j = 0;
        this.f13539c[this.f13537a - 1] = strM16769r0;
        return strM16769r0;
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: n */
    public String mo16747n() throws JsonEncodingException, EOFException {
        String strMo63791M0;
        int iM16765c0 = this.f13574j;
        if (iM16765c0 == 0) {
            iM16765c0 = m16765c0();
        }
        if (iM16765c0 == 10) {
            strMo63791M0 = m16770s0();
        } else if (iM16765c0 == 9) {
            strMo63791M0 = m16769r0(f13568o);
        } else if (iM16765c0 == 8) {
            strMo63791M0 = m16769r0(f13567n);
        } else if (iM16765c0 == 11) {
            strMo63791M0 = this.f13577m;
            this.f13577m = null;
        } else if (iM16765c0 == 16) {
            strMo63791M0 = Long.toString(this.f13575k);
        } else {
            if (iM16765c0 != 17) {
                throw new JsonDataException("Expected a string but was " + mo16748t() + " at path " + getPath());
            }
            strMo63791M0 = this.f13573i.mo63791M0(this.f13576l);
        }
        this.f13574j = 0;
        int[] iArr = this.f13540d;
        int i11 = this.f13537a - 1;
        iArr[i11] = iArr[i11] + 1;
        return strMo63791M0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0025, code lost:
    
        r6.f13573i.skip(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        if (r2 != 47) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if (r6.f13572h.request(2) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        m16764U();
        r3 = r6.f13573i.m63825n(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        if (r3 == 42) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        if (r3 == 47) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        r6.f13573i.readByte();
        r6.f13573i.readByte();
        m16762F0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        r6.f13573i.readByte();
        r6.f13573i.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
    
        if (m16761D0() == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0071, code lost:
    
        throw m16737S("Unterminated comment");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0074, code lost:
    
        if (r2 != 35) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0076, code lost:
    
        m16764U();
        m16762F0();
     */
    /* renamed from: q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m16768q0(boolean r7) throws com.airbnb.lottie.parser.moshi.JsonEncodingException, java.io.EOFException {
        /*
            r6 = this;
            r0 = 0
        L1:
            r1 = 0
        L2:
            okio.g r2 = r6.f13572h
            int r3 = r1 + 1
            long r4 = (long) r3
            boolean r2 = r2.request(r4)
            if (r2 == 0) goto L80
            okio.e r2 = r6.f13573i
            long r4 = (long) r1
            byte r2 = r2.m63825n(r4)
            r4 = 10
            if (r2 == r4) goto L7e
            r4 = 32
            if (r2 == r4) goto L7e
            r4 = 13
            if (r2 == r4) goto L7e
            r4 = 9
            if (r2 != r4) goto L25
            goto L7e
        L25:
            okio.e r3 = r6.f13573i
            long r4 = (long) r1
            r3.skip(r4)
            r1 = 47
            if (r2 != r1) goto L72
            okio.g r3 = r6.f13572h
            r4 = 2
            boolean r3 = r3.request(r4)
            if (r3 != 0) goto L3a
            goto L7d
        L3a:
            r6.m16764U()
            okio.e r3 = r6.f13573i
            r4 = 1
            byte r3 = r3.m63825n(r4)
            r4 = 42
            if (r3 == r4) goto L5a
            if (r3 == r1) goto L4c
            goto L7d
        L4c:
            okio.e r1 = r6.f13573i
            r1.readByte()
            okio.e r1 = r6.f13573i
            r1.readByte()
            r6.m16762F0()
            goto L1
        L5a:
            okio.e r1 = r6.f13573i
            r1.readByte()
            okio.e r1 = r6.f13573i
            r1.readByte()
            boolean r1 = r6.m16761D0()
            if (r1 == 0) goto L6b
            goto L1
        L6b:
            java.lang.String r7 = "Unterminated comment"
            com.airbnb.lottie.parser.moshi.JsonEncodingException r7 = r6.m16737S(r7)
            throw r7
        L72:
            r1 = 35
            if (r2 != r1) goto L7d
            r6.m16764U()
            r6.m16762F0()
            goto L1
        L7d:
            return r2
        L7e:
            r1 = r3
            goto L2
        L80:
            if (r7 != 0) goto L84
            r7 = -1
            return r7
        L84:
            java.io.EOFException r7 = new java.io.EOFException
            java.lang.String r0 = "End of input"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.C4014b.m16768q0(boolean):int");
    }

    /* renamed from: r0 */
    public final String m16769r0(ByteString byteString) throws JsonEncodingException, EOFException {
        StringBuilder sb2 = null;
        while (true) {
            long jMo63795P = this.f13572h.mo63795P(byteString);
            if (jMo63795P == -1) {
                throw m16737S("Unterminated string");
            }
            if (this.f13573i.m63825n(jMo63795P) != 92) {
                if (sb2 == null) {
                    String strMo63791M0 = this.f13573i.mo63791M0(jMo63795P);
                    this.f13573i.readByte();
                    return strMo63791M0;
                }
                sb2.append(this.f13573i.mo63791M0(jMo63795P));
                this.f13573i.readByte();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(this.f13573i.mo63791M0(jMo63795P));
            this.f13573i.readByte();
            sb2.append(m16773w0());
        }
    }

    /* renamed from: s0 */
    public final String m16770s0() {
        long jMo63795P = this.f13572h.mo63795P(f13569p);
        return jMo63795P != -1 ? this.f13573i.mo63791M0(jMo63795P) : this.f13573i.m63801U();
    }

    @Override // com.airbnb.lottie.parser.moshi.JsonReader
    /* renamed from: t */
    public JsonReader.Token mo16748t() throws JsonEncodingException, EOFException {
        int iM16765c0 = this.f13574j;
        if (iM16765c0 == 0) {
            iM16765c0 = m16765c0();
        }
        switch (iM16765c0) {
            case 1:
                return JsonReader.Token.BEGIN_OBJECT;
            case 2:
                return JsonReader.Token.END_OBJECT;
            case 3:
                return JsonReader.Token.BEGIN_ARRAY;
            case 4:
                return JsonReader.Token.END_ARRAY;
            case 5:
            case 6:
                return JsonReader.Token.BOOLEAN;
            case 7:
                return JsonReader.Token.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader.Token.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader.Token.NAME;
            case 16:
            case 17:
                return JsonReader.Token.NUMBER;
            case 18:
                return JsonReader.Token.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* renamed from: t0 */
    public final int m16771t0() throws EOFException {
        String str;
        String str2;
        int i11;
        byte bM63825n = this.f13573i.m63825n(0L);
        if (bM63825n == 116 || bM63825n == 84) {
            str = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES;
            str2 = "TRUE";
            i11 = 5;
        } else if (bM63825n == 102 || bM63825n == 70) {
            str = "false";
            str2 = "FALSE";
            i11 = 6;
        } else {
            if (bM63825n != 110 && bM63825n != 78) {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i11 = 7;
        }
        int length = str.length();
        int i12 = 1;
        while (i12 < length) {
            int i13 = i12 + 1;
            if (!this.f13572h.request(i13)) {
                return 0;
            }
            byte bM63825n2 = this.f13573i.m63825n(i12);
            if (bM63825n2 != str.charAt(i12) && bM63825n2 != str2.charAt(i12)) {
                return 0;
            }
            i12 = i13;
        }
        if (this.f13572h.request(length + 1) && m16767i0(this.f13573i.m63825n(length))) {
            return 0;
        }
        this.f13573i.skip(length);
        this.f13574j = i11;
        return i11;
    }

    public String toString() {
        return "JsonReader(" + this.f13572h + ")";
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0088, code lost:
    
        if (m16767i0(r1) != false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008a, code lost:
    
        if (r6 != 2) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008c, code lost:
    
        if (r7 == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0092, code lost:
    
        if (r8 != Long.MIN_VALUE) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0094, code lost:
    
        if (r10 == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0098, code lost:
    
        if (r8 != r16) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x009a, code lost:
    
        if (r10 != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x009c, code lost:
    
        if (r10 == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x009f, code lost:
    
        r8 = -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a0, code lost:
    
        r19.f13575k = r8;
        r19.f13573i.skip(r5);
        r19.f13574j = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ac, code lost:
    
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ad, code lost:
    
        if (r6 == 2) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00af, code lost:
    
        if (r6 == 4) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00b2, code lost:
    
        if (r6 != 7) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00b5, code lost:
    
        return r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b6, code lost:
    
        r19.f13576l = r5;
        r19.f13574j = 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00bc, code lost:
    
        return 17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00bd, code lost:
    
        return 0;
     */
    /* renamed from: v0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m16772v0() throws java.io.EOFException {
        /*
            Method dump skipped, instructions count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.parser.moshi.C4014b.m16772v0():int");
    }

    /* renamed from: w0 */
    public final char m16773w0() throws JsonEncodingException, EOFException {
        int i11;
        if (!this.f13572h.request(1L)) {
            throw m16737S("Unterminated escape sequence");
        }
        byte b11 = this.f13573i.readByte();
        if (b11 == 10 || b11 == 34 || b11 == 39 || b11 == 47 || b11 == 92) {
            return (char) b11;
        }
        if (b11 == 98) {
            return '\b';
        }
        if (b11 == 102) {
            return '\f';
        }
        if (b11 == 110) {
            return '\n';
        }
        if (b11 == 114) {
            return '\r';
        }
        if (b11 == 116) {
            return '\t';
        }
        if (b11 != 117) {
            if (this.f13541e) {
                return (char) b11;
            }
            throw m16737S("Invalid escape sequence: \\" + ((char) b11));
        }
        if (!this.f13572h.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        char c11 = 0;
        for (int i12 = 0; i12 < 4; i12++) {
            byte bM63825n = this.f13573i.m63825n(i12);
            char c12 = (char) (c11 << 4);
            if (bM63825n >= 48 && bM63825n <= 57) {
                i11 = bM63825n - 48;
            } else if (bM63825n >= 97 && bM63825n <= 102) {
                i11 = bM63825n - 87;
            } else {
                if (bM63825n < 65 || bM63825n > 70) {
                    throw m16737S("\\u" + this.f13573i.mo63791M0(4L));
                }
                i11 = bM63825n - 55;
            }
            c11 = (char) (c12 + i11);
        }
        this.f13573i.skip(4L);
        return c11;
    }

    /* renamed from: x0 */
    public final void m16774x0(ByteString byteString) throws JsonEncodingException, EOFException {
        while (true) {
            long jMo63795P = this.f13572h.mo63795P(byteString);
            if (jMo63795P == -1) {
                throw m16737S("Unterminated string");
            }
            if (this.f13573i.m63825n(jMo63795P) != 92) {
                this.f13573i.skip(jMo63795P + 1);
                return;
            } else {
                this.f13573i.skip(jMo63795P + 1);
                m16773w0();
            }
        }
    }
}
