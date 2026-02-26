package com.aliexpress.module.share.mixer;

import androidx.annotation.Keep;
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
public final class GetShareChannelsRequest2 extends AbstractC14850c {

    /* renamed from: d */
    public final Class f24836d;

    /* renamed from: e */
    public final Task.Post f24837e;

    @Keep
    @Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0083\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m57991d2 = {"Lcom/aliexpress/module/share/mixer/GetShareChannelsRequest2$ShareChannelRequestBody;", "", "country", "", "<init>", "(Ljava/lang/String;)V", "getCountry", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "module-share_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class ShareChannelRequestBody {

        @NotNull
        private final String country;

        public ShareChannelRequestBody(@NotNull String country) {
            Intrinsics.checkNotNullParameter(country, "country");
            this.country = country;
        }

        public static /* synthetic */ ShareChannelRequestBody copy$default(ShareChannelRequestBody shareChannelRequestBody, String str, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = shareChannelRequestBody.country;
            }
            return shareChannelRequestBody.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getCountry() {
            return this.country;
        }

        @NotNull
        public final ShareChannelRequestBody copy(@NotNull String country) {
            Intrinsics.checkNotNullParameter(country, "country");
            return new ShareChannelRequestBody(country);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShareChannelRequestBody) && Intrinsics.areEqual(this.country, ((ShareChannelRequestBody) other).country);
        }

        @NotNull
        public final String getCountry() {
            return this.country;
        }

        public int hashCode() {
            return this.country.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShareChannelRequestBody(country=" + this.country + ")";
        }
    }

    /* renamed from: com.aliexpress.module.share.mixer.GetShareChannelsRequest2$a */
    public static final class C8069a implements Function1 {

        /* renamed from: com.aliexpress.module.share.mixer.GetShareChannelsRequest2$a$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "social/sharing/v1/local-sns-channels";
            }
        }

        /* renamed from: a */
        public final void m30305a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.segment(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m30305a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public GetShareChannelsRequest2(String countryCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        this.f24836d = GetShareChannelsResponse.class;
        this.f24837e = AbstractC20196j.m64681f(this, new ShareChannelRequestBody(countryCode));
        m52098a(new C8069a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f24837e;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f24836d;
    }
}
