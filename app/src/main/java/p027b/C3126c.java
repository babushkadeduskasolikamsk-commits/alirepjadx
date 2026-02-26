package p027b;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import p001a.p002a.p003a.C0003b;

/* renamed from: b.c */
/* loaded from: classes3.dex */
public final class C3126c {

    /* renamed from: a */
    public int f11348a;

    /* renamed from: b */
    public Reader f11349b;

    /* renamed from: c */
    public char f11350c;

    /* renamed from: d */
    public boolean f11351d;

    public C3126c(Reader reader) {
        this.f11349b = reader.markSupported() ? reader : new BufferedReader(reader);
        this.f11351d = false;
        this.f11348a = 0;
    }

    /* renamed from: a */
    public final C0003b m14564a(String str) {
        return new C0003b(str + toString());
    }

    /* renamed from: b */
    public final String m14565b(int i11) throws C0003b, IOException {
        if (i11 == 0) {
            return "";
        }
        char[] cArr = new char[i11];
        int i12 = 0;
        if (this.f11351d) {
            this.f11351d = false;
            cArr[0] = this.f11350c;
            i12 = 1;
        }
        while (i12 < i11) {
            try {
                int i13 = this.f11349b.read(cArr, i12, i11 - i12);
                if (i13 == -1) {
                    break;
                }
                i12 += i13;
            } catch (IOException e11) {
                throw new C0003b(e11);
            }
        }
        this.f11348a += i12;
        if (i12 < i11) {
            throw m14564a("Substring bounds error");
        }
        this.f11350c = cArr[i11 - 1];
        return new String(cArr);
    }

    /* renamed from: c */
    public final void m14566c() {
        int i11;
        if (this.f11351d || (i11 = this.f11348a) <= 0) {
            throw new C0003b("Stepping back two steps is not supported");
        }
        this.f11348a = i11 - 1;
        this.f11351d = true;
    }

    /* renamed from: d */
    public final char m14567d() throws C0003b, IOException {
        if (this.f11351d) {
            this.f11351d = false;
            char c11 = this.f11350c;
            if (c11 != 0) {
                this.f11348a++;
            }
            return c11;
        }
        try {
            int i11 = this.f11349b.read();
            if (i11 <= 0) {
                this.f11350c = (char) 0;
                return (char) 0;
            }
            this.f11348a++;
            char c12 = (char) i11;
            this.f11350c = c12;
            return c12;
        } catch (IOException e11) {
            throw new C0003b(e11);
        }
    }

    /* renamed from: e */
    public final char m14568e() {
        char cM14567d;
        char cM14567d2;
        char cM14567d3;
        while (true) {
            cM14567d = m14567d();
            if (cM14567d == '/') {
                char cM14567d4 = m14567d();
                if (cM14567d4 == '*') {
                    while (true) {
                        char cM14567d5 = m14567d();
                        if (cM14567d5 == 0) {
                            throw m14564a("Unclosed comment");
                        }
                        if (cM14567d5 == '*') {
                            if (m14567d() != '/') {
                                m14566c();
                            }
                        }
                    }
                } else {
                    if (cM14567d4 != '/') {
                        m14566c();
                        return '/';
                    }
                    do {
                        cM14567d2 = m14567d();
                        if (cM14567d2 == '\n' || cM14567d2 == '\r') {
                            break;
                        }
                    } while (cM14567d2 != 0);
                }
            } else if (cM14567d == '#') {
                do {
                    cM14567d3 = m14567d();
                    if (cM14567d3 == '\n' || cM14567d3 == '\r') {
                        break;
                    }
                } while (cM14567d3 != 0);
            } else if (cM14567d == 0 || cM14567d > ' ') {
                break;
            }
        }
        return cM14567d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0159, code lost:
    
        throw m14564a("Unterminated string");
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m14569f() throws p001a.p002a.p003a.C0003b, java.io.IOException {
        /*
            Method dump skipped, instructions count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p027b.C3126c.m14569f():java.lang.Object");
    }

    public final String toString() {
        return " at character " + this.f11348a;
    }

    public C3126c(String str) {
        this(new StringReader(str));
    }
}
