package ru.aliexpress.buyer.core.p566ug.affiliate.model;

import androidx.annotation.Keep;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Options;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.google.gson.annotations.SerializedName;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import gh.AbstractC14850c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p555rh.C20819c;
import ph.AbstractC20196j;

/* loaded from: classes6.dex */
public final class TrafficRedirectRequest extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f61948d;

    /* renamed from: e */
    public final Class f61949e;

    @Keep
    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, m57991d2 = {"Lru/aliexpress/buyer/core/ug/affiliate/model/TrafficRedirectRequest$RequestBody;", "", "url", "", MtopJSBridge.MtopJSParam.REFERER, "srcApp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getReferer", "getSrcApp", "affiliate_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class RequestBody {

        @SerializedName(MtopJSBridge.MtopJSParam.REFERER)
        @Nullable
        private final String referer;

        @SerializedName("src_app")
        @Nullable
        private final String srcApp;

        @SerializedName("url")
        @NotNull
        private final String url;

        public RequestBody(@NotNull String url, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.referer = str;
            this.srcApp = str2;
        }

        @Nullable
        public final String getReferer() {
            return this.referer;
        }

        @Nullable
        public final String getSrcApp() {
            return this.srcApp;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }
    }

    /* renamed from: ru.aliexpress.buyer.core.ug.affiliate.model.TrafficRedirectRequest$a */
    public static final class C20891a implements Function1 {

        /* renamed from: ru.aliexpress.buyer.core.ug.affiliate.model.TrafficRedirectRequest$a$a */
        public static final class a implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ RequestBuilder f61950a;

            public a(RequestBuilder requestBuilder) {
                this.f61950a = requestBuilder;
            }

            /* renamed from: a */
            public final void m66865a(C20819c options) {
                Intrinsics.checkNotNullParameter(options, "$this$options");
                this.f61950a.getOptionsStorage().m66669b(Options.UNIQUE);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m66865a((C20819c) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: a */
        public final void m66864a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.options(new a(configure));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m66864a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: ru.aliexpress.buyer.core.ug.affiliate.model.TrafficRedirectRequest$b */
    public static final class C20892b implements Function1 {

        /* renamed from: ru.aliexpress.buyer.core.ug.affiliate.model.TrafficRedirectRequest$b$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "affiliate/tracking/v1/redirect";
            }
        }

        /* renamed from: a */
        public final void m66866a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.segment(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m66866a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public TrafficRedirectRequest(String url, String str, String str2) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f61948d = AbstractC20196j.m64681f(this, new RequestBody(url, str, str2));
        this.f61949e = TrafficRedirectResponse.class;
        m52098a(new C20892b());
        m52098a(new C20891a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f61948d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f61949e;
    }
}
