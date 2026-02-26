package okhttp3;

import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.accs.common.Constants;
import com.taobao.orange.OConstant;
import hc0.AbstractC15097a;
import hc0.AbstractC15098b;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.UByte;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import okio.C19781e;

/* renamed from: okhttp3.t */
/* loaded from: classes3.dex */
public final class C19730t {

    /* renamed from: a */
    public final boolean f58163a;

    /* renamed from: b */
    public final String f58164b;

    /* renamed from: c */
    public final String f58165c;

    /* renamed from: d */
    public final String f58166d;

    /* renamed from: e */
    public final String f58167e;

    /* renamed from: f */
    public final int f58168f;

    /* renamed from: g */
    public final List f58169g;

    /* renamed from: h */
    public final List f58170h;

    /* renamed from: i */
    public final String f58171i;

    /* renamed from: j */
    public final String f58172j;

    /* renamed from: l */
    public static final b f58162l = new b(null);

    /* renamed from: k */
    public static final char[] f58161k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: okhttp3.t$a */
    public static final class a {

        /* renamed from: i */
        public static final C23801a f58173i = new C23801a(null);

        /* renamed from: a */
        public String f58174a;

        /* renamed from: d */
        public String f58177d;

        /* renamed from: f */
        public final List f58179f;

        /* renamed from: g */
        public List f58180g;

        /* renamed from: h */
        public String f58181h;

        /* renamed from: b */
        public String f58175b = "";

        /* renamed from: c */
        public String f58176c = "";

        /* renamed from: e */
        public int f58178e = -1;

        /* renamed from: okhttp3.t$a$a, reason: collision with other inner class name */
        public static final class C23801a {
            public C23801a() {
            }

            /* renamed from: e */
            public final int m63346e(String str, int i11, int i12) throws NumberFormatException {
                int i13;
                try {
                    i13 = Integer.parseInt(b.m63350b(C19730t.f58162l, str, i11, i12, "", false, false, false, false, null, 248, null));
                } catch (NumberFormatException unused) {
                }
                if (1 <= i13 && 65535 >= i13) {
                    return i13;
                }
                return -1;
            }

            /* renamed from: f */
            public final int m63347f(String str, int i11, int i12) {
                while (i11 < i12) {
                    char cCharAt = str.charAt(i11);
                    if (cCharAt == ':') {
                        return i11;
                    }
                    if (cCharAt == '[') {
                        do {
                            i11++;
                            if (i11 < i12) {
                            }
                        } while (str.charAt(i11) != ']');
                    }
                    i11++;
                }
                return i12;
            }

