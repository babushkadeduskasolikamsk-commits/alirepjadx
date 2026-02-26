package com.alibaba.fastjson.parser;

import com.adjust.sdk.Constants;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.text.Typography;
import p315j$.util.DesugarTimeZone;

/* loaded from: classes.dex */
public final class JSONLexer {

    /* renamed from: CA */
    public static final char[] f14490CA;
    public static final int END = 4;
    public static final char EOI = 26;

    /* renamed from: IA */
    static final int[] f14491IA;
    public static final int NOT_MATCH = -1;
    public static final int NOT_MATCH_NAME = -2;
    public static final int UNKNOWN = 0;

    /* renamed from: V6 */
    private static boolean f14492V6 = false;
    public static final int VALUE = 3;
    protected static final int[] digits;
    public static final boolean[] firstIdentifierFlags;
    public static final boolean[] identifierFlags;
    private static final ThreadLocal<char[]> sbufLocal;

    /* renamed from: bp */
    protected int f14493bp;
    public Calendar calendar;

    /* renamed from: ch */
    protected char f14494ch;
    public boolean disableCircularReferenceDetect;
    protected int eofPos;
    protected boolean exp;
    public int features;
    protected long fieldHash;
    protected boolean hasSpecial;
    protected boolean isDouble;
    protected final int len;
    public Locale locale;
    public int matchStat;

    /* renamed from: np */
    protected int f14495np;
    protected int pos;
    protected char[] sbuf;

    /* renamed from: sp */
    protected int f14496sp;
    protected String stringDefaultValue;
    protected final String text;
    public TimeZone timeZone;
    protected int token;

    static {
        int i11;
        try {
            i11 = Class.forName("android.os.Build$VERSION").getField("SDK_INT").getInt(null);
        } catch (Exception unused) {
            i11 = -1;
        }
        char c11 = 0;
        f14492V6 = i11 >= 23;
        sbufLocal = new ThreadLocal<>();
        digits = new int[103];
        for (int i12 = 48; i12 <= 57; i12++) {
            digits[i12] = i12 - 48;
        }
        for (int i13 = 97; i13 <= 102; i13++) {
            digits[i13] = i13 - 87;
        }
        for (int i14 = 65; i14 <= 70; i14++) {
            digits[i14] = i14 - 55;
        }
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        f14490CA = charArray;
        int[] iArr = new int[256];
        f14491IA = iArr;
        Arrays.fill(iArr, -1);
        int length = charArray.length;
        for (int i15 = 0; i15 < length; i15++) {
            f14491IA[f14490CA[i15]] = i15;
        }
        f14491IA[61] = 0;
        firstIdentifierFlags = new boolean[256];
        char c12 = 0;
        while (true) {
            boolean[] zArr = firstIdentifierFlags;
            if (c12 >= zArr.length) {
                break;
            }
            if (c12 >= 'A' && c12 <= 'Z') {
                zArr[c12] = true;
            } else if (c12 >= 'a' && c12 <= 'z') {
                zArr[c12] = true;
            } else if (c12 == '_') {
                zArr[c12] = true;
            }
            c12 = (char) (c12 + 1);
        }
        identifierFlags = new boolean[256];
        while (true) {
            boolean[] zArr2 = identifierFlags;
            if (c11 >= zArr2.length) {
                return;
            }
            if (c11 >= 'A' && c11 <= 'Z') {
                zArr2[c11] = true;
            } else if (c11 >= 'a' && c11 <= 'z') {
                zArr2[c11] = true;
            } else if (c11 == '_') {
                zArr2[c11] = true;
            } else if (c11 >= '0' && c11 <= '9') {
                zArr2[c11] = true;
            }
            c11 = (char) (c11 + 1);
        }
    }

    public JSONLexer(String str) {
        this(str, JSON.DEFAULT_PARSER_FEATURE);
    }

    public static boolean checkDate(char c11, char c12, char c13, char c14, char c15, char c16, int i11, int i12) {
        if (c11 >= '1' && c11 <= '3' && c12 >= '0' && c12 <= '9' && c13 >= '0' && c13 <= '9' && c14 >= '0' && c14 <= '9') {
            if (c15 == '0') {
                if (c16 < '1' || c16 > '9') {
                    return false;
                }
            } else if (c15 != '1' || (c16 != '0' && c16 != '1' && c16 != '2')) {
                return false;
            }
            if (i11 == 48) {
                return i12 >= 49 && i12 <= 57;
            }
            if (i11 != 49 && i11 != 50) {
                return i11 == 51 && (i12 == 48 || i12 == 49);
            }
            if (i12 >= 48 && i12 <= 57) {
                return true;
            }
        }
        return false;
    }

    public static boolean checkTime(char c11, char c12, char c13, char c14, char c15, char c16) {
        if (c11 == '0') {
            if (c12 < '0' || c12 > '9') {
                return false;
            }
        } else {
            if (c11 != '1') {
                if (c11 == '2' && c12 >= '0' && c12 <= '4') {
                }
                return false;
            }
            if (c12 < '0' || c12 > '9') {
                return false;
            }
        }
        if (c13 < '0' || c13 > '5') {
            if (c13 != '6' || c14 != '0') {
                return false;
            }
        } else if (c14 < '0' || c14 > '9') {
            return false;
        }
        return (c15 < '0' || c15 > '5') ? c15 == '6' && c16 == '0' : c16 >= '0' && c16 <= '9';
    }

    public static final byte[] decodeFast(String str, int i11, int i12) {
        int i13;
        if (i12 == 0) {
            return new byte[0];
        }
        int i14 = (i11 + i12) - 1;
        int i15 = i11;
        while (i15 < i14 && f14491IA[str.charAt(i15)] < 0) {
            i15++;
        }
        while (i14 > 0 && f14491IA[str.charAt(i14)] < 0) {
            i14--;
        }
        int i16 = str.charAt(i14) == '=' ? str.charAt(i14 + (-1)) == '=' ? 2 : 1 : 0;
        int i17 = (i14 - i15) + 1;
        if (i12 > 76) {
            i13 = (str.charAt(76) == '\r' ? i17 / 78 : 0) << 1;
        } else {
            i13 = 0;
        }
        int i18 = (((i17 - i13) * 6) >> 3) - i16;
        byte[] bArr = new byte[i18];
        int i19 = (i18 / 3) * 3;
        int i21 = 0;
        int i22 = 0;
        while (i21 < i19) {
            int[] iArr = f14491IA;
            int i23 = i15 + 4;
            int i24 = iArr[str.charAt(i15 + 3)] | (iArr[str.charAt(i15 + 1)] << 12) | (iArr[str.charAt(i15)] << 18) | (iArr[str.charAt(i15 + 2)] << 6);
            bArr[i21] = (byte) (i24 >> 16);
            int i25 = i21 + 2;
            bArr[i21 + 1] = (byte) (i24 >> 8);
            i21 += 3;
            bArr[i25] = (byte) i24;
            if (i13 <= 0 || (i22 = i22 + 1) != 19) {
                i15 = i23;
            } else {
                i15 += 6;
                i22 = 0;
            }
        }
        if (i21 < i18) {
            int i26 = 0;
            int i27 = 0;
            while (i15 <= i14 - i16) {
                i26 |= f14491IA[str.charAt(i15)] << (18 - (i27 * 6));
                i27++;
                i15++;
            }
            int i28 = 16;
            while (i21 < i18) {
                bArr[i21] = (byte) (i26 >> i28);
                i28 -= 8;
                i21++;
            }
        }
        return bArr;
    }

