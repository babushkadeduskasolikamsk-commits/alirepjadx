package p802z2;

import android.text.SpannableStringBuilder;
import java.util.Locale;
import kotlin.text.Typography;

/* renamed from: z2.a */
/* loaded from: classes3.dex */
public final class C23299a {

    /* renamed from: d */
    public static final InterfaceC23303e f69343d;

    /* renamed from: e */
    public static final String f69344e;

    /* renamed from: f */
    public static final String f69345f;

    /* renamed from: g */
    public static final C23299a f69346g;

    /* renamed from: h */
    public static final C23299a f69347h;

    /* renamed from: a */
    public final boolean f69348a;

    /* renamed from: b */
    public final int f69349b;

    /* renamed from: c */
    public final InterfaceC23303e f69350c;

    /* renamed from: z2.a$a */
    public static final class a {

        /* renamed from: a */
        public boolean f69351a;

        /* renamed from: b */
        public int f69352b;

        /* renamed from: c */
        public InterfaceC23303e f69353c;

        public a() {
            m73708c(C23299a.m73698e(Locale.getDefault()));
        }

        /* renamed from: b */
        public static C23299a m73706b(boolean z11) {
            return z11 ? C23299a.f69347h : C23299a.f69346g;
        }

        /* renamed from: a */
        public C23299a m73707a() {
            return (this.f69352b == 2 && this.f69353c == C23299a.f69343d) ? m73706b(this.f69351a) : new C23299a(this.f69351a, this.f69352b, this.f69353c);
        }

        /* renamed from: c */
        public final void m73708c(boolean z11) {
            this.f69351a = z11;
            this.f69353c = C23299a.f69343d;
            this.f69352b = 2;
        }
    }

    /* renamed from: z2.a$b */
    public static class b {

        /* renamed from: f */
        public static final byte[] f69354f = new byte[1792];

        /* renamed from: a */
        public final CharSequence f69355a;

        /* renamed from: b */
        public final boolean f69356b;

        /* renamed from: c */
        public final int f69357c;

        /* renamed from: d */
        public int f69358d;

        /* renamed from: e */
        public char f69359e;

        static {
            for (int i11 = 0; i11 < 1792; i11++) {
                f69354f[i11] = Character.getDirectionality(i11);
            }
        }

        public b(CharSequence charSequence, boolean z11) {
            this.f69355a = charSequence;
            this.f69356b = z11;
            this.f69357c = charSequence.length();
        }

        /* renamed from: c */
        public static byte m73709c(char c11) {
            return c11 < 1792 ? f69354f[c11] : Character.getDirectionality(c11);
        }

        /* renamed from: a */
        public byte m73710a() {
            char cCharAt = this.f69355a.charAt(this.f69358d - 1);
            this.f69359e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f69355a, this.f69358d);
                this.f69358d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f69358d--;
            byte bM73709c = m73709c(this.f69359e);
            if (!this.f69356b) {
                return bM73709c;
            }
            char c11 = this.f69359e;
            return c11 == '>' ? m73716h() : c11 == ';' ? m73714f() : bM73709c;
        }

