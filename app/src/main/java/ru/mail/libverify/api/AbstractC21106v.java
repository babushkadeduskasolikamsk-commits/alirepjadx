package ru.mail.libverify.api;

import android.text.TextUtils;
import hh0.AbstractC15131a;
import java.util.ArrayList;
import java.util.HashMap;
import ru.mail.libverify.p577l.C21151o;

/* renamed from: ru.mail.libverify.api.v */
/* loaded from: classes6.dex */
public abstract class AbstractC21106v {

    /* renamed from: a */
    public static final HashMap f62699a = new HashMap();

    /* renamed from: ru.mail.libverify.api.v$a */
    public static class a {

        /* renamed from: a */
        public String[] f62700a;

        /* renamed from: b */
        public String[] f62701b;

        /* renamed from: c */
        public int f62702c = 0;

        /* renamed from: d */
        public C21151o.a f62703d;
    }

    /* renamed from: ru.mail.libverify.api.v$c */
    public static class c {

        /* renamed from: a */
        public final String f62710a;

        /* renamed from: b */
        public final String f62711b;

        /* renamed from: c */
        public final String f62712c;

        public c(String str, String str2, String str3) {
            this.f62710a = str;
            this.f62711b = str2;
            this.f62712c = str3;
        }
    }

    /* renamed from: a */
    public static boolean m67744a(String str, a aVar) {
        String[] strArr;
        if (TextUtils.isEmpty(str) || aVar == null || (strArr = aVar.f62701b) == null || strArr.length == 0) {
            AbstractC15131a.m52857f("CodeParser", "not enough arguments to parse code");
            return false;
        }
        if (aVar.f62702c <= 0 || str.length() >= aVar.f62702c) {
            return true;
        }
        AbstractC15131a.m52857f("CodeParser", "message text is too small to start parsing");
        return false;
    }

