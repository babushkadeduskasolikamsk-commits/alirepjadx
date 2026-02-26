package com.p130vk.api.sdk.okhttp;

import android.support.v4.media.AbstractC0272a;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.p130vk.api.sdk.utils.AbstractC13369f;
import com.p130vk.api.sdk.utils.InterfaceC13367d;
import com.p130vk.api.sdk.utils.log.Logger;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.Typography;
import okhttp3.AbstractC19771z;
import okhttp3.C19687a0;
import okhttp3.C19770y;
import okhttp3.InterfaceC19766u;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes5.dex */
public final class LoggingInterceptor implements InterfaceC19766u {

    /* renamed from: r */
    public static final Map f39716r;

    /* renamed from: a */
    public final boolean f39717a;

    /* renamed from: b */
    public final Collection f39718b;

    /* renamed from: c */
    public final Logger f39719c;

    /* renamed from: d */
    public final InterfaceC13345c f39720d;

    /* renamed from: e */
    public final Lazy f39721e;

    /* renamed from: f */
    public final Lazy f39722f;

    /* renamed from: g */
    public final Lazy f39723g;

    /* renamed from: h */
    public final Lazy f39724h;

    /* renamed from: i */
    public final Lazy f39725i;

    /* renamed from: j */
    public final Lazy f39726j;

    /* renamed from: k */
    public final Lazy f39727k;

    /* renamed from: l */
    public final Lazy f39728l;

    /* renamed from: m */
    public final Lazy f39729m;

    /* renamed from: n */
    public ThreadLocal f39730n;

    /* renamed from: o */
    public final InterfaceC13367d f39731o;

    /* renamed from: q */
    public static final /* synthetic */ KProperty[] f39715q = {Reflection.property1(new PropertyReference1Impl(LoggingInterceptor.class, "delegate", "getDelegate()Lokhttp3/logging/HttpLoggingInterceptor;", 0))};

    /* renamed from: p */
    public static final C13334a f39714p = new C13334a(null);

    /* renamed from: com.vk.api.sdk.okhttp.LoggingInterceptor$a */
    public static final class C13334a {
        public /* synthetic */ C13334a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C13334a() {
        }
    }

    static {
        Logger.LogLevel logLevel = Logger.LogLevel.NONE;
        Integer numValueOf = Integer.valueOf(logLevel.getLevel());
        HttpLoggingInterceptor.Level level = HttpLoggingInterceptor.Level.NONE;
        f39716r = MapsKt.mapOf(TuplesKt.m57998to(numValueOf, level), TuplesKt.m57998to(Integer.valueOf(Logger.LogLevel.ERROR.getLevel()), level), TuplesKt.m57998to(Integer.valueOf(Logger.LogLevel.WARNING.getLevel()), HttpLoggingInterceptor.Level.BASIC), TuplesKt.m57998to(Integer.valueOf(Logger.LogLevel.DEBUG.getLevel()), HttpLoggingInterceptor.Level.HEADERS), TuplesKt.m57998to(Integer.valueOf(Logger.LogLevel.VERBOSE.getLevel()), HttpLoggingInterceptor.Level.BODY), TuplesKt.m57998to(Integer.valueOf(logLevel.getLevel()), level));
    }

