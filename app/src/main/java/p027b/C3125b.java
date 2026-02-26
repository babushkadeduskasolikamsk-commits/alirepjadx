package p027b;

import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p001a.p002a.p003a.C0003b;

/* renamed from: b.b */
/* loaded from: classes3.dex */
public class C3125b {

    /* renamed from: b */
    public static final Object f11346b = new a(0);

    /* renamed from: a */
    public Map f11347a;

    /* renamed from: b.b$a */
    public static final class a {
        public a() {
        }

        public final boolean equals(Object obj) {
            return obj == null || obj == this;
        }

        public final String toString() {
            return "null";
        }

        public /* synthetic */ a(byte b11) {
            this();
        }

        public final Object clone() {
            return this;
        }
    }

    public C3125b() {
        this.f11347a = new HashMap();
    }

    /* renamed from: b */
    public static String m14559b(Object obj) throws C0003b {
        if (obj == null || obj.equals(null)) {
            return "null";
        }
        if (!(obj instanceof Number)) {
            return ((obj instanceof Boolean) || (obj instanceof C3125b) || (obj instanceof C3124a)) ? obj.toString() : obj instanceof Map ? new C3125b((Map) obj).toString() : obj instanceof Collection ? new C3124a((Collection) obj).toString() : obj.getClass().isArray() ? new C3124a(obj).toString() : m14560d(obj.toString());
        }
        Number number = (Number) obj;
        m14561e(number);
        String string = number.toString();
        if (string.indexOf(46) <= 0 || string.indexOf(101) >= 0 || string.indexOf(69) >= 0) {
            return string;
        }
        while (string.endsWith("0")) {
            string = string.substring(0, string.length() - 1);
        }
        return string.endsWith(".") ? string.substring(0, string.length() - 1) : string;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009b  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m14560d(java.lang.String r8) {
        /*
            if (r8 == 0) goto Lba
            int r0 = r8.length()
            if (r0 != 0) goto La
            goto Lba
        La:
            int r0 = r8.length()
            java.lang.StringBuffer r1 = new java.lang.StringBuffer
            int r2 = r0 + 4
            r1.<init>(r2)
            r2 = 34
            r1.append(r2)
            r3 = 0
            r4 = 0
        L1c:
            if (r3 >= r0) goto Lb2
            char r5 = r8.charAt(r3)
            r6 = 12
            if (r5 == r6) goto La8
            r6 = 13
            if (r5 == r6) goto La2
            r6 = 92
            if (r5 == r2) goto L9b
            r7 = 47
            if (r5 == r7) goto L90
            if (r5 == r6) goto L9b
            switch(r5) {
                case 8: goto L8a;
                case 9: goto L84;
                case 10: goto L7e;
                default: goto L37;
            }
        L37:
            r4 = 32
            if (r5 < r4) goto L50
            r4 = 128(0x80, float:1.8E-43)
            if (r5 < r4) goto L43
            r4 = 160(0xa0, float:2.24E-43)
            if (r5 < r4) goto L50
        L43:
            r4 = 8192(0x2000, float:1.148E-41)
            if (r5 < r4) goto L4c
            r4 = 8448(0x2100, float:1.1838E-41)
            if (r5 >= r4) goto L4c
            goto L50
        L4c:
            r1.append(r5)
            goto Lad
        L50:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "000"
            r4.<init>(r6)
            java.lang.String r6 = java.lang.Integer.toHexString(r5)
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "\\u"
            r6.<init>(r7)
            int r7 = r4.length()
            int r7 = r7 + (-4)
            java.lang.String r4 = r4.substring(r7)
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r1.append(r4)
            goto Lad
        L7e:
            java.lang.String r4 = "\\n"
            r1.append(r4)
            goto Lad
        L84:
            java.lang.String r4 = "\\t"
            r1.append(r4)
            goto Lad
        L8a:
            java.lang.String r4 = "\\b"
            r1.append(r4)
            goto Lad
        L90:
            r7 = 60
            if (r4 != r7) goto L97
            r1.append(r6)
        L97:
            r1.append(r5)
            goto Lad
        L9b:
            r1.append(r6)
            r1.append(r5)
            goto Lad
        La2:
            java.lang.String r4 = "\\r"
            r1.append(r4)
            goto Lad
        La8:
            java.lang.String r4 = "\\f"
            r1.append(r4)
        Lad:
            int r3 = r3 + 1
            r4 = r5
            goto L1c
        Lb2:
            r1.append(r2)
            java.lang.String r8 = r1.toString()
            return r8
        Lba:
            java.lang.String r8 = "\"\""
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p027b.C3125b.m14560d(java.lang.String):java.lang.String");
    }

    /* renamed from: e */
    public static void m14561e(Object obj) throws C0003b {
        if (obj != null) {
            if (obj instanceof Double) {
                Double d11 = (Double) obj;
                if (d11.isInfinite() || d11.isNaN()) {
                    throw new C0003b("JSON does not allow non-finite numbers.");
                }
                return;
            }
            if (obj instanceof Float) {
                Float f11 = (Float) obj;
                if (f11.isInfinite() || f11.isNaN()) {
                    throw new C0003b("JSON does not allow non-finite numbers.");
                }
            }
        }
    }

    /* renamed from: a */
    public final Object m14562a(String str) throws C0003b {
        Object obj = str == null ? null : this.f11347a.get(str);
        if (obj != null) {
            return obj;
        }
        throw new C0003b("JSONObject[" + m14560d(str) + "] not found.");
    }

    /* renamed from: c */
    public final Iterator m14563c() {
        return this.f11347a.keySet().iterator();
    }

    public String toString() {
        try {
            Iterator itM14563c = m14563c();
            StringBuffer stringBuffer = new StringBuffer("{");
            while (itM14563c.hasNext()) {
                if (stringBuffer.length() > 1) {
                    stringBuffer.append(',');
                }
                Object next = itM14563c.next();
                stringBuffer.append(m14560d(next.toString()));
                stringBuffer.append(':');
                stringBuffer.append(m14559b(this.f11347a.get(next)));
            }
            stringBuffer.append('}');
            return stringBuffer.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public C3125b(C3126c c3126c) throws C0003b, IOException {
        this();
        if (c3126c.m14568e() != '{') {
            throw c3126c.m14564a("A JSONObject text must begin with '{'");
        }
        while (true) {
            char cM14568e = c3126c.m14568e();
            if (cM14568e == 0) {
                throw c3126c.m14564a("A JSONObject text must end with '}'");
            }
            if (cM14568e == '}') {
                return;
            }
            c3126c.m14566c();
            String string = c3126c.m14569f().toString();
            char cM14568e2 = c3126c.m14568e();
            if (cM14568e2 == '=') {
                if (c3126c.m14567d() != '>') {
                    c3126c.m14566c();
                }
            } else if (cM14568e2 != ':') {
                throw c3126c.m14564a("Expected a ':' after a key");
            }
            Object objM14569f = c3126c.m14569f();
            if (string != null) {
                if (objM14569f != null) {
                    m14561e(objM14569f);
                    this.f11347a.put(string, objM14569f);
                } else {
                    this.f11347a.remove(string);
                }
                char cM14568e3 = c3126c.m14568e();
                if (cM14568e3 != ',' && cM14568e3 != ';') {
                    if (cM14568e3 != '}') {
                        throw c3126c.m14564a("Expected a ',' or '}'");
                    }
                    return;
                } else if (c3126c.m14568e() == '}') {
                    return;
                } else {
                    c3126c.m14566c();
                }
            } else {
                throw new C0003b("Null key.");
            }
        }
    }

    public C3125b(Map map) {
        this.f11347a = map == null ? new HashMap() : map;
    }

    public C3125b(String str) {
        this(new C3126c(str));
    }
}
