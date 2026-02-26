package com.aliexpress.aer.core.redirect;

import androidx.annotation.Keep;
import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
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
public final class ShopRedirectHandler implements InterfaceC5263r {

    /* renamed from: a */
    public final ClientCompat f18185a;

    public static final class GetReplaceUrlRequest extends AbstractC14850c {

        /* renamed from: d */
        public final Task.Post f18186d;

        /* renamed from: e */
        public final Class f18187e;

        @Keep
        @Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m57991d2 = {"Lcom/aliexpress/aer/core/redirect/ShopRedirectHandler$GetReplaceUrlRequest$RequestBody;", "", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "redirect_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class RequestBody {

            @NotNull
            private final String value;

            public RequestBody(@NotNull String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this.value = value;
            }

            public static /* synthetic */ RequestBody copy$default(RequestBody requestBody, String str, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    str = requestBody.value;
                }
                return requestBody.copy(str);
            }

            @NotNull
            /* renamed from: component1, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            @NotNull
            public final RequestBody copy(@NotNull String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                return new RequestBody(value);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof RequestBody) && Intrinsics.areEqual(this.value, ((RequestBody) other).value);
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }

            public int hashCode() {
                return this.value.hashCode();
            }

            @NotNull
            public String toString() {
                return "RequestBody(value=" + this.value + ")";
            }
        }

        @Keep
        @Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m57991d2 = {"Lcom/aliexpress/aer/core/redirect/ShopRedirectHandler$GetReplaceUrlRequest$ResponseBody;", "", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "redirect_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final /* data */ class ResponseBody {

            @NotNull
            private final String value;

            public ResponseBody(@NotNull String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this.value = value;
            }

            public static /* synthetic */ ResponseBody copy$default(ResponseBody responseBody, String str, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    str = responseBody.value;
                }
                return responseBody.copy(str);
            }

            @NotNull
            /* renamed from: component1, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            @NotNull
            public final ResponseBody copy(@NotNull String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                return new ResponseBody(value);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ResponseBody) && Intrinsics.areEqual(this.value, ((ResponseBody) other).value);
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }

            public int hashCode() {
                return this.value.hashCode();
            }

            @NotNull
            public String toString() {
                return "ResponseBody(value=" + this.value + ")";
            }
        }

        /* renamed from: com.aliexpress.aer.core.redirect.ShopRedirectHandler$GetReplaceUrlRequest$a */
        public static final class C5245a implements Function1 {

            /* renamed from: com.aliexpress.aer.core.redirect.ShopRedirectHandler$GetReplaceUrlRequest$a$a */
            public static final class a implements Function0 {
                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "aer-jsonapi/bx/shop/replace/url";
                }
            }

            /* renamed from: a */
            public final void m21437a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.path(new a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m21437a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        public GetReplaceUrlRequest(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.f18186d = AbstractC20196j.m64681f(this, new RequestBody(url));
            this.f18187e = ResponseBody.class;
            m52098a(new C5245a());
        }

        @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Task.Post getTask() {
            return this.f18186d;
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        public Class getResponseClass() {
            return this.f18187e;
        }
    }

    public ShopRedirectHandler(ClientCompat client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.f18185a = client;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.core.redirect.InterfaceC5263r
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo21335a(java.lang.String r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.core.redirect.ShopRedirectHandler$processLink$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.core.redirect.ShopRedirectHandler$processLink$1 r0 = (com.aliexpress.aer.core.redirect.ShopRedirectHandler$processLink$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.redirect.ShopRedirectHandler$processLink$1 r0 = new com.aliexpress.aer.core.redirect.ShopRedirectHandler$processLink$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L44
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r6 = r4.f18185a
            com.aliexpress.aer.core.redirect.ShopRedirectHandler$GetReplaceUrlRequest r2 = new com.aliexpress.aer.core.redirect.ShopRedirectHandler$GetReplaceUrlRequest
            r2.<init>(r5)
            r0.label = r3
            java.lang.Object r6 = r6.m19228g(r2, r0)
            if (r6 != r1) goto L44
            return r1
        L44:
            com.aliexpress.aer.core.network.pojo.Response r6 = (com.aliexpress.aer.core.network.pojo.Response) r6
            com.aliexpress.aer.core.network.pojo.Result r5 = r6.getResult()
            boolean r6 = r5 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            r0 = 0
            if (r6 == 0) goto L52
            com.aliexpress.aer.core.network.pojo.Result$Success r5 = (com.aliexpress.aer.core.network.pojo.Result.Success) r5
            goto L53
        L52:
            r5 = r0
        L53:
            if (r5 == 0) goto L62
            java.lang.Object r5 = r5.getData()
            com.aliexpress.aer.core.redirect.ShopRedirectHandler$GetReplaceUrlRequest$ResponseBody r5 = (com.aliexpress.aer.core.redirect.ShopRedirectHandler.GetReplaceUrlRequest.ResponseBody) r5
            if (r5 == 0) goto L62
            java.lang.String r5 = r5.getValue()
            return r5
        L62:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.redirect.ShopRedirectHandler.mo21335a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
