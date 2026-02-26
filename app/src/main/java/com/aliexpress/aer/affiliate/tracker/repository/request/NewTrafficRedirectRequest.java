package com.aliexpress.aer.affiliate.tracker.repository.request;

import androidx.annotation.Keep;
import com.aliexpress.aer.affiliate.tracker.repository.pojo.TrafficRedirectResponse;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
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
import ph.AbstractC20196j;

/* loaded from: classes4.dex */
public final class NewTrafficRedirectRequest extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f16817d;

    /* renamed from: e */
    public final Class f16818e;

    @Keep
    @Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m57991d2 = {"Lcom/aliexpress/aer/affiliate/tracker/repository/request/NewTrafficRedirectRequest$RequestBody;", "", "url", "", MtopJSBridge.MtopJSParam.REFERER, "srcApp", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getReferer", "getSrcApp", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "module-affiliate-tracker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class RequestBody {

        @Nullable
        private final String referer;

        @SerializedName("src_app")
        @Nullable
        private final String srcApp;

        @NotNull
        private final String url;

        public RequestBody(@NotNull String url, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.referer = str;
            this.srcApp = str2;
        }

        public static /* synthetic */ RequestBody copy$default(RequestBody requestBody, String str, String str2, String str3, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = requestBody.url;
            }
            if ((i11 & 2) != 0) {
                str2 = requestBody.referer;
            }
            if ((i11 & 4) != 0) {
                str3 = requestBody.srcApp;
            }
            return requestBody.copy(str, str2, str3);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final String getReferer() {
            return this.referer;
        }

        @Nullable
        /* renamed from: component3, reason: from getter */
        public final String getSrcApp() {
            return this.srcApp;
        }

        @NotNull
        public final RequestBody copy(@NotNull String url, @Nullable String referer, @Nullable String srcApp) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new RequestBody(url, referer, srcApp);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RequestBody)) {
                return false;
            }
            RequestBody requestBody = (RequestBody) other;
            return Intrinsics.areEqual(this.url, requestBody.url) && Intrinsics.areEqual(this.referer, requestBody.referer) && Intrinsics.areEqual(this.srcApp, requestBody.srcApp);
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

        public int hashCode() {
            int iHashCode = this.url.hashCode() * 31;
            String str = this.referer;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.srcApp;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RequestBody(url=" + this.url + ", referer=" + this.referer + ", srcApp=" + this.srcApp + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.affiliate.tracker.repository.request.NewTrafficRedirectRequest$a */
    public static final class C4622a implements Function1 {

        /* renamed from: com.aliexpress.aer.affiliate.tracker.repository.request.NewTrafficRedirectRequest$a$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "affiliate/tracking/v1/redirect";
            }
        }

        /* renamed from: a */
        public final void m19350a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.segment(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m19350a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public NewTrafficRedirectRequest(String url, String str, String str2) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f16817d = AbstractC20196j.m64681f(this, new RequestBody(url, str, str2));
        this.f16818e = TrafficRedirectResponse.class;
        m52098a(new C4622a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f16817d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f16818e;
    }
}