    public LoggingInterceptor(boolean z11, Collection keysToFilter, Logger logger, InterfaceC13345c loggingPrefixer) {
        Intrinsics.checkNotNullParameter(keysToFilter, "keysToFilter");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(loggingPrefixer, "loggingPrefixer");
        this.f39717a = z11;
        this.f39718b = keysToFilter;
        this.f39719c = logger;
        this.f39720d = loggingPrefixer;
        this.f39721e = LazyKt.lazy(new Function0<Regex>() { // from class: com.vk.api.sdk.okhttp.LoggingInterceptor$sensitiveKeysRequestRegex$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Regex invoke() {
                StringBuilder sb2 = new StringBuilder();
                LoggingInterceptor loggingInterceptor = this.this$0;
                sb2.append("(");
                sb2.append(CollectionsKt.joinToString$default(loggingInterceptor.f39718b, "|", null, null, 0, null, null, 62, null));
                sb2.append(")=[a-z0-9]+");
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply {\n…]+\")\n        }.toString()");
                return new Regex(string, RegexOption.IGNORE_CASE);
            }
        });
        this.f39722f = LazyKt.lazy(new Function0<Function1<? super MatchResult, ? extends String>>() { // from class: com.vk.api.sdk.okhttp.LoggingInterceptor$sensitiveKeyRequestTransformer$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Function1<? super MatchResult, ? extends String> invoke() {
                return new Function1<MatchResult, String>() { // from class: com.vk.api.sdk.okhttp.LoggingInterceptor$sensitiveKeyRequestTransformer$2.1
                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull MatchResult match) {
                        Intrinsics.checkNotNullParameter(match, "match");
                        return Intrinsics.stringPlus(match.getGroupValues().get(1), "=<HIDE>");
                    }
                };
            }
        });
        this.f39723g = LazyKt.lazy(new Function0<Regex>() { // from class: com.vk.api.sdk.okhttp.LoggingInterceptor$sensitiveKeysResponseRegex$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Regex invoke() {
                StringBuilder sb2 = new StringBuilder();
                LoggingInterceptor loggingInterceptor = this.this$0;
                sb2.append("\"(");
                sb2.append(CollectionsKt.joinToString$default(loggingInterceptor.f39718b, "|", null, null, 0, null, null, 62, null));
                sb2.append(")\":\"[a-z0-9]+\"");
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply {\n…\\\"\")\n        }.toString()");
                return new Regex(string, RegexOption.IGNORE_CASE);
            }
        });
        this.f39724h = LazyKt.lazy(new Function0<Function1<? super MatchResult, ? extends String>>() { // from class: com.vk.api.sdk.okhttp.LoggingInterceptor$sensitiveKeysResponseTransformer$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Function1<? super MatchResult, ? extends String> invoke() {
                return new Function1<MatchResult, String>() { // from class: com.vk.api.sdk.okhttp.LoggingInterceptor$sensitiveKeysResponseTransformer$2.1
                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull MatchResult match) {
                        Intrinsics.checkNotNullParameter(match, "match");
                        return Typography.quote + match.getGroupValues().get(1) + "\":<HIDE>";
                    }
                };
            }
        });
        this.f39725i = LazyKt.lazy(new Function0<Regex>() { // from class: com.vk.api.sdk.okhttp.LoggingInterceptor$kvKeysExtractorPattern$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Regex invoke() {
                return new Regex("\\{\"key\":\"([a-z0-9]+)\",\"value\":\"[^\"]*\"", RegexOption.IGNORE_CASE);
            }
        });
        this.f39726j = LazyKt.lazy(new Function0<Regex>() { // from class: com.vk.api.sdk.okhttp.LoggingInterceptor$kvKeysRestorePattern$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Regex invoke() {
                return new Regex("(\\{\"key\":)<HIDE>(,\"value\":\"[^\"]*\")", RegexOption.IGNORE_CASE);
            }
        });
        this.f39727k = LazyKt.lazy(new Function0<Function2<? super MatchResult, ? super String, ? extends String>>() { // from class: com.vk.api.sdk.okhttp.LoggingInterceptor$restoreKVKeysTransformer$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Function2<? super MatchResult, ? super String, ? extends String> invoke() {
                return new Function2<MatchResult, String, String>() { // from class: com.vk.api.sdk.okhttp.LoggingInterceptor$restoreKVKeysTransformer$2.1
                    @Override // kotlin.jvm.functions.Function2
                    @NotNull
                    public final String invoke(@NotNull MatchResult match, @NotNull String key) {
                        Intrinsics.checkNotNullParameter(match, "match");
                        Intrinsics.checkNotNullParameter(key, "key");
                        return match.getGroupValues().get(1) + Typography.quote + key + Typography.quote + match.getGroupValues().get(2);
                    }
                };
            }
        });
        this.f39728l = LazyKt.lazy(new Function0<Regex>() { // from class: com.vk.api.sdk.okhttp.LoggingInterceptor$sensitiveKeyValuesResponseRegex$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Regex invoke() {
                StringBuilder sb2 = new StringBuilder();
                LoggingInterceptor loggingInterceptor = this.this$0;
                sb2.append("\\{\"key\":\"(");
                sb2.append(CollectionsKt.joinToString$default(loggingInterceptor.f39718b, "|", null, null, 0, null, null, 62, null));
                sb2.append(")\",\"value\":\"[a-z0-9]+\"");
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply {\n…\\\"\")\n        }.toString()");
                return new Regex(string, RegexOption.IGNORE_CASE);
            }
        });
        this.f39729m = LazyKt.lazy(new Function0<Function1<? super MatchResult, ? extends String>>() { // from class: com.vk.api.sdk.okhttp.LoggingInterceptor$sensitiveKeyValuesResponseTransformer$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Function1<? super MatchResult, ? extends String> invoke() {
                return new Function1<MatchResult, String>() { // from class: com.vk.api.sdk.okhttp.LoggingInterceptor$sensitiveKeyValuesResponseTransformer$2.1
                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final String invoke(@NotNull MatchResult match) {
                        Intrinsics.checkNotNullParameter(match, "match");
                        return Typography.quote + match.getGroupValues().get(1) + ":<HIDE>\"}";
                    }
                };
            }
        });
        this.f39730n = new ThreadLocal();
        this.f39731o = AbstractC13369f.m47791a(new Function0<HttpLoggingInterceptor>() { // from class: com.vk.api.sdk.okhttp.LoggingInterceptor$delegate$2

            /* renamed from: com.vk.api.sdk.okhttp.LoggingInterceptor$delegate$2$a */
            public static final class C13335a implements HttpLoggingInterceptor.InterfaceC19722a {

                /* renamed from: a */
                public final /* synthetic */ LoggingInterceptor f39732a;

                public C13335a(LoggingInterceptor loggingInterceptor) {
                    this.f39732a = loggingInterceptor;
                }

                /* renamed from: a */
                public final String m47618a(String str) {
                    return this.f39732a.m47617q(str);
                }

                @Override // okhttp3.logging.HttpLoggingInterceptor.InterfaceC19722a
                public void log(String message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    String str = (String) this.f39732a.f39730n.get();
                    if (str != null) {
                        String str2 = str + ' ' + message;
                        if (str2 != null) {
                            message = str2;
                        }
                    }
                    if (this.f39732a.f39717a) {
                        message = m47618a(message);
                    }
                    Logger.C13374a.m47796a(this.f39732a.f39719c, (Logger.LogLevel) this.f39732a.f39719c.getLogLevel().getValue(), message, null, 4, null);
                }
            }

            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final HttpLoggingInterceptor invoke() {
                return new HttpLoggingInterceptor(new C13335a(this.this$0));
            }
        });
    }

    /* renamed from: g */
    public final HttpLoggingInterceptor m47607g() {
        return (HttpLoggingInterceptor) this.f39731o.getValue(this, f39715q[0]);
    }

    /* renamed from: h */
    public final Regex m47608h() {
        return (Regex) this.f39725i.getValue();
    }

    /* renamed from: i */
    public final Regex m47609i() {
        return (Regex) this.f39726j.getValue();
    }

    @Override // okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        C19770y c19770yMo57731b = chain.mo57731b();
        AbstractC19771z abstractC19771zM63655a = c19770yMo57731b.m63655a();
        long jContentLength = abstractC19771zM63655a == null ? 0L : abstractC19771zM63655a.contentLength();
        AbstractC0272a.m854a(c19770yMo57731b.m63665k(AbstractC13344b.class));
        Logger.LogLevel logLevel = (Logger.LogLevel) this.f39719c.getLogLevel().getValue();
        HttpLoggingInterceptor httpLoggingInterceptorM47607g = m47607g();
        HttpLoggingInterceptor.Level level = (jContentLength > 4096 || jContentLength <= 0) ? (HttpLoggingInterceptor.Level) f39716r.get(Integer.valueOf(Math.min(Logger.LogLevel.WARNING.getLevel(), logLevel.getLevel()))) : (HttpLoggingInterceptor.Level) f39716r.get(Integer.valueOf(logLevel.getLevel()));
        Intrinsics.checkNotNull(level);
        httpLoggingInterceptorM47607g.m63214b(level);
        this.f39730n.set(this.f39720d.getPrefix());
        return m47607g().intercept(chain);
    }

    /* renamed from: j */
    public final Function2 m47610j() {
        return (Function2) this.f39727k.getValue();
    }

    /* renamed from: k */
    public final Function1 m47611k() {
        return (Function1) this.f39722f.getValue();
    }

    /* renamed from: l */
    public final Regex m47612l() {
        return (Regex) this.f39728l.getValue();
    }

    /* renamed from: m */
    public final Function1 m47613m() {
        return (Function1) this.f39729m.getValue();
    }

    /* renamed from: n */
    public final Regex m47614n() {
        return (Regex) this.f39721e.getValue();
    }

    /* renamed from: o */
    public final Regex m47615o() {
        return (Regex) this.f39723g.getValue();
    }

    /* renamed from: p */
    public final Function1 m47616p() {
        return (Function1) this.f39724h.getValue();
    }

    /* renamed from: q */
    public final String m47617q(String str) {
        final Iterator it = SequencesKt.map(Regex.findAll$default(m47608h(), str, 0, 2, null), new Function1<MatchResult, String>() { // from class: com.vk.api.sdk.okhttp.LoggingInterceptor$removeSensitiveKeys$hiddenKVKeys$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final String invoke(@NotNull MatchResult it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                String lowerCase = it2.getGroupValues().get(1).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                return lowerCase;
            }
        }).iterator();
        return m47612l().replace(m47609i().replace(m47615o().replace(m47614n().replace(str, m47611k()), m47616p()), new Function1<MatchResult, CharSequence>() { // from class: com.vk.api.sdk.okhttp.LoggingInterceptor$removeSensitiveKeys$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final CharSequence invoke(@NotNull MatchResult matchResult) {
                Intrinsics.checkNotNullParameter(matchResult, "matchResult");
                return (CharSequence) this.this$0.m47610j().invoke(matchResult, it.next());
            }
        }), m47613m());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoggingInterceptor(boolean z11, Logger logger, InterfaceC13345c loggingPrefixer) {
        this(z11, CollectionsKt.listOf((Object[]) new String[]{InsAccessToken.ACCESS_TOKEN, ExperimentGroupDO.COLUMN_KEY, "client_secret"}), logger, loggingPrefixer);
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(loggingPrefixer, "loggingPrefixer");
    }
}
