package p315j$.time.format;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.time.DateTimeException;
import p315j$.time.temporal.ChronoField;
import p315j$.util.Objects;

/* renamed from: j$.time.format.k */
/* loaded from: classes2.dex */
public final class C16963k implements InterfaceC16957e {

    /* renamed from: d */
    public static final String[] f49542d = {"+HH", "+HHmm", "+HH:mm", "+HHMM", "+HH:MM", "+HHMMss", "+HH:MM:ss", "+HHMMSS", "+HH:MM:SS", "+HHmmss", "+HH:mm:ss", "+H", "+Hmm", "+H:mm", "+HMM", "+H:MM", "+HMMss", "+H:MM:ss", "+HMMSS", "+H:MM:SS", "+Hmmss", "+H:mm:ss"};

    /* renamed from: e */
    public static final C16963k f49543e = new C16963k("+HH:MM:ss", "Z");

    /* renamed from: f */
    public static final C16963k f49544f = new C16963k("+HH:MM:ss", "0");

    /* renamed from: a */
    public final String f49545a;

    /* renamed from: b */
    public final int f49546b;

    /* renamed from: c */
    public final int f49547c;

    public C16963k(String str, String str2) {
        Objects.requireNonNull(str, "pattern");
        Objects.requireNonNull(str2, "noOffsetText");
        int i11 = 0;
        while (true) {
            String[] strArr = f49542d;
            if (i11 < strArr.length) {
                if (strArr[i11].equals(str)) {
                    this.f49546b = i11;
                    this.f49547c = i11 % 11;
                    this.f49545a = str2;
                    return;
                }
                i11++;
            } else {
                throw new IllegalArgumentException("Invalid zone offset pattern: " + str);
            }
        }
    }

    @Override // p315j$.time.format.InterfaceC16957e
    /* renamed from: h */
    public final boolean mo56170h(C16976x c16976x, StringBuilder sb2) {
        Long lM56199a = c16976x.m56199a(ChronoField.OFFSET_SECONDS);
        boolean z11 = false;
        if (lM56199a == null) {
            return false;
        }
        int iM55932O = AbstractC16906a.m55932O(lM56199a.longValue());
        String str = this.f49545a;
        if (iM55932O == 0) {
            sb2.append(str);
            return true;
        }
        int iAbs = Math.abs((iM55932O / 3600) % 100);
        int iAbs2 = Math.abs((iM55932O / 60) % 60);
        int iAbs3 = Math.abs(iM55932O % 60);
        int length = sb2.length();
        sb2.append(iM55932O < 0 ? "-" : "+");
        if (this.f49546b < 11 || iAbs >= 10) {
            m56179a(false, iAbs, sb2);
        } else {
            sb2.append((char) (iAbs + 48));
        }
        int i11 = this.f49547c;
        if ((i11 >= 3 && i11 <= 8) || ((i11 >= 9 && iAbs3 > 0) || (i11 >= 1 && iAbs2 > 0))) {
            m56179a(i11 > 0 && i11 % 2 == 0, iAbs2, sb2);
            iAbs += iAbs2;
            if (i11 == 7 || i11 == 8 || (i11 >= 5 && iAbs3 > 0)) {
                if (i11 > 0 && i11 % 2 == 0) {
                    z11 = true;
                }
                m56179a(z11, iAbs3, sb2);
                iAbs += iAbs3;
            }
        }
        if (iAbs == 0) {
            sb2.setLength(length);
            sb2.append(str);
        }
        return true;
    }

    /* renamed from: a */
    public static void m56179a(boolean z11, int i11, StringBuilder sb2) {
        sb2.append(z11 ? StringUtils.PROCESS_POSTFIX_DELIMITER : "");
        sb2.append((char) ((i11 / 10) + 48));
        sb2.append((char) ((i11 % 10) + 48));
    }

