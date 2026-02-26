package androidx.navigation;

import android.net.Uri;
import android.os.Bundle;
import androidx.navigation.NavDeepLink;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes3.dex */
public final class NavDeepLink {

    /* renamed from: q */
    public static final C2222b f8082q = new C2222b(null);

    /* renamed from: r */
    public static final Pattern f8083r = Pattern.compile("^[a-zA-Z]+[+\\w\\-.]*:");

    /* renamed from: s */
    public static final Pattern f8084s = Pattern.compile("\\{(.+?)\\}");

    /* renamed from: a */
    public final String f8085a;

    /* renamed from: b */
    public final String f8086b;

    /* renamed from: c */
    public final String f8087c;

    /* renamed from: e */
    public String f8089e;

    /* renamed from: h */
    public final Lazy f8092h;

    /* renamed from: i */
    public boolean f8093i;

    /* renamed from: j */
    public final Lazy f8094j;

    /* renamed from: k */
    public final Lazy f8095k;

    /* renamed from: l */
    public final Lazy f8096l;

    /* renamed from: m */
    public final Lazy f8097m;

    /* renamed from: n */
    public String f8098n;

    /* renamed from: o */
    public final Lazy f8099o;

    /* renamed from: p */
    public boolean f8100p;

    /* renamed from: d */
    public final List f8088d = new ArrayList();

