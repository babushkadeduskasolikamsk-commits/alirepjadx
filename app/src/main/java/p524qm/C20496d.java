package p524qm;

import ad.InterfaceC0180a;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.aer.notifications.settings.platform.data.mixer.MixerUpdateSettingBody;
import com.aliexpress.aer.notifications.settings.platform.data.model.UpdateSettingResponse;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p185ed.InterfaceC14221a;
import p560rm.AbstractC20849a;

/* renamed from: qm.d */
/* loaded from: classes4.dex */
public final class C20496d implements InterfaceC0180a {

    /* renamed from: a */
    public final MixerUpdateSettingBody f60263a;

    /* renamed from: b */
    public InterfaceC14221a f60264b;

    /* renamed from: c */
    public final int f60265c;

    /* renamed from: d */
    public final Class f60266d;

    /* renamed from: e */
    public final Method f60267e;

    /* renamed from: f */
    public final Map f60268f;

    /* renamed from: g */
    public String f60269g;

    /* renamed from: h */
    public final String f60270h;

    public C20496d(MixerUpdateSettingBody body, InterfaceC14221a interfaceC14221a) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f60263a = body;
        this.f60264b = interfaceC14221a;
        this.f60266d = UpdateSettingResponse.class;
        this.f60267e = Method.POST;
        this.f60268f = AbstractC20849a.m66729a();
        this.f60269g = "subscription/update_" + getBody().getSubscriptionCode();
        this.f60270h = "api/v2/np/subscription/update";
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public MixerUpdateSettingBody getBody() {
        return this.f60263a;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f60265c;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f60264b;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f60268f;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f60269g;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f60267e;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f60266d;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f60270h;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f60264b = interfaceC14221a;
    }

    public /* synthetic */ C20496d(MixerUpdateSettingBody mixerUpdateSettingBody, InterfaceC14221a interfaceC14221a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(mixerUpdateSettingBody, (i11 & 2) != 0 ? null : interfaceC14221a);
    }
}