    @Override // p315j$.time.format.InterfaceC16957e
    /* renamed from: i */
    public final int mo56171i(C16974v c16974v, CharSequence charSequence, int i11) {
        CharSequence charSequence2;
        int i12;
        int i13;
        int i14;
        int i15;
        int length = charSequence.length();
        int length2 = this.f49545a.length();
        if (length2 == 0) {
            if (i11 == length) {
                return c16974v.m56197f(ChronoField.OFFSET_SECONDS, 0L, i11, i11);
            }
            charSequence2 = charSequence;
        } else {
            if (i11 == length) {
                return ~i11;
            }
            charSequence2 = charSequence;
            if (c16974v.m56198g(charSequence2, i11, this.f49545a, 0, length2)) {
                return c16974v.m56197f(ChronoField.OFFSET_SECONDS, 0L, i11, i11 + length2);
            }
        }
        char cCharAt = charSequence.charAt(i11);
        if (cCharAt == '+' || cCharAt == '-') {
            int i16 = cCharAt == '-' ? -1 : 1;
            int i17 = this.f49547c;
            boolean z11 = i17 > 0 && i17 % 2 == 0;
            int i18 = this.f49546b;
            boolean z12 = i18 < 11;
            int[] iArr = new int[4];
            iArr[0] = i11 + 1;
            if (!c16974v.f49581c) {
                if (z12) {
                    if (z11 || (i18 == 0 && length > (i15 = i11 + 3) && charSequence2.charAt(i15) == ':')) {
                        i18 = 10;
                        z11 = true;
                    } else {
                        i18 = 9;
                    }
                } else if (z11 || (i18 == 11 && length > (i14 = i11 + 3) && (charSequence2.charAt(i11 + 2) == ':' || charSequence2.charAt(i14) == ':'))) {
                    i18 = 21;
                    z11 = true;
                } else {
                    i18 = 20;
                }
            }
            switch (i18) {
                case 0:
                case 11:
                    m56181c(charSequence2, z12, iArr);
                    break;
                case 1:
                case 2:
                case 13:
                    m56181c(charSequence2, z12, iArr);
                    m56182d(charSequence2, z11, false, iArr);
                    break;
                case 3:
                case 4:
                case 15:
                    m56181c(charSequence2, z12, iArr);
                    m56182d(charSequence2, z11, true, iArr);
                    break;
                case 5:
                case 6:
                case 17:
                    m56181c(charSequence2, z12, iArr);
                    m56182d(charSequence2, z11, true, iArr);
                    m56180b(charSequence2, z11, 3, iArr);
                    break;
                case 7:
                case 8:
                case 19:
                    m56181c(charSequence2, z12, iArr);
                    m56182d(charSequence2, z11, true, iArr);
                    if (!m56180b(charSequence2, z11, 3, iArr)) {
                        iArr[0] = ~iArr[0];
                        break;
                    }
                    break;
                case 9:
                case 10:
                case 21:
                    m56181c(charSequence2, z12, iArr);
                    if (m56180b(charSequence2, z11, 2, iArr)) {
                        m56180b(charSequence2, z11, 3, iArr);
                        break;
                    }
                    break;
                case 12:
                    m56183e(charSequence2, 1, 4, iArr);
                    break;
                case 14:
                    m56183e(charSequence2, 3, 4, iArr);
                    break;
                case 16:
                    m56183e(charSequence2, 3, 6, iArr);
                    break;
                case 18:
                    m56183e(charSequence2, 5, 6, iArr);
                    break;
                case 20:
                    m56183e(charSequence2, 1, 6, iArr);
                    break;
            }
            int i19 = iArr[0];
            if (i19 > 0) {
                int i21 = iArr[1];
                if (i21 > 23 || (i12 = iArr[2]) > 59 || (i13 = iArr[3]) > 59) {
                    throw new DateTimeException("Value out of range: Hour[0-23], Minute[0-59], Second[0-59]");
                }
                return c16974v.m56197f(ChronoField.OFFSET_SECONDS, ((i12 * 60) + (i21 * 3600) + i13) * i16, i11, i19);
            }
        }
        return length2 == 0 ? c16974v.m56197f(ChronoField.OFFSET_SECONDS, 0L, i11, i11) : ~i11;
    }

