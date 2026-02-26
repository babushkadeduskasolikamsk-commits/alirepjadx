package ru.aliexpress.mixer.data;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes3.dex */
public final class MixerRequestMeta {

    /* renamed from: a */
    public String f61958a;

    /* renamed from: d */
    public Object f61961d;

    /* renamed from: e */
    public ErrorPolicy f61962e;

    /* renamed from: b */
    public String f61959b = "";

    /* renamed from: c */
    public Method f61960c = Method.GET;

    /* renamed from: f */
    public LoadingPolicy f61963f = LoadingPolicy.SHOW_ALWAYS;

    /* renamed from: g */
    public CachePolicy f61964g = CachePolicy.IGNORE_CACHE;

    /* renamed from: h */
    public final List f61965h = new ArrayList();

    /* renamed from: i */
    public final List f61966i = new ArrayList();

    /* renamed from: j */
    public final List f61967j = new ArrayList();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lru/aliexpress/mixer/data/MixerRequestMeta$CachePolicy;", "", "(Ljava/lang/String;I)V", "DEFAULT", "IGNORE_CACHE", "CACHE_OR_LOAD", "CACHE_OR_FAIL", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class CachePolicy {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CachePolicy[] $VALUES;
        public static final CachePolicy DEFAULT = new CachePolicy("DEFAULT", 0);
        public static final CachePolicy IGNORE_CACHE = new CachePolicy("IGNORE_CACHE", 1);
        public static final CachePolicy CACHE_OR_LOAD = new CachePolicy("CACHE_OR_LOAD", 2);
        public static final CachePolicy CACHE_OR_FAIL = new CachePolicy("CACHE_OR_FAIL", 3);

        private static final /* synthetic */ CachePolicy[] $values() {
            return new CachePolicy[]{DEFAULT, IGNORE_CACHE, CACHE_OR_LOAD, CACHE_OR_FAIL};
        }

        static {
            CachePolicy[] cachePolicyArr$values = $values();
            $VALUES = cachePolicyArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(cachePolicyArr$values);
        }

