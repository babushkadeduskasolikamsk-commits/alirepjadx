package cm;

import ad.InterfaceC0180a;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.aer.notifications.onboarding.data.model.NotificationOnboardingResult;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p185ed.InterfaceC14221a;
import p364kf.C17759a;

/* renamed from: cm.b */
/* loaded from: classes4.dex */
public final class C3716b implements InterfaceC0180a {

    /* renamed from: a */
    public InterfaceC14221a f12652a;

    /* renamed from: b */
    public final String f12653b;

    /* renamed from: c */
    public final String f12654c;

    /* renamed from: d */
    public final int f12655d;

    /* renamed from: e */
    public final Class f12656e;

    /* renamed from: f */
    public final Method f12657f;

    /* renamed from: g */
    public final JSONObject f12658g;

    /* renamed from: h */
    public final Map f12659h;

    /* renamed from: i */
    public final String f12660i;

    public C3716b(InterfaceC14221a interfaceC14221a) {
        this.f12652a = interfaceC14221a;
        String str = C17759a.m57820P() ? "api/v1/np" : "v2/bx/auth";
        this.f12653b = str;
        this.f12654c = str + "/" + AbstractC3717c.f12661a;
        this.f12656e = NotificationOnboardingResult.class;
        this.f12657f = Method.POST;
        this.f12658g = new JSONObject();
        this.f12659h = MapsKt.emptyMap();
        this.f12660i = AbstractC3717c.f12661a;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public JSONObject getBody() {
        return this.f12658g;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f12655d;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f12652a;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f12659h;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f12660i;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f12657f;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f12656e;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f12654c;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f12652a = interfaceC14221a;
    }

    public /* synthetic */ C3716b(InterfaceC14221a interfaceC14221a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : interfaceC14221a);
    }
}
