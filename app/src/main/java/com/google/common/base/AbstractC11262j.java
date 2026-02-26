package com.google.common.base;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;

/* renamed from: com.google.common.base.j */
/* loaded from: classes5.dex */
public abstract class AbstractC11262j {

    /* renamed from: com.google.common.base.j$b */
    public static final class b {

        /* renamed from: a */
        public final String f34947a;

        /* renamed from: b */
        public final C23693b f34948b;

        /* renamed from: c */
        public C23693b f34949c;

        /* renamed from: d */
        public boolean f34950d;

        /* renamed from: e */
        public boolean f34951e;

        /* renamed from: com.google.common.base.j$b$a */
        public static final class a extends C23693b {
            public a() {
                super();
            }
        }

        /* renamed from: com.google.common.base.j$b$b, reason: collision with other inner class name */
        public static class C23693b {

            /* renamed from: a */
            public String f34952a;

            /* renamed from: b */
            public Object f34953b;

            /* renamed from: c */
            public C23693b f34954c;

            public C23693b() {
            }
        }

        /* renamed from: k */
        public static boolean m40577k(Object obj) {
            return obj instanceof CharSequence ? ((CharSequence) obj).length() == 0 : obj instanceof Collection ? ((Collection) obj).isEmpty() : obj instanceof Map ? ((Map) obj).isEmpty() : obj instanceof Optional ? !((Optional) obj).isPresent() : obj.getClass().isArray() && Array.getLength(obj) == 0;
        }

        /* renamed from: a */
        public b m40578a(String str, double d11) {
            return m40586i(str, String.valueOf(d11));
        }

        /* renamed from: b */
        public b m40579b(String str, int i11) {
            return m40586i(str, String.valueOf(i11));
        }

        /* renamed from: c */
        public b m40580c(String str, long j11) {
            return m40586i(str, String.valueOf(j11));
        }

        /* renamed from: d */
        public b m40581d(String str, Object obj) {
            return m40584g(str, obj);
        }

        /* renamed from: e */
        public final C23693b m40582e() {
            C23693b c23693b = new C23693b();
            this.f34949c.f34954c = c23693b;
            this.f34949c = c23693b;
            return c23693b;
        }

        /* renamed from: f */
        public final b m40583f(Object obj) {
            m40582e().f34953b = obj;
            return this;
        }

        /* renamed from: g */
        public final b m40584g(String str, Object obj) {
            C23693b c23693bM40582e = m40582e();
            c23693bM40582e.f34953b = obj;
            c23693bM40582e.f34952a = (String) AbstractC11267o.m40615p(str);
            return this;
        }

        /* renamed from: h */
        public final a m40585h() {
            a aVar = new a();
            this.f34949c.f34954c = aVar;
            this.f34949c = aVar;
            return aVar;
        }

        /* renamed from: i */
        public final b m40586i(String str, Object obj) {
            a aVarM40585h = m40585h();
            aVarM40585h.f34953b = obj;
            aVarM40585h.f34952a = (String) AbstractC11267o.m40615p(str);
            return this;
        }

        /* renamed from: j */
        public b m40587j(Object obj) {
            return m40583f(obj);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.String toString() {
            /*
                r8 = this;
                boolean r0 = r8.f34950d
                boolean r1 = r8.f34951e
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r3 = 32
                r2.<init>(r3)
                java.lang.String r3 = r8.f34947a
                r2.append(r3)
                r3 = 123(0x7b, float:1.72E-43)
                r2.append(r3)
                com.google.common.base.j$b$b r3 = r8.f34948b
                com.google.common.base.j$b$b r3 = r3.f34954c
                java.lang.String r4 = ""
            L1b:
                if (r3 == 0) goto L66
                java.lang.Object r5 = r3.f34953b
                boolean r6 = r3 instanceof com.google.common.base.AbstractC11262j.b.a
                if (r6 != 0) goto L30
                if (r5 != 0) goto L28
                if (r0 != 0) goto L63
                goto L30
            L28:
                if (r1 == 0) goto L30
                boolean r6 = m40577k(r5)
                if (r6 != 0) goto L63
            L30:
                r2.append(r4)
                java.lang.String r4 = r3.f34952a
                if (r4 == 0) goto L3f
                r2.append(r4)
                r4 = 61
                r2.append(r4)
            L3f:
                if (r5 == 0) goto L5e
                java.lang.Class r4 = r5.getClass()
                boolean r4 = r4.isArray()
                if (r4 == 0) goto L5e
                r4 = 1
                java.lang.Object[] r6 = new java.lang.Object[r4]
                r7 = 0
                r6[r7] = r5
                java.lang.String r5 = java.util.Arrays.deepToString(r6)
                int r6 = r5.length()
                int r6 = r6 - r4
                r2.append(r5, r4, r6)
                goto L61
            L5e:
                r2.append(r5)
            L61:
                java.lang.String r4 = ", "
            L63:
                com.google.common.base.j$b$b r3 = r3.f34954c
                goto L1b
            L66:
                r0 = 125(0x7d, float:1.75E-43)
                r2.append(r0)
                java.lang.String r0 = r2.toString()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.base.AbstractC11262j.b.toString():java.lang.String");
        }

        public b(String str) {
            C23693b c23693b = new C23693b();
            this.f34948b = c23693b;
            this.f34949c = c23693b;
            this.f34950d = false;
            this.f34951e = false;
            this.f34947a = (String) AbstractC11267o.m40615p(str);
        }
    }

    /* renamed from: a */
    public static Object m40575a(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        if (obj2 != null) {
            return obj2;
        }
        throw new NullPointerException("Both parameters are null");
    }

    /* renamed from: b */
    public static b m40576b(Object obj) {
        return new b(obj.getClass().getSimpleName());
    }
}
