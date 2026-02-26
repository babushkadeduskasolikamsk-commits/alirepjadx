package p511q8;

import ad.InterfaceC0180a;
import com.alibaba.aliexpresshd.firebase.dto.FirebaseMobileData;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import p185ed.InterfaceC14221a;
import p364kf.C17759a;

/* renamed from: q8.b */
/* loaded from: classes4.dex */
public final class C20400b implements InterfaceC0180a {

    /* renamed from: a */
    public final FirebaseMobileData f60060a;

    /* renamed from: b */
    public final String f60061b;

    /* renamed from: c */
    public InterfaceC14221a f60062c;

    /* renamed from: d */
    public final int f60063d;

    /* renamed from: e */
    public final Class f60064e;

    /* renamed from: f */
    public final Map f60065f;

    /* renamed from: g */
    public final String f60066g;

    /* renamed from: h */
    public final Method f60067h;

    /* renamed from: i */
    public final String f60068i;

    public C20400b(FirebaseMobileData body, String sid, InterfaceC14221a interfaceC14221a) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(sid, "sid");
        this.f60060a = body;
        this.f60061b = sid;
        this.f60062c = interfaceC14221a;
        this.f60064e = Object.class;
        this.f60065f = MapsKt.mutableMapOf(TuplesKt.m57998to("x-aer-sid", sid));
        this.f60066g = "state";
        this.f60067h = Method.POST;
        this.f60068i = C17759a.m57818N() ? "/aer-api/proxy/mobile-state/save" : "/ug-service-mobilestate/state";
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FirebaseMobileData getBody() {
        return this.f60060a;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f60063d;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f60062c;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f60065f;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f60066g;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f60067h;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f60064e;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f60068i;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f60062c = interfaceC14221a;
    }
}
