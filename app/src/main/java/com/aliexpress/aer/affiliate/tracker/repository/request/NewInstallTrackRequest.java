package com.aliexpress.aer.affiliate.tracker.repository.request;

import androidx.annotation.Keep;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.google.firebase.messaging.Constants;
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
public final class NewInstallTrackRequest extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f16811d;

    /* renamed from: e */
    public final Class f16812e;

    @Keep
    @Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/affiliate/tracker/repository/request/NewInstallTrackRequest$RequestBody;", "", Constants.ScionAnalytics.PARAM_CAMPAIGN, "", "creative", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCampaign", "()Ljava/lang/String;", "getCreative", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "module-affiliate-tracker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class RequestBody {

        @NotNull
        private final String campaign;

        @NotNull
        private final String creative;

        public RequestBody(@NotNull String campaign, @NotNull String creative) {
            Intrinsics.checkNotNullParameter(campaign, "campaign");
            Intrinsics.checkNotNullParameter(creative, "creative");
            this.campaign = campaign;
            this.creative = creative;
        }

        public static /* synthetic */ RequestBody copy$default(RequestBody requestBody, String str, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = requestBody.campaign;
            }
            if ((i11 & 2) != 0) {
                str2 = requestBody.creative;
            }
            return requestBody.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getCampaign() {
            return this.campaign;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getCreative() {
            return this.creative;
        }

        @NotNull
        public final RequestBody copy(@NotNull String campaign, @NotNull String creative) {
            Intrinsics.checkNotNullParameter(campaign, "campaign");
            Intrinsics.checkNotNullParameter(creative, "creative");
            return new RequestBody(campaign, creative);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RequestBody)) {
                return false;
            }
            RequestBody requestBody = (RequestBody) other;
            return Intrinsics.areEqual(this.campaign, requestBody.campaign) && Intrinsics.areEqual(this.creative, requestBody.creative);
        }

        @NotNull
        public final String getCampaign() {
            return this.campaign;
        }

        @NotNull
        public final String getCreative() {
            return this.creative;
        }

        public int hashCode() {
            return (this.campaign.hashCode() * 31) + this.creative.hashCode();
        }

        @NotNull
        public String toString() {
            return "RequestBody(campaign=" + this.campaign + ", creative=" + this.creative + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.affiliate.tracker.repository.request.NewInstallTrackRequest$a */
    public static final class C4619a implements Function1 {

        /* renamed from: com.aliexpress.aer.affiliate.tracker.repository.request.NewInstallTrackRequest$a$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "affiliate/tracking/v1/install";
            }
        }

        /* renamed from: a */
        public final void m19341a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.segment(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m19341a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public NewInstallTrackRequest(String campaign, String creative) {
        Intrinsics.checkNotNullParameter(campaign, "campaign");
        Intrinsics.checkNotNullParameter(creative, "creative");
        this.f16811d = AbstractC20196j.m64681f(this, new RequestBody(campaign, creative));
        this.f16812e = Unit.class;
        m52098a(new C4619a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f16811d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f16812e;
    }
}
