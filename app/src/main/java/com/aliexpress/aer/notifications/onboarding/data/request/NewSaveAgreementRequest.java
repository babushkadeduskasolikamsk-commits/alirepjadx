package com.aliexpress.aer.notifications.onboarding.data.request;

import androidx.annotation.Keep;
import androidx.paging.AbstractC2394o;
import cm.AbstractC3718d;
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
import p364kf.C17759a;
import ph.AbstractC20196j;

/* loaded from: classes4.dex */
public final class NewSaveAgreementRequest extends AbstractC14850c {

    /* renamed from: d */
    public final Task.Post f22457d;

    /* renamed from: e */
    public final Class f22458e = Unit.class;

    /* renamed from: f */
    public final String f22459f;

    @Keep
    @Metadata(m57990d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/onboarding/data/request/NewSaveAgreementRequest$RequestBody;", "", "agreementFlag", "", "<init>", "(Z)V", "getAgreementFlag", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "onboarding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class RequestBody {
        private final boolean agreementFlag;

        public RequestBody(boolean z11) {
            this.agreementFlag = z11;
        }

        public static /* synthetic */ RequestBody copy$default(RequestBody requestBody, boolean z11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                z11 = requestBody.agreementFlag;
            }
            return requestBody.copy(z11);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getAgreementFlag() {
            return this.agreementFlag;
        }

        @NotNull
        public final RequestBody copy(boolean agreementFlag) {
            return new RequestBody(agreementFlag);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RequestBody) && this.agreementFlag == ((RequestBody) other).agreementFlag;
        }

        public final boolean getAgreementFlag() {
            return this.agreementFlag;
        }

        public int hashCode() {
            return AbstractC2394o.m11299a(this.agreementFlag);
        }

        @NotNull
        public String toString() {
            return "RequestBody(agreementFlag=" + this.agreementFlag + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.notifications.onboarding.data.request.NewSaveAgreementRequest$a */
    public static final class C7129a implements Function1 {

        /* renamed from: com.aliexpress.aer.notifications.onboarding.data.request.NewSaveAgreementRequest$a$a */
        public static final class a implements Function0 {

            /* renamed from: a */
            public final /* synthetic */ NewSaveAgreementRequest f22461a;

            public a(NewSaveAgreementRequest newSaveAgreementRequest) {
                this.f22461a = newSaveAgreementRequest;
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return this.f22461a.f22459f + "/" + AbstractC3718d.f12662a;
            }
        }

        public C7129a() {
        }

        /* renamed from: a */
        public final void m27209a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.segment(new a(NewSaveAgreementRequest.this));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m27209a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public NewSaveAgreementRequest(boolean z11) {
        this.f22457d = AbstractC20196j.m64681f(this, new RequestBody(z11));
        this.f22459f = C17759a.m57820P() ? "api/v1/np" : "v2/bx/auth";
        m52098a(new C7129a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f22457d;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f22458e;
    }
}