            /* renamed from: g */
            public final int m63348g(String str, int i11, int i12) {
                if (i12 - i11 < 2) {
                    return -1;
                }
                char cCharAt = str.charAt(i11);
                if ((Intrinsics.compare((int) cCharAt, 97) >= 0 && Intrinsics.compare((int) cCharAt, SecExceptionCode.SEC_ERROR_INIT_NO_DATA_FILE) <= 0) || (Intrinsics.compare((int) cCharAt, 65) >= 0 && Intrinsics.compare((int) cCharAt, 90) <= 0)) {
                    while (true) {
                        i11++;
                        if (i11 >= i12) {
                            break;
                        }
                        char cCharAt2 = str.charAt(i11);
                        if ('a' > cCharAt2 || 'z' < cCharAt2) {
                            if ('A' > cCharAt2 || 'Z' < cCharAt2) {
                                if ('0' > cCharAt2 || '9' < cCharAt2) {
                                    if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                        if (cCharAt2 == ':') {
                                            return i11;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return -1;
            }

            /* renamed from: h */
            public final int m63349h(String str, int i11, int i12) {
                int i13 = 0;
                while (i11 < i12) {
                    char cCharAt = str.charAt(i11);
                    if (cCharAt != '\\' && cCharAt != '/') {
                        break;
                    }
                    i13++;
                    i11++;
                }
                return i13;
            }

            public /* synthetic */ C23801a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f58179f = arrayList;
            arrayList.add("");
        }

        /* renamed from: A */
        public final void m63313A(int i11) {
            this.f58178e = i11;
        }

        /* renamed from: B */
        public final void m63314B(String str) {
            this.f58174a = str;
        }

        /* renamed from: C */
        public final a m63315C(String username) {
            Intrinsics.checkNotNullParameter(username, "username");
            this.f58175b = b.m63350b(C19730t.f58162l, username, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }

        /* renamed from: a */
        public final a m63316a(String encodedPathSegments) {
            Intrinsics.checkNotNullParameter(encodedPathSegments, "encodedPathSegments");
            return m63319d(encodedPathSegments, true);
        }

        /* renamed from: b */
        public final a m63317b(String encodedName, String str) {
            Intrinsics.checkNotNullParameter(encodedName, "encodedName");
            if (this.f58180g == null) {
                this.f58180g = new ArrayList();
            }
            List list = this.f58180g;
            Intrinsics.checkNotNull(list);
            b bVar = C19730t.f58162l;
            list.add(b.m63350b(bVar, encodedName, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null));
            List list2 = this.f58180g;
            Intrinsics.checkNotNull(list2);
            list2.add(str != null ? b.m63350b(bVar, str, 0, 0, " \"'<>#&=", true, false, true, false, null, 211, null) : null);
            return this;
        }

        /* renamed from: c */
        public final a m63318c(String pathSegments) {
            Intrinsics.checkNotNullParameter(pathSegments, "pathSegments");
            return m63319d(pathSegments, false);
        }

        /* renamed from: d */
        public final a m63319d(String str, boolean z11) {
            int i11 = 0;
            while (true) {
                int iM52766n = AbstractC15098b.m52766n(str, "/\\", i11, str.length());
                String str2 = str;
                boolean z12 = z11;
                m63333r(str2, i11, iM52766n, iM52766n < str.length(), z12);
                i11 = iM52766n + 1;
                if (i11 > str2.length()) {
                    return this;
                }
                str = str2;
                z11 = z12;
            }
        }

        /* renamed from: e */
        public final a m63320e(String name, String str) {
            Intrinsics.checkNotNullParameter(name, "name");
            if (this.f58180g == null) {
                this.f58180g = new ArrayList();
            }
            List list = this.f58180g;
            Intrinsics.checkNotNull(list);
            b bVar = C19730t.f58162l;
            list.add(b.m63350b(bVar, name, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null));
            List list2 = this.f58180g;
            Intrinsics.checkNotNull(list2);
            list2.add(str != null ? b.m63350b(bVar, str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219, null) : null);
            return this;
        }

        /* renamed from: f */
        public final C19730t m63321f() {
            ArrayList arrayList;
            String str = this.f58174a;
            if (str == null) {
                throw new IllegalStateException("scheme == null");
            }
            b bVar = C19730t.f58162l;
            String strM63351h = b.m63351h(bVar, this.f58175b, 0, 0, false, 7, null);
            String strM63351h2 = b.m63351h(bVar, this.f58176c, 0, 0, false, 7, null);
            String str2 = this.f58177d;
            if (str2 == null) {
                throw new IllegalStateException("host == null");
            }
            int iM63322g = m63322g();
            List list = this.f58179f;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(b.m63351h(C19730t.f58162l, (String) it.next(), 0, 0, false, 7, null));
            }
            List list2 = this.f58180g;
            if (list2 != null) {
                List<String> list3 = list2;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                for (String str3 : list3) {
                    arrayList3.add(str3 != null ? b.m63351h(C19730t.f58162l, str3, 0, 0, true, 3, null) : null);
                }
                arrayList = arrayList3;
            } else {
                arrayList = null;
            }
            String str4 = this.f58181h;
            return new C19730t(str, strM63351h, strM63351h2, str2, iM63322g, arrayList2, arrayList, str4 != null ? b.m63351h(C19730t.f58162l, str4, 0, 0, false, 7, null) : null, toString());
        }

        /* renamed from: g */
        public final int m63322g() {
            int i11 = this.f58178e;
            if (i11 != -1) {
                return i11;
            }
            b bVar = C19730t.f58162l;
            String str = this.f58174a;
            Intrinsics.checkNotNull(str);
            return bVar.m63353c(str);
        }

        /* renamed from: h */
        public final a m63323h(String str) {
            b bVar;
            String strM63350b;
            this.f58180g = (str == null || (strM63350b = b.m63350b((bVar = C19730t.f58162l), str, 0, 0, " \"'<>#", true, false, true, false, null, 211, null)) == null) ? null : bVar.m63359j(strM63350b);
            return this;
        }

        /* renamed from: i */
        public final a m63324i(String str) {
            this.f58181h = str != null ? b.m63350b(C19730t.f58162l, str, 0, 0, "", false, false, false, true, null, 187, null) : null;
            return this;
        }

        /* renamed from: j */
        public final List m63325j() {
            return this.f58179f;
        }

        /* renamed from: k */
        public final a m63326k(String host) {
            Intrinsics.checkNotNullParameter(host, "host");
            String strM52728e = AbstractC15097a.m52728e(b.m63351h(C19730t.f58162l, host, 0, 0, false, 7, null));
            if (strM52728e != null) {
                this.f58177d = strM52728e;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + host);
        }

        /* renamed from: l */
        public final boolean m63327l(String str) {
            return Intrinsics.areEqual(str, ".") || StringsKt.equals(str, "%2e", true);
        }

        /* renamed from: m */
        public final boolean m63328m(String str) {
            return Intrinsics.areEqual(str, "..") || StringsKt.equals(str, "%2e.", true) || StringsKt.equals(str, ".%2e", true) || StringsKt.equals(str, "%2e%2e", true);
        }

        /* renamed from: n */
        public final a m63329n(C19730t c19730t, String str) throws NumberFormatException {
            int iM52766n;
            int i11;
            String str2;
            int i12;
            String str3;
            int i13;
            boolean z11;
            int i14;
            boolean z12;
            char c11;
            String input = str;
            Intrinsics.checkNotNullParameter(input, "input");
            int iM52776x = AbstractC15098b.m52776x(input, 0, 0, 3, null);
            int iM52778z = AbstractC15098b.m52778z(input, iM52776x, 0, 2, null);
            C23801a c23801a = f58173i;
            int iM63348g = c23801a.m63348g(input, iM52776x, iM52778z);
            String str4 = "(this as java.lang.Strin…ing(startIndex, endIndex)";
            char c12 = 65535;
            if (iM63348g != -1) {
                if (StringsKt.startsWith(input, "https:", iM52776x, true)) {
                    this.f58174a = "https";
                    iM52776x += 6;
                } else {
                    if (!StringsKt.startsWith(input, "http:", iM52776x, true)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Expected URL scheme 'http' or 'https' but was '");
                        String strSubstring = input.substring(0, iM63348g);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        sb2.append(strSubstring);
                        sb2.append("'");
                        throw new IllegalArgumentException(sb2.toString());
                    }
                    this.f58174a = OConstant.HTTP;
                    iM52776x += 5;
                }
            } else {
                if (c19730t == null) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
                }
                this.f58174a = c19730t.m63310v();
            }
            int iM63349h = c23801a.m63349h(input, iM52776x, iM52778z);
            char c13 = '?';
            char c14 = '#';
            if (iM63349h >= 2 || c19730t == null || !Intrinsics.areEqual(c19730t.m63310v(), this.f58174a)) {
                int i15 = iM52776x + iM63349h;
                boolean z13 = false;
                boolean z14 = false;
                while (true) {
                    iM52766n = AbstractC15098b.m52766n(input, "@/\\?#", i15, iM52778z);
                    char cCharAt = iM52766n != iM52778z ? input.charAt(iM52766n) : (char) 65535;
                    if (cCharAt == c12 || cCharAt == c14 || cCharAt == '/' || cCharAt == '\\' || cCharAt == c13) {
                        break;
                    }
                    if (cCharAt != '@') {
                        i12 = iM52778z;
                        str3 = str4;
                    } else {
                        if (z13) {
                            i12 = iM52778z;
                            str3 = str4;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(this.f58176c);
                            sb3.append("%40");
                            input = str;
                            i13 = iM52766n;
                            sb3.append(b.m63350b(C19730t.f58162l, input, i15, iM52766n, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
                            this.f58176c = sb3.toString();
                            z11 = z14;
                        } else {
                            int iM52765m = AbstractC15098b.m52765m(input, ':', i15, iM52766n);
                            b bVar = C19730t.f58162l;
                            i12 = iM52778z;
                            str3 = str4;
                            String strM63350b = b.m63350b(bVar, input, i15, iM52765m, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            if (z14) {
                                strM63350b = this.f58175b + "%40" + strM63350b;
                            }
                            this.f58175b = strM63350b;
                            if (iM52765m != iM52766n) {
                                i14 = iM52766n;
                                this.f58176c = b.m63350b(bVar, str, iM52765m + 1, i14, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                z12 = true;
                            } else {
                                i14 = iM52766n;
                                z12 = z13;
                            }
                            input = str;
                            i13 = i14;
                            z13 = z12;
                            z11 = true;
                        }
                        i15 = i13 + 1;
                        z14 = z11;
                    }
                    iM52778z = i12;
                    str4 = str3;
                    c13 = '?';
                    c12 = 65535;
                    c14 = '#';
                }
                i11 = iM52778z;
                String str5 = str4;
                C23801a c23801a2 = f58173i;
                int iM63347f = c23801a2.m63347f(input, i15, iM52766n);
                int i16 = iM63347f + 1;
                if (i16 < iM52766n) {
                    this.f58177d = AbstractC15097a.m52728e(b.m63351h(C19730t.f58162l, input, i15, iM63347f, false, 4, null));
                    int iM63346e = c23801a2.m63346e(input, i16, iM52766n);
                    this.f58178e = iM63346e;
                    if (!(iM63346e != -1)) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("Invalid URL port: \"");
                        String strSubstring2 = input.substring(i16, iM52766n);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, str5);
                        sb4.append(strSubstring2);
                        sb4.append(Typography.quote);
                        throw new IllegalArgumentException(sb4.toString().toString());
                    }
                    str2 = str5;
                } else {
                    str2 = str5;
                    b bVar2 = C19730t.f58162l;
                    this.f58177d = AbstractC15097a.m52728e(b.m63351h(bVar2, input, i15, iM63347f, false, 4, null));
                    String str6 = this.f58174a;
                    Intrinsics.checkNotNull(str6);
                    this.f58178e = bVar2.m63353c(str6);
                }
                if (!(this.f58177d != null)) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("Invalid URL host: \"");
                    String strSubstring3 = input.substring(i15, iM63347f);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, str2);
                    sb5.append(strSubstring3);
                    sb5.append(Typography.quote);
                    throw new IllegalArgumentException(sb5.toString().toString());
                }
                iM52776x = iM52766n;
            } else {
                this.f58175b = c19730t.m63297g();
                this.f58176c = c19730t.m63293c();
                this.f58177d = c19730t.m63298i();
                this.f58178e = c19730t.m63303o();
                this.f58179f.clear();
                this.f58179f.addAll(c19730t.m63295e());
                if (iM52776x == iM52778z || input.charAt(iM52776x) == '#') {
                    m63323h(c19730t.m63296f());
                }
                i11 = iM52778z;
            }
            int i17 = i11;
            int iM52766n2 = AbstractC15098b.m52766n(input, "?#", iM52776x, i17);
            m63336u(input, iM52776x, iM52766n2);
            if (iM52766n2 >= i17 || input.charAt(iM52766n2) != '?') {
                c11 = '#';
            } else {
                c11 = '#';
                int iM52765m2 = AbstractC15098b.m52765m(input, '#', iM52766n2, i17);
                b bVar3 = C19730t.f58162l;
                this.f58180g = bVar3.m63359j(b.m63350b(bVar3, input, iM52766n2 + 1, iM52765m2, " \"'<>#", true, false, true, false, null, SecExceptionCode.SEC_ERROR_STA_STORE_NO_MEMORY, null));
                iM52766n2 = iM52765m2;
            }
            if (iM52766n2 < i17 && input.charAt(iM52766n2) == c11) {
                this.f58181h = b.m63350b(C19730t.f58162l, input, iM52766n2 + 1, i17, "", true, false, false, true, null, 176, null);
            }
            return this;
        }

        /* renamed from: o */
        public final a m63330o(String password) {
            Intrinsics.checkNotNullParameter(password, "password");
            this.f58176c = b.m63350b(C19730t.f58162l, password, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
            return this;
        }

        /* renamed from: p */
        public final void m63331p() {
            if (((String) this.f58179f.remove(r0.size() - 1)).length() != 0 || this.f58179f.isEmpty()) {
                this.f58179f.add("");
            } else {
                this.f58179f.set(r0.size() - 1, "");
            }
        }

        /* renamed from: q */
        public final a m63332q(int i11) {
            if (1 <= i11 && 65535 >= i11) {
                this.f58178e = i11;
                return this;
            }
            throw new IllegalArgumentException(("unexpected port: " + i11).toString());
        }

        /* renamed from: r */
        public final void m63333r(String str, int i11, int i12, boolean z11, boolean z12) {
            String strM63350b = b.m63350b(C19730t.f58162l, str, i11, i12, " \"<>^`{}|/\\?#", z12, false, false, false, null, 240, null);
            if (m63327l(strM63350b)) {
                return;
            }
            if (m63328m(strM63350b)) {
                m63331p();
                return;
            }
            if (((CharSequence) this.f58179f.get(r14.size() - 1)).length() == 0) {
                this.f58179f.set(r14.size() - 1, strM63350b);
            } else {
                this.f58179f.add(strM63350b);
            }
            if (z11) {
                this.f58179f.add("");
            }
        }

        /* renamed from: s */
        public final a m63334s(String str) {
            b bVar;
            String strM63350b;
            this.f58180g = (str == null || (strM63350b = b.m63350b((bVar = C19730t.f58162l), str, 0, 0, " \"'<>#", false, false, true, false, null, 219, null)) == null) ? null : bVar.m63359j(strM63350b);
            return this;
        }

        /* renamed from: t */
        public final a m63335t() {
            String str = this.f58177d;
            this.f58177d = str != null ? new Regex("[\"<>^`{|}]").replace(str, "") : null;
            int size = this.f58179f.size();
            for (int i11 = 0; i11 < size; i11++) {
                List list = this.f58179f;
                list.set(i11, b.m63350b(C19730t.f58162l, (String) list.get(i11), 0, 0, "[]", true, true, false, false, null, 227, null));
            }
            List list2 = this.f58180g;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    String str2 = (String) list2.get(i12);
                    list2.set(i12, str2 != null ? b.m63350b(C19730t.f58162l, str2, 0, 0, "\\^`{|}", true, true, true, false, null, 195, null) : null);
                }
            }
            String str3 = this.f58181h;
            this.f58181h = str3 != null ? b.m63350b(C19730t.f58162l, str3, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 163, null) : null;
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.String toString() {
            /*
                r6 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = r6.f58174a
                if (r1 == 0) goto L12
                r0.append(r1)
                java.lang.String r1 = "://"
                r0.append(r1)
                goto L17
            L12:
                java.lang.String r1 = "//"
                r0.append(r1)
            L17:
                java.lang.String r1 = r6.f58175b
                int r1 = r1.length()
                r2 = 58
                if (r1 <= 0) goto L22
                goto L2a
            L22:
                java.lang.String r1 = r6.f58176c
                int r1 = r1.length()
                if (r1 <= 0) goto L44
            L2a:
                java.lang.String r1 = r6.f58175b
                r0.append(r1)
                java.lang.String r1 = r6.f58176c
                int r1 = r1.length()
                if (r1 <= 0) goto L3f
                r0.append(r2)
                java.lang.String r1 = r6.f58176c
                r0.append(r1)
            L3f:
                r1 = 64
                r0.append(r1)
            L44:
                java.lang.String r1 = r6.f58177d
                if (r1 == 0) goto L69
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                r3 = 2
                r4 = 0
                r5 = 0
                boolean r1 = kotlin.text.StringsKt.contains$default(r1, r2, r5, r3, r4)
                if (r1 == 0) goto L64
                r1 = 91
                r0.append(r1)
                java.lang.String r1 = r6.f58177d
                r0.append(r1)
                r1 = 93
                r0.append(r1)
                goto L69
            L64:
                java.lang.String r1 = r6.f58177d
                r0.append(r1)
            L69:
                int r1 = r6.f58178e
                r3 = -1
                if (r1 != r3) goto L72
                java.lang.String r1 = r6.f58174a
                if (r1 == 0) goto L8b
            L72:
                int r1 = r6.m63322g()
                java.lang.String r3 = r6.f58174a
                if (r3 == 0) goto L85
                okhttp3.t$b r4 = okhttp3.C19730t.f58162l
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                int r3 = r4.m63353c(r3)
                if (r1 == r3) goto L8b
            L85:
                r0.append(r2)
                r0.append(r1)
            L8b:
                okhttp3.t$b r1 = okhttp3.C19730t.f58162l
                java.util.List r2 = r6.f58179f
                r1.m63358i(r2, r0)
                java.util.List r2 = r6.f58180g
                if (r2 == 0) goto La3
                r2 = 63
                r0.append(r2)
                java.util.List r2 = r6.f58180g
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                r1.m63360k(r2, r0)
            La3:
                java.lang.String r1 = r6.f58181h
                if (r1 == 0) goto Lb1
                r1 = 35
                r0.append(r1)
                java.lang.String r1 = r6.f58181h
                r0.append(r1)
            Lb1:
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "StringBuilder().apply(builderAction).toString()"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.C19730t.a.toString():java.lang.String");
        }

        /* renamed from: u */
        public final void m63336u(String str, int i11, int i12) {
            if (i11 == i12) {
                return;
            }
            char cCharAt = str.charAt(i11);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.f58179f.clear();
                this.f58179f.add("");
                i11++;
            } else {
                List list = this.f58179f;
                list.set(list.size() - 1, "");
            }
            int i13 = i11;
            while (i13 < i12) {
                int iM52766n = AbstractC15098b.m52766n(str, "/\\", i13, i12);
                boolean z11 = iM52766n < i12;
                String str2 = str;
                m63333r(str2, i13, iM52766n, z11, true);
                if (z11) {
                    iM52766n++;
                }
                i13 = iM52766n;
                str = str2;
            }
        }

        /* renamed from: v */
        public final a m63337v(String scheme) {
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            if (StringsKt.equals(scheme, OConstant.HTTP, true)) {
                this.f58174a = OConstant.HTTP;
                return this;
            }
            if (StringsKt.equals(scheme, "https", true)) {
                this.f58174a = "https";
                return this;
            }
            throw new IllegalArgumentException("unexpected scheme: " + scheme);
        }

        /* renamed from: w */
        public final void m63338w(String str) {
            this.f58181h = str;
        }

        /* renamed from: x */
        public final void m63339x(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.f58176c = str;
        }

        /* renamed from: y */
        public final void m63340y(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.f58175b = str;
        }

        /* renamed from: z */
        public final void m63341z(String str) {
            this.f58177d = str;
        }
    }

    /* renamed from: okhttp3.t$b */
    public static final class b {
        public b() {
        }

        /* renamed from: b */
        public static /* synthetic */ String m63350b(b bVar, String str, int i11, int i12, String str2, boolean z11, boolean z12, boolean z13, boolean z14, Charset charset, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                i11 = 0;
            }
            if ((i13 & 2) != 0) {
                i12 = str.length();
            }
            if ((i13 & 8) != 0) {
                z11 = false;
            }
            if ((i13 & 16) != 0) {
                z12 = false;
            }
            if ((i13 & 32) != 0) {
                z13 = false;
            }
            if ((i13 & 64) != 0) {
                z14 = false;
            }
            if ((i13 & 128) != 0) {
                charset = null;
            }
            return bVar.m63352a(str, i11, i12, str2, z11, z12, z13, z14, charset);
        }

        /* renamed from: h */
        public static /* synthetic */ String m63351h(b bVar, String str, int i11, int i12, boolean z11, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                i11 = 0;
            }
            if ((i13 & 2) != 0) {
                i12 = str.length();
            }
            if ((i13 & 4) != 0) {
                z11 = false;
            }
            return bVar.m63357g(str, i11, i12, z11);
        }

        /* renamed from: a */
        public final String m63352a(String canonicalize, int i11, int i12, String encodeSet, boolean z11, boolean z12, boolean z13, boolean z14, Charset charset) {
            Intrinsics.checkNotNullParameter(canonicalize, "$this$canonicalize");
            Intrinsics.checkNotNullParameter(encodeSet, "encodeSet");
            int iCharCount = i11;
            while (iCharCount < i12) {
                int iCodePointAt = canonicalize.codePointAt(iCharCount);
                if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z14) || StringsKt.contains$default((CharSequence) encodeSet, (char) iCodePointAt, false, 2, (Object) null) || ((iCodePointAt == 37 && (!z11 || (z12 && !m63355e(canonicalize, iCharCount, i12)))) || (iCodePointAt == 43 && z13)))) {
                    C19781e c19781e = new C19781e();
                    c19781e.mo63826n0(canonicalize, i11, iCharCount);
                    m63361l(c19781e, canonicalize, iCharCount, i12, encodeSet, z11, z12, z13, z14, charset);
                    return c19781e.m63801U();
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            String strSubstring = canonicalize.substring(i11, i12);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }

        /* renamed from: c */
        public final int m63353c(String scheme) {
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            int iHashCode = scheme.hashCode();
            if (iHashCode == 3213448) {
                return scheme.equals(OConstant.HTTP) ? 80 : -1;
            }
            if (iHashCode == 99617003 && scheme.equals("https")) {
                return Constants.PORT;
            }
            return -1;
        }

        /* renamed from: d */
        public final C19730t m63354d(String toHttpUrl) {
            Intrinsics.checkNotNullParameter(toHttpUrl, "$this$toHttpUrl");
            return new a().m63329n(null, toHttpUrl).m63321f();
        }

        /* renamed from: e */
        public final boolean m63355e(String str, int i11, int i12) {
            int i13 = i11 + 2;
            return i13 < i12 && str.charAt(i11) == '%' && AbstractC15098b.m52733E(str.charAt(i11 + 1)) != -1 && AbstractC15098b.m52733E(str.charAt(i13)) != -1;
        }

        /* renamed from: f */
        public final C19730t m63356f(String toHttpUrlOrNull) {
            Intrinsics.checkNotNullParameter(toHttpUrlOrNull, "$this$toHttpUrlOrNull");
            try {
                return m63354d(toHttpUrlOrNull);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        /* renamed from: g */
        public final String m63357g(String percentDecode, int i11, int i12, boolean z11) {
            Intrinsics.checkNotNullParameter(percentDecode, "$this$percentDecode");
            for (int i13 = i11; i13 < i12; i13++) {
                char cCharAt = percentDecode.charAt(i13);
                if (cCharAt == '%' || (cCharAt == '+' && z11)) {
                    C19781e c19781e = new C19781e();
                    c19781e.mo63826n0(percentDecode, i11, i13);
                    m63362m(c19781e, percentDecode, i13, i12, z11);
                    return c19781e.m63801U();
                }
            }
            String strSubstring = percentDecode.substring(i11, i12);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        }

        /* renamed from: i */
        public final void m63358i(List toPathString, StringBuilder out) {
            Intrinsics.checkNotNullParameter(toPathString, "$this$toPathString");
            Intrinsics.checkNotNullParameter(out, "out");
            int size = toPathString.size();
            for (int i11 = 0; i11 < size; i11++) {
                out.append('/');
                out.append((String) toPathString.get(i11));
            }
        }

        /* renamed from: j */
        public final List m63359j(String toQueryNamesAndValues) {
            Intrinsics.checkNotNullParameter(toQueryNamesAndValues, "$this$toQueryNamesAndValues");
            ArrayList arrayList = new ArrayList();
            int i11 = 0;
            while (i11 <= toQueryNamesAndValues.length()) {
                String str = toQueryNamesAndValues;
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, Typography.amp, i11, false, 4, (Object) null);
                if (iIndexOf$default == -1) {
                    iIndexOf$default = str.length();
                }
                int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str, '=', i11, false, 4, (Object) null);
                if (iIndexOf$default2 == -1 || iIndexOf$default2 > iIndexOf$default) {
                    String strSubstring = str.substring(i11, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring);
                    arrayList.add(null);
                } else {
                    String strSubstring2 = str.substring(i11, iIndexOf$default2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring2);
                    String strSubstring3 = str.substring(iIndexOf$default2 + 1, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(strSubstring3);
                }
                i11 = iIndexOf$default + 1;
                toQueryNamesAndValues = str;
            }
            return arrayList;
        }

        /* renamed from: k */
        public final void m63360k(List toQueryString, StringBuilder out) {
            Intrinsics.checkNotNullParameter(toQueryString, "$this$toQueryString");
            Intrinsics.checkNotNullParameter(out, "out");
            IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, toQueryString.size()), 2);
            int first = intProgressionStep.getFirst();
            int last = intProgressionStep.getLast();
            int step = intProgressionStep.getStep();
            if (step >= 0) {
                if (first > last) {
                    return;
                }
            } else if (first < last) {
                return;
            }
            while (true) {
                String str = (String) toQueryString.get(first);
                String str2 = (String) toQueryString.get(first + 1);
                if (first > 0) {
                    out.append(Typography.amp);
                }
                out.append(str);
                if (str2 != null) {
                    out.append('=');
                    out.append(str2);
                }
                if (first == last) {
                    return;
                } else {
                    first += step;
                }
            }
        }

