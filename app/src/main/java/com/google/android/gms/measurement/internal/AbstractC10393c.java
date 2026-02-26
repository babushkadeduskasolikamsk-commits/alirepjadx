package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.C9232b4;
import com.google.android.gms.internal.measurement.C9334h4;
import d00.AbstractC13910m;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.PatternSyntaxException;

/* renamed from: com.google.android.gms.measurement.internal.c */
/* loaded from: classes.dex */
public abstract class AbstractC10393c {

    /* renamed from: a */
    public final String f31515a;

    /* renamed from: b */
    public final int f31516b;

    /* renamed from: c */
    public Boolean f31517c;

    /* renamed from: d */
    public Boolean f31518d;

    /* renamed from: e */
    public Long f31519e;

    /* renamed from: f */
    public Long f31520f;

    public AbstractC10393c(String str, int i11) {
        this.f31515a = str;
        this.f31516b = i11;
    }

    /* renamed from: d */
    public static Boolean m36837d(String str, int i11, boolean z11, String str2, List list, String str3, C10687u5 c10687u5) {
        if (i11 == 7) {
            if (list == null || list.isEmpty()) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z11 && i11 != 2) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (i11 - 1) {
            case 1:
                if (str3 != null) {
                    try {
                        break;
                    } catch (PatternSyntaxException unused) {
                        if (c10687u5 != null) {
                            c10687u5.m37583r().m37557b("Invalid regular expression in REGEXP audience filter. expression", str3);
                        }
                        return null;
                    }
                }
                break;
            case 6:
                if (list != null) {
                    break;
                }
                break;
        }
        return null;
    }

    /* renamed from: e */
    public static Boolean m36838e(Boolean bool, boolean z11) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z11);
    }

    /* renamed from: f */
    public static Boolean m36839f(String str, C9334h4 c9334h4, C10687u5 c10687u5) {
        List list;
        AbstractC13910m.m49335l(c9334h4);
        if (str == null || !c9334h4.m34977C() || c9334h4.m34984L() == 1 || (c9334h4.m34984L() != 7 ? !c9334h4.m34978D() : c9334h4.m34983I() == 0)) {
            return null;
        }
        int iM34984L = c9334h4.m34984L();
        boolean zM34981G = c9334h4.m34981G();
        String strM34979E = (zM34981G || iM34984L == 2 || iM34984L == 7) ? c9334h4.m34979E() : c9334h4.m34979E().toUpperCase(Locale.ENGLISH);
        if (c9334h4.m34983I() == 0) {
            list = null;
        } else {
            List listM34982H = c9334h4.m34982H();
            if (!zM34981G) {
                ArrayList arrayList = new ArrayList(listM34982H.size());
                Iterator it = listM34982H.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                }
                listM34982H = Collections.unmodifiableList(arrayList);
            }
            list = listM34982H;
        }
        return m36837d(str, iM34984L, zM34981G, strM34979E, list, iM34984L == 2 ? strM34979E : null, c10687u5);
    }

    /* renamed from: g */
    public static Boolean m36840g(long j11, C9232b4 c9232b4) {
        try {
            return m36843j(new BigDecimal(j11), c9232b4, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: h */
    public static Boolean m36841h(double d11, C9232b4 c9232b4) {
        try {
            return m36843j(new BigDecimal(d11), c9232b4, Math.ulp(d11));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: i */
    public static Boolean m36842i(String str, C9232b4 c9232b4) {
        if (!C10552le.m37216O(str)) {
            return null;
        }
        try {
            return m36843j(new BigDecimal(str), c9232b4, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: j */
    public static Boolean m36843j(BigDecimal bigDecimal, C9232b4 c9232b4, double d11) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        AbstractC13910m.m49335l(c9232b4);
        if (c9232b4.m34745C()) {
            if (c9232b4.m34754N() != 1) {
                if (c9232b4.m34754N() == 5) {
                    if (!c9232b4.m34750H() || !c9232b4.m34752J()) {
                        return null;
                    }
                } else if (!c9232b4.m34748F()) {
                    return null;
                }
                int iM34754N = c9232b4.m34754N();
                if (c9232b4.m34754N() == 5) {
                    if (C10552le.m37216O(c9232b4.m34751I()) && C10552le.m37216O(c9232b4.m34753K())) {
                        try {
                            BigDecimal bigDecimal5 = new BigDecimal(c9232b4.m34751I());
                            bigDecimal4 = new BigDecimal(c9232b4.m34753K());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return null;
                }
                if (!C10552le.m37216O(c9232b4.m34749G())) {
                    return null;
                }
                try {
                    bigDecimal2 = new BigDecimal(c9232b4.m34749G());
                    bigDecimal3 = null;
                    bigDecimal4 = null;
                } catch (NumberFormatException unused2) {
                }
                if (iM34754N == 5) {
                    if (bigDecimal3 == null) {
                        return null;
                    }
                } else if (bigDecimal2 == null) {
                    return null;
                }
                int i11 = iM34754N - 1;
                if (i11 == 1) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                }
                if (i11 == 2) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                }
                if (i11 != 3) {
                    if (i11 == 4 && bigDecimal3 != null) {
                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                    }
                    return null;
                }
                if (bigDecimal2 == null) {
                    return null;
                }
                if (d11 != 0.0d) {
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d11).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d11).multiply(new BigDecimal(2)))) < 0);
                }
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
            }
        }
        return null;
    }

    /* renamed from: a */
    public abstract int mo36713a();

    /* renamed from: b */
    public abstract boolean mo36714b();

    /* renamed from: c */
    public abstract boolean mo36715c();
}
