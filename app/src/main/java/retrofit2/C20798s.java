package retrofit2;

import java.util.regex.Pattern;
import kotlin.UByte;
import okhttp3.AbstractC19771z;
import okhttp3.C19728r;
import okhttp3.C19729s;
import okhttp3.C19730t;
import okhttp3.C19767v;
import okhttp3.C19768w;
import okhttp3.C19770y;
import okio.C19781e;
import okio.InterfaceC19783f;

/* renamed from: retrofit2.s */
/* loaded from: classes6.dex */
public final class C20798s {

    /* renamed from: l */
    public static final char[] f61486l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: m */
    public static final Pattern f61487m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* renamed from: a */
    public final String f61488a;

    /* renamed from: b */
    public final C19730t f61489b;

    /* renamed from: c */
    public String f61490c;

    /* renamed from: d */
    public C19730t.a f61491d;

    /* renamed from: e */
    public final C19770y.a f61492e = new C19770y.a();

    /* renamed from: f */
    public final C19729s.a f61493f;

    /* renamed from: g */
    public C19767v f61494g;

    /* renamed from: h */
    public final boolean f61495h;

    /* renamed from: i */
    public C19768w.a f61496i;

    /* renamed from: j */
    public C19728r.a f61497j;

    /* renamed from: k */
    public AbstractC19771z f61498k;

    /* renamed from: retrofit2.s$a */
    public static class a extends AbstractC19771z {

        /* renamed from: a */
        public final AbstractC19771z f61499a;

        /* renamed from: b */
        public final C19767v f61500b;

        public a(AbstractC19771z abstractC19771z, C19767v c19767v) {
            this.f61499a = abstractC19771z;
            this.f61500b = c19767v;
        }

        @Override // okhttp3.AbstractC19771z
        public long contentLength() {
            return this.f61499a.contentLength();
        }

        @Override // okhttp3.AbstractC19771z
        public C19767v contentType() {
            return this.f61500b;
        }

        @Override // okhttp3.AbstractC19771z
        public void writeTo(InterfaceC19783f interfaceC19783f) {
            this.f61499a.writeTo(interfaceC19783f);
        }
    }

    public C20798s(String str, C19730t c19730t, String str2, C19729s c19729s, C19767v c19767v, boolean z11, boolean z12, boolean z13) {
        this.f61488a = str;
        this.f61489b = c19730t;
        this.f61490c = str2;
        this.f61494g = c19767v;
        this.f61495h = z11;
        if (c19729s != null) {
            this.f61493f = c19729s.m63266k();
        } else {
            this.f61493f = new C19729s.a();
        }
        if (z12) {
            this.f61497j = new C19728r.a();
        } else if (z13) {
            C19768w.a aVar = new C19768w.a();
            this.f61496i = aVar;
            aVar.m63561f(C19768w.f58308j);
        }
    }

    /* renamed from: i */
    public static String m66573i(String str, boolean z11) {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z11 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                C19781e c19781e = new C19781e();
                c19781e.mo63826n0(str, 0, iCharCount);
                m66574j(c19781e, str, iCharCount, length, z11);
                return c19781e.m63801U();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str;
    }

    /* renamed from: j */
    public static void m66574j(C19781e c19781e, String str, int i11, int i12, boolean z11) {
        C19781e c19781e2 = null;
        while (i11 < i12) {
            int iCodePointAt = str.codePointAt(i11);
            if (!z11 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt < 32 || iCodePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(iCodePointAt) != -1 || (!z11 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                    if (c19781e2 == null) {
                        c19781e2 = new C19781e();
                    }
                    c19781e2.m63784G1(iCodePointAt);
                    while (!c19781e2.mo63811c1()) {
                        byte b11 = c19781e2.readByte();
                        int i13 = b11 & UByte.MAX_VALUE;
                        c19781e.writeByte(37);
                        char[] cArr = f61486l;
                        c19781e.writeByte(cArr[(i13 >> 4) & 15]);
                        c19781e.writeByte(cArr[b11 & 15]);
                    }
                } else {
                    c19781e.m63784G1(iCodePointAt);
                }
            }
            i11 += Character.charCount(iCodePointAt);
        }
    }

