package com.alibaba.aliexpresshd.firebase.request;

import androidx.annotation.Keep;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Domain;
import com.aliexpress.aer.core.network.model.request.parts.Options;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import gh.AbstractC14850c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;
import p364kf.C17759a;
import p555rh.C20819c;
import ph.AbstractC20196j;

/* loaded from: classes4.dex */
public final class NewSaveLastOpenRequest extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f14229d;

    /* renamed from: e */
    public final Class f14230e;

    @Keep
    @Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001e"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/firebase/request/NewSaveLastOpenRequest$RequestBody;", "", "deviceId", "", "time", "", "country", DictionaryKeys.V2_UMID, "firebaseId", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceId", "()Ljava/lang/String;", "getTime", "()J", "getCountry", "getUmidToken", "getFirebaseId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class RequestBody {

        @NotNull
        private final String country;

        @NotNull
        private final String deviceId;

        @NotNull
        private final String firebaseId;
        private final long time;

        @Nullable
        private final String umidToken;

        public RequestBody(@NotNull String deviceId, long j11, @NotNull String country, @Nullable String str, @NotNull String firebaseId) {
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            Intrinsics.checkNotNullParameter(country, "country");
            Intrinsics.checkNotNullParameter(firebaseId, "firebaseId");
            this.deviceId = deviceId;
            this.time = j11;
            this.country = country;
            this.umidToken = str;
            this.firebaseId = firebaseId;
        }

        public static /* synthetic */ RequestBody copy$default(RequestBody requestBody, String str, long j11, String str2, String str3, String str4, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = requestBody.deviceId;
            }
            if ((i11 & 2) != 0) {
                j11 = requestBody.time;
            }
            if ((i11 & 4) != 0) {
                str2 = requestBody.country;
            }
            if ((i11 & 8) != 0) {
                str3 = requestBody.umidToken;
            }
            if ((i11 & 16) != 0) {
                str4 = requestBody.firebaseId;
            }
            String str5 = str4;
            String str6 = str2;
            return requestBody.copy(str, j11, str6, str3, str5);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getDeviceId() {
            return this.deviceId;
        }

        /* renamed from: component2, reason: from getter */
        public final long getTime() {
            return this.time;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getCountry() {
            return this.country;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final String getUmidToken() {
            return this.umidToken;
        }

        @NotNull
        /* renamed from: component5, reason: from getter */
        public final String getFirebaseId() {
            return this.firebaseId;
        }

        @NotNull
        public final RequestBody copy(@NotNull String deviceId, long time, @NotNull String country, @Nullable String umidToken, @NotNull String firebaseId) {
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            Intrinsics.checkNotNullParameter(country, "country");
            Intrinsics.checkNotNullParameter(firebaseId, "firebaseId");
            return new RequestBody(deviceId, time, country, umidToken, firebaseId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RequestBody)) {
                return false;
            }
            RequestBody requestBody = (RequestBody) other;
            return Intrinsics.areEqual(this.deviceId, requestBody.deviceId) && this.time == requestBody.time && Intrinsics.areEqual(this.country, requestBody.country) && Intrinsics.areEqual(this.umidToken, requestBody.umidToken) && Intrinsics.areEqual(this.firebaseId, requestBody.firebaseId);
        }

        @NotNull
        public final String getCountry() {
            return this.country;
        }

        @NotNull
        public final String getDeviceId() {
            return this.deviceId;
        }

        @NotNull
        public final String getFirebaseId() {
            return this.firebaseId;
        }

        public final long getTime() {
            return this.time;
        }

        @Nullable
        public final String getUmidToken() {
            return this.umidToken;
        }

        public int hashCode() {
            int iHashCode = ((((this.deviceId.hashCode() * 31) + AbstractC0051k.m126a(this.time)) * 31) + this.country.hashCode()) * 31;
            String str = this.umidToken;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.firebaseId.hashCode();
        }

        @NotNull
        public String toString() {
            return "RequestBody(deviceId=" + this.deviceId + ", time=" + this.time + ", country=" + this.country + ", umidToken=" + this.umidToken + ", firebaseId=" + this.firebaseId + ")";
        }
    }

    /* renamed from: com.alibaba.aliexpresshd.firebase.request.NewSaveLastOpenRequest$a */
    public static final class C4175a implements Function1 {

        /* renamed from: com.alibaba.aliexpresshd.firebase.request.NewSaveLastOpenRequest$a$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Domain invoke() {
                return Domain.Mixer.INSTANCE;
            }
        }

        /* renamed from: a */
        public final void m17538a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.domain(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m17538a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.alibaba.aliexpresshd.firebase.request.NewSaveLastOpenRequest$b */
    public static final class C4176b implements Function1 {

        /* renamed from: com.alibaba.aliexpresshd.firebase.request.NewSaveLastOpenRequest$b$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Domain invoke() {
                return Domain.Wapi.INSTANCE;
            }
        }

        /* renamed from: a */
        public final void m17540a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.domain(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m17540a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.alibaba.aliexpresshd.firebase.request.NewSaveLastOpenRequest$c */
    public static final class C4177c implements Function1 {

        /* renamed from: com.alibaba.aliexpresshd.firebase.request.NewSaveLastOpenRequest$c$a */
        public static final class a implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ RequestBuilder f14231a;

            public a(RequestBuilder requestBuilder) {
                this.f14231a = requestBuilder;
            }

            /* renamed from: a */
            public final void m17543a(C20819c options) {
                Intrinsics.checkNotNullParameter(options, "$this$options");
                this.f14231a.getOptionsStorage();
                Options options2 = Options.NO_REDIRECT;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m17543a((C20819c) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: a */
        public final void m17542a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.options(new a(configure));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m17542a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.alibaba.aliexpresshd.firebase.request.NewSaveLastOpenRequest$d */
    public static final class C4178d implements Function1 {

        /* renamed from: com.alibaba.aliexpresshd.firebase.request.NewSaveLastOpenRequest$d$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-api/proxy/mobile-state/last-open";
            }
        }

        /* renamed from: a */
        public final void m17544a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m17544a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.alibaba.aliexpresshd.firebase.request.NewSaveLastOpenRequest$e */
    public static final class C4179e implements Function1 {

        /* renamed from: com.alibaba.aliexpresshd.firebase.request.NewSaveLastOpenRequest$e$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "ug/ug-service-mobilestate/state/v2/device/save-last-open";
            }
        }

        /* renamed from: a */
        public final void m17546a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m17546a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public NewSaveLastOpenRequest(RequestBody body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f14229d = AbstractC20196j.m64681f(this, body);
        this.f14230e = Unit.class;
        if (C17759a.m57818N()) {
            m52098a(new C4175a());
            m52098a(new C4178d());
        } else {
            m52098a(new C4176b());
            m52098a(new C4179e());
        }
        m52098a(new C4177c());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f14229d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f14230e;
    }
}