    /* renamed from: c */
    public static void m56181c(CharSequence charSequence, boolean z11, int[] iArr) {
        if (z11) {
            if (m56180b(charSequence, false, 1, iArr)) {
                return;
            }
            iArr[0] = ~iArr[0];
            return;
        }
        m56183e(charSequence, 1, 2, iArr);
    }

    /* renamed from: d */
    public static void m56182d(CharSequence charSequence, boolean z11, boolean z12, int[] iArr) {
        if (m56180b(charSequence, z11, 2, iArr) || !z12) {
            return;
        }
        iArr[0] = ~iArr[0];
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0026  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m56180b(java.lang.CharSequence r5, boolean r6, int r7, int[] r8) {
        /*
            r0 = 0
            r1 = r8[r0]
            r2 = 1
            if (r1 >= 0) goto L7
            return r2
        L7:
            if (r6 == 0) goto L1d
            if (r7 == r2) goto L1d
            int r6 = r1 + 1
            int r3 = r5.length()
            if (r6 > r3) goto L4e
            char r1 = r5.charAt(r1)
            r3 = 58
            if (r1 == r3) goto L1c
            goto L4e
        L1c:
            r1 = r6
        L1d:
            int r6 = r1 + 2
            int r3 = r5.length()
            if (r6 <= r3) goto L26
            goto L4e
        L26:
            int r3 = r1 + 1
            char r1 = r5.charAt(r1)
            char r5 = r5.charAt(r3)
            r3 = 48
            if (r1 < r3) goto L4e
            r4 = 57
            if (r1 > r4) goto L4e
            if (r5 < r3) goto L4e
            if (r5 <= r4) goto L3d
            goto L4e
        L3d:
            int r1 = r1 - r3
            int r1 = r1 * 10
            int r5 = r5 - r3
            int r5 = r5 + r1
            if (r5 < 0) goto L4e
            r1 = 59
            if (r5 <= r1) goto L49
            goto L4e
        L49:
            r8[r7] = r5
            r8[r0] = r6
            return r2
        L4e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p315j$.time.format.C16963k.m56180b(java.lang.CharSequence, boolean, int, int[]):boolean");
    }

    /* renamed from: e */
    public static void m56183e(CharSequence charSequence, int i11, int i12, int[] iArr) {
        int i13;
        char cCharAt;
        int i14 = iArr[0];
        char[] cArr = new char[i12];
        int i15 = 0;
        int i16 = 0;
        while (i15 < i12 && (i13 = i14 + 1) <= charSequence.length() && (cCharAt = charSequence.charAt(i14)) >= '0' && cCharAt <= '9') {
            cArr[i15] = cCharAt;
            i16++;
            i15++;
            i14 = i13;
        }
        if (i16 < i11) {
            iArr[0] = ~iArr[0];
            return;
        }
        switch (i16) {
            case 1:
                iArr[1] = cArr[0] - '0';
                break;
            case 2:
                iArr[1] = (cArr[1] - '0') + ((cArr[0] - '0') * 10);
                break;
            case 3:
                iArr[1] = cArr[0] - '0';
                iArr[2] = (cArr[2] - '0') + ((cArr[1] - '0') * 10);
                break;
            case 4:
                iArr[1] = (cArr[1] - '0') + ((cArr[0] - '0') * 10);
                iArr[2] = (cArr[3] - '0') + ((cArr[2] - '0') * 10);
                break;
            case 5:
                iArr[1] = cArr[0] - '0';
                iArr[2] = (cArr[2] - '0') + ((cArr[1] - '0') * 10);
                iArr[3] = (cArr[4] - '0') + ((cArr[3] - '0') * 10);
                break;
            case 6:
                iArr[1] = (cArr[1] - '0') + ((cArr[0] - '0') * 10);
                iArr[2] = (cArr[3] - '0') + ((cArr[2] - '0') * 10);
                iArr[3] = (cArr[5] - '0') + ((cArr[4] - '0') * 10);
                break;
        }
        iArr[0] = i14;
    }

    public final String toString() {
        String strReplace = this.f49545a.replace("'", "''");
        return "Offset(" + f49542d[this.f49546b] + ",'" + strReplace + "')";
    }
}
