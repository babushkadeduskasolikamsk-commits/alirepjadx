package androidx.core.os;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

/* renamed from: androidx.core.os.j */
/* loaded from: classes3.dex */
public final class C1592j implements InterfaceC1593k {

    /* renamed from: c */
    public static final Locale[] f6228c = new Locale[0];

    /* renamed from: d */
    public static final Locale f6229d = new Locale("en", "XA");

    /* renamed from: e */
    public static final Locale f6230e = new Locale("ar", "XB");

    /* renamed from: f */
    public static final Locale f6231f = C1591i.m7083b("en-Latn");

    /* renamed from: a */
    public final Locale[] f6232a;

    /* renamed from: b */
    public final String f6233b;

    public C1592j(Locale... localeArr) {
        if (localeArr.length == 0) {
            this.f6232a = f6228c;
            this.f6233b = "";
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < localeArr.length; i11++) {
            Locale locale = localeArr[i11];
            if (locale == null) {
                throw new NullPointerException("list[" + i11 + "] is null");
            }
            if (!hashSet.contains(locale)) {
                Locale locale2 = (Locale) locale.clone();
                arrayList.add(locale2);
                m7093c(sb2, locale2);
                if (i11 < localeArr.length - 1) {
                    sb2.append(',');
                }
                hashSet.add(locale2);
            }
        }
        this.f6232a = (Locale[]) arrayList.toArray(new Locale[0]);
        this.f6233b = sb2.toString();
    }

    /* renamed from: c */
    public static void m7093c(StringBuilder sb2, Locale locale) {
        sb2.append(locale.getLanguage());
        String country = locale.getCountry();
        if (country == null || country.isEmpty()) {
            return;
        }
        sb2.append('-');
        sb2.append(locale.getCountry());
    }

    @Override // androidx.core.os.InterfaceC1593k
    /* renamed from: a */
    public String mo7094a() {
        return this.f6233b;
    }

    @Override // androidx.core.os.InterfaceC1593k
    /* renamed from: b */
    public Object mo7095b() {
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1592j)) {
            return false;
        }
        Locale[] localeArr = ((C1592j) obj).f6232a;
        if (this.f6232a.length != localeArr.length) {
            return false;
        }
        int i11 = 0;
        while (true) {
            Locale[] localeArr2 = this.f6232a;
            if (i11 >= localeArr2.length) {
                return true;
            }
            if (!localeArr2[i11].equals(localeArr[i11])) {
                return false;
            }
            i11++;
        }
    }

    @Override // androidx.core.os.InterfaceC1593k
    public Locale get(int i11) {
        if (i11 < 0) {
            return null;
        }
        Locale[] localeArr = this.f6232a;
        if (i11 < localeArr.length) {
            return localeArr[i11];
        }
        return null;
    }

    public int hashCode() {
        int iHashCode = 1;
        for (Locale locale : this.f6232a) {
            iHashCode = (iHashCode * 31) + locale.hashCode();
        }
        return iHashCode;
    }

    @Override // androidx.core.os.InterfaceC1593k
    public boolean isEmpty() {
        return this.f6232a.length == 0;
    }

    @Override // androidx.core.os.InterfaceC1593k
    public int size() {
        return this.f6232a.length;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        int i11 = 0;
        while (true) {
            Locale[] localeArr = this.f6232a;
            if (i11 >= localeArr.length) {
                sb2.append("]");
                return sb2.toString();
            }
            sb2.append(localeArr[i11]);
            if (i11 < this.f6232a.length - 1) {
                sb2.append(',');
            }
            i11++;
        }
    }
}