        /* renamed from: l */
        public final void m63361l(C19781e c19781e, String str, int i11, int i12, String str2, boolean z11, boolean z12, boolean z13, boolean z14, Charset charset) {
            int iCharCount = i11;
            C19781e c19781e2 = null;
            while (iCharCount < i12) {
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                int iCodePointAt = str.codePointAt(iCharCount);
                if (!z11 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                    if (iCodePointAt == 43 && z13) {
                        c19781e.mo63816f0(z11 ? "+" : "%2B");
                    } else {
                        if (iCodePointAt >= 32 && iCodePointAt != 127 && (iCodePointAt < 128 || z14)) {
                            if (!StringsKt.contains$default((CharSequence) str2, (char) iCodePointAt, false, 2, (Object) null) && (iCodePointAt != 37 || (z11 && (!z12 || m63355e(str, iCharCount, i12))))) {
                                c19781e.m63784G1(iCodePointAt);
                            }
                        }
                        if (c19781e2 == null) {
                            c19781e2 = new C19781e();
                        }
                        if (charset == null || Intrinsics.areEqual(charset, StandardCharsets.UTF_8)) {
                            c19781e2.m63784G1(iCodePointAt);
                        } else {
                            c19781e2.m63823k1(str, iCharCount, Character.charCount(iCodePointAt) + iCharCount, charset);
                        }
                        while (!c19781e2.mo63811c1()) {
                            byte b11 = c19781e2.readByte();
                            int i13 = b11 & UByte.MAX_VALUE;
                            c19781e.writeByte(37);
                            c19781e.writeByte(C19730t.f58161k[(i13 >> 4) & 15]);
                            c19781e.writeByte(C19730t.f58161k[b11 & 15]);
                        }
                    }
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
        }

        /* renamed from: m */
        public final void m63362m(C19781e c19781e, String str, int i11, int i12, boolean z11) {
            int i13;
            while (i11 < i12) {
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                int iCodePointAt = str.codePointAt(i11);
                if (iCodePointAt == 37 && (i13 = i11 + 2) < i12) {
                    int iM52733E = AbstractC15098b.m52733E(str.charAt(i11 + 1));
                    int iM52733E2 = AbstractC15098b.m52733E(str.charAt(i13));
                    if (iM52733E == -1 || iM52733E2 == -1) {
                        c19781e.m63784G1(iCodePointAt);
                        i11 += Character.charCount(iCodePointAt);
                    } else {
                        c19781e.writeByte((iM52733E << 4) + iM52733E2);
                        i11 = Character.charCount(iCodePointAt) + i13;
                    }
                } else if (iCodePointAt == 43 && z11) {
                    c19781e.writeByte(32);
                    i11++;
                } else {
                    c19781e.m63784G1(iCodePointAt);
                    i11 += Character.charCount(iCodePointAt);
                }
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C19730t(String scheme, String username, String password, String host, int i11, List pathSegments, List list, String str, String url) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(pathSegments, "pathSegments");
        Intrinsics.checkNotNullParameter(url, "url");
        this.f58164b = scheme;
        this.f58165c = username;
        this.f58166d = password;
        this.f58167e = host;
        this.f58168f = i11;
        this.f58169g = pathSegments;
        this.f58170h = list;
        this.f58171i = str;
        this.f58172j = url;
        this.f58163a = Intrinsics.areEqual(scheme, "https");
    }

    /* renamed from: h */
    public static final C19730t m63290h(String str) {
        return f58162l.m63354d(str);
    }

    /* renamed from: m */
    public static final C19730t m63291m(String str) {
        return f58162l.m63356f(str);
    }

    /* renamed from: b */
    public final String m63292b() {
        if (this.f58171i == null) {
            return null;
        }
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) this.f58172j, '#', 0, false, 6, (Object) null) + 1;
        String str = this.f58172j;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str.substring(iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    /* renamed from: c */
    public final String m63293c() {
        if (this.f58166d.length() == 0) {
            return "";
        }
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) this.f58172j, ':', this.f58164b.length() + 3, false, 4, (Object) null) + 1;
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) this.f58172j, '@', 0, false, 6, (Object) null);
        String str = this.f58172j;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str.substring(iIndexOf$default, iIndexOf$default2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* renamed from: d */
    public final String m63294d() {
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) this.f58172j, '/', this.f58164b.length() + 3, false, 4, (Object) null);
        String str = this.f58172j;
        int iM52766n = AbstractC15098b.m52766n(str, "?#", iIndexOf$default, str.length());
        String str2 = this.f58172j;
        if (str2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str2.substring(iIndexOf$default, iM52766n);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* renamed from: e */
    public final List m63295e() {
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) this.f58172j, '/', this.f58164b.length() + 3, false, 4, (Object) null);
        String str = this.f58172j;
        int iM52766n = AbstractC15098b.m52766n(str, "?#", iIndexOf$default, str.length());
        ArrayList arrayList = new ArrayList();
        while (iIndexOf$default < iM52766n) {
            int i11 = iIndexOf$default + 1;
            int iM52765m = AbstractC15098b.m52765m(this.f58172j, '/', i11, iM52766n);
            String str2 = this.f58172j;
            if (str2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring = str2.substring(i11, iM52765m);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            arrayList.add(strSubstring);
            iIndexOf$default = iM52765m;
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C19730t) && Intrinsics.areEqual(((C19730t) obj).f58172j, this.f58172j);
    }

