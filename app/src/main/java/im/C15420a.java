package im;

import ad.InterfaceC0180a;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import com.aliexpress.aer.notifications.permission.data.model.NotificationPermissionInfoResult;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p185ed.InterfaceC14221a;

/* renamed from: im.a */
/* loaded from: classes4.dex */
public final class C15420a implements InterfaceC0180a {

    /* renamed from: a */
    public InterfaceC14221a f45503a;

    /* renamed from: b */
    public final String f45504b;

    /* renamed from: c */
    public final int f45505c;

    /* renamed from: d */
    public final Class f45506d;

    /* renamed from: e */
    public final Method f45507e;

    /* renamed from: f */
    public final JSONObject f45508f;

    /* renamed from: g */
    public final Map f45509g;

    /* renamed from: h */
    public final String f45510h;

    public C15420a(InterfaceC14221a interfaceC14221a) {
        this.f45503a = interfaceC14221a;
        this.f45504b = "v2/bx/auth/v1/mobile/notification/permission-info/get";
        this.f45506d = NotificationPermissionInfoResult.class;
        this.f45507e = Method.POST;
        this.f45508f = new JSONObject();
        this.f45509g = MapsKt.emptyMap();
        this.f45510h = "v1/mobile/notification/permission-info/get";
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public JSONObject getBody() {
        return this.f45508f;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f45505c;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f45503a;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f45509g;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f45510h;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f45507e;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f45506d;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f45504b;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f45503a = interfaceC14221a;
    }

    public /* synthetic */ C15420a(InterfaceC14221a interfaceC14221a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : interfaceC14221a);
    }
}