        private CachePolicy(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<CachePolicy> getEntries() {
            return $ENTRIES;
        }

        public static CachePolicy valueOf(String str) {
            return (CachePolicy) Enum.valueOf(CachePolicy.class, str);
        }

        public static CachePolicy[] values() {
            return (CachePolicy[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m57991d2 = {"Lru/aliexpress/mixer/data/MixerRequestMeta$ErrorPolicy;", "", "(Ljava/lang/String;I)V", "IGNORE", "IGNORE_CANCELLATION", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    /* loaded from: classes6.dex */
    public static final class ErrorPolicy {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ErrorPolicy[] $VALUES;
        public static final ErrorPolicy IGNORE = new ErrorPolicy("IGNORE", 0);
        public static final ErrorPolicy IGNORE_CANCELLATION = new ErrorPolicy("IGNORE_CANCELLATION", 1);

        private static final /* synthetic */ ErrorPolicy[] $values() {
            return new ErrorPolicy[]{IGNORE, IGNORE_CANCELLATION};
        }

        static {
            ErrorPolicy[] errorPolicyArr$values = $values();
            $VALUES = errorPolicyArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(errorPolicyArr$values);
        }

        private ErrorPolicy(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<ErrorPolicy> getEntries() {
            return $ENTRIES;
        }

        public static ErrorPolicy valueOf(String str) {
            return (ErrorPolicy) Enum.valueOf(ErrorPolicy.class, str);
        }

        public static ErrorPolicy[] values() {
            return (ErrorPolicy[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m57991d2 = {"Lru/aliexpress/mixer/data/MixerRequestMeta$LoadingPolicy;", "", "(Ljava/lang/String;I)V", "shouldShow", "", "hasContent", "SHOW_ALWAYS", "SHOW_IF_NO_CONTENT", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class LoadingPolicy {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ LoadingPolicy[] $VALUES;
        public static final LoadingPolicy SHOW_ALWAYS = new SHOW_ALWAYS("SHOW_ALWAYS", 0);
        public static final LoadingPolicy SHOW_IF_NO_CONTENT = new SHOW_IF_NO_CONTENT("SHOW_IF_NO_CONTENT", 1);

        @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m57991d2 = {"Lru/aliexpress/mixer/data/MixerRequestMeta$LoadingPolicy$SHOW_ALWAYS;", "Lru/aliexpress/mixer/data/MixerRequestMeta$LoadingPolicy;", "shouldShow", "", "hasContent", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
        public static final class SHOW_ALWAYS extends LoadingPolicy {
            public SHOW_ALWAYS(String str, int i11) {
                super(str, i11, null);
            }

            @Override // ru.aliexpress.mixer.data.MixerRequestMeta.LoadingPolicy
            public boolean shouldShow(boolean hasContent) {
                return true;
            }
        }

        @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m57991d2 = {"Lru/aliexpress/mixer/data/MixerRequestMeta$LoadingPolicy$SHOW_IF_NO_CONTENT;", "Lru/aliexpress/mixer/data/MixerRequestMeta$LoadingPolicy;", "shouldShow", "", "hasContent", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
        public static final class SHOW_IF_NO_CONTENT extends LoadingPolicy {
            public SHOW_IF_NO_CONTENT(String str, int i11) {
                super(str, i11, null);
            }

            @Override // ru.aliexpress.mixer.data.MixerRequestMeta.LoadingPolicy
            public boolean shouldShow(boolean hasContent) {
                return !hasContent;
            }
        }

        private static final /* synthetic */ LoadingPolicy[] $values() {
            return new LoadingPolicy[]{SHOW_ALWAYS, SHOW_IF_NO_CONTENT};
        }

        static {
            LoadingPolicy[] loadingPolicyArr$values = $values();
            $VALUES = loadingPolicyArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(loadingPolicyArr$values);
        }

        public /* synthetic */ LoadingPolicy(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i11);
        }

        @NotNull
        public static EnumEntries<LoadingPolicy> getEntries() {
            return $ENTRIES;
        }

        public static LoadingPolicy valueOf(String str) {
            return (LoadingPolicy) Enum.valueOf(LoadingPolicy.class, str);
        }

        public static LoadingPolicy[] values() {
            return (LoadingPolicy[]) $VALUES.clone();
        }

        public abstract boolean shouldShow(boolean hasContent);

        private LoadingPolicy(String str, int i11) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m57991d2 = {"Lru/aliexpress/mixer/data/MixerRequestMeta$Method;", "", "(Ljava/lang/String;I)V", "GET", "POST", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class Method {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Method[] $VALUES;
        public static final Method GET = new Method("GET", 0);
        public static final Method POST = new Method("POST", 1);

        private static final /* synthetic */ Method[] $values() {
            return new Method[]{GET, POST};
        }

        static {
            Method[] methodArr$values = $values();
            $VALUES = methodArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(methodArr$values);
        }

        private Method(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<Method> getEntries() {
            return $ENTRIES;
        }

        public static Method valueOf(String str) {
            return (Method) Enum.valueOf(Method.class, str);
        }

        public static Method[] values() {
            return (Method[]) $VALUES.clone();
        }
    }

    /* renamed from: ru.aliexpress.mixer.data.MixerRequestMeta$a */
    public static final class C20899a {

        /* renamed from: a */
        public final String f61968a;

        /* renamed from: b */
        public final String f61969b;

        public C20899a(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            this.f61968a = name;
            this.f61969b = value;
        }

        /* renamed from: a */
        public final String m66892a() {
            return this.f61968a;
        }

        /* renamed from: b */
        public final String m66893b() {
            return this.f61969b;
        }

        /* renamed from: c */
        public final String m66894c() {
            return this.f61968a;
        }

        /* renamed from: d */
        public final String m66895d() {
            return this.f61969b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C20899a)) {
                return false;
            }
            C20899a c20899a = (C20899a) obj;
            return Intrinsics.areEqual(this.f61968a, c20899a.f61968a) && Intrinsics.areEqual(this.f61969b, c20899a.f61969b);
        }

        public int hashCode() {
            return (this.f61968a.hashCode() * 31) + this.f61969b.hashCode();
        }

        public String toString() {
            return "Entry(name=" + this.f61968a + ", value=" + this.f61969b + ")";
        }
    }

    /* renamed from: a */
    public final void m66875a(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f61965h.add(new C20899a(name, value));
    }

    /* renamed from: b */
    public final void m66876b(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f61966i.add(new C20899a(name, value));
    }

    /* renamed from: c */
    public final List m66877c() {
        return this.f61965h;
    }

    /* renamed from: d */
    public final List m66878d() {
        return this.f61966i;
    }

    /* renamed from: e */
    public final String m66879e() {
        int i11;
        String strSubstring;
        String strSubstring2;
        String str = this.f61958a;
        if (str == null) {
            return null;
        }
        String str2 = "";
        String strSubstringAfter = StringsKt.substringAfter(str, WVUtils.URL_DATA_CHAR, "");
        String strSubstringBefore$default = StringsKt.substringBefore$default(str, WVUtils.URL_DATA_CHAR, (String) null, 2, (Object) null);
        int lastIndex = StringsKt.getLastIndex(strSubstringBefore$default);
        while (true) {
            i11 = 0;
            if (-1 >= lastIndex) {
                strSubstring = "";
                break;
            }
            if (strSubstringBefore$default.charAt(lastIndex) != '/') {
                strSubstring = strSubstringBefore$default.substring(0, lastIndex + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                break;
            }
            lastIndex--;
        }
        String strSubstringAfter2 = StringsKt.substringAfter(this.f61959b, WVUtils.URL_DATA_CHAR, "");
        StringBuilder sb2 = new StringBuilder();
        if (strSubstringAfter.length() > 0) {
            sb2.append(strSubstringAfter);
            if (strSubstringAfter2.length() > 0) {
                sb2.append("&");
            }
        }
        if (strSubstringAfter2.length() > 0) {
            sb2.append(strSubstringAfter2);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strSubstringBefore$default2 = StringsKt.substringBefore$default(this.f61959b, WVUtils.URL_DATA_CHAR, (String) null, 2, (Object) null);
        int length = strSubstringBefore$default2.length();
        while (true) {
            if (i11 >= length) {
                strSubstring2 = "";
                break;
            }
            if (strSubstringBefore$default2.charAt(i11) != '/') {
                strSubstring2 = strSubstringBefore$default2.substring(i11);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                break;
            }
            i11++;
        }
        if (string.length() > 0) {
            str2 = WVUtils.URL_DATA_CHAR + string;
        }
        return strSubstring + "/" + strSubstring2 + str2;
    }

    /* renamed from: f */
    public final String m66880f() {
        return this.f61958a;
    }

    /* renamed from: g */
    public final Object m66881g() {
        return this.f61961d;
    }

    /* renamed from: h */
    public final ErrorPolicy m66882h() {
        return this.f61962e;
    }

    /* renamed from: i */
    public final LoadingPolicy m66883i() {
        return this.f61963f;
    }

    /* renamed from: j */
    public final Method m66884j() {
        return this.f61960c;
    }

    /* renamed from: k */
    public final String m66885k() {
        return this.f61959b;
    }

    /* renamed from: l */
    public final void m66886l(String str) {
        this.f61958a = str;
    }

    /* renamed from: m */
    public final void m66887m(Object obj) {
        this.f61961d = obj;
    }

    /* renamed from: n */
    public final void m66888n(CachePolicy cachePolicy) {
        Intrinsics.checkNotNullParameter(cachePolicy, "<set-?>");
        this.f61964g = cachePolicy;
    }

    /* renamed from: o */
    public final void m66889o(ErrorPolicy errorPolicy) {
        this.f61962e = errorPolicy;
    }

    /* renamed from: p */
    public final void m66890p(Method method) {
        Intrinsics.checkNotNullParameter(method, "<set-?>");
        this.f61960c = method;
    }

    /* renamed from: q */
    public final void m66891q(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f61959b = str;
    }
}
