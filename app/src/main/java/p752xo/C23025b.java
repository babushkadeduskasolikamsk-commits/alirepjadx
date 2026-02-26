package p752xo;

import ad.InterfaceC0180a;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.aernetwork.core.CachePolicy;
import com.aliexpress.aer.aernetwork.core.Method;
import com.aliexpress.aer.core.network.shared.interceptors.old.retry.C5225a;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p185ed.InterfaceC14221a;

/* renamed from: xo.b */
/* loaded from: classes.dex */
public final class C23025b implements InterfaceC0180a {

    /* renamed from: a */
    public InterfaceC14221a f68336a;

    /* renamed from: b */
    public final JSONObject f68337b;

    /* renamed from: c */
    public final Method f68338c;

    /* renamed from: d */
    public final Class f68339d;

    /* renamed from: e */
    public final String f68340e;

    /* renamed from: f */
    public final int f68341f;

    /* renamed from: g */
    public final String f68342g;

    /* renamed from: h */
    public final Map f68343h;

    public C23025b(InterfaceC14221a interfaceC14221a) {
        this.f68336a = interfaceC14221a;
        this.f68337b = new JSONObject();
        this.f68338c = Method.POST;
        this.f68339d = JSONObject.class;
        this.f68340e = "v2/cart/count";
        this.f68341f = SecExceptionCode.SEC_ERROR_DYN_ENC_GET_SYS_PROPERTIES_FAILED;
        this.f68342g = "AerShopcartCount";
        this.f68343h = MapsKt.emptyMap();
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public JSONObject getBody() {
        return this.f68337b;
    }

    @Override // ad.InterfaceC0180a
    public int getBusinessId() {
        return this.f68341f;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public CachePolicy getCachePolicy() {
        return InterfaceC0180a.a.m602a(this);
    }

    @Override // ad.InterfaceC0180a
    public InterfaceC14221a getCallback() {
        return this.f68336a;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Map getHeaders() {
        return this.f68343h;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getKey() {
        return this.f68342g;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public Method getMethod() {
        return this.f68338c;
    }

    @Override // ad.InterfaceC0180a
    public Class getResponseClass() {
        return this.f68339d;
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public C5225a getRetryPolicy() {
        return InterfaceC0180a.a.m603b(this);
    }

    @Override // com.aliexpress.aer.aernetwork.core.InterfaceC4604e
    public String getUrl() {
        return this.f68340e;
    }

    @Override // ad.InterfaceC0180a
    public void setCallback(InterfaceC14221a interfaceC14221a) {
        this.f68336a = interfaceC14221a;
    }

    public /* synthetic */ C23025b(InterfaceC14221a interfaceC14221a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : interfaceC14221a);
    }
}
