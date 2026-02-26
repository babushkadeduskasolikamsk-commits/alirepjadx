package p035b7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/* renamed from: b7.h */
/* loaded from: classes.dex */
public final class C3317h {

    /* renamed from: a */
    public final String[] f11781a;

    /* renamed from: b7.h$a */
    public static final class a {

        /* renamed from: a */
        public final List f11782a = new ArrayList(20);

        /* renamed from: b */
        public a m15034b(String str, String str2) {
            if (str == null || str2 == null) {
                return this;
            }
            m15037e(str, str2);
            return m15035c(str, str2);
        }

        /* renamed from: c */
        public a m15035c(String str, String str2) {
            this.f11782a.add(str);
            this.f11782a.add(str2.trim());
            return this;
        }

        /* renamed from: d */
        public C3317h m15036d() {
            return new C3317h(this);
        }

        /* renamed from: e */
        public final void m15037e(String str, String str2) {
            if (str == null) {
                throw new IllegalArgumentException("name == null");
            }
            if (str.isEmpty()) {
                throw new IllegalArgumentException("name is empty");
            }
            if (str2 == null) {
                throw new IllegalArgumentException("value == null");
            }
        }

        /* renamed from: f */
        public a m15038f(String str) {
            int i11 = 0;
            while (i11 < this.f11782a.size()) {
                if (str.equalsIgnoreCase((String) this.f11782a.get(i11))) {
                    this.f11782a.remove(i11);
                    this.f11782a.remove(i11);
                    i11 -= 2;
                }
                i11 += 2;
            }
            return this;
        }

        /* renamed from: g */
        public a m15039g(String str, String str2) {
            try {
                m15037e(str, str2);
            } catch (Exception unused) {
            }
            m15038f(str);
            m15035c(str, str2);
            return this;
        }
    }

    /* renamed from: b */
    public static String m15026b(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    /* renamed from: e */
    public static C3317h m15027e(String... strArr) {
        if (strArr == null || strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        String[] strArr2 = (String[]) strArr.clone();
        for (int i11 = 0; i11 < strArr2.length; i11++) {
            String str = strArr2[i11];
            if (str == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr2[i11] = str.trim();
        }
        for (int i12 = 0; i12 < strArr2.length; i12 += 2) {
            String str2 = strArr2[i12];
            String str3 = strArr2[i12 + 1];
            if (str2.length() == 0 || str2.indexOf(0) != -1 || str3.indexOf(0) != -1) {
                throw new IllegalArgumentException("Unexpected header: " + str2 + ": " + str3);
            }
        }
        return new C3317h(strArr2);
    }

    /* renamed from: a */
    public String m15028a(String str) {
        return m15026b(this.f11781a, str);
    }

    /* renamed from: c */
    public String m15029c(int i11) {
        return this.f11781a[i11 * 2];
    }

    /* renamed from: d */
    public Set m15030d() {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        int iM15031f = m15031f();
        for (int i11 = 0; i11 < iM15031f; i11++) {
            treeSet.add(m15029c(i11));
        }
        return Collections.unmodifiableSet(treeSet);
    }

    /* renamed from: f */
    public int m15031f() {
        return this.f11781a.length / 2;
    }

    /* renamed from: g */
    public String m15032g(int i11) {
        return this.f11781a[(i11 * 2) + 1];
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int iM15031f = m15031f();
        for (int i11 = 0; i11 < iM15031f; i11++) {
            if (i11 == iM15031f - 1) {
                sb2.append(m15029c(i11));
                sb2.append("=");
                sb2.append(m15032g(i11));
            } else {
                sb2.append(m15029c(i11));
                sb2.append("=");
                sb2.append(m15032g(i11));
                sb2.append(",");
            }
        }
        return sb2.toString();
    }

    public C3317h(a aVar) {
        this.f11781a = (String[]) aVar.f11782a.toArray(new String[aVar.f11782a.size()]);
    }

    public C3317h(String[] strArr) {
        this.f11781a = strArr;
    }
}
