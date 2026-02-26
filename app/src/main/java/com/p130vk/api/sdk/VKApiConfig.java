package com.p130vk.api.sdk;

import android.content.Context;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import com.p130vk.api.sdk.AbstractC13350p;
import com.p130vk.api.sdk.okhttp.C13343a;
import com.p130vk.api.sdk.okhttp.InterfaceC13345c;
import com.p130vk.api.sdk.utils.InterfaceC13365b;
import com.p130vk.api.sdk.utils.log.Logger;
import f60.C14447a;
import f60.C14449c;
import f60.InterfaceC14448b;
import h60.C15051a;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;

/* loaded from: classes.dex */
public final class VKApiConfig {

    /* renamed from: z */
    public static final C13303a f39597z = new C13303a(null);

    /* renamed from: a */
    public final Context f39598a;

    /* renamed from: b */
    public final int f39599b;

    /* renamed from: c */
    public final InterfaceC13329k f39600c;

    /* renamed from: d */
    public final Lazy f39601d;

    /* renamed from: e */
    public final String f39602e;

    /* renamed from: f */
    public final AbstractC13350p f39603f;

    /* renamed from: g */
    public final Logger f39604g;

    /* renamed from: h */
    public final InterfaceC13345c f39605h;

    /* renamed from: i */
    public final Lazy f39606i;

    /* renamed from: j */
    public final Lazy f39607j;

    /* renamed from: k */
    public final String f39608k;

    /* renamed from: l */
    public final boolean f39609l;

    /* renamed from: m */
    public final Lazy f39610m;

    /* renamed from: n */
    public final int f39611n;

    /* renamed from: o */
    public final Function0 f39612o;

    /* renamed from: p */
    public final Function0 f39613p;

    /* renamed from: q */
    public final InterfaceC13332n f39614q;

    /* renamed from: r */
    public final Function0 f39615r;

    /* renamed from: s */
    public final long f39616s;

    /* renamed from: t */
    public final InterfaceC13365b f39617t;

    /* renamed from: u */
    public final Lazy f39618u;

    /* renamed from: v */
    public final Lazy f39619v;

    /* renamed from: w */
    public final Lazy f39620w;

    /* renamed from: x */
    public final List f39621x;

    /* renamed from: y */
    public final Lazy f39622y;

    /* renamed from: com.vk.api.sdk.VKApiConfig$a */
    public static final class C13303a {
        public /* synthetic */ C13303a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final String m47489a() {
            return Intrinsics.stringPlus("api.", C13331m.m47572a());
        }

        /* renamed from: b */
        public final String m47490b() {
            return "https://" + C13331m.m47572a() + "/method";
        }

        public C13303a() {
        }
    }