    /* renamed from: a */
    public void m66575a(String str, String str2, boolean z11) {
        if (z11) {
            this.f61497j.m63259b(str, str2);
        } else {
            this.f61497j.m63258a(str, str2);
        }
    }

    /* renamed from: b */
    public void m66576b(String str, String str2) {
        if (!"Content-Type".equalsIgnoreCase(str)) {
            this.f61493f.m63271b(str, str2);
            return;
        }
        try {
            this.f61494g = C19767v.m63547e(str2);
        } catch (IllegalArgumentException e11) {
            throw new IllegalArgumentException("Malformed content type: " + str2, e11);
        }
    }

    /* renamed from: c */
    public void m66577c(C19729s c19729s) {
        this.f61493f.m63272c(c19729s);
    }

    /* renamed from: d */
    public void m66578d(C19729s c19729s, AbstractC19771z abstractC19771z) {
        this.f61496i.m63558c(c19729s, abstractC19771z);
    }

    /* renamed from: e */
    public void m66579e(C19768w.c cVar) {
        this.f61496i.m63559d(cVar);
    }

    /* renamed from: f */
    public void m66580f(String str, String str2, boolean z11) {
        if (this.f61490c == null) {
            throw new AssertionError();
        }
        String strM66573i = m66573i(str2, z11);
        String strReplace = this.f61490c.replace("{" + str + "}", strM66573i);
        if (!f61487m.matcher(strReplace).matches()) {
            this.f61490c = strReplace;
            return;
        }
        throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
    }

    /* renamed from: g */
    public void m66581g(String str, String str2, boolean z11) {
        String str3 = this.f61490c;
        if (str3 != null) {
            C19730t.a aVarM63301l = this.f61489b.m63301l(str3);
            this.f61491d = aVarM63301l;
            if (aVarM63301l == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f61489b + ", Relative: " + this.f61490c);
            }
            this.f61490c = null;
        }
        if (z11) {
            this.f61491d.m63317b(str, str2);
        } else {
            this.f61491d.m63320e(str, str2);
        }
    }

    /* renamed from: h */
    public void m66582h(Class cls, Object obj) {
        this.f61492e.m63676j(cls, obj);
    }

    /* renamed from: k */
    public C19770y.a m66583k() {
        C19730t c19730tM63309u;
        C19730t.a aVar = this.f61491d;
        if (aVar != null) {
            c19730tM63309u = aVar.m63321f();
        } else {
            c19730tM63309u = this.f61489b.m63309u(this.f61490c);
            if (c19730tM63309u == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f61489b + ", Relative: " + this.f61490c);
            }
        }
        AbstractC19771z aVar2 = this.f61498k;
        if (aVar2 == null) {
            C19728r.a aVar3 = this.f61497j;
            if (aVar3 != null) {
                aVar2 = aVar3.m63260c();
            } else {
                C19768w.a aVar4 = this.f61496i;
                if (aVar4 != null) {
                    aVar2 = aVar4.m63560e();
                } else if (this.f61495h) {
                    aVar2 = AbstractC19771z.create((C19767v) null, new byte[0]);
                }
            }
        }
        C19767v c19767v = this.f61494g;
        if (c19767v != null) {
            if (aVar2 != null) {
                aVar2 = new a(aVar2, c19767v);
            } else {
                this.f61493f.m63271b("Content-Type", c19767v.toString());
            }
        }
        return this.f61492e.m63679m(c19730tM63309u).m63672f(this.f61493f.m63276g()).m63673g(this.f61488a, aVar2);
    }

    /* renamed from: l */
    public void m66584l(AbstractC19771z abstractC19771z) {
        this.f61498k = abstractC19771z;
    }

    /* renamed from: m */
    public void m66585m(Object obj) {
        this.f61490c = obj.toString();
    }
}
