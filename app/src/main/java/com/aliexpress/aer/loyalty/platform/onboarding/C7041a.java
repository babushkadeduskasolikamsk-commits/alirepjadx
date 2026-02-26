package com.aliexpress.aer.loyalty.platform.onboarding;

import androidx.fragment.app.FragmentActivity;
import com.adjust.sdk.Constants;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import com.aliexpress.service.nav.Nav;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kw.AbstractC18807q;
import org.jetbrains.annotations.Nullable;
import p465ol.AbstractC19824d;
import va0.AbstractC22454i;

/* renamed from: com.aliexpress.aer.loyalty.platform.onboarding.a */
/* loaded from: classes.dex */
public final class C7041a extends AbstractC19824d implements InterfaceC8163a {

    /* renamed from: f */
    public static final a f22174f = new a(null);

    /* renamed from: d */
    public final FragmentActivity f22175d;

    /* renamed from: e */
    public final String f22176e;

    /* renamed from: com.aliexpress.aer.loyalty.platform.onboarding.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7041a(FragmentActivity hostActivity, Object obj) {
        JsonElement jsonElementM60506a;
        JsonObject jsonObjectM71709l;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveM71710m;
        super(obj);
        Intrinsics.checkNotNullParameter(hostActivity, "hostActivity");
        this.f22175d = hostActivity;
        String strMo59971b = null;
        if (obj != null && (jsonElementM60506a = AbstractC18807q.m60506a(obj)) != null && (jsonObjectM71709l = AbstractC22454i.m71709l(jsonElementM60506a)) != null && (jsonElement = (JsonElement) jsonObjectM71709l.get(Constants.DEEPLINK)) != null && (jsonPrimitiveM71710m = AbstractC22454i.m71710m(jsonElement)) != null) {
            strMo59971b = jsonPrimitiveM71710m.mo59971b();
        }
        this.f22176e = strMo59971b;
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: c */
    public void mo22134c(boolean z11) {
        EventCenter.m30729a().m30737i(this);
        super.mo22134c(z11);
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: d */
    public void mo22135d() {
        EventCenter.m30729a().m30735g(this, EventType.build("MediaKitOnboardingStepScreenClosed", 0));
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: g */
    public void mo22136g() {
        m26859h();
    }

    /* renamed from: h */
    public final void m26859h() {
        String str = this.f22176e;
        if (str != null) {
            Nav.m30740h(this.f22175d).m30750D(str);
        } else {
            mo22134c(true);
        }
    }

    @Override // com.aliexpress.service.eventcenter.InterfaceC8163a
    public void onEventHandler(@Nullable EventBean eventBean) {
        Object obj = eventBean != null ? eventBean.object : null;
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get("isFlowFinished") : null;
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        if (bool != null) {
            mo22134c(bool.booleanValue());
        }
    }
}
