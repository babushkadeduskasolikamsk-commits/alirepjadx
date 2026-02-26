package com.aliexpress.aer.notifications.onboarding.data.request;

import ad.InterfaceC0180a;
import androidx.paging.AbstractC2394o;
import cm.AbstractC3718d;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p185ed.InterfaceC14221a;
import p364kf.C17759a;

/* loaded from: classes4.dex */
public final class SaveAgreementRequest implements InterfaceC0180a {

    /* renamed from: a */
    public InterfaceC14221a f22462a;

    /* renamed from: b */
    public final String f22463b;

    /* renamed from: c */
    public final RequestBody f22464c;

    /* renamed from: d */
    public final String f22465d;

    /* renamed from: e */
    public final int f22466e;

    /* renamed from: f */
    public final Class f22467f;

    /* renamed from: g */
    public final Method f22468g;

    /* renamed from: h */
    public final Map f22469h;

    /* renamed from: i */
    public final String f22470i;

    @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m57991d2 = {"Lcom/aliexpress/aer/notifications/onboarding/data/request/SaveAgreementRequest$RequestBody;", "", "", "agreementFlag", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getAgreementFlag", "()Z", "onboarding_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class RequestBody {

        @SerializedName("agreementFlag")
        private final boolean agreementFlag;

        public RequestBody(boolean z11) {
            this.agreementFlag = z11;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RequestBody) && this.agreementFlag == ((RequestBody) other).agreementFlag;
        }

        public int hashCode() {
            return AbstractC2394o.m11299a(this.agreementFlag);
        }

        public String toString() {
            return "RequestBody(agreementFlag=" + this.agreementFlag + ")";
        }
    }

    public SaveAgreementRequest(boolean z11, InterfaceC14221a interfaceC14221a) {
        this.f22462a = interfaceC14221a;
        String str = C17759a.m57820P() ? "api/v1/np" : "v2/bx/auth";
        this.f22463b = str;
        this.f22464c = new RequestBody(z11);
        this.f22465d = str + "/" + AbstractC3718d.f12662a;
        this.f22467f = Object.class;
        this.f22468g = Method.POST;
        this.f22469h = MapsKt.emptyMap();
        this.f22470i = AbstractC3718d.f12662a;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public RequestBody getBody() {
        return this.f22464c;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f22466e;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f22462a;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f22469h;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f22470i;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f22468g;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f22467f;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f22465d;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f22462a = interfaceC14221a;
    }

    public /* synthetic */ SaveAgreementRequest(boolean z11, InterfaceC14221a interfaceC14221a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z11, (i11 & 2) != 0 ? null : interfaceC14221a);
    }
}
