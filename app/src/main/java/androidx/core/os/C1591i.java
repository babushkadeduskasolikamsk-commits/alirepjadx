package androidx.core.os;

import android.os.Build;
import android.os.LocaleList;
import java.util.Locale;

/* renamed from: androidx.core.os.i */
/* loaded from: classes.dex */
public final class C1591i {

    /* renamed from: b */
    public static final C1591i f6225b = m7082a(new Locale[0]);

    /* renamed from: a */
    public final InterfaceC1593k f6226a;

    /* renamed from: androidx.core.os.i$a */
    public static class a {

        /* renamed from: a */
        public static final Locale[] f6227a = {new Locale("en", "XA"), new Locale("ar", "XB")};

        /* renamed from: a */
        public static Locale m7091a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    /* renamed from: androidx.core.os.i$b */
    public static class b {
        /* renamed from: a */
        public static LocaleList m7092a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }
    }

    public C1591i(InterfaceC1593k interfaceC1593k) {
        this.f6226a = interfaceC1593k;
    }

    /* renamed from: a */
    public static C1591i m7082a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? m7086i(b.m7092a(localeArr)) : new C1591i(new C1592j(localeArr));
    }

    /* renamed from: b */
    public static Locale m7083b(String str) {
        if (str.contains("-")) {
            String[] strArrSplit = str.split("-", -1);
            if (strArrSplit.length > 2) {
                return new Locale(strArrSplit[0], strArrSplit[1], strArrSplit[2]);
            }
            if (strArrSplit.length > 1) {
                return new Locale(strArrSplit[0], strArrSplit[1]);
            }
            if (strArrSplit.length == 1) {
                return new Locale(strArrSplit[0]);
            }
        } else {
            if (!str.contains("_")) {
                return new Locale(str);
            }
            String[] strArrSplit2 = str.split("_", -1);
            if (strArrSplit2.length > 2) {
                return new Locale(strArrSplit2[0], strArrSplit2[1], strArrSplit2[2]);
            }
            if (strArrSplit2.length > 1) {
                return new Locale(strArrSplit2[0], strArrSplit2[1]);
            }
            if (strArrSplit2.length == 1) {
                return new Locale(strArrSplit2[0]);
            }
        }
        throw new IllegalArgumentException("Can not parse language tag: [" + str + "]");
    }

    /* renamed from: c */
    public static C1591i m7084c(String str) {
        if (str == null || str.isEmpty()) {
            return m7085e();
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i11 = 0; i11 < length; i11++) {
            localeArr[i11] = a.m7091a(strArrSplit[i11]);
        }
        return m7082a(localeArr);
    }

    /* renamed from: e */
    public static C1591i m7085e() {
        return f6225b;
    }

    /* renamed from: i */
    public static C1591i m7086i(LocaleList localeList) {
        return new C1591i(new C1595m(localeList));
    }

    /* renamed from: d */
    public Locale m7087d(int i11) {
        return this.f6226a.get(i11);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C1591i) && this.f6226a.equals(((C1591i) obj).f6226a);
    }

    /* renamed from: f */
    public boolean m7088f() {
        return this.f6226a.isEmpty();
    }

    /* renamed from: g */
    public int m7089g() {
        return this.f6226a.size();
    }

    /* renamed from: h */
    public String m7090h() {
        return this.f6226a.mo7094a();
    }

    public int hashCode() {
        return this.f6226a.hashCode();
    }

    public String toString() {
        return this.f6226a.toString();
    }
}
