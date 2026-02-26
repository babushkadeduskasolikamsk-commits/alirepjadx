package p524qm;

import ad.InterfaceC0180a;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.aer.notifications.settings.platform.data.model.GetNotificationSettingsResponse;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p185ed.InterfaceC14221a;
import p560rm.AbstractC20849a;

/* renamed from: qm.a */
/* loaded from: classes4.dex */
public final class C20493a implements InterfaceC0180a {

    /* renamed from: a */
    public InterfaceC14221a f60251a;

    /* renamed from: b */
    public final int f60252b;

    /* renamed from: c */
    public final Class f60253c;

    /* renamed from: d */
    public final Method f60254d;

    /* renamed from: e */
    public final JSONObject f60255e;

    /* renamed from: f */
    public final Map f60256f;

    /* renamed from: g */
    public final String f60257g;

    /* renamed from: h */
    public final String f60258h;

    public C20493a(InterfaceC14221a interfaceC14221a) {
        this.f60251a = interfaceC14221a;
        this.f60253c = GetNotificationSettingsResponse.class;
        this.f60254d = Method.POST;
        this.f60255e = new JSONObject();
        this.f60256f = AbstractC20849a.m66729a();
        this.f60257g = "subscription/get";
        this.f60258h = "api/v1/np/subscription/get";
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public JSONObject getBody() {
        return this.f60255e;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f60252b;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f60251a;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f60256f;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f60257g;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f60254d;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f60253c;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f60258h;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f60251a = interfaceC14221a;
    }

    public /* synthetic */ C20493a(InterfaceC14221a interfaceC14221a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : interfaceC14221a);
    }
}