    private int matchFieldHash(long j11) {
        char cCharAt = this.f14494ch;
        int i11 = 1;
        while (cCharAt != '\"' && cCharAt != '\'') {
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t' && cCharAt != '\f' && cCharAt != '\b') {
                this.fieldHash = 0L;
                this.matchStat = -2;
                return 0;
            }
            int i12 = i11 + 1;
            int i13 = this.f14493bp + i11;
            cCharAt = i13 >= this.len ? EOI : this.text.charAt(i13);
            i11 = i12;
        }
        int i14 = this.f14493bp + i11;
        long j12 = -3750763034362895579L;
        while (true) {
            if (i14 >= this.len) {
                break;
            }
            char cCharAt2 = this.text.charAt(i14);
            if (cCharAt2 == cCharAt) {
                i11 += (i14 - this.f14493bp) - i11;
                break;
            }
            j12 = 1099511628211L * (cCharAt2 ^ j12);
            i14++;
        }
        if (j12 != j11) {
            this.fieldHash = j12;
            this.matchStat = -2;
            return 0;
        }
        int i15 = i11 + 1;
        int i16 = this.f14493bp + i15;
        char cCharAt3 = i16 >= this.len ? EOI : this.text.charAt(i16);
        while (cCharAt3 != ':') {
            if (cCharAt3 > ' ' || !(cCharAt3 == ' ' || cCharAt3 == '\n' || cCharAt3 == '\r' || cCharAt3 == '\t' || cCharAt3 == '\f' || cCharAt3 == '\b')) {
                throw new JSONException("match feild error expect ':'");
            }
            int i17 = i15 + 1;
            int i18 = this.f14493bp + i15;
            cCharAt3 = i18 >= this.len ? EOI : this.text.charAt(i18);
            i15 = i17;
        }
        return i15 + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String readString(char[] r16, int r17) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexer.readString(char[], int):java.lang.String");
    }

    private void scanIdent() {
        this.f14495np = this.f14493bp - 1;
        this.hasSpecial = false;
        do {
            this.f14496sp++;
            next();
        } while (Character.isLetterOrDigit(this.f14494ch));
        String strStringVal = stringVal();
        if (strStringVal.equals("null")) {
            this.token = 8;
            return;
        }
        if (strStringVal.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
            this.token = 6;
            return;
        }
        if (strStringVal.equals("false")) {
            this.token = 7;
            return;
        }
        if (strStringVal.equals("new")) {
            this.token = 9;
            return;
        }
        if (strStringVal.equals("undefined")) {
            this.token = 23;
            return;
        }
        if (strStringVal.equals("Set")) {
            this.token = 21;
        } else if (strStringVal.equals("TreeSet")) {
            this.token = 22;
        } else {
            this.token = 18;
        }
    }

    private void setCalendar(char c11, char c12, char c13, char c14, char c15, char c16, char c17, char c18) {
        Calendar calendar = Calendar.getInstance(this.timeZone, this.locale);
        this.calendar = calendar;
        calendar.set(1, ((c11 - '0') * 1000) + ((c12 - '0') * 100) + ((c13 - '0') * 10) + (c14 - '0'));
        this.calendar.set(2, (((c15 - '0') * 10) + (c16 - '0')) - 1);
        this.calendar.set(5, ((c17 - '0') * 10) + (c18 - '0'));
    }

    private final String subString(int i11, int i12) {
        char[] cArr = this.sbuf;
        if (i12 < cArr.length) {
            this.text.getChars(i11, i11 + i12, cArr, 0);
            return new String(this.sbuf, 0, i12);
        }
        char[] cArr2 = new char[i12];
        this.text.getChars(i11, i12 + i11, cArr2, 0);
        return new String(cArr2);
    }

    public byte[] bytesValue() {
        return decodeFast(this.text, this.f14495np + 1, this.f14496sp);
    }

    public char charAt(int i11) {
        return i11 >= this.len ? EOI : this.text.charAt(i11);
    }

    public void close() {
        char[] cArr = this.sbuf;
        if (cArr.length <= 8196) {
            sbufLocal.set(cArr);
        }
        this.sbuf = null;
    }

    public final void config(Feature feature, boolean z11) {
        if (z11) {
            this.features |= feature.mask;
        } else {
            this.features &= ~feature.mask;
        }
        if (feature == Feature.InitStringFieldAsEmpty) {
            this.stringDefaultValue = z11 ? "" : null;
        }
        this.disableCircularReferenceDetect = (this.features & Feature.DisableCircularReferenceDetect.mask) != 0;
    }

    public final Number decimalValue(boolean z11) {
        char[] cArr;
        boolean z12;
        int i11 = (this.f14495np + this.f14496sp) - 1;
        char cCharAt = i11 >= this.len ? EOI : this.text.charAt(i11);
        try {
            if (cCharAt == 'F') {
                return Float.valueOf(Float.parseFloat(numberString()));
            }
            if (cCharAt == 'D') {
                return Double.valueOf(Double.parseDouble(numberString()));
            }
            if (z11) {
                return decimalValue();
            }
            char cCharAt2 = this.text.charAt((this.f14495np + this.f14496sp) - 1);
            int i12 = this.f14496sp;
            if (cCharAt2 == 'L' || cCharAt2 == 'S' || cCharAt2 == 'B' || cCharAt2 == 'F' || cCharAt2 == 'D') {
                i12--;
            }
            int i13 = this.f14495np;
            char[] cArr2 = this.sbuf;
            int i14 = 0;
            if (i12 < cArr2.length) {
                this.text.getChars(i13, i13 + i12, cArr2, 0);
                cArr = this.sbuf;
            } else {
                char[] cArr3 = new char[i12];
                this.text.getChars(i13, i13 + i12, cArr3, 0);
                cArr = cArr3;
            }
            if (i12 > 9 || this.exp) {
                return Double.valueOf(Double.parseDouble(new String(cArr, 0, i12)));
            }
            char c11 = cArr[0];
            int i15 = 2;
            if (c11 == '-') {
                c11 = cArr[1];
                z12 = true;
            } else if (c11 == '+') {
                c11 = cArr[1];
                z12 = false;
            } else {
                z12 = false;
                i15 = 1;
            }
            int i16 = c11 - '0';
            while (i15 < i12) {
                char c12 = cArr[i15];
                if (c12 == '.') {
                    i14 = 1;
                } else {
                    i16 = (i16 * 10) + (c12 - '0');
                    if (i14 != 0) {
                        i14 *= 10;
                    }
                }
                i15++;
            }
            double d11 = i16 / i14;
            if (z12) {
                d11 = -d11;
            }
            return Double.valueOf(d11);
        } catch (NumberFormatException e11) {
            throw new JSONException(e11.getMessage() + AVFSCacheConstants.COMMA_SEP + info());
        }
    }

    public String info() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("pos ");
        sb2.append(this.f14493bp);
        sb2.append(", json : ");
        sb2.append(this.len < 65536 ? this.text : this.text.substring(0, 65536));
        return sb2.toString();
    }

    public final int intValue() {
        int i11;
        boolean z11;
        int i12 = this.f14495np;
        int i13 = this.f14496sp + i12;
        int i14 = 0;
        if ((i12 >= this.len ? EOI : this.text.charAt(i12)) == '-') {
            i12++;
            i11 = Integer.MIN_VALUE;
            z11 = true;
        } else {
            i11 = -2147483647;
            z11 = false;
        }
        if (i12 < i13) {
            i14 = -((i12 >= this.len ? EOI : this.text.charAt(i12)) - '0');
            i12++;
        }
        while (i12 < i13) {
            int i15 = i12 + 1;
            char cCharAt = i12 >= this.len ? EOI : this.text.charAt(i12);
            if (cCharAt == 'L' || cCharAt == 'S' || cCharAt == 'B') {
                i12 = i15;
                break;
            }
            int i16 = cCharAt - '0';
            if (i14 < -214748364) {
                throw new NumberFormatException(numberString());
            }
            int i17 = i14 * 10;
            if (i17 < i11 + i16) {
                throw new NumberFormatException(numberString());
            }
            i14 = i17 - i16;
            i12 = i15;
        }
        if (!z11) {
            return -i14;
        }
        if (i12 > this.f14495np + 1) {
            return i14;
        }
        throw new NumberFormatException(numberString());
    }

    public final Number integerValue() throws NumberFormatException {
        char c11;
        boolean z11;
        long j11;
        long j12;
        int i11 = this.f14495np;
        int i12 = this.f14496sp + i11;
        int i13 = i12 - 1;
        char cCharAt = i13 >= this.len ? EOI : this.text.charAt(i13);
        if (cCharAt == 'B') {
            i12--;
            c11 = 'B';
        } else if (cCharAt == 'L') {
            i12--;
            c11 = 'L';
        } else if (cCharAt != 'S') {
            c11 = ' ';
        } else {
            i12--;
            c11 = 'S';
        }
        int i14 = this.f14495np;
        if ((i14 >= this.len ? EOI : this.text.charAt(i14)) == '-') {
            i11++;
            j11 = Long.MIN_VALUE;
            z11 = true;
        } else {
            z11 = false;
            j11 = -9223372036854775807L;
        }
        if (i11 < i12) {
            j12 = -((i11 >= this.len ? EOI : this.text.charAt(i11)) - '0');
            i11++;
        } else {
            j12 = 0;
        }
        while (i11 < i12) {
            int i15 = i11 + 1;
            int iCharAt = (i11 >= this.len ? EOI : this.text.charAt(i11)) - '0';
            if (j12 < -922337203685477580L) {
                return new BigInteger(numberString());
            }
            long j13 = j12 * 10;
            long j14 = j11;
            long j15 = iCharAt;
            if (j13 < j14 + j15) {
                return new BigInteger(numberString());
            }
            j12 = j13 - j15;
            i11 = i15;
            j11 = j14;
        }
        if (!z11) {
            long j16 = -j12;
            return (j16 > 2147483647L || c11 == 'L') ? Long.valueOf(j16) : c11 == 'S' ? Short.valueOf((short) j16) : c11 == 'B' ? Byte.valueOf((byte) j16) : Integer.valueOf((int) j16);
        }
        if (i11 > this.f14495np + 1) {
            return (j12 < -2147483648L || c11 == 'L') ? Long.valueOf(j12) : c11 == 'S' ? Short.valueOf((short) j12) : c11 == 'B' ? Byte.valueOf((byte) j12) : Integer.valueOf((int) j12);
        }
        throw new NumberFormatException(numberString());
    }

    public final boolean isBlankInput() {
        int i11 = 0;
        while (true) {
            char cCharAt = charAt(i11);
            if (cCharAt == 26) {
                return true;
            }
            if (cCharAt > ' ' || !(cCharAt == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t' || cCharAt == '\f' || cCharAt == '\b')) {
                break;
            }
            i11++;
        }
        return false;
    }

    public final boolean isEnabled(Feature feature) {
        return (feature.mask & this.features) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0088  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x005f -> B:8:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long longValue() throws java.lang.NumberFormatException {
        /*
            r13 = this;
            int r0 = r13.f14495np
            int r1 = r13.f14496sp
            int r1 = r1 + r0
            char r2 = r13.charAt(r0)
            r3 = 45
            r4 = 1
            if (r2 != r3) goto L15
            int r0 = r0 + 1
            r2 = -9223372036854775808
            r5 = r2
            r2 = 1
            goto L1b
        L15:
            r2 = 0
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L1b:
            if (r0 >= r1) goto L29
            int r3 = r0 + 1
            char r0 = r13.charAt(r0)
            int r0 = r0 + (-48)
            int r0 = -r0
            long r7 = (long) r0
        L27:
            r0 = r3
            goto L2b
        L29:
            r7 = 0
        L2b:
            if (r0 >= r1) goto L76
            int r3 = r0 + 1
            int r9 = r13.len
            if (r0 < r9) goto L36
            r0 = 26
            goto L3c
        L36:
            java.lang.String r9 = r13.text
            char r0 = r9.charAt(r0)
        L3c:
            r9 = 76
            if (r0 == r9) goto L75
            r9 = 83
            if (r0 == r9) goto L75
            r9 = 66
            if (r0 != r9) goto L49
            goto L75
        L49:
            int r0 = r0 + (-48)
            r9 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 < 0) goto L6b
            r9 = 10
            long r7 = r7 * r9
            long r9 = (long) r0
            long r11 = r5 + r9
            int r0 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r0 < 0) goto L61
            long r7 = r7 - r9
            goto L27
        L61:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = r13.numberString()
            r0.<init>(r1)
            throw r0
        L6b:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = r13.numberString()
            r0.<init>(r1)
            throw r0
        L75:
            r0 = r3
        L76:
            if (r2 == 0) goto L88
            int r1 = r13.f14495np
            int r1 = r1 + r4
            if (r0 <= r1) goto L7e
            return r7
        L7e:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = r13.numberString()
            r0.<init>(r1)
            throw r0
        L88:
            long r0 = -r7
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexer.longValue():long");
    }

    public boolean matchField(long j11) {
        int i11;
        char cCharAt = this.f14494ch;
        int i12 = this.f14493bp + 1;
        int i13 = 1;
        while (cCharAt != '\"' && cCharAt != '\'') {
            int i14 = i13;
            if (cCharAt > ' ' || !(cCharAt == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t' || cCharAt == '\f' || cCharAt == '\b')) {
                this.fieldHash = 0L;
                this.matchStat = -2;
                return false;
            }
            i13 = i14 + 1;
            int i15 = this.f14493bp + i14;
            cCharAt = i15 >= this.len ? EOI : this.text.charAt(i15);
        }
        int i16 = i13;
        long j12 = -3750763034362895579L;
        int i17 = i12;
        while (true) {
            if (i17 >= this.len) {
                i11 = i16;
                break;
            }
            char cCharAt2 = this.text.charAt(i17);
            if (cCharAt2 == cCharAt) {
                i11 = i16 + (i17 - i12) + 1;
                break;
            }
            j12 = (j12 ^ cCharAt2) * 1099511628211L;
            i17++;
        }
        if (j12 != j11) {
            this.matchStat = -2;
            this.fieldHash = j12;
            return false;
        }
        int i18 = i11 + 1;
        int i19 = this.f14493bp + i11;
        char cCharAt3 = i19 >= this.len ? EOI : this.text.charAt(i19);
        while (cCharAt3 != ':') {
            if (cCharAt3 > ' ' || !(cCharAt3 == ' ' || cCharAt3 == '\n' || cCharAt3 == '\r' || cCharAt3 == '\t' || cCharAt3 == '\f' || cCharAt3 == '\b')) {
                throw new JSONException("match feild error expect ':'");
            }
            int i21 = i18 + 1;
            int i22 = this.f14493bp + i18;
            cCharAt3 = i22 >= this.len ? EOI : this.text.charAt(i22);
            i18 = i21;
        }
        int i23 = this.f14493bp + i18;
        char cCharAt4 = i23 >= this.len ? EOI : this.text.charAt(i23);
        if (cCharAt4 == '{') {
            int i24 = i23 + 1;
            this.f14493bp = i24;
            this.f14494ch = i24 >= this.len ? EOI : this.text.charAt(i24);
            this.token = 12;
        } else if (cCharAt4 == '[') {
            int i25 = i23 + 1;
            this.f14493bp = i25;
            this.f14494ch = i25 >= this.len ? EOI : this.text.charAt(i25);
            this.token = 14;
        } else {
            this.f14493bp = i23;
            this.f14494ch = i23 >= this.len ? EOI : this.text.charAt(i23);
            nextToken();
        }
        return true;
    }

    public char next() {
        int i11 = this.f14493bp + 1;
        this.f14493bp = i11;
        char cCharAt = i11 >= this.len ? EOI : this.text.charAt(i11);
        this.f14494ch = cCharAt;
        return cCharAt;
    }

    public final void nextIdent() {
        char c11;
        while (true) {
            c11 = this.f14494ch;
            if (c11 > ' ' || !(c11 == ' ' || c11 == '\n' || c11 == '\r' || c11 == '\t' || c11 == '\f' || c11 == '\b')) {
                break;
            } else {
                next();
            }
        }
        if (c11 == '_' || Character.isLetter(c11)) {
            scanIdent();
        } else {
            nextToken();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0027, code lost:
    
        scanNumber();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00a1, code lost:
    
        if (r16.token == 20) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00a3, code lost:
    
        r16.token = 20;
        r1 = r16.eofPos;
        r16.f14493bp = r1;
        r16.pos = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ab, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00b3, code lost:
    
        throw new com.alibaba.fastjson.JSONException("EOF error");
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x00fe, code lost:
    
        scanIdent();
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0101, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void nextToken() {
        /*
            Method dump skipped, instructions count: 498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexer.nextToken():void");
    }

    public final void nextTokenWithChar(char c11) {
        this.f14496sp = 0;
        while (true) {
            char c12 = this.f14494ch;
            if (c12 == c11) {
                int i11 = this.f14493bp + 1;
                this.f14493bp = i11;
                this.f14494ch = i11 >= this.len ? EOI : this.text.charAt(i11);
                nextToken();
                return;
            }
            if (c12 != ' ' && c12 != '\n' && c12 != '\r' && c12 != '\t' && c12 != '\f' && c12 != '\b') {
                throw new JSONException("not match " + c11 + " - " + this.f14494ch);
            }
            next();
        }
    }

    public final String numberString() {
        char cCharAt = this.text.charAt((this.f14495np + this.f14496sp) - 1);
        int i11 = this.f14496sp;
        if (cCharAt == 'L' || cCharAt == 'S' || cCharAt == 'B' || cCharAt == 'F' || cCharAt == 'D') {
            i11--;
        }
        return subString(this.f14495np, i11);
    }

    public boolean scanBoolean() {
        int i11;
        boolean z11 = false;
        if (this.text.startsWith("false", this.f14493bp)) {
            i11 = 5;
        } else {
            if (this.text.startsWith(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, this.f14493bp)) {
                i11 = 4;
            } else {
                char c11 = this.f14494ch;
                if (c11 == '1') {
                    i11 = 1;
                } else {
                    if (c11 != '0') {
                        this.matchStat = -1;
                        return false;
                    }
                    i11 = 1;
                }
            }
            z11 = true;
        }
        int i12 = this.f14493bp + i11;
        this.f14493bp = i12;
        this.f14494ch = charAt(i12);
        return z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean scanFieldBoolean(long r13) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexer.scanFieldBoolean(long):boolean");
    }

    public Date scanFieldDate(long j11) {
        int i11;
        char cCharAt;
        char cCharAt2;
        int i12;
        Date date;
        this.matchStat = 0;
        int iMatchFieldHash = matchFieldHash(j11);
        if (iMatchFieldHash == 0) {
            return null;
        }
        int i13 = this.f14493bp;
        int i14 = iMatchFieldHash + 1;
        int i15 = i13 + iMatchFieldHash;
        int i16 = this.len;
        char cCharAt3 = EOI;
        char cCharAt4 = i15 >= i16 ? EOI : this.text.charAt(i15);
        if (cCharAt4 == '\"') {
            int i17 = this.f14493bp;
            int i18 = i17 + i14;
            int i19 = iMatchFieldHash + 2;
            int i21 = i17 + i14;
            if (i21 < this.len) {
                this.text.charAt(i21);
            }
            int iIndexOf = this.text.indexOf(34, this.f14493bp + i19);
            if (iIndexOf == -1) {
                throw new JSONException("unclosed str");
            }
            int i22 = iIndexOf - i18;
            this.f14493bp = i18;
            if (!scanISO8601DateIfMatch(false, i22)) {
                this.f14493bp = i13;
                this.matchStat = -1;
                return null;
            }
            date = this.calendar.getTime();
            int i23 = i19 + i22;
            i12 = i23 + 1;
            cCharAt2 = charAt(i23 + i13);
            this.f14493bp = i13;
        } else {
            if (cCharAt4 < '0' || cCharAt4 > '9') {
                this.matchStat = -1;
                return null;
            }
            long j12 = cCharAt4 - '0';
            while (true) {
                i11 = i14 + 1;
                int i24 = this.f14493bp + i14;
                cCharAt = i24 >= this.len ? EOI : this.text.charAt(i24);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                j12 = (j12 * 10) + (cCharAt - '0');
                i14 = i11;
            }
            if (cCharAt == '.') {
                this.matchStat = -1;
                return null;
            }
            if (cCharAt == '\"') {
                i12 = i14 + 2;
                int i25 = this.f14493bp + i11;
                cCharAt2 = i25 >= this.len ? EOI : this.text.charAt(i25);
            } else {
                cCharAt2 = cCharAt;
                i12 = i11;
            }
            if (j12 < 0) {
                this.matchStat = -1;
                return null;
            }
            date = new Date(j12);
        }
        if (cCharAt2 == ',') {
            int i26 = this.f14493bp + (i12 - 1) + 1;
            this.f14493bp = i26;
            if (i26 < this.len) {
                cCharAt3 = this.text.charAt(i26);
            }
            this.f14494ch = cCharAt3;
            this.matchStat = 3;
            this.token = 16;
            return date;
        }
        if (cCharAt2 != '}') {
            this.matchStat = -1;
            return null;
        }
        char cCharAt5 = charAt(this.f14493bp + i12);
        if (cCharAt5 == ',') {
            this.token = 16;
            int i27 = this.f14493bp + i12 + 1;
            this.f14493bp = i27;
            if (i27 < this.len) {
                cCharAt3 = this.text.charAt(i27);
            }
            this.f14494ch = cCharAt3;
        } else if (cCharAt5 == ']') {
            this.token = 15;
            int i28 = this.f14493bp + i12 + 1;
            this.f14493bp = i28;
            if (i28 < this.len) {
                cCharAt3 = this.text.charAt(i28);
            }
            this.f14494ch = cCharAt3;
        } else if (cCharAt5 == '}') {
            this.token = 13;
            int i29 = this.f14493bp + i12 + 1;
            this.f14493bp = i29;
            if (i29 < this.len) {
                cCharAt3 = this.text.charAt(i29);
            }
            this.f14494ch = cCharAt3;
        } else {
            if (cCharAt5 != 26) {
                this.matchStat = -1;
                return null;
            }
            this.token = 20;
            this.f14493bp += i12;
            this.f14494ch = EOI;
        }
        this.matchStat = 4;
        return date;
    }

    public final double scanFieldDouble(long j11) throws NumberFormatException {
        int i11;
        char cCharAt;
        int i12;
        double d11;
        double d12;
        int i13;
        char cCharAt2;
        this.matchStat = 0;
        int iMatchFieldHash = matchFieldHash(j11);
        if (iMatchFieldHash == 0) {
            return 0.0d;
        }
        int i14 = iMatchFieldHash + 1;
        char cCharAt3 = charAt(this.f14493bp + iMatchFieldHash);
        int i15 = this.f14493bp;
        int i16 = (i15 + i14) - 1;
        boolean z11 = cCharAt3 == '-';
        if (z11) {
            cCharAt3 = charAt(i15 + i14);
            i14 = iMatchFieldHash + 2;
        }
        if (cCharAt3 < '0' || cCharAt3 > '9') {
            this.matchStat = -1;
            return 0.0d;
        }
        int i17 = cCharAt3 - '0';
        while (true) {
            i11 = i14 + 1;
            cCharAt = charAt(this.f14493bp + i14);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            i17 = (i17 * 10) + (cCharAt - '0');
            i14 = i11;
        }
        if (cCharAt == '.') {
            int i18 = i14 + 2;
            char cCharAt4 = charAt(this.f14493bp + i11);
            if (cCharAt4 < '0' || cCharAt4 > '9') {
                this.matchStat = -1;
                return 0.0d;
            }
            i17 = (i17 * 10) + (cCharAt4 - '0');
            int i19 = 10;
            while (true) {
                i13 = i18 + 1;
                cCharAt2 = charAt(this.f14493bp + i18);
                if (cCharAt2 < '0' || cCharAt2 > '9') {
                    break;
                }
                i17 = (i17 * 10) + (cCharAt2 - '0');
                i19 *= 10;
                i18 = i13;
            }
            int i21 = i19;
            cCharAt = cCharAt2;
            i12 = i21;
            i11 = i13;
        } else {
            i12 = 1;
        }
        boolean z12 = cCharAt == 'e' || cCharAt == 'E';
        if (z12) {
            int i22 = i11 + 1;
            cCharAt = charAt(this.f14493bp + i11);
            d11 = 0.0d;
            if (cCharAt == '+' || cCharAt == '-') {
                i11 += 2;
                cCharAt = charAt(this.f14493bp + i22);
            } else {
                i11 = i22;
            }
            while (cCharAt >= '0' && cCharAt <= '9') {
                cCharAt = charAt(this.f14493bp + i11);
                i11++;
            }
        } else {
            d11 = 0.0d;
        }
        int i23 = ((this.f14493bp + i11) - i16) - 1;
        if (z12 || i23 >= 10) {
            d12 = Double.parseDouble(subString(i16, i23));
        } else {
            d12 = i17 / i12;
            if (z11) {
                d12 = -d12;
            }
        }
        if (cCharAt == ',') {
            this.f14493bp += i11 - 1;
            next();
            this.matchStat = 3;
            this.token = 16;
            return d12;
        }
        if (cCharAt != '}') {
            this.matchStat = -1;
            return d11;
        }
        char cCharAt5 = charAt(this.f14493bp + i11);
        if (cCharAt5 == ',') {
            this.token = 16;
            this.f14493bp += i11;
            next();
        } else if (cCharAt5 == ']') {
            this.token = 15;
            this.f14493bp += i11;
            next();
        } else if (cCharAt5 == '}') {
            this.token = 13;
            this.f14493bp += i11;
            next();
        } else {
            if (cCharAt5 != 26) {
                this.matchStat = -1;
                return d11;
            }
            this.f14493bp += i11;
            this.token = 20;
            this.f14494ch = EOI;
        }
        this.matchStat = 4;
        return d12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:144:0x0224, code lost:
    
        r20 = r3;
        r19.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0229, code lost:
    
        return r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00de, code lost:
    
        r19.matchStat = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e0, code lost:
    
        return r20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final double[] scanFieldDoubleArray(long r20) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 554
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexer.scanFieldDoubleArray(long):double[]");
    }

    /* JADX WARN: Code restructure failed: missing block: B:166:0x0297, code lost:
    
        r21.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x029a, code lost:
    
        return r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f1, code lost:
    
        r21.matchStat = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f3, code lost:
    
        return r22;
     */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0136 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0145  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x0133 -> B:88:0x0134). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final double[][] scanFieldDoubleArray2(long r22) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 671
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexer.scanFieldDoubleArray2(long):double[][]");
    }

    public final float scanFieldFloat(long j11) throws NumberFormatException {
        int i11;
        char cCharAt;
        int i12;
        float f11;
        float f12;
        int i13;
        char cCharAt2;
        this.matchStat = 0;
        int iMatchFieldHash = matchFieldHash(j11);
        if (iMatchFieldHash == 0) {
            return 0.0f;
        }
        int i14 = iMatchFieldHash + 1;
        char cCharAt3 = charAt(this.f14493bp + iMatchFieldHash);
        int i15 = this.f14493bp;
        int i16 = (i15 + i14) - 1;
        boolean z11 = cCharAt3 == '-';
        if (z11) {
            cCharAt3 = charAt(i15 + i14);
            i14 = iMatchFieldHash + 2;
        }
        if (cCharAt3 < '0' || cCharAt3 > '9') {
            this.matchStat = -1;
            return 0.0f;
        }
        int i17 = cCharAt3 - '0';
        while (true) {
            i11 = i14 + 1;
            cCharAt = charAt(this.f14493bp + i14);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            i17 = (i17 * 10) + (cCharAt - '0');
            i14 = i11;
        }
        if (cCharAt == '.') {
            int i18 = i14 + 2;
            char cCharAt4 = charAt(this.f14493bp + i11);
            if (cCharAt4 < '0' || cCharAt4 > '9') {
                this.matchStat = -1;
                return 0.0f;
            }
            i17 = (i17 * 10) + (cCharAt4 - '0');
            int i19 = 10;
            while (true) {
                i13 = i18 + 1;
                cCharAt2 = charAt(this.f14493bp + i18);
                if (cCharAt2 < '0' || cCharAt2 > '9') {
                    break;
                }
                i17 = (i17 * 10) + (cCharAt2 - '0');
                i19 *= 10;
                i18 = i13;
            }
            int i21 = i19;
            cCharAt = cCharAt2;
            i12 = i21;
            i11 = i13;
        } else {
            i12 = 1;
        }
        boolean z12 = cCharAt == 'e' || cCharAt == 'E';
        if (z12) {
            int i22 = i11 + 1;
            cCharAt = charAt(this.f14493bp + i11);
            f11 = 0.0f;
            if (cCharAt == '+' || cCharAt == '-') {
                i11 += 2;
                cCharAt = charAt(this.f14493bp + i22);
            } else {
                i11 = i22;
            }
            while (cCharAt >= '0' && cCharAt <= '9') {
                cCharAt = charAt(this.f14493bp + i11);
                i11++;
            }
        } else {
            f11 = 0.0f;
        }
        int i23 = ((this.f14493bp + i11) - i16) - 1;
        if (z12 || i23 >= 10) {
            f12 = Float.parseFloat(subString(i16, i23));
        } else {
            f12 = i17 / i12;
            if (z11) {
                f12 = -f12;
            }
        }
        if (cCharAt == ',') {
            this.f14493bp += i11 - 1;
            next();
            this.matchStat = 3;
            this.token = 16;
            return f12;
        }
        if (cCharAt != '}') {
            this.matchStat = -1;
            return f11;
        }
        char cCharAt5 = charAt(this.f14493bp + i11);
        if (cCharAt5 == ',') {
            this.token = 16;
            this.f14493bp += i11;
            next();
        } else if (cCharAt5 == ']') {
            this.token = 15;
            this.f14493bp += i11;
            next();
        } else if (cCharAt5 == '}') {
            this.token = 13;
            this.f14493bp += i11;
            next();
        } else {
            if (cCharAt5 != 26) {
                this.matchStat = -1;
                return f11;
            }
            this.f14493bp += i11;
            this.token = 20;
            this.f14494ch = EOI;
        }
        this.matchStat = 4;
        return f12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:144:0x0224, code lost:
    
        r20 = r3;
        r19.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0229, code lost:
    
        return r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00de, code lost:
    
        r19.matchStat = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e0, code lost:
    
        return r20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float[] scanFieldFloatArray(long r20) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 554
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexer.scanFieldFloatArray(long):float[]");
    }

    /* JADX WARN: Code restructure failed: missing block: B:167:0x0294, code lost:
    
        r21.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0297, code lost:
    
        return r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f2, code lost:
    
        r21.matchStat = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00f4, code lost:
    
        return r22;
     */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0137 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0146  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x0134 -> B:89:0x0135). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float[][] scanFieldFloatArray2(long r22) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 664
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexer.scanFieldFloatArray2(long):float[][]");
    }

    public int scanFieldInt(long j11) {
        int i11;
        char cCharAt;
        this.matchStat = 0;
        int iMatchFieldHash = matchFieldHash(j11);
        if (iMatchFieldHash == 0) {
            return 0;
        }
        int i12 = iMatchFieldHash + 1;
        int i13 = this.f14493bp + iMatchFieldHash;
        int i14 = this.len;
        char cCharAt2 = EOI;
        char cCharAt3 = i13 >= i14 ? EOI : this.text.charAt(i13);
        boolean z11 = cCharAt3 == '\"';
        if (z11) {
            int i15 = iMatchFieldHash + 2;
            int i16 = this.f14493bp + i12;
            cCharAt3 = i16 >= this.len ? EOI : this.text.charAt(i16);
            i12 = i15;
            z11 = true;
        }
        boolean z12 = cCharAt3 == '-';
        if (z12) {
            int i17 = i12 + 1;
            int i18 = this.f14493bp + i12;
            cCharAt3 = i18 >= this.len ? EOI : this.text.charAt(i18);
            i12 = i17;
        }
        if (cCharAt3 < '0' || cCharAt3 > '9') {
            this.matchStat = -1;
            return 0;
        }
        int i19 = cCharAt3 - '0';
        while (true) {
            i11 = i12 + 1;
            int i21 = this.f14493bp + i12;
            cCharAt = i21 >= this.len ? EOI : this.text.charAt(i21);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            i19 = (i19 * 10) + (cCharAt - '0');
            i12 = i11;
        }
        if (cCharAt == '.') {
            this.matchStat = -1;
            return 0;
        }
        if (cCharAt == '\"') {
            if (!z11) {
                this.matchStat = -1;
                return 0;
            }
            int i22 = i12 + 2;
            int i23 = this.f14493bp + i11;
            cCharAt = i23 >= this.len ? EOI : this.text.charAt(i23);
            i11 = i22;
        }
        if (i19 < 0) {
            this.matchStat = -1;
            return 0;
        }
        while (cCharAt != ',') {
            if (cCharAt > ' ' || !(cCharAt == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t' || cCharAt == '\f' || cCharAt == '\b')) {
                if (cCharAt != '}') {
                    this.matchStat = -1;
                    return 0;
                }
                char cCharAt4 = charAt(this.f14493bp + i11);
                if (cCharAt4 == ',') {
                    this.token = 16;
                    int i24 = this.f14493bp + i11 + 1;
                    this.f14493bp = i24;
                    if (i24 < this.len) {
                        cCharAt2 = this.text.charAt(i24);
                    }
                    this.f14494ch = cCharAt2;
                } else if (cCharAt4 == ']') {
                    this.token = 15;
                    int i25 = this.f14493bp + i11 + 1;
                    this.f14493bp = i25;
                    if (i25 < this.len) {
                        cCharAt2 = this.text.charAt(i25);
                    }
                    this.f14494ch = cCharAt2;
                } else if (cCharAt4 == '}') {
                    this.token = 13;
                    int i26 = this.f14493bp + i11 + 1;
                    this.f14493bp = i26;
                    if (i26 < this.len) {
                        cCharAt2 = this.text.charAt(i26);
                    }
                    this.f14494ch = cCharAt2;
                } else {
                    if (cCharAt4 != 26) {
                        this.matchStat = -1;
                        return 0;
                    }
                    this.token = 20;
                    this.f14493bp += i11;
                    this.f14494ch = EOI;
                }
                this.matchStat = 4;
                if (z12) {
                    return -i19;
                }
                return i19;
            }
            int i27 = i11 + 1;
            int i28 = this.f14493bp + i11;
            cCharAt = i28 >= this.len ? EOI : this.text.charAt(i28);
            i11 = i27;
        }
        int i29 = this.f14493bp + (i11 - 1) + 1;
        this.f14493bp = i29;
        if (i29 < this.len) {
            cCharAt2 = this.text.charAt(i29);
        }
        this.f14494ch = cCharAt2;
        this.matchStat = 3;
        this.token = 16;
        if (z12) {
            return -i19;
        }
        return i19;
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x0162, code lost:
    
        r18.matchStat = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0165, code lost:
    
        return r19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int[] scanFieldIntArray(long r19) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexer.scanFieldIntArray(long):int[]");
    }

    public long scanFieldLong(long j11) {
        int i11;
        long j12;
        char cCharAt;
        this.matchStat = 0;
        int iMatchFieldHash = matchFieldHash(j11);
        long j13 = 0;
        if (iMatchFieldHash == 0) {
            return 0L;
        }
        int i12 = iMatchFieldHash + 1;
        int i13 = this.f14493bp + iMatchFieldHash;
        int i14 = this.len;
        char cCharAt2 = EOI;
        char cCharAt3 = i13 >= i14 ? EOI : this.text.charAt(i13);
        boolean z11 = cCharAt3 == '\"';
        if (z11) {
            int i15 = iMatchFieldHash + 2;
            int i16 = this.f14493bp + i12;
            cCharAt3 = i16 >= this.len ? EOI : this.text.charAt(i16);
            i12 = i15;
        }
        boolean z12 = cCharAt3 == '-';
        if (z12) {
            int i17 = i12 + 1;
            int i18 = this.f14493bp + i12;
            i12 = i17;
            cCharAt3 = i18 >= this.len ? EOI : this.text.charAt(i18);
        }
        if (cCharAt3 < '0' || cCharAt3 > '9') {
            this.matchStat = -1;
            return 0L;
        }
        long j14 = cCharAt3 - '0';
        while (true) {
            i11 = i12 + 1;
            int i19 = this.f14493bp + i12;
            j12 = j13;
            cCharAt = i19 >= this.len ? EOI : this.text.charAt(i19);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            j14 = (j14 * 10) + (cCharAt - '0');
            j13 = j12;
            i12 = i11;
        }
        if (cCharAt == '.') {
            this.matchStat = -1;
            return j12;
        }
        if (cCharAt == '\"') {
            if (!z11) {
                this.matchStat = -1;
                return j12;
            }
            int i21 = i12 + 2;
            int i22 = this.f14493bp + i11;
            cCharAt = i22 >= this.len ? EOI : this.text.charAt(i22);
            i11 = i21;
        }
        if (j14 < j12) {
            this.matchStat = -1;
            return j12;
        }
        if (cCharAt == ',') {
            int i23 = this.f14493bp + (i11 - 1) + 1;
            this.f14493bp = i23;
            if (i23 < this.len) {
                cCharAt2 = this.text.charAt(i23);
            }
            this.f14494ch = cCharAt2;
            this.matchStat = 3;
            this.token = 16;
            if (z12) {
                return -j14;
            }
        } else {
            if (cCharAt != '}') {
                this.matchStat = -1;
                return j12;
            }
            char cCharAt4 = charAt(this.f14493bp + i11);
            if (cCharAt4 == ',') {
                this.token = 16;
                int i24 = this.f14493bp + i11 + 1;
                this.f14493bp = i24;
                if (i24 < this.len) {
                    cCharAt2 = this.text.charAt(i24);
                }
                this.f14494ch = cCharAt2;
            } else if (cCharAt4 == ']') {
                this.token = 15;
                int i25 = this.f14493bp + i11 + 1;
                this.f14493bp = i25;
                if (i25 < this.len) {
                    cCharAt2 = this.text.charAt(i25);
                }
                this.f14494ch = cCharAt2;
            } else if (cCharAt4 == '}') {
                this.token = 13;
                int i26 = this.f14493bp + i11 + 1;
                this.f14493bp = i26;
                if (i26 < this.len) {
                    cCharAt2 = this.text.charAt(i26);
                }
                this.f14494ch = cCharAt2;
            } else {
                if (cCharAt4 != 26) {
                    this.matchStat = -1;
                    return j12;
                }
                this.token = 20;
                this.f14493bp += i11;
                this.f14494ch = EOI;
            }
            this.matchStat = 4;
            if (z12) {
                return -j14;
            }
        }
        return j14;
    }

    public String scanFieldString(long j11) {
        String str;
        this.matchStat = 0;
        int iMatchFieldHash = matchFieldHash(j11);
        if (iMatchFieldHash == 0) {
            return null;
        }
        int i11 = iMatchFieldHash + 1;
        int i12 = this.f14493bp + iMatchFieldHash;
        if (i12 >= this.len) {
            throw new JSONException("unclosed str, " + info());
        }
        if (this.text.charAt(i12) != '\"') {
            this.matchStat = -1;
            return this.stringDefaultValue;
        }
        int i13 = this.f14493bp + i11;
        int iIndexOf = this.text.indexOf(34, i13);
        if (iIndexOf == -1) {
            throw new JSONException("unclosed str, " + info());
        }
        if (f14492V6) {
            str = this.text.substring(i13, iIndexOf);
        } else {
            int i14 = iIndexOf - i13;
            str = new String(sub_chars(this.f14493bp + i11, i14), 0, i14);
        }
        if (str.indexOf(92) != -1) {
            boolean z11 = false;
            while (true) {
                int i15 = iIndexOf - 1;
                int i16 = 0;
                while (i15 >= 0 && this.text.charAt(i15) == '\\') {
                    i16++;
                    i15--;
                    z11 = true;
                }
                if (i16 % 2 == 0) {
                    break;
                }
                iIndexOf = this.text.indexOf(34, iIndexOf + 1);
            }
            int i17 = iIndexOf - i13;
            char[] cArrSub_chars = sub_chars(this.f14493bp + i11, i17);
            if (z11) {
                str = readString(cArrSub_chars, i17);
            } else {
                str = new String(cArrSub_chars, 0, i17);
                if (str.indexOf(92) != -1) {
                    str = readString(cArrSub_chars, i17);
                }
            }
        }
        int i18 = iIndexOf + 1;
        int i19 = this.len;
        char cCharAt = EOI;
        char cCharAt2 = i18 >= i19 ? EOI : this.text.charAt(i18);
        if (cCharAt2 == ',') {
            int i21 = iIndexOf + 2;
            this.f14493bp = i21;
            if (i21 < this.len) {
                cCharAt = this.text.charAt(i21);
            }
            this.f14494ch = cCharAt;
            this.matchStat = 3;
            this.token = 16;
            return str;
        }
        if (cCharAt2 != '}') {
            this.matchStat = -1;
            return this.stringDefaultValue;
        }
        int i22 = iIndexOf + 2;
        char cCharAt3 = i22 >= this.len ? EOI : this.text.charAt(i22);
        if (cCharAt3 == ',') {
            this.token = 16;
            this.f14493bp = i22;
            next();
        } else if (cCharAt3 == ']') {
            this.token = 15;
            this.f14493bp = i22;
            next();
        } else if (cCharAt3 == '}') {
            this.token = 13;
            this.f14493bp = i22;
            next();
        } else {
            if (cCharAt3 != 26) {
                this.matchStat = -1;
                return this.stringDefaultValue;
            }
            this.token = 20;
            this.f14493bp = i22;
            this.f14494ch = EOI;
        }
        this.matchStat = 4;
        return str;
    }

    public long scanFieldSymbol(long j11) {
        this.matchStat = 0;
        int iMatchFieldHash = matchFieldHash(j11);
        if (iMatchFieldHash == 0) {
            return 0L;
        }
        int i11 = iMatchFieldHash + 1;
        int i12 = this.f14493bp + iMatchFieldHash;
        int i13 = this.len;
        char cCharAt = EOI;
        if ((i12 >= i13 ? EOI : this.text.charAt(i12)) != '\"') {
            this.matchStat = -1;
            return 0L;
        }
        long j12 = -3750763034362895579L;
        while (true) {
            int i14 = i11 + 1;
            int i15 = this.f14493bp + i11;
            char cCharAt2 = i15 >= this.len ? EOI : this.text.charAt(i15);
            if (cCharAt2 == '\"') {
                int i16 = i11 + 2;
                int i17 = this.f14493bp + i14;
                char cCharAt3 = i17 >= this.len ? EOI : this.text.charAt(i17);
                if (cCharAt3 == ',') {
                    int i18 = this.f14493bp + i11 + 1 + 1;
                    this.f14493bp = i18;
                    if (i18 < this.len) {
                        cCharAt = this.text.charAt(i18);
                    }
                    this.f14494ch = cCharAt;
                    this.matchStat = 3;
                    return j12;
                }
                if (cCharAt3 != '}') {
                    this.matchStat = -1;
                    return 0L;
                }
                int i19 = this.f14493bp + i16;
                char cCharAt4 = i19 >= this.len ? EOI : this.text.charAt(i19);
                if (cCharAt4 == ',') {
                    this.token = 16;
                    this.f14493bp += i11 + 2;
                    next();
                } else if (cCharAt4 == ']') {
                    this.token = 15;
                    this.f14493bp += i11 + 2;
                    next();
                } else if (cCharAt4 == '}') {
                    this.token = 13;
                    this.f14493bp += i11 + 2;
                    next();
                } else {
                    if (cCharAt4 != 26) {
                        this.matchStat = -1;
                        return 0L;
                    }
                    this.token = 20;
                    this.f14493bp += i11 + 2;
                    this.f14494ch = EOI;
                }
                this.matchStat = 4;
                return j12;
            }
            j12 = (j12 ^ cCharAt2) * 1099511628211L;
            if (cCharAt2 == '\\') {
                this.matchStat = -1;
                return 0L;
            }
            i11 = i14;
        }
    }

    public boolean scanISO8601DateIfMatch(boolean z11) {
        return scanISO8601DateIfMatch(z11, this.len - this.f14493bp);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c1, code lost:
    
        if (r0 != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c4, code lost:
    
        return -r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c5, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long scanLongValue() {
        /*
            r13 = this;
            r0 = 0
            r13.f14495np = r0
            char r1 = r13.f14494ch
            r2 = 45
            r3 = 1
            if (r1 != r2) goto L3d
            r13.f14495np = r3
            int r0 = r13.f14493bp
            int r0 = r0 + r3
            r13.f14493bp = r0
            int r1 = r13.len
            if (r0 >= r1) goto L22
            java.lang.String r1 = r13.text
            char r0 = r1.charAt(r0)
            r13.f14494ch = r0
            r0 = -9223372036854775808
            r1 = r0
            r0 = 1
            goto L42
        L22:
            com.alibaba.fastjson.JSONException r0 = new com.alibaba.fastjson.JSONException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "syntax error, "
            r1.append(r2)
            java.lang.String r2 = r13.info()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L3d:
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L42:
            r4 = 0
        L44:
            char r6 = r13.f14494ch
            r7 = 48
            if (r6 < r7) goto Lc1
            r7 = 57
            if (r6 > r7) goto Lc1
            int r6 = r6 + (-48)
            r7 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            java.lang.String r9 = ", "
            java.lang.String r10 = "error long value, "
            int r11 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r11 < 0) goto La2
            r7 = 10
            long r4 = r4 * r7
            long r6 = (long) r6
            long r11 = r1 + r6
            int r8 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r8 < 0) goto L83
            long r4 = r4 - r6
            int r6 = r13.f14495np
            int r6 = r6 + r3
            r13.f14495np = r6
            int r6 = r13.f14493bp
            int r6 = r6 + r3
            r13.f14493bp = r6
            int r7 = r13.len
            if (r6 < r7) goto L7a
            r6 = 26
            goto L80
        L7a:
            java.lang.String r7 = r13.text
            char r6 = r7.charAt(r6)
        L80:
            r13.f14494ch = r6
            goto L44
        L83:
            com.alibaba.fastjson.JSONException r0 = new com.alibaba.fastjson.JSONException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r10)
            r1.append(r4)
            r1.append(r9)
            java.lang.String r2 = r13.info()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        La2:
            com.alibaba.fastjson.JSONException r0 = new com.alibaba.fastjson.JSONException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r10)
            r1.append(r4)
            r1.append(r9)
            java.lang.String r2 = r13.info()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Lc1:
            if (r0 != 0) goto Lc5
            long r0 = -r4
            return r0
        Lc5:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexer.scanLongValue():long");
    }

    public final void scanNumber() {
        char c11;
        char c12;
        int i11 = this.f14493bp;
        this.f14495np = i11;
        this.exp = false;
        if (this.f14494ch == '-') {
            this.f14496sp++;
            int i12 = i11 + 1;
            this.f14493bp = i12;
            this.f14494ch = i12 >= this.len ? EOI : this.text.charAt(i12);
        }
        while (true) {
            c11 = this.f14494ch;
            if (c11 < '0' || c11 > '9') {
                break;
            }
            this.f14496sp++;
            int i13 = this.f14493bp + 1;
            this.f14493bp = i13;
            this.f14494ch = i13 >= this.len ? EOI : this.text.charAt(i13);
        }
        this.isDouble = false;
        if (c11 == '.') {
            this.f14496sp++;
            int i14 = this.f14493bp + 1;
            this.f14493bp = i14;
            this.f14494ch = i14 >= this.len ? EOI : this.text.charAt(i14);
            this.isDouble = true;
            while (true) {
                char c13 = this.f14494ch;
                if (c13 < '0' || c13 > '9') {
                    break;
                }
                this.f14496sp++;
                int i15 = this.f14493bp + 1;
                this.f14493bp = i15;
                this.f14494ch = i15 >= this.len ? EOI : this.text.charAt(i15);
            }
        }
        char c14 = this.f14494ch;
        if (c14 == 'L' || c14 == 'S' || c14 == 'B') {
            this.f14496sp++;
            next();
        } else if (c14 == 'F' || c14 == 'D') {
            this.f14496sp++;
            next();
            this.isDouble = true;
        } else if (c14 == 'e' || c14 == 'E') {
            this.f14496sp++;
            int i16 = this.f14493bp + 1;
            this.f14493bp = i16;
            char cCharAt = i16 >= this.len ? EOI : this.text.charAt(i16);
            this.f14494ch = cCharAt;
            if (cCharAt == '+' || cCharAt == '-') {
                this.f14496sp++;
                int i17 = this.f14493bp + 1;
                this.f14493bp = i17;
                this.f14494ch = i17 >= this.len ? EOI : this.text.charAt(i17);
            }
            while (true) {
                c12 = this.f14494ch;
                if (c12 < '0' || c12 > '9') {
                    break;
                }
                this.f14496sp++;
                int i18 = this.f14493bp + 1;
                this.f14493bp = i18;
                this.f14494ch = i18 >= this.len ? EOI : this.text.charAt(i18);
            }
            if (c12 == 'D' || c12 == 'F') {
                this.f14496sp++;
                next();
            }
            this.exp = true;
            this.isDouble = true;
        }
        if (this.isDouble) {
            this.token = 3;
        } else {
            this.token = 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x024e A[Catch: NumberFormatException -> 0x022c, TryCatch #0 {NumberFormatException -> 0x022c, blocks: (B:120:0x0207, B:126:0x0213, B:128:0x0218, B:134:0x0229, B:131:0x0220, B:133:0x0227, B:138:0x0230, B:141:0x0236, B:143:0x023b, B:146:0x0241, B:125:0x0210, B:148:0x0246, B:150:0x024e, B:152:0x0253), top: B:156:0x0203 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0253 A[Catch: NumberFormatException -> 0x022c, TRY_LEAVE, TryCatch #0 {NumberFormatException -> 0x022c, blocks: (B:120:0x0207, B:126:0x0213, B:128:0x0218, B:134:0x0229, B:131:0x0220, B:133:0x0227, B:138:0x0230, B:141:0x0236, B:143:0x023b, B:146:0x0241, B:125:0x0210, B:148:0x0246, B:150:0x024e, B:152:0x0253), top: B:156:0x0203 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x018c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Number scanNumberValue() {
        /*
            Method dump skipped, instructions count: 638
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexer.scanNumberValue():java.lang.Number");
    }

    public final void scanString() {
        char c11 = this.f14494ch;
        int i11 = this.f14493bp + 1;
        int iIndexOf = this.text.indexOf(c11, i11);
        if (iIndexOf == -1) {
            throw new JSONException("unclosed str, " + info());
        }
        int i12 = iIndexOf - i11;
        char[] cArrSub_chars = sub_chars(this.f14493bp + 1, i12);
        boolean z11 = false;
        while (i12 > 0 && cArrSub_chars[i12 - 1] == '\\') {
            int i13 = 1;
            for (int i14 = i12 - 2; i14 >= 0 && cArrSub_chars[i14] == '\\'; i14--) {
                i13++;
            }
            if (i13 % 2 == 0) {
                break;
            }
            int iIndexOf2 = this.text.indexOf(c11, iIndexOf + 1);
            int i15 = (iIndexOf2 - iIndexOf) + i12;
            if (i15 >= cArrSub_chars.length) {
                int length = (cArrSub_chars.length * 3) / 2;
                if (length < i15) {
                    length = i15;
                }
                char[] cArr = new char[length];
                System.arraycopy(cArrSub_chars, 0, cArr, 0, cArrSub_chars.length);
                cArrSub_chars = cArr;
            }
            this.text.getChars(iIndexOf, iIndexOf2, cArrSub_chars, i12);
            iIndexOf = iIndexOf2;
            i12 = i15;
            z11 = true;
        }
        if (!z11) {
            for (int i16 = 0; i16 < i12; i16++) {
                if (cArrSub_chars[i16] == '\\') {
                    z11 = true;
                }
            }
        }
        this.sbuf = cArrSub_chars;
        this.f14496sp = i12;
        this.f14495np = this.f14493bp;
        this.hasSpecial = z11;
        int i17 = iIndexOf + 1;
        this.f14493bp = i17;
        this.f14494ch = i17 >= this.len ? EOI : this.text.charAt(i17);
        this.token = 4;
    }

    public String scanStringValue(char c11) {
        String str;
        int i11 = this.f14493bp + 1;
        int iIndexOf = this.text.indexOf(c11, i11);
        if (iIndexOf == -1) {
            throw new JSONException("unclosed str, " + info());
        }
        if (f14492V6) {
            str = this.text.substring(i11, iIndexOf);
        } else {
            int i12 = iIndexOf - i11;
            str = new String(sub_chars(this.f14493bp + 1, i12), 0, i12);
        }
        if (str.indexOf(92) != -1) {
            while (true) {
                int i13 = 0;
                for (int i14 = iIndexOf - 1; i14 >= 0 && this.text.charAt(i14) == '\\'; i14--) {
                    i13++;
                }
                if (i13 % 2 == 0) {
                    break;
                }
                iIndexOf = this.text.indexOf(c11, iIndexOf + 1);
            }
            int i15 = iIndexOf - i11;
            str = readString(sub_chars(this.f14493bp + 1, i15), i15);
        }
        int i16 = iIndexOf + 1;
        this.f14493bp = i16;
        this.f14494ch = i16 >= this.len ? EOI : this.text.charAt(i16);
        return str;
    }

    public final String scanSymbol(SymbolTable symbolTable) {
        char c11;
        while (true) {
            c11 = this.f14494ch;
            if (c11 != ' ' && c11 != '\n' && c11 != '\r' && c11 != '\t' && c11 != '\f' && c11 != '\b') {
                break;
            }
            next();
        }
        if (c11 == '\"') {
            return scanSymbol(symbolTable, Typography.quote);
        }
        if (c11 == '\'') {
            return scanSymbol(symbolTable, '\'');
        }
        if (c11 == '}') {
            next();
            this.token = 13;
            return null;
        }
        if (c11 == ',') {
            next();
            this.token = 16;
            return null;
        }
        if (c11 != 26) {
            return scanSymbolUnQuoted(symbolTable);
        }
        this.token = 20;
        return null;
    }

    public final String scanSymbolUnQuoted(SymbolTable symbolTable) {
        int i11 = this.f14494ch;
        boolean[] zArr = firstIdentifierFlags;
        if (i11 < zArr.length && !zArr[i11]) {
            throw new JSONException("illegal identifier : " + this.f14494ch + AVFSCacheConstants.COMMA_SEP + info());
        }
        this.f14495np = this.f14493bp;
        this.f14496sp = 1;
        while (true) {
            char next = next();
            boolean[] zArr2 = identifierFlags;
            if (next < zArr2.length && !zArr2[next]) {
                break;
            }
            i11 = (i11 * 31) + next;
            this.f14496sp++;
        }
        this.f14494ch = charAt(this.f14493bp);
        this.token = 18;
        if (this.f14496sp == 4 && this.text.startsWith("null", this.f14495np)) {
            return null;
        }
        return symbolTable.addSymbol(this.text, this.f14495np, this.f14496sp, i11);
    }

    public void setTime(char c11, char c12, char c13, char c14, char c15, char c16) {
        this.calendar.set(11, ((c11 - '0') * 10) + (c12 - '0'));
        this.calendar.set(12, ((c13 - '0') * 10) + (c14 - '0'));
        this.calendar.set(13, ((c15 - '0') * 10) + (c16 - '0'));
    }

    public void setTimeZone(char c11, char c12, char c13) {
        int i11 = (((c12 - '0') * 10) + (c13 - '0')) * Constants.ONE_HOUR;
        if (c11 == '-') {
            i11 = -i11;
        }
        if (this.calendar.getTimeZone().getRawOffset() != i11) {
            String[] availableIDs = TimeZone.getAvailableIDs(i11);
            if (availableIDs.length > 0) {
                this.calendar.setTimeZone(DesugarTimeZone.getTimeZone(availableIDs[0]));
            }
        }
    }

    public void skipComment() {
        next();
        char c11 = this.f14494ch;
        if (c11 == '/') {
            do {
                next();
            } while (this.f14494ch != '\n');
            next();
        } else {
            if (c11 != '*') {
                throw new JSONException("invalid comment");
            }
            next();
            while (true) {
                char c12 = this.f14494ch;
                if (c12 == 26) {
                    return;
                }
                if (c12 == '*') {
                    next();
                    if (this.f14494ch == '/') {
                        next();
                        return;
                    }
                } else {
                    next();
                }
            }
        }
    }

    public final void skipWhitespace() {
        while (true) {
            char c11 = this.f14494ch;
            if (c11 > '/') {
                return;
            }
            if (c11 == ' ' || c11 == '\r' || c11 == '\n' || c11 == '\t' || c11 == '\f' || c11 == '\b') {
                next();
            } else if (c11 != '/') {
                return;
            } else {
                skipComment();
            }
        }
    }

    public final String stringVal() {
        return this.hasSpecial ? readString(this.sbuf, this.f14496sp) : subString(this.f14495np + 1, this.f14496sp);
    }

    public final char[] sub_chars(int i11, int i12) {
        char[] cArr = this.sbuf;
        if (i12 < cArr.length) {
            this.text.getChars(i11, i12 + i11, cArr, 0);
            return this.sbuf;
        }
        char[] cArr2 = new char[i12];
        this.sbuf = cArr2;
        this.text.getChars(i11, i12 + i11, cArr2, 0);
        return cArr2;
    }

    public final int token() {
        return this.token;
    }

    public JSONLexer(char[] cArr, int i11) {
        this(cArr, i11, JSON.DEFAULT_PARSER_FEATURE);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x025e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x025f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean scanISO8601DateIfMatch(boolean r41, int r42) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1706
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexer.scanISO8601DateIfMatch(boolean, int):boolean");
    }

    public JSONLexer(char[] cArr, int i11, int i12) {
        this(new String(cArr, 0, i11), i12);
    }

    public JSONLexer(String str, int i11) {
        this.features = JSON.DEFAULT_PARSER_FEATURE;
        this.exp = false;
        this.isDouble = false;
        this.timeZone = JSON.defaultTimeZone;
        this.locale = JSON.defaultLocale;
        this.calendar = null;
        this.matchStat = 0;
        char[] cArr = sbufLocal.get();
        this.sbuf = cArr;
        if (cArr == null) {
            this.sbuf = new char[512];
        }
        this.features = i11;
        this.text = str;
        int length = str.length();
        this.len = length;
        int i12 = (-1) + 1;
        this.f14493bp = i12;
        char cCharAt = i12 >= length ? EOI : str.charAt(i12);
        this.f14494ch = cCharAt;
        if (cCharAt == 65279) {
            next();
        }
        this.stringDefaultValue = (Feature.InitStringFieldAsEmpty.mask & i11) != 0 ? "" : null;
        this.disableCircularReferenceDetect = (Feature.DisableCircularReferenceDetect.mask & i11) != 0;
    }

    public String scanSymbol(SymbolTable symbolTable, char c11) {
        String string;
        int i11 = this.f14493bp + 1;
        int iIndexOf = this.text.indexOf(c11, i11);
        if (iIndexOf != -1) {
            int i12 = iIndexOf - i11;
            char[] cArrSub_chars = sub_chars(this.f14493bp + 1, i12);
            boolean z11 = false;
            while (i12 > 0 && cArrSub_chars[i12 - 1] == '\\') {
                int i13 = 1;
                for (int i14 = i12 - 2; i14 >= 0 && cArrSub_chars[i14] == '\\'; i14--) {
                    i13++;
                }
                if (i13 % 2 == 0) {
                    break;
                }
                int iIndexOf2 = this.text.indexOf(c11, iIndexOf + 1);
                int i15 = (iIndexOf2 - iIndexOf) + i12;
                if (i15 >= cArrSub_chars.length) {
                    int length = (cArrSub_chars.length * 3) / 2;
                    if (length < i15) {
                        length = i15;
                    }
                    char[] cArr = new char[length];
                    System.arraycopy(cArrSub_chars, 0, cArr, 0, cArrSub_chars.length);
                    cArrSub_chars = cArr;
                }
                this.text.getChars(iIndexOf, iIndexOf2, cArrSub_chars, i12);
                iIndexOf = iIndexOf2;
                i12 = i15;
                z11 = true;
            }
            if (z11) {
                string = readString(cArrSub_chars, i12);
            } else {
                int i16 = 0;
                for (int i17 = 0; i17 < i12; i17++) {
                    char c12 = cArrSub_chars[i17];
                    i16 = (i16 * 31) + c12;
                    if (c12 == '\\') {
                        z11 = true;
                    }
                }
                if (z11) {
                    string = readString(cArrSub_chars, i12);
                } else {
                    string = i12 < 20 ? symbolTable.addSymbol(cArrSub_chars, 0, i12, i16) : new String(cArrSub_chars, 0, i12);
                }
            }
            int i18 = iIndexOf + 1;
            this.f14493bp = i18;
            this.f14494ch = i18 >= this.len ? EOI : this.text.charAt(i18);
            return string;
        }
        throw new JSONException("unclosed str, " + info());
    }

    public final BigDecimal decimalValue() {
        char cCharAt = this.text.charAt((this.f14495np + this.f14496sp) - 1);
        int i11 = this.f14496sp;
        if (cCharAt == 'L' || cCharAt == 'S' || cCharAt == 'B' || cCharAt == 'F' || cCharAt == 'D') {
            i11--;
        }
        int i12 = this.f14495np;
        char[] cArr = this.sbuf;
        if (i11 < cArr.length) {
            this.text.getChars(i12, i12 + i11, cArr, 0);
            return new BigDecimal(this.sbuf, 0, i11);
        }
        char[] cArr2 = new char[i11];
        this.text.getChars(i12, i11 + i12, cArr2, 0);
        return new BigDecimal(cArr2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00a3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void nextToken(int r11) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.JSONLexer.nextToken(int):void");
    }
}