    /* renamed from: f */
    public final Lazy f8090f = LazyKt.lazy(new Function0<Pattern>() { // from class: androidx.navigation.NavDeepLink$pathPattern$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final Pattern invoke() {
            String str = this.this$0.f8089e;
            if (str != null) {
                return Pattern.compile(str, 2);
            }
            return null;
        }
    });

    /* renamed from: g */
    public final Lazy f8091g = LazyKt.lazy(new Function0<Boolean>() { // from class: androidx.navigation.NavDeepLink$isParameterizedQuery$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            return Boolean.valueOf((this.this$0.m10665y() == null || Uri.parse(this.this$0.m10665y()).getQuery() == null) ? false : true);
        }
    });

    /* renamed from: androidx.navigation.NavDeepLink$a */
    public static final class C2221a {

        /* renamed from: d */
        public static final a f8101d = new a(null);

        /* renamed from: a */
        public String f8102a;

        /* renamed from: b */
        public String f8103b;

        /* renamed from: c */
        public String f8104c;

        /* renamed from: androidx.navigation.NavDeepLink$a$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public a() {
            }
        }

        /* renamed from: a */
        public final NavDeepLink m10667a() {
            return new NavDeepLink(this.f8102a, this.f8103b, this.f8104c);
        }

        /* renamed from: b */
        public final C2221a m10668b(String action) {
            Intrinsics.checkNotNullParameter(action, "action");
            if (action.length() <= 0) {
                throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.");
            }
            this.f8103b = action;
            return this;
        }

        /* renamed from: c */
        public final C2221a m10669c(String mimeType) {
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            this.f8104c = mimeType;
            return this;
        }

        /* renamed from: d */
        public final C2221a m10670d(String uriPattern) {
            Intrinsics.checkNotNullParameter(uriPattern, "uriPattern");
            this.f8102a = uriPattern;
            return this;
        }
    }

    /* renamed from: androidx.navigation.NavDeepLink$b */
    public static final class C2222b {
        public /* synthetic */ C2222b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C2222b() {
        }
    }

    /* renamed from: androidx.navigation.NavDeepLink$c */
    public static final class C2223c implements Comparable {

        /* renamed from: a */
        public String f8105a;

        /* renamed from: b */
        public String f8106b;

        public C2223c(String mimeType) {
            List listEmptyList;
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            List<String> listSplit = new Regex("/").split(mimeType, 0);
            if (listSplit.isEmpty()) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listEmptyList = CollectionsKt.emptyList();
            }
            this.f8105a = (String) listEmptyList.get(0);
            this.f8106b = (String) listEmptyList.get(1);
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(C2223c other) {
            Intrinsics.checkNotNullParameter(other, "other");
            int i11 = Intrinsics.areEqual(this.f8105a, other.f8105a) ? 2 : 0;
            return Intrinsics.areEqual(this.f8106b, other.f8106b) ? i11 + 1 : i11;
        }

        /* renamed from: b */
        public final String m10672b() {
            return this.f8106b;
        }

        /* renamed from: c */
        public final String m10673c() {
            return this.f8105a;
        }
    }

    /* renamed from: androidx.navigation.NavDeepLink$d */
    public static final class C2224d {

        /* renamed from: a */
        public String f8107a;

        /* renamed from: b */
        public final List f8108b = new ArrayList();

        /* renamed from: a */
        public final void m10674a(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.f8108b.add(name);
        }

        /* renamed from: b */
        public final List m10675b() {
            return this.f8108b;
        }

        /* renamed from: c */
        public final String m10676c() {
            return this.f8107a;
        }

        /* renamed from: d */
        public final void m10677d(String str) {
            this.f8107a = str;
        }
    }

    public NavDeepLink(String str, String str2, String str3) {
        this.f8085a = str;
        this.f8086b = str2;
        this.f8087c = str3;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.f8092h = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<Map<String, C2224d>>() { // from class: androidx.navigation.NavDeepLink$queryArgsMap$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Map<String, NavDeepLink.C2224d> invoke() {
                return this.this$0.m10646H();
            }
        });
        this.f8094j = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<Pair<? extends List<String>, ? extends String>>() { // from class: androidx.navigation.NavDeepLink$fragArgsAndRegex$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final Pair<? extends List<String>, ? extends String> invoke() {
                return this.this$0.m10642D();
            }
        });
        this.f8095k = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<List<String>>() { // from class: androidx.navigation.NavDeepLink$fragArgs$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<String> invoke() {
                List<String> list;
                Pair pairM10652l = this.this$0.m10652l();
                return (pairM10652l == null || (list = (List) pairM10652l.getFirst()) == null) ? new ArrayList() : list;
            }
        });
        this.f8096l = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<String>() { // from class: androidx.navigation.NavDeepLink$fragRegex$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final String invoke() {
                Pair pairM10652l = this.this$0.m10652l();
                if (pairM10652l != null) {
                    return (String) pairM10652l.getSecond();
                }
                return null;
            }
        });
        this.f8097m = LazyKt.lazy(new Function0<Pattern>() { // from class: androidx.navigation.NavDeepLink$fragPattern$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final Pattern invoke() {
                String strM10654n = this.this$0.m10654n();
                if (strM10654n != null) {
                    return Pattern.compile(strM10654n, 2);
                }
                return null;
            }
        });
        this.f8099o = LazyKt.lazy(new Function0<Pattern>() { // from class: androidx.navigation.NavDeepLink$mimeTypePattern$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final Pattern invoke() {
                String str4 = this.this$0.f8098n;
                if (str4 != null) {
                    return Pattern.compile(str4);
                }
                return null;
            }
        });
        m10645G();
        m10644F();
    }

    /* renamed from: A */
    public final boolean m10639A() {
        return ((Boolean) this.f8091g.getValue()).booleanValue();
    }

    /* renamed from: B */
    public final boolean m10640B(Bundle bundle, String str, String str2, C2231d c2231d) {
        if (c2231d != null) {
            c2231d.m10743a().m10853d(bundle, str, str2);
            return false;
        }
        bundle.putString(str, str2);
        return false;
    }

    /* renamed from: C */
    public final boolean m10641C(Bundle bundle, String str, String str2, C2231d c2231d) {
        if (!bundle.containsKey(str)) {
            return true;
        }
        if (c2231d == null) {
            return false;
        }
        AbstractC2262q abstractC2262qM10743a = c2231d.m10743a();
        abstractC2262qM10743a.m10854e(bundle, str, str2, abstractC2262qM10743a.mo10850a(bundle, str));
        return false;
    }

    /* renamed from: D */
    public final Pair m10642D() {
        String str = this.f8085a;
        if (str == null || Uri.parse(str).getFragment() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String fragment = Uri.parse(this.f8085a).getFragment();
        StringBuilder sb2 = new StringBuilder();
        Intrinsics.checkNotNull(fragment);
        m10647g(fragment, arrayList, sb2);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "fragRegex.toString()");
        return TuplesKt.m57998to(arrayList, string);
    }

    /* renamed from: E */
    public final boolean m10643E(List list, C2224d c2224d, Bundle bundle, Map map) {
        if (list == null) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String strM10676c = c2224d.m10676c();
            Matcher matcher = strM10676c != null ? Pattern.compile(strM10676c, 32).matcher(str) : null;
            if (matcher == null || !matcher.matches()) {
                return false;
            }
            Bundle bundle2 = new Bundle();
            try {
                List listM10675b = c2224d.m10675b();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listM10675b, 10));
                int i11 = 0;
                for (Object obj : listM10675b) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String str2 = (String) obj;
                    String strGroup = matcher.group(i12);
                    if (strGroup == null) {
                        strGroup = "";
                    } else {
                        Intrinsics.checkNotNullExpressionValue(strGroup, "argMatcher.group(index + 1) ?: \"\"");
                    }
                    C2231d c2231d = (C2231d) map.get(str2);
                    if (m10641C(bundle, str2, strGroup, c2231d)) {
                        if (!Intrinsics.areEqual(strGroup, '{' + str2 + '}') && m10640B(bundle2, str2, strGroup, c2231d)) {
                            return false;
                        }
                    }
                    arrayList.add(Unit.INSTANCE);
                    i11 = i12;
                }
                bundle.putAll(bundle2);
            } catch (IllegalArgumentException unused) {
            }
        }
        return true;
    }

    /* renamed from: F */
    public final void m10644F() {
        if (this.f8087c == null) {
            return;
        }
        if (!Pattern.compile("^[\\s\\S]+/[\\s\\S]+$").matcher(this.f8087c).matches()) {
            throw new IllegalArgumentException(("The given mimeType " + this.f8087c + " does not match to required \"type/subtype\" format").toString());
        }
        C2223c c2223c = new C2223c(this.f8087c);
        this.f8098n = StringsKt.replace$default("^(" + c2223c.m10673c() + "|[*]+)/(" + c2223c.m10672b() + "|[*]+)$", "*|[*]", "[\\s\\S]", false, 4, (Object) null);
    }

    /* renamed from: G */
    public final void m10645G() {
        if (this.f8085a == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("^");
        if (!f8083r.matcher(this.f8085a).find()) {
            sb2.append("http[s]?://");
        }
        Matcher matcher = Pattern.compile("(\\?|\\#|$)").matcher(this.f8085a);
        matcher.find();
        boolean z11 = false;
        String strSubstring = this.f8085a.substring(0, matcher.start());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        m10647g(strSubstring, this.f8088d, sb2);
        if (!StringsKt.contains$default((CharSequence) sb2, (CharSequence) ".*", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) sb2, (CharSequence) "([^/]+?)", false, 2, (Object) null)) {
            z11 = true;
        }
        this.f8100p = z11;
        sb2.append("($|(\\?(.)*)|(\\#(.)*))");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uriRegex.toString()");
        this.f8089e = StringsKt.replace$default(string, ".*", "\\E.*\\Q", false, 4, (Object) null);
    }

    /* renamed from: H */
    public final Map m10646H() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (m10639A()) {
            Uri uri = Uri.parse(this.f8085a);
            for (String paramName : uri.getQueryParameterNames()) {
                StringBuilder sb2 = new StringBuilder();
                List<String> queryParams = uri.getQueryParameters(paramName);
                if (queryParams.size() > 1) {
                    throw new IllegalArgumentException(("Query parameter " + paramName + " must only be present once in " + this.f8085a + ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
                }
                Intrinsics.checkNotNullExpressionValue(queryParams, "queryParams");
                String queryParam = (String) CollectionsKt.firstOrNull((List) queryParams);
                if (queryParam == null) {
                    this.f8093i = true;
                    queryParam = paramName;
                }
                Matcher matcher = f8084s.matcher(queryParam);
                C2224d c2224d = new C2224d();
                int iEnd = 0;
                while (matcher.find()) {
                    String strGroup = matcher.group(1);
                    Intrinsics.checkNotNull(strGroup, "null cannot be cast to non-null type kotlin.String");
                    c2224d.m10674a(strGroup);
                    Intrinsics.checkNotNullExpressionValue(queryParam, "queryParam");
                    String strSubstring = queryParam.substring(iEnd, matcher.start());
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb2.append(Pattern.quote(strSubstring));
                    sb2.append("(.+?)?");
                    iEnd = matcher.end();
                }
                if (iEnd < queryParam.length()) {
                    Intrinsics.checkNotNullExpressionValue(queryParam, "queryParam");
                    String strSubstring2 = queryParam.substring(iEnd);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
                    sb2.append(Pattern.quote(strSubstring2));
                }
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "argRegex.toString()");
                c2224d.m10677d(StringsKt.replace$default(string, ".*", "\\E.*\\Q", false, 4, (Object) null));
                Intrinsics.checkNotNullExpressionValue(paramName, "paramName");
                linkedHashMap.put(paramName, c2224d);
            }
        }
        return linkedHashMap;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof NavDeepLink)) {
            NavDeepLink navDeepLink = (NavDeepLink) obj;
            if (Intrinsics.areEqual(this.f8085a, navDeepLink.f8085a) && Intrinsics.areEqual(this.f8086b, navDeepLink.f8086b) && Intrinsics.areEqual(this.f8087c, navDeepLink.f8087c)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public final void m10647g(String str, List list, StringBuilder sb2) {
        Matcher matcher = f8084s.matcher(str);
        int iEnd = 0;
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            Intrinsics.checkNotNull(strGroup, "null cannot be cast to non-null type kotlin.String");
            list.add(strGroup);
            if (matcher.start() > iEnd) {
                String strSubstring = str.substring(iEnd, matcher.start());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                sb2.append(Pattern.quote(strSubstring));
            }
            sb2.append("([^/]+?)");
            iEnd = matcher.end();
        }
        if (iEnd < str.length()) {
            String strSubstring2 = str.substring(iEnd);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
            sb2.append(Pattern.quote(strSubstring2));
        }
    }

    /* renamed from: h */
    public final int m10648h(Uri uri) {
        if (uri == null || this.f8085a == null) {
            return 0;
        }
        List<String> requestedPathSegments = uri.getPathSegments();
        List<String> uriPathSegments = Uri.parse(this.f8085a).getPathSegments();
        Intrinsics.checkNotNullExpressionValue(requestedPathSegments, "requestedPathSegments");
        Intrinsics.checkNotNullExpressionValue(uriPathSegments, "uriPathSegments");
        return CollectionsKt.intersect(requestedPathSegments, uriPathSegments).size();
    }

    public int hashCode() {
        String str = this.f8085a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f8086b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f8087c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    /* renamed from: i */
    public final String m10649i() {
        return this.f8086b;
    }

    /* renamed from: j */
    public final List m10650j() {
        List list = this.f8088d;
        Collection collectionValues = m10664x().values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((C2224d) it.next()).m10675b());
        }
        return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) list, (Iterable) arrayList), (Iterable) m10651k());
    }

    /* renamed from: k */
    public final List m10651k() {
        return (List) this.f8095k.getValue();
    }

    /* renamed from: l */
    public final Pair m10652l() {
        return (Pair) this.f8094j.getValue();
    }

    /* renamed from: m */
    public final Pattern m10653m() {
        return (Pattern) this.f8097m.getValue();
    }

    /* renamed from: n */
    public final String m10654n() {
        return (String) this.f8096l.getValue();
    }

    /* renamed from: o */
    public final Bundle m10655o(Uri deepLink, Map arguments) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Pattern patternM10663w = m10663w();
        Matcher matcher = patternM10663w != null ? patternM10663w.matcher(deepLink.toString()) : null;
        if (matcher == null || !matcher.matches()) {
            return null;
        }
        final Bundle bundle = new Bundle();
        if (!m10657q(matcher, bundle, arguments)) {
            return null;
        }
        if (m10639A() && !m10658r(deepLink, bundle, arguments)) {
            return null;
        }
        m10659s(deepLink.getFragment(), bundle, arguments);
        if (AbstractC2232e.m10752a(arguments, new Function1<String, Boolean>() { // from class: androidx.navigation.NavDeepLink$getMatchingArguments$missingRequiredArguments$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull String argName) {
                Intrinsics.checkNotNullParameter(argName, "argName");
                return Boolean.valueOf(!bundle.containsKey(argName));
            }
        }).isEmpty()) {
            return bundle;
        }
        return null;
    }

    /* renamed from: p */
    public final Bundle m10656p(Uri uri, Map arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Bundle bundle = new Bundle();
        if (uri != null) {
            Pattern patternM10663w = m10663w();
            Matcher matcher = patternM10663w != null ? patternM10663w.matcher(uri.toString()) : null;
            if (matcher != null && matcher.matches()) {
                m10657q(matcher, bundle, arguments);
                if (m10639A()) {
                    m10658r(uri, bundle, arguments);
                }
            }
        }
        return bundle;
    }

    /* renamed from: q */
    public final boolean m10657q(Matcher matcher, Bundle bundle, Map map) {
        List list = this.f8088d;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            String value = Uri.decode(matcher.group(i12));
            C2231d c2231d = (C2231d) map.get(str);
            try {
                Intrinsics.checkNotNullExpressionValue(value, "value");
                if (m10640B(bundle, str, value, c2231d)) {
                    return false;
                }
                arrayList.add(Unit.INSTANCE);
                i11 = i12;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: r */
    public final boolean m10658r(Uri uri, Bundle bundle, Map map) {
        String query;
        for (Map.Entry entry : m10664x().entrySet()) {
            String str = (String) entry.getKey();
            C2224d c2224d = (C2224d) entry.getValue();
            List<String> queryParameters = uri.getQueryParameters(str);
            if (this.f8093i && (query = uri.getQuery()) != null && !Intrinsics.areEqual(query, uri.toString())) {
                queryParameters = CollectionsKt.listOf(query);
            }
            if (!m10643E(queryParameters, c2224d, bundle, map)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: s */
    public final void m10659s(String str, Bundle bundle, Map map) {
        Pattern patternM10653m = m10653m();
        Matcher matcher = patternM10653m != null ? patternM10653m.matcher(String.valueOf(str)) : null;
        if (matcher != null && matcher.matches()) {
            List listM10651k = m10651k();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listM10651k, 10));
            int i11 = 0;
            for (Object obj : listM10651k) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String str2 = (String) obj;
                String value = Uri.decode(matcher.group(i12));
                C2231d c2231d = (C2231d) map.get(str2);
                try {
                    Intrinsics.checkNotNullExpressionValue(value, "value");
                    if (m10640B(bundle, str2, value, c2231d)) {
                        return;
                    }
                    arrayList.add(Unit.INSTANCE);
                    i11 = i12;
                } catch (IllegalArgumentException unused) {
                    return;
                }
            }
        }
    }

    /* renamed from: t */
    public final String m10660t() {
        return this.f8087c;
    }

    /* renamed from: u */
    public final int m10661u(String mimeType) {
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        if (this.f8087c == null) {
            return -1;
        }
        Pattern patternM10662v = m10662v();
        Intrinsics.checkNotNull(patternM10662v);
        if (patternM10662v.matcher(mimeType).matches()) {
            return new C2223c(this.f8087c).compareTo(new C2223c(mimeType));
        }
        return -1;
    }

    /* renamed from: v */
    public final Pattern m10662v() {
        return (Pattern) this.f8099o.getValue();
    }

    /* renamed from: w */
    public final Pattern m10663w() {
        return (Pattern) this.f8090f.getValue();
    }

    /* renamed from: x */
    public final Map m10664x() {
        return (Map) this.f8092h.getValue();
    }

    /* renamed from: y */
    public final String m10665y() {
        return this.f8085a;
    }

    /* renamed from: z */
    public final boolean m10666z() {
        return this.f8100p;
    }
}
