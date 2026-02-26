package com.p130vk.api.sdk.okhttp;

import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import com.aliexpress.aer.webview.data.pojo.AerWebViewHeaders;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.p130vk.api.sdk.AbstractC13350p;
import com.p130vk.api.sdk.C13331m;
import com.p130vk.api.sdk.VKApiConfig;
import com.p130vk.api.sdk.VKApiCredentials;
import com.p130vk.api.sdk.exceptions.IgnoredAccessTokenException;
import com.p130vk.api.sdk.exceptions.VKApiExecutionException;
import com.p130vk.api.sdk.exceptions.VKInternalServerErrorException;
import com.p130vk.api.sdk.exceptions.VKLargeEntityException;
import com.p130vk.api.sdk.internal.QueryStringGenerator;
import com.p130vk.api.sdk.utils.log.Logger;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.CloseableKt;
import kotlin.text.StringsKt;
import okhttp3.AbstractC19689b0;
import okhttp3.AbstractC19771z;
import okhttp3.C19687a0;
import okhttp3.C19692d;
import okhttp3.C19729s;
import okhttp3.C19767v;
import okhttp3.C19769x;
import okhttp3.C19770y;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class OkHttpExecutor {

    /* renamed from: h */
    public static final C13340a f39733h = new C13340a(null);

    /* renamed from: a */
    public final C13346d f39734a;

    /* renamed from: b */
    public final Context f39735b;

    /* renamed from: c */
    public final Object f39736c;

    /* renamed from: d */
    public final Lazy f39737d;

    /* renamed from: e */
    public volatile Lazy f39738e;

    /* renamed from: f */
    public final String f39739f;

    /* renamed from: g */
    public volatile String f39740g;

    /* renamed from: com.vk.api.sdk.okhttp.OkHttpExecutor$a */
    public static final class C13340a {
        public /* synthetic */ C13340a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final String m47640b(String str) {
            return "https://" + str + "/method";
        }

        public C13340a() {
        }
    }

    /* renamed from: com.vk.api.sdk.okhttp.OkHttpExecutor$b */
    /* loaded from: classes5.dex */
    public static final class C13341b {

        /* renamed from: a */
        public final JSONObject f39741a;

        /* renamed from: b */
        public final C19729s f39742b;

        /* renamed from: c */
        public final String f39743c;

        public C13341b(JSONObject jSONObject, C19729s headers, String str) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.f39741a = jSONObject;
            this.f39742b = headers;
            this.f39743c = str;
        }

        /* renamed from: a */
        public final String m47641a() {
            return this.f39743c;
        }

        /* renamed from: b */
        public final JSONObject m47642b() {
            return this.f39741a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C13341b)) {
                return false;
            }
            C13341b c13341b = (C13341b) obj;
            return Intrinsics.areEqual(this.f39741a, c13341b.f39741a) && Intrinsics.areEqual(this.f39742b, c13341b.f39742b) && Intrinsics.areEqual(this.f39743c, c13341b.f39743c);
        }

        public int hashCode() {
            JSONObject jSONObject = this.f39741a;
            int iHashCode = (((jSONObject == null ? 0 : jSONObject.hashCode()) * 31) + this.f39742b.hashCode()) * 31;
            String str = this.f39743c;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "ExecutorResponse(responseBodyJson=" + this.f39741a + ", headers=" + this.f39742b + ", executorRequestAccessToken=" + ((Object) this.f39743c) + ')';
        }
    }

    /* renamed from: com.vk.api.sdk.okhttp.OkHttpExecutor$c */
    /* loaded from: classes5.dex */
    public static final class C13342c implements AbstractC13350p.a {
        public C13342c() {
        }

        @Override // com.p130vk.api.sdk.AbstractC13350p.a
        /* renamed from: a */
        public C19769x.a mo47643a(C19769x.a builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            if (Logger.LogLevel.NONE != OkHttpExecutor.this.m47628j().m47650g().getLogLevel().getValue()) {
                OkHttpExecutor okHttpExecutor = OkHttpExecutor.this;
                builder.m63627a(okHttpExecutor.m47622d(okHttpExecutor.m47628j().m47649f(), OkHttpExecutor.this.m47628j().m47650g(), OkHttpExecutor.this.m47628j().m47651h()));
            }
            return builder;
        }
    }

    public OkHttpExecutor(C13346d config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.f39734a = config;
        this.f39735b = config.m47646c();
        this.f39736c = new Object();
        this.f39737d = LazyKt.lazy(new Function0<AbstractC13350p>() { // from class: com.vk.api.sdk.okhttp.OkHttpExecutor$okHttpProvider$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC13350p invoke() {
                if (Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                    throw new IllegalStateException("UI thread");
                }
                OkHttpExecutor okHttpExecutor = this.this$0;
                okHttpExecutor.m47637s(okHttpExecutor.m47628j().m47652i());
                return this.this$0.m47628j().m47652i();
            }
        });
        this.f39738e = VKApiCredentials.f39623c.m47493a(config.m47644a(), config.m47654k());
        this.f39739f = config.m47647d();
    }

    /* renamed from: b */
    public final void m47620b(String method, String str) throws IgnoredAccessTokenException {
        Intrinsics.checkNotNullParameter(method, "method");
        if (this.f39740g != null && str != null && Intrinsics.areEqual(str, this.f39740g)) {
            throw new IgnoredAccessTokenException(method);
        }
    }

    /* renamed from: c */
    public void m47621c(C13347e call) {
        Intrinsics.checkNotNullParameter(call, "call");
    }

    /* renamed from: d */
    public LoggingInterceptor m47622d(boolean z11, Logger logger, InterfaceC13345c loggingPrefixer) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(loggingPrefixer, "loggingPrefixer");
        return new LoggingInterceptor(z11, logger, loggingPrefixer);
    }

    /* renamed from: e */
    public C13341b m47623e(C13347e call) throws IgnoredAccessTokenException {
        Intrinsics.checkNotNullParameter(call, "call");
        String strM47626h = m47626h(call);
        m47620b(call.m47657c(), strM47626h);
        String strM47627i = m47627i(call);
        m47621c(call);
        AbstractC19771z abstractC19771zM63684b = AbstractC19771z.Companion.m63684b(m47638t(call, QueryStringGenerator.f39676a.m47541c(call.m47657c(), call.m47655a(), call.m47660f(), strM47626h, strM47627i, this.f39734a.m47645b())), C19767v.f58299g.m63553b("application/x-www-form-urlencoded; charset=utf-8"));
        String strM47658d = call.m47658d();
        if (strM47658d == null) {
            strM47658d = m47629k();
        }
        C19770y.a aVarM63669c = new C19770y.a().m63674h(abstractC19771zM63684b).m63678l(m47634p(strM47658d) + '/' + call.m47657c()).m63669c(C19692d.f57766n);
        call.m47659e();
        C19770y.a aVarM63676j = aVarM63669c.m63676j(Map.class, null);
        Object objM47656b = call.m47656b();
        if (objM47656b != null) {
            aVarM63676j.m63676j(objM47656b.getClass(), objM47656b);
        }
        C19770y c19770yM63668b = aVarM63676j.m63668b();
        String strM47625g = m47625g();
        C19687a0 c19687a0M47624f = m47624f(c19770yM63668b);
        return new C13341b(m47633o(c19687a0M47624f), c19687a0M47624f.m62868n(), strM47625g);
    }

    /* renamed from: f */
    public final C19687a0 m47624f(C19770y request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return FirebasePerfOkHttpClient.execute(m47631m().mo47680a().mo62955a(request));
    }

    /* renamed from: g */
    public final String m47625g() {
        return ((VKApiCredentials) this.f39738e.getValue()).m47491a();
    }

    /* renamed from: h */
    public String m47626h(C13347e call) {
        Intrinsics.checkNotNullParameter(call, "call");
        return m47625g();
    }

    /* renamed from: i */
    public String m47627i(C13347e call) {
        Intrinsics.checkNotNullParameter(call, "call");
        return m47632n();
    }

    /* renamed from: j */
    public final C13346d m47628j() {
        return this.f39734a;
    }

    /* renamed from: k */
    public final String m47629k() {
        return (String) this.f39734a.m47648e().invoke();
    }

    /* renamed from: l */
    public final String m47630l() {
        return this.f39740g;
    }

    /* renamed from: m */
    public final AbstractC13350p m47631m() {
        return (AbstractC13350p) this.f39737d.getValue();
    }

    /* renamed from: n */
    public final String m47632n() {
        return ((VKApiCredentials) this.f39738e.getValue()).m47492b();
    }

    /* renamed from: o */
    public final JSONObject m47633o(C19687a0 response) throws VKInternalServerErrorException, VKLargeEntityException {
        InputStream inputStreamM62891a;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.m62863g() == 413) {
            throw new VKLargeEntityException(response.m62869s());
        }
        int iM62863g = response.m62863g();
        if (500 > iM62863g || iM62863g >= 600) {
            AbstractC19689b0 abstractC19689b0M62859a = response.m62859a();
            if (abstractC19689b0M62859a == null || (inputStreamM62891a = abstractC19689b0M62859a.m62891a()) == null) {
                return null;
            }
            return m47628j().m47653j().m50869a(inputStreamM62891a, response.m62868n().m63262b(AerWebViewHeaders.HEADER_KEY_CONTENT_TYPE), response.m62857S().m63666l().m63294d());
        }
        int iM62863g2 = response.m62863g();
        AbstractC19689b0 abstractC19689b0M62859a2 = response.m62859a();
        String str = "null";
        if (abstractC19689b0M62859a2 != null) {
            try {
                String strM62895k = abstractC19689b0M62859a2.m62895k();
                CloseableKt.closeFinally(abstractC19689b0M62859a2, null);
                if (strM62895k != null) {
                    str = strM62895k;
                }
            } finally {
            }
        }
        throw new VKInternalServerErrorException(iM62863g2, str);
    }

    /* renamed from: p */
    public final String m47634p(String str) {
        return (this.f39739f.length() == 0 || Intrinsics.areEqual(this.f39739f, VKApiConfig.f39597z.m47490b())) ? f39733h.m47640b(str) : this.f39739f;
    }

    /* renamed from: q */
    public final void m47635q(String accessToken, String str) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        this.f39738e = VKApiCredentials.f39623c.m47493a(accessToken, str);
    }

    /* renamed from: r */
    public final void m47636r(Lazy credentialsProvider) {
        Intrinsics.checkNotNullParameter(credentialsProvider, "credentialsProvider");
        this.f39738e = credentialsProvider;
    }

    /* renamed from: s */
    public final void m47637s(AbstractC13350p abstractC13350p) {
        abstractC13350p.mo47681b(new C13342c());
    }

    /* renamed from: t */
    public final String m47638t(C13347e call, String paramsString) throws VKApiExecutionException {
        List<String> queryParameters;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(paramsString, "paramsString");
        if (StringsKt.startsWith$default(call.m47657c(), "execute.", false, 2, (Object) null)) {
            Uri uri = Uri.parse("https://" + C13331m.m47572a() + "/?" + paramsString);
            if (uri.getQueryParameters("method").contains("execute") && (queryParameters = uri.getQueryParameters("code")) != null && !queryParameters.isEmpty()) {
                throw new VKApiExecutionException(15, call.m47657c(), false, "Hey dude don't execute your hacky code ;)", null, null, null, null, 0, 496, null);
            }
        }
        return paramsString;
    }
}
