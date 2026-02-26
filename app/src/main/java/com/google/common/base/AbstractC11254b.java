package com.google.common.base;

/* renamed from: com.google.common.base.b */
/* loaded from: classes5.dex */
public abstract class AbstractC11254b implements InterfaceC11268p {

    /* renamed from: com.google.common.base.b$a */
    public static final class a extends e {

        /* renamed from: b */
        public static final a f34933b = new a();

        public a() {
            super("CharMatcher.ascii()");
        }

        @Override // com.google.common.base.AbstractC11254b
        /* renamed from: g */
        public boolean mo40564g(char c11) {
            return c11 <= 127;
        }
    }

    /* renamed from: com.google.common.base.b$b */
    public static abstract class b extends AbstractC11254b {
        @Override // com.google.common.base.InterfaceC11268p
        public /* bridge */ /* synthetic */ boolean apply(Object obj) {
            return super.m40562b((Character) obj);
        }
    }

    /* renamed from: com.google.common.base.b$c */
    public static final class c extends b {

        /* renamed from: a */
        public final char f34934a;

        /* renamed from: b */
        public final char f34935b;

        public c(char c11, char c12) {
            AbstractC11267o.m40603d(c12 >= c11);
            this.f34934a = c11;
            this.f34935b = c12;
        }

        @Override // com.google.common.base.AbstractC11254b
        /* renamed from: g */
        public boolean mo40564g(char c11) {
            return this.f34934a <= c11 && c11 <= this.f34935b;
        }

        public String toString() {
            String strM40561i = AbstractC11254b.m40561i(this.f34934a);
            String strM40561i2 = AbstractC11254b.m40561i(this.f34935b);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strM40561i).length() + 27 + String.valueOf(strM40561i2).length());
            sb2.append("CharMatcher.inRange('");
            sb2.append(strM40561i);
            sb2.append("', '");
            sb2.append(strM40561i2);
            sb2.append("')");
            return sb2.toString();
        }
    }

    /* renamed from: com.google.common.base.b$d */
    public static final class d extends b {

        /* renamed from: a */
        public final char f34936a;

        public d(char c11) {
            this.f34936a = c11;
        }

        @Override // com.google.common.base.AbstractC11254b
        /* renamed from: g */
        public boolean mo40564g(char c11) {
            return c11 == this.f34936a;
        }

        public String toString() {
            String strM40561i = AbstractC11254b.m40561i(this.f34936a);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strM40561i).length() + 18);
            sb2.append("CharMatcher.is('");
            sb2.append(strM40561i);
            sb2.append("')");
            return sb2.toString();
        }
    }

    /* renamed from: com.google.common.base.b$e */
    public static abstract class e extends b {

        /* renamed from: a */
        public final String f34937a;

        public e(String str) {
            this.f34937a = (String) AbstractC11267o.m40615p(str);
        }

        public final String toString() {
            return this.f34937a;
        }
    }

    /* renamed from: c */
    public static AbstractC11254b m40558c() {
        return a.f34933b;
    }

    /* renamed from: d */
    public static AbstractC11254b m40559d(char c11, char c12) {
        return new c(c11, c12);
    }

    /* renamed from: f */
    public static AbstractC11254b m40560f(char c11) {
        return new d(c11);
    }

    /* renamed from: i */
    public static String m40561i(char c11) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            cArr[5 - i11] = "0123456789ABCDEF".charAt(c11 & 15);
            c11 = (char) (c11 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    /* renamed from: b */
    public boolean m40562b(Character ch2) {
        return mo40564g(ch2.charValue());
    }

    /* renamed from: e */
    public int m40563e(CharSequence charSequence, int i11) {
        int length = charSequence.length();
        AbstractC11267o.m40617r(i11, length);
        while (i11 < length) {
            if (mo40564g(charSequence.charAt(i11))) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    /* renamed from: g */
    public abstract boolean mo40564g(char c11);

    /* renamed from: h */
    public boolean m40565h(CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (!mo40564g(charSequence.charAt(length))) {
                return false;
            }
        }
        return true;
    }
}