    public VKApiConfig(Context context, int i11, InterfaceC13329k interfaceC13329k, InterfaceC13322g interfaceC13322g, Lazy deviceId, String version, AbstractC13350p okHttpProvider, Logger logger, InterfaceC13345c loggingPrefixer, Lazy accessToken, Lazy secret, String clientSecret, boolean z11, Lazy debugCycleCalls, int i12, Function0 apiHostProvider, Function0 langProvider, InterfaceC13332n keyValueStorage, Function0 customApiEndpoint, long j11, InterfaceC13365b apiMethodPriorityBackoff, Lazy externalDeviceId, Lazy anonymousTokenProvider, Lazy lazy, List customJsonResponseTypeConverters) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(okHttpProvider, "okHttpProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(loggingPrefixer, "loggingPrefixer");
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(secret, "secret");
        Intrinsics.checkNotNullParameter(clientSecret, "clientSecret");
        Intrinsics.checkNotNullParameter(debugCycleCalls, "debugCycleCalls");
        Intrinsics.checkNotNullParameter(apiHostProvider, "apiHostProvider");
        Intrinsics.checkNotNullParameter(langProvider, "langProvider");
        Intrinsics.checkNotNullParameter(keyValueStorage, "keyValueStorage");
        Intrinsics.checkNotNullParameter(customApiEndpoint, "customApiEndpoint");
        Intrinsics.checkNotNullParameter(apiMethodPriorityBackoff, "apiMethodPriorityBackoff");
        Intrinsics.checkNotNullParameter(externalDeviceId, "externalDeviceId");
        Intrinsics.checkNotNullParameter(anonymousTokenProvider, "anonymousTokenProvider");
        Intrinsics.checkNotNullParameter(customJsonResponseTypeConverters, "customJsonResponseTypeConverters");
        this.f39598a = context;
        this.f39599b = i11;
        this.f39600c = interfaceC13329k;
        this.f39601d = deviceId;
        this.f39602e = version;
        this.f39603f = okHttpProvider;
        this.f39604g = logger;
        this.f39605h = loggingPrefixer;
        this.f39606i = accessToken;
        this.f39607j = secret;
        this.f39608k = clientSecret;
        this.f39609l = z11;
        this.f39610m = debugCycleCalls;
        this.f39611n = i12;
        this.f39612o = apiHostProvider;
        this.f39613p = langProvider;
        this.f39614q = keyValueStorage;
        this.f39615r = customApiEndpoint;
        this.f39616s = j11;
        this.f39617t = apiMethodPriorityBackoff;
        this.f39618u = externalDeviceId;
        this.f39619v = anonymousTokenProvider;
        this.f39620w = lazy;
        this.f39621x = customJsonResponseTypeConverters;
        this.f39622y = LazyKt.lazy(new Function0<C14449c>() { // from class: com.vk.api.sdk.VKApiConfig$responseBodyJsonConverter$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C14449c invoke() {
                SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                Object[] array = this.this$0.m47474g().toArray(new InterfaceC14448b[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
                spreadBuilder.addSpread(array);
                spreadBuilder.add(new C14447a());
                return new C14449c(CollectionsKt.listOf(spreadBuilder.toArray(new InterfaceC14448b[spreadBuilder.size()])));
            }
        });
    }

    /* renamed from: a */
    public final Lazy m47468a() {
        return this.f39606i;
    }

    /* renamed from: b */
    public final Function0 m47469b() {
        return this.f39612o;
    }

    /* renamed from: c */
    public final InterfaceC13365b m47470c() {
        return this.f39617t;
    }

    /* renamed from: d */
    public final int m47471d() {
        return this.f39599b;
    }

    /* renamed from: e */
    public final Context m47472e() {
        return this.f39598a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VKApiConfig)) {
            return false;
        }
        VKApiConfig vKApiConfig = (VKApiConfig) obj;
        return Intrinsics.areEqual(this.f39598a, vKApiConfig.f39598a) && this.f39599b == vKApiConfig.f39599b && Intrinsics.areEqual(this.f39600c, vKApiConfig.f39600c) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.f39601d, vKApiConfig.f39601d) && Intrinsics.areEqual(this.f39602e, vKApiConfig.f39602e) && Intrinsics.areEqual(this.f39603f, vKApiConfig.f39603f) && Intrinsics.areEqual(this.f39604g, vKApiConfig.f39604g) && Intrinsics.areEqual(this.f39605h, vKApiConfig.f39605h) && Intrinsics.areEqual(this.f39606i, vKApiConfig.f39606i) && Intrinsics.areEqual(this.f39607j, vKApiConfig.f39607j) && Intrinsics.areEqual(this.f39608k, vKApiConfig.f39608k) && this.f39609l == vKApiConfig.f39609l && Intrinsics.areEqual(this.f39610m, vKApiConfig.f39610m) && this.f39611n == vKApiConfig.f39611n && Intrinsics.areEqual(this.f39612o, vKApiConfig.f39612o) && Intrinsics.areEqual(this.f39613p, vKApiConfig.f39613p) && Intrinsics.areEqual(this.f39614q, vKApiConfig.f39614q) && Intrinsics.areEqual(this.f39615r, vKApiConfig.f39615r) && this.f39616s == vKApiConfig.f39616s && Intrinsics.areEqual(this.f39617t, vKApiConfig.f39617t) && Intrinsics.areEqual(this.f39618u, vKApiConfig.f39618u) && Intrinsics.areEqual(this.f39619v, vKApiConfig.f39619v) && Intrinsics.areEqual(this.f39620w, vKApiConfig.f39620w) && Intrinsics.areEqual(this.f39621x, vKApiConfig.f39621x);
    }

    /* renamed from: f */
    public final Function0 m47473f() {
        return this.f39615r;
    }

    /* renamed from: g */
    public final List m47474g() {
        return this.f39621x;
    }

    /* renamed from: h */
    public final Lazy m47475h() {
        return this.f39601d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((this.f39598a.hashCode() * 31) + this.f39599b) * 31;
        InterfaceC13329k interfaceC13329k = this.f39600c;
        int iHashCode2 = (((((((((((((((((iHashCode + (interfaceC13329k == null ? 0 : interfaceC13329k.hashCode())) * 961) + this.f39601d.hashCode()) * 31) + this.f39602e.hashCode()) * 31) + this.f39603f.hashCode()) * 31) + this.f39604g.hashCode()) * 31) + this.f39605h.hashCode()) * 31) + this.f39606i.hashCode()) * 31) + this.f39607j.hashCode()) * 31) + this.f39608k.hashCode()) * 31;
        boolean z11 = this.f39609l;
        int i11 = z11;
        if (z11 != 0) {
            i11 = 1;
        }
        int iHashCode3 = (((((((((((((((((((((iHashCode2 + i11) * 31) + this.f39610m.hashCode()) * 31) + this.f39611n) * 31) + this.f39612o.hashCode()) * 31) + this.f39613p.hashCode()) * 31) + this.f39614q.hashCode()) * 31) + this.f39615r.hashCode()) * 31) + AbstractC0051k.m126a(this.f39616s)) * 31) + this.f39617t.hashCode()) * 31) + this.f39618u.hashCode()) * 31) + this.f39619v.hashCode()) * 31;
        Lazy lazy = this.f39620w;
        return ((iHashCode3 + (lazy != null ? lazy.hashCode() : 0)) * 31) + this.f39621x.hashCode();
    }

    /* renamed from: i */
    public final Lazy m47476i() {
        return this.f39618u;
    }

    /* renamed from: j */
    public final InterfaceC13332n m47477j() {
        return this.f39614q;
    }

    /* renamed from: k */
    public final String m47478k() {
        return (String) this.f39613p.invoke();
    }

    /* renamed from: l */
    public final boolean m47479l() {
        return this.f39609l;
    }

    /* renamed from: m */
    public final Logger m47480m() {
        return this.f39604g;
    }

    /* renamed from: n */
    public final InterfaceC13345c m47481n() {
        return this.f39605h;
    }

    /* renamed from: o */
    public final AbstractC13350p m47482o() {
        return this.f39603f;
    }

    /* renamed from: p */
    public final long m47483p() {
        return this.f39616s;
    }

    /* renamed from: q */
    public final C14449c m47484q() {
        return (C14449c) this.f39622y.getValue();
    }

    /* renamed from: r */
    public final Lazy m47485r() {
        return this.f39620w;
    }

    /* renamed from: s */
    public final Lazy m47486s() {
        return this.f39607j;
    }

    /* renamed from: t */
    public final InterfaceC13329k m47487t() {
        return this.f39600c;
    }

    public String toString() {
        return "VKApiConfig(context=" + this.f39598a + ", appId=" + this.f39599b + ", validationHandler=" + this.f39600c + ", apiCallListener=" + ((Object) null) + ", deviceId=" + this.f39601d + ", version=" + this.f39602e + ", okHttpProvider=" + this.f39603f + ", logger=" + this.f39604g + ", loggingPrefixer=" + this.f39605h + ", accessToken=" + this.f39606i + ", secret=" + this.f39607j + ", clientSecret=" + this.f39608k + ", logFilterCredentials=" + this.f39609l + ", debugCycleCalls=" + this.f39610m + ", callsPerSecondLimit=" + this.f39611n + ", apiHostProvider=" + this.f39612o + ", langProvider=" + this.f39613p + ", keyValueStorage=" + this.f39614q + ", customApiEndpoint=" + this.f39615r + ", rateLimitBackoffTimeoutMs=" + this.f39616s + ", apiMethodPriorityBackoff=" + this.f39617t + ", externalDeviceId=" + this.f39618u + ", anonymousTokenProvider=" + this.f39619v + ", responseValidator=" + this.f39620w + ", customJsonResponseTypeConverters=" + this.f39621x + ')';
    }

    /* renamed from: u */
    public final String m47488u() {
        return this.f39602e;
    }

    public /* synthetic */ VKApiConfig(Context context, int i11, InterfaceC13329k interfaceC13329k, InterfaceC13322g interfaceC13322g, Lazy lazy, String str, AbstractC13350p abstractC13350p, Logger logger, InterfaceC13345c interfaceC13345c, Lazy lazy2, Lazy lazy3, String str2, boolean z11, Lazy lazy4, int i12, Function0 function0, Function0 function02, InterfaceC13332n interfaceC13332n, Function0 function03, long j11, InterfaceC13365b interfaceC13365b, Lazy lazy5, Lazy lazy6, Lazy lazy7, List list, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        int i14;
        InterfaceC13329k interfaceC13329k2;
        Context context2;
        InterfaceC13332n c13351q;
        InterfaceC13332n interfaceC13332n2;
        Function0 function04;
        long millis;
        int i15 = (i13 & 2) != 0 ? 0 : i11;
        InterfaceC13329k interfaceC13329k3 = (i13 & 4) != 0 ? null : interfaceC13329k;
        InterfaceC13322g interfaceC13322g2 = (i13 & 8) != 0 ? null : interfaceC13322g;
        Lazy lazy8 = (i13 & 16) != 0 ? LazyKt.lazy(new Function0<String>() { // from class: com.vk.api.sdk.VKApiConfig.1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "";
            }
        }) : lazy;
        String str3 = (i13 & 32) != 0 ? "5.131" : str;
        AbstractC13350p bVar = (i13 & 64) != 0 ? new AbstractC13350p.b() : abstractC13350p;
        Logger c15051a = (i13 & 128) != 0 ? new C15051a(LazyKt.lazy(new Function0<Logger.LogLevel>() { // from class: com.vk.api.sdk.VKApiConfig.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Logger.LogLevel invoke() {
                return Logger.LogLevel.NONE;
            }
        }), "VKSdkApi") : logger;
        InterfaceC13345c c13343a = (i13 & 256) != 0 ? new C13343a() : interfaceC13345c;
        Lazy lazy9 = (i13 & 512) != 0 ? LazyKt.lazy(new Function0<String>() { // from class: com.vk.api.sdk.VKApiConfig.3
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "";
            }
        }) : lazy2;
        Lazy lazy10 = (i13 & 1024) != 0 ? LazyKt.lazy(new Function0() { // from class: com.vk.api.sdk.VKApiConfig.4
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final Void invoke() {
                return null;
            }
        }) : lazy3;
        String str4 = (i13 & 2048) != 0 ? "" : str2;
        boolean z12 = (i13 & 4096) != 0 ? true : z11;
        Lazy lazy11 = (i13 & 8192) != 0 ? LazyKt.lazy(new Function0<Boolean>() { // from class: com.vk.api.sdk.VKApiConfig.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.FALSE;
            }
        }) : lazy4;
        int i16 = (i13 & 16384) != 0 ? 3 : i12;
        Function0 function05 = (i13 & 32768) != 0 ? new Function0<String>() { // from class: com.vk.api.sdk.VKApiConfig.6
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return VKApiConfig.f39597z.m47489a();
            }
        } : function0;
        Function0 function06 = (i13 & 65536) != 0 ? new Function0<String>() { // from class: com.vk.api.sdk.VKApiConfig.7
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "en";
            }
        } : function02;
        if ((i13 & 131072) != 0) {
            i14 = i15;
            interfaceC13329k2 = interfaceC13329k3;
            context2 = context;
            c13351q = new C13351q(context2, null, 2, null);
        } else {
            i14 = i15;
            interfaceC13329k2 = interfaceC13329k3;
            context2 = context;
            c13351q = interfaceC13332n;
        }
        Function0 function07 = (i13 & 262144) != 0 ? new Function0<String>() { // from class: com.vk.api.sdk.VKApiConfig.8
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return VKApiConfig.f39597z.m47490b();
            }
        } : function03;
        if ((i13 & 524288) != 0) {
            interfaceC13332n2 = c13351q;
            function04 = function07;
            millis = TimeUnit.HOURS.toMillis(1L);
        } else {
            interfaceC13332n2 = c13351q;
            function04 = function07;
            millis = j11;
        }
        this(context2, i14, interfaceC13329k2, interfaceC13322g2, lazy8, str3, bVar, c15051a, c13343a, lazy9, lazy10, str4, z12, lazy11, i16, function05, function06, interfaceC13332n2, function04, millis, (i13 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? InterfaceC13365b.f39805a.m47780a() : interfaceC13365b, (i13 & UCCore.VERIFY_POLICY_WITH_SHA1) != 0 ? LazyKt.lazy(new Function0() { // from class: com.vk.api.sdk.VKApiConfig.9
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final Void invoke() {
                return null;
            }
        }) : lazy5, (i13 & UCCore.VERIFY_POLICY_WITH_SHA256) != 0 ? LazyKt.lazy(new Function0() { // from class: com.vk.api.sdk.VKApiConfig.10
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final Void invoke() {
                return null;
            }
        }) : lazy6, (i13 & 8388608) != 0 ? null : lazy7, (i13 & UCExtension.EXTEND_INPUT_TYPE_DIGIT) != 0 ? CollectionsKt.emptyList() : list);
    }
}
