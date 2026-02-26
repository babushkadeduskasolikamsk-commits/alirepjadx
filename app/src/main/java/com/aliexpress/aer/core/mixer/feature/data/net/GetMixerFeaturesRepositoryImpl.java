package com.aliexpress.aer.core.mixer.feature.data.net;

import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.google.gson.annotations.SerializedName;
import gh.AbstractC14850c;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ph.AbstractC20193g;

/* loaded from: classes4.dex */
public final class GetMixerFeaturesRepositoryImpl implements InterfaceC5108a {

    @Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR(\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/feature/data/net/GetMixerFeaturesRepositoryImpl$Response;", "", "", "", "data", "<init>", "(Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "mixer-feature_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Response {

        @SerializedName("data")
        @NotNull
        private final Map<String, Object> data;

        public Response(@NotNull Map<String, ? extends Object> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        /* renamed from: a, reason: from getter */
        public final Map getData() {
            return this.data;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Response) && Intrinsics.areEqual(this.data, ((Response) other).data);
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        public String toString() {
            return "Response(data=" + this.data + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.feature.data.net.GetMixerFeaturesRepositoryImpl$a */
    public static final class C5107a extends AbstractC14850c {

        /* renamed from: d */
        public final Class f17859d = Response.class;

        /* renamed from: com.aliexpress.aer.core.mixer.feature.data.net.GetMixerFeaturesRepositoryImpl$a$a */
        public static final class a implements Function1 {

            /* renamed from: com.aliexpress.aer.core.mixer.feature.data.net.GetMixerFeaturesRepositoryImpl$a$a$a, reason: collision with other inner class name */
            public static final class C23551a implements Function0 {
                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return "aer-api/public/v1/remote-config";
                }
            }

            /* renamed from: a */
            public final void m20924a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.path(new C23551a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m20924a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        public C5107a() {
            m52098a(new a());
            AbstractC20193g.m64673j(this, TuplesKt.m57998to("name", "mobile_config"));
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        public Class getResponseClass() {
            return this.f17859d;
        }
    }

    @Override // com.aliexpress.aer.core.mixer.feature.data.net.InterfaceC5108a
    /* renamed from: a */
    public Object mo20921a(Continuation continuation) {
        return m20922c(AbstractC4595a.m19235a(C4603d.f16735t.m19282e()), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m20922c(com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.core.mixer.feature.data.net.GetMixerFeaturesRepositoryImpl$getMixerFeatures$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.core.mixer.feature.data.net.GetMixerFeaturesRepositoryImpl$getMixerFeatures$1 r0 = (com.aliexpress.aer.core.mixer.feature.data.net.GetMixerFeaturesRepositoryImpl$getMixerFeatures$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.mixer.feature.data.net.GetMixerFeaturesRepositoryImpl$getMixerFeatures$1 r0 = new com.aliexpress.aer.core.mixer.feature.data.net.GetMixerFeaturesRepositoryImpl$getMixerFeatures$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r6)
            goto L42
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r6)
            com.aliexpress.aer.core.mixer.feature.data.net.GetMixerFeaturesRepositoryImpl$a r6 = new com.aliexpress.aer.core.mixer.feature.data.net.GetMixerFeaturesRepositoryImpl$a
            r6.<init>()
            r0.label = r3
            java.lang.Object r6 = r5.m19228g(r6, r0)
            if (r6 != r1) goto L42
            return r1
        L42:
            com.aliexpress.aer.core.network.pojo.Response r6 = (com.aliexpress.aer.core.network.pojo.Response) r6
            com.aliexpress.aer.core.network.pojo.Result r5 = r6.getResult()
            boolean r6 = r5 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            if (r6 == 0) goto L66
            com.aliexpress.aer.core.network.pojo.Result$Success r5 = (com.aliexpress.aer.core.network.pojo.Result.Success) r5
            java.lang.Object r5 = r5.getData()
            com.aliexpress.aer.core.mixer.feature.data.net.GetMixerFeaturesRepositoryImpl$Response r5 = (com.aliexpress.aer.core.mixer.feature.data.net.GetMixerFeaturesRepositoryImpl.Response) r5
            if (r5 == 0) goto L5c
            java.util.Map r5 = r5.getData()
            if (r5 != 0) goto L60
        L5c:
            java.util.Map r5 = kotlin.collections.MapsKt.emptyMap()
        L60:
            com.aliexpress.aer.core.mixer.feature.data.net.a$a$b r6 = new com.aliexpress.aer.core.mixer.feature.data.net.a$a$b
            r6.<init>(r5)
            return r6
        L66:
            com.aliexpress.aer.core.network.pojo.Result$Error$DeserializationError r6 = com.aliexpress.aer.core.network.pojo.Result.Error.DeserializationError.INSTANCE
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r6 == 0) goto L71
            java.lang.String r5 = "DeserializationError"
            goto La7
        L71:
            com.aliexpress.aer.core.network.pojo.Result$Error$NotSuccessful r6 = com.aliexpress.aer.core.network.pojo.Result.Error.NotSuccessful.INSTANCE
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r6 == 0) goto L7c
            java.lang.String r5 = "NotSuccessful"
            goto La7
        L7c:
            boolean r6 = r5 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.ReadError
            java.lang.String r0 = ""
            if (r6 == 0) goto L94
            com.aliexpress.aer.core.network.pojo.Result$Error$ReadError r5 = (com.aliexpress.aer.core.network.pojo.Result.Error.ReadError) r5
            java.lang.Throwable r5 = r5.getReason()
            if (r5 == 0) goto L8f
            java.lang.String r5 = r5.getMessage()
            goto L90
        L8f:
            r5 = 0
        L90:
            if (r5 != 0) goto La7
        L92:
            r5 = r0
            goto La7
        L94:
            boolean r6 = r5 instanceof com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong
            if (r6 == 0) goto La5
            com.aliexpress.aer.core.network.pojo.Result$Error$SomethingWentWrong r5 = (com.aliexpress.aer.core.network.pojo.Result.Error.SomethingWentWrong) r5
            java.lang.Throwable r5 = r5.getReason()
            java.lang.String r5 = r5.getMessage()
            if (r5 != 0) goto La7
            goto L92
        La5:
            java.lang.String r5 = "Something went wrong"
        La7:
            java.lang.Exception r6 = new java.lang.Exception
            r6.<init>(r5)
            com.aliexpress.aer.core.mixer.feature.data.net.a$a$a r5 = new com.aliexpress.aer.core.mixer.feature.data.net.a$a$a
            r5.<init>(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.mixer.feature.data.net.GetMixerFeaturesRepositoryImpl.m20922c(com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