    /* renamed from: f */
    public final String m63296f() {
        if (this.f58170h == null) {
            return null;
        }
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) this.f58172j, '?', 0, false, 6, (Object) null) + 1;
        String str = this.f58172j;
        int iM52765m = AbstractC15098b.m52765m(str, '#', iIndexOf$default, str.length());
        String str2 = this.f58172j;
        if (str2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str2.substring(iIndexOf$default, iM52765m);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* renamed from: g */
    public final String m63297g() {
        if (this.f58165c.length() == 0) {
            return "";
        }
        int length = this.f58164b.length() + 3;
        String str = this.f58172j;
        int iM52766n = AbstractC15098b.m52766n(str, ":@", length, str.length());
        String str2 = this.f58172j;
        if (str2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = str2.substring(length, iM52766n);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public int hashCode() {
        return this.f58172j.hashCode();
    }

    /* renamed from: i */
    public final String m63298i() {
        return this.f58167e;
    }

    /* renamed from: j */
    public final boolean m63299j() {
        return this.f58163a;
    }

    /* renamed from: k */
    public final a m63300k() {
        a aVar = new a();
        aVar.m63314B(this.f58164b);
        aVar.m63340y(m63297g());
        aVar.m63339x(m63293c());
        aVar.m63341z(this.f58167e);
        aVar.m63313A(this.f58168f != f58162l.m63353c(this.f58164b) ? this.f58168f : -1);
        aVar.m63325j().clear();
        aVar.m63325j().addAll(m63295e());
        aVar.m63323h(m63296f());
        aVar.m63338w(m63292b());
        return aVar;
    }

    /* renamed from: l */
    public final a m63301l(String link) {
        Intrinsics.checkNotNullParameter(link, "link");
        try {
            return new a().m63329n(this, link);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* renamed from: n */
    public final List m63302n() {
        return this.f58169g;
    }

    /* renamed from: o */
    public final int m63303o() {
        return this.f58168f;
    }

    /* renamed from: p */
    public final String m63304p() {
        if (this.f58170h == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        f58162l.m63360k(this.f58170h, sb2);
        return sb2.toString();
    }

    /* renamed from: q */
    public final String m63305q(int i11) {
        List list = this.f58170h;
        if (list == null) {
            throw new IndexOutOfBoundsException();
        }
        Object obj = list.get(i11 * 2);
        Intrinsics.checkNotNull(obj);
        return (String) obj;
    }

    /* renamed from: r */
    public final String m63306r(int i11) {
        List list = this.f58170h;
        if (list != null) {
            return (String) list.get((i11 * 2) + 1);
        }
        throw new IndexOutOfBoundsException();
    }

    /* renamed from: s */
    public final int m63307s() {
        List list = this.f58170h;
        if (list != null) {
            return list.size() / 2;
        }
        return 0;
    }

    /* renamed from: t */
    public final String m63308t() {
        a aVarM63301l = m63301l("/...");
        Intrinsics.checkNotNull(aVarM63301l);
        return aVarM63301l.m63315C("").m63330o("").m63321f().toString();
    }

    public String toString() {
        return this.f58172j;
    }

    /* renamed from: u */
    public final C19730t m63309u(String link) {
        Intrinsics.checkNotNullParameter(link, "link");
        a aVarM63301l = m63301l(link);
        if (aVarM63301l != null) {
            return aVarM63301l.m63321f();
        }
        return null;
    }

    /* renamed from: v */
    public final String m63310v() {
        return this.f58164b;
    }

    /* renamed from: w */
    public final URI m63311w() {
        String string = m63300k().m63335t().toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e11) {
            try {
                URI uriCreate = URI.create(new Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").replace(string, ""));
                Intrinsics.checkNotNullExpressionValue(uriCreate, "try {\n        val stripp…e) // Unexpected!\n      }");
                return uriCreate;
            } catch (Exception unused) {
                throw new RuntimeException(e11);
            }
        }
    }

    /* renamed from: x */
    public final URL m63312x() {
        try {
            return new URL(this.f58172j);
        } catch (MalformedURLException e11) {
            throw new RuntimeException(e11);
        }
    }
}