        /* renamed from: b */
        public byte m73711b() {
            char cCharAt = this.f69355a.charAt(this.f69358d);
            this.f69359e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f69355a, this.f69358d);
                this.f69358d += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f69358d++;
            byte bM73709c = m73709c(this.f69359e);
            if (!this.f69356b) {
                return bM73709c;
            }
            char c11 = this.f69359e;
            return c11 == '<' ? m73717i() : c11 == '&' ? m73715g() : bM73709c;
        }

        /* renamed from: d */
        public int m73712d() {
            this.f69358d = 0;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            while (this.f69358d < this.f69357c && i11 == 0) {
                byte bM73711b = m73711b();
                if (bM73711b != 0) {
                    if (bM73711b == 1 || bM73711b == 2) {
                        if (i13 == 0) {
                            return 1;
                        }
                    } else if (bM73711b != 9) {
                        switch (bM73711b) {
                            case 14:
                            case 15:
                                i13++;
                                i12 = -1;
                                continue;
                            case 16:
                            case 17:
                                i13++;
                                i12 = 1;
                                continue;
                            case 18:
                                i13--;
                                i12 = 0;
                                continue;
                        }
                    }
                } else if (i13 == 0) {
                    return -1;
                }
                i11 = i13;
            }
            if (i11 == 0) {
                return 0;
            }
            if (i12 != 0) {
                return i12;
            }
            while (this.f69358d > 0) {
                switch (m73710a()) {
                    case 14:
                    case 15:
                        if (i11 == i13) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i11 == i13) {
                            return 1;
                        }
                        break;
                    case 18:
                        i13++;
                        continue;
                }
                i13--;
            }
            return 0;
        }

        /* renamed from: e */
        public int m73713e() {
            this.f69358d = this.f69357c;
            int i11 = 0;
            int i12 = 0;
            while (this.f69358d > 0) {
                byte bM73710a = m73710a();
                if (bM73710a != 0) {
                    if (bM73710a == 1 || bM73710a == 2) {
                        if (i11 == 0) {
                            return 1;
                        }
                        if (i12 == 0) {
                            i12 = i11;
                        }
                    } else if (bM73710a != 9) {
                        switch (bM73710a) {
                            case 14:
                            case 15:
                                if (i12 == i11) {
                                    return -1;
                                }
                                i11--;
                                break;
                            case 16:
                            case 17:
                                if (i12 == i11) {
                                    return 1;
                                }
                                i11--;
                                break;
                            case 18:
                                i11++;
                                break;
                            default:
                                if (i12 != 0) {
                                    break;
                                } else {
                                    i12 = i11;
                                    break;
                                }
                        }
                    } else {
                        continue;
                    }
                } else {
                    if (i11 == 0) {
                        return -1;
                    }
                    if (i12 == 0) {
                        i12 = i11;
                    }
                }
            }
            return 0;
        }

        /* renamed from: f */
        public final byte m73714f() {
            char cCharAt;
            int i11 = this.f69358d;
            do {
                int i12 = this.f69358d;
                if (i12 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f69355a;
                int i13 = i12 - 1;
                this.f69358d = i13;
                cCharAt = charSequence.charAt(i13);
                this.f69359e = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.f69358d = i11;
            this.f69359e = ';';
            return (byte) 13;
        }

        /* renamed from: g */
        public final byte m73715g() {
            char cCharAt;
            do {
                int i11 = this.f69358d;
                if (i11 >= this.f69357c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f69355a;
                this.f69358d = i11 + 1;
                cCharAt = charSequence.charAt(i11);
                this.f69359e = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        /* renamed from: h */
        public final byte m73716h() {
            char cCharAt;
            int i11 = this.f69358d;
            while (true) {
                int i12 = this.f69358d;
                if (i12 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f69355a;
                int i13 = i12 - 1;
                this.f69358d = i13;
                char cCharAt2 = charSequence.charAt(i13);
                this.f69359e = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i14 = this.f69358d;
                        if (i14 > 0) {
                            CharSequence charSequence2 = this.f69355a;
                            int i15 = i14 - 1;
                            this.f69358d = i15;
                            cCharAt = charSequence2.charAt(i15);
                            this.f69359e = cCharAt;
                        }
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f69358d = i11;
            this.f69359e = Typography.greater;
            return (byte) 13;
        }

        /* renamed from: i */
        public final byte m73717i() {
            char cCharAt;
            int i11 = this.f69358d;
            while (true) {
                int i12 = this.f69358d;
                if (i12 >= this.f69357c) {
                    this.f69358d = i11;
                    this.f69359e = Typography.less;
                    return (byte) 13;
                }
                CharSequence charSequence = this.f69355a;
                this.f69358d = i12 + 1;
                char cCharAt2 = charSequence.charAt(i12);
                this.f69359e = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i13 = this.f69358d;
                        if (i13 < this.f69357c) {
                            CharSequence charSequence2 = this.f69355a;
                            this.f69358d = i13 + 1;
                            cCharAt = charSequence2.charAt(i13);
                            this.f69359e = cCharAt;
                        }
                    } while (cCharAt != cCharAt2);
                }
            }
        }
    }

    static {
        InterfaceC23303e interfaceC23303e = AbstractC23304f.f69371c;
        f69343d = interfaceC23303e;
        f69344e = Character.toString((char) 8206);
        f69345f = Character.toString((char) 8207);
        f69346g = new C23299a(false, 2, interfaceC23303e);
        f69347h = new C23299a(true, 2, interfaceC23303e);
    }

    public C23299a(boolean z11, int i11, InterfaceC23303e interfaceC23303e) {
        this.f69348a = z11;
        this.f69349b = i11;
        this.f69350c = interfaceC23303e;
    }

    /* renamed from: a */
    public static int m73695a(CharSequence charSequence) {
        return new b(charSequence, false).m73712d();
    }

    /* renamed from: b */
    public static int m73696b(CharSequence charSequence) {
        return new b(charSequence, false).m73713e();
    }

    /* renamed from: c */
    public static C23299a m73697c() {
        return new a().m73707a();
    }

    /* renamed from: e */
    public static boolean m73698e(Locale locale) {
        return AbstractC23305g.m73735a(locale) == 1;
    }

    /* renamed from: d */
    public boolean m73699d() {
        return (this.f69349b & 2) != 0;
    }

    /* renamed from: f */
    public final String m73700f(CharSequence charSequence, InterfaceC23303e interfaceC23303e) {
        boolean zIsRtl = interfaceC23303e.isRtl(charSequence, 0, charSequence.length());
        return (this.f69348a || !(zIsRtl || m73696b(charSequence) == 1)) ? this.f69348a ? (!zIsRtl || m73696b(charSequence) == -1) ? f69345f : "" : "" : f69344e;
    }

    /* renamed from: g */
    public final String m73701g(CharSequence charSequence, InterfaceC23303e interfaceC23303e) {
        boolean zIsRtl = interfaceC23303e.isRtl(charSequence, 0, charSequence.length());
        return (this.f69348a || !(zIsRtl || m73695a(charSequence) == 1)) ? this.f69348a ? (!zIsRtl || m73695a(charSequence) == -1) ? f69345f : "" : "" : f69344e;
    }

    /* renamed from: h */
    public CharSequence m73702h(CharSequence charSequence) {
        return m73703i(charSequence, this.f69350c, true);
    }

    /* renamed from: i */
    public CharSequence m73703i(CharSequence charSequence, InterfaceC23303e interfaceC23303e, boolean z11) {
        if (charSequence == null) {
            return null;
        }
        boolean zIsRtl = interfaceC23303e.isRtl(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (m73699d() && z11) {
            spannableStringBuilder.append((CharSequence) m73701g(charSequence, zIsRtl ? AbstractC23304f.f69370b : AbstractC23304f.f69369a));
        }
        if (zIsRtl != this.f69348a) {
            spannableStringBuilder.append(zIsRtl ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z11) {
            spannableStringBuilder.append((CharSequence) m73700f(charSequence, zIsRtl ? AbstractC23304f.f69370b : AbstractC23304f.f69369a));
        }
        return spannableStringBuilder;
    }

    /* renamed from: j */
    public String m73704j(String str) {
        return m73705k(str, this.f69350c, true);
    }

    /* renamed from: k */
    public String m73705k(String str, InterfaceC23303e interfaceC23303e, boolean z11) {
        if (str == null) {
            return null;
        }
        return m73703i(str, interfaceC23303e, z11).toString();
    }
}