    /* renamed from: b */
    public static boolean m67745b(String str, a aVar) {
        String[] strArr;
        if (TextUtils.isEmpty(str) || (strArr = aVar.f62700a) == null || strArr.length == 0) {
            AbstractC15131a.m52861j("CodeParser", String.format("containsFragment return false. messageText: %s parseData: %s", str, aVar.f62700a));
            return false;
        }
        for (String str2 : strArr) {
            if (str.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public static String m67746c(String str, a aVar) {
        if (!m67744a(str, aVar)) {
            return null;
        }
        for (String str2 : aVar.f62701b) {
            AbstractC15131a.m52861j("CodeParser", "try to parse using regular expression");
            if (str2.startsWith("^") && str2.endsWith("$") && str.matches(str2)) {
                String strReplaceFirst = str.replaceFirst(str2, "$1");
                if (!TextUtils.isEmpty(strReplaceFirst)) {
                    return strReplaceFirst;
                }
            } else {
                AbstractC15131a.m52861j("CodeParser", "try to parse using template");
                int iIndexOf = str2.indexOf("%");
                if (iIndexOf < 0) {
                    continue;
                } else {
                    String strSubstring = str2.substring(0, iIndexOf);
                    int iIndexOf2 = str2.indexOf("%", iIndexOf + 1);
                    if (iIndexOf2 >= 0 && iIndexOf2 > iIndexOf) {
                        String strSubstring2 = iIndexOf2 != str2.length() - 1 ? str2.substring(iIndexOf2 + 1) : "";
                        if (str.startsWith(strSubstring) && str.endsWith(strSubstring2)) {
                            String strTrim = str.substring(strSubstring.length(), str.length() - strSubstring2.length()).trim();
                            if (m67748e(strTrim, aVar)) {
                                AbstractC15131a.m52863l("CodeParser", "successfully extracted code %s", strTrim);
                                return strTrim;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: d */
    public static String m67747d(String str, a aVar) {
        if (!m67744a(str, aVar)) {
            return null;
        }
        for (String str2 : aVar.f62701b) {
            HashMap map = new HashMap();
            b bVar = (b) f62699a.get(str2);
            if (bVar == null) {
                ArrayList arrayList = new ArrayList();
                b.a aVar2 = null;
                b.a aVar3 = null;
                for (int i11 = 0; i11 < str2.length(); i11++) {
                    if (str2.charAt(i11) == '%') {
                        if (aVar3 == null) {
                            if (aVar2 != null) {
                                aVar2.f62709d = i11;
                                arrayList.add(new c(str2.substring(aVar2.f62706a, aVar2.f62707b), str2.substring(aVar2.f62708c + 1, aVar2.f62709d), str2.substring(aVar2.f62707b + 1, aVar2.f62708c)));
                            }
                            aVar3 = new b.a();
                            aVar3.f62707b = i11;
                            if (aVar2 != null) {
                                aVar3.f62706a = aVar2.f62709d;
                            }
                        } else {
                            aVar3.f62708c = i11;
                            aVar2 = aVar3;
                            aVar3 = null;
                        }
                    }
                }
                if (aVar2 != null) {
                    aVar2.f62709d = str2.length();
                    arrayList.add(new c(str2.substring(aVar2.f62706a, aVar2.f62707b), str2.substring(aVar2.f62708c + 1, aVar2.f62709d), str2.substring(aVar2.f62707b + 1, aVar2.f62708c)));
                }
                bVar = arrayList.isEmpty() ? new b() : new b(arrayList);
                f62699a.put(str2, bVar);
            }
            if (bVar.f62705b && bVar.f62704a != null) {
                int i12 = 0;
                int length = 0;
                while (true) {
                    c[] cVarArr = bVar.f62704a;
                    if (i12 >= cVarArr.length) {
                        break;
                    }
                    c cVar = cVarArr[i12];
                    int i13 = -1;
                    if (str.indexOf(cVar.f62710a, length) == -1) {
                        break;
                    }
                    int length2 = TextUtils.isEmpty(cVar.f62711b) ? str.length() : str.indexOf(cVar.f62711b, cVar.f62710a.length() + length);
                    if (length2 < 0) {
                        break;
                    }
                    int i14 = length2 - 1;
                    while (true) {
                        if (i14 < 0) {
                            break;
                        }
                        if (str.charAt(i14) != ' ') {
                            i13 = i14;
                            break;
                        }
                        i14--;
                    }
                    if (i13 < 0) {
                        break;
                    }
                    int iLastIndexOf = str.lastIndexOf(32, i13);
                    if (iLastIndexOf < 0) {
                        iLastIndexOf = 0;
                    }
                    map.put(cVar.f62712c, str.substring(iLastIndexOf, i13 + 1).trim());
                    length = length2 + cVar.f62711b.length();
                    i12++;
                }
            }
            if (!map.isEmpty()) {
                String str3 = (String) map.get("code");
                if (m67748e(str3, aVar)) {
                    return str3;
                }
                String str4 = (String) map.get("verify_url");
                if (!TextUtils.isEmpty(str4)) {
                    return str4;
                }
            }
        }
        return null;
    }

    /* renamed from: e */
    public static boolean m67748e(String str, a aVar) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (aVar.f62702c != 0 && str.length() != aVar.f62702c) {
            return false;
        }
        if (aVar.f62703d != C21151o.a.NUMERIC) {
            return true;
        }
        for (char c11 : str.toCharArray()) {
            if (!Character.isDigit(c11)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ru.mail.libverify.api.v$b */
    public static class b {

        /* renamed from: a */
        public final c[] f62704a;

        /* renamed from: b */
        public final boolean f62705b;

        /* renamed from: ru.mail.libverify.api.v$b$a */
        public static class a {

            /* renamed from: a */
            public int f62706a;

            /* renamed from: b */
            public int f62707b;

            /* renamed from: c */
            public int f62708c;

            /* renamed from: d */
            public int f62709d;

            public a() {
            }
        }

        public b() {
            this.f62705b = false;
            this.f62704a = null;
        }

        public b(ArrayList arrayList) {
            this.f62705b = true;
            this.f62704a = (c[]) arrayList.toArray(new c[arrayList.size()]);
        }
    }
}
