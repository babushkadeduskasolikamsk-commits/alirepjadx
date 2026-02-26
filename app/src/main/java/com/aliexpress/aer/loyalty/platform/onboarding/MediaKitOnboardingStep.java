package com.aliexpress.aer.loyalty.platform.onboarding;

import com.adjust.sdk.Constants;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kw.AbstractC18807q;
import org.jetbrains.annotations.Nullable;
import p465ol.AbstractC19824d;
import sg.AbstractC21542i;
import sg.InterfaceC21538e;
import va0.AbstractC22454i;

/* loaded from: classes4.dex */
public final class MediaKitOnboardingStep extends AbstractC19824d implements InterfaceC8163a {

    /* renamed from: g */
    public static final C7040a f22170g = new C7040a(null);

    /* renamed from: d */
    public final InterfaceC5141d f22171d;

    /* renamed from: e */
    public final Lazy f22172e;

    /* renamed from: f */
    public final String f22173f;

    /* renamed from: com.aliexpress.aer.loyalty.platform.onboarding.MediaKitOnboardingStep$a */
    public static final class C7040a {
        public /* synthetic */ C7040a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7040a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaKitOnboardingStep(InterfaceC5141d presenter, Object obj) {
        JsonElement jsonElementM60506a;
        JsonObject jsonObjectM71709l;
        JsonElement jsonElement;
        JsonPrimitive jsonPrimitiveM71710m;
        super(obj);
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.f22171d = presenter;
        this.f22172e = AbstractC21542i.m69149b(new PropertyReference0Impl(this) { // from class: com.aliexpress.aer.loyalty.platform.onboarding.MediaKitOnboardingStep$navigator$2
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((MediaKitOnboardingStep) this.receiver).f22171d;
            }
        });
        String strMo59971b = null;
        if (obj != null && (jsonElementM60506a = AbstractC18807q.m60506a(obj)) != null && (jsonObjectM71709l = AbstractC22454i.m71709l(jsonElementM60506a)) != null && (jsonElement = (JsonElement) jsonObjectM71709l.get(Constants.DEEPLINK)) != null && (jsonPrimitiveM71710m = AbstractC22454i.m71710m(jsonElement)) != null) {
            strMo59971b = jsonPrimitiveM71710m.mo59971b();
        }
        this.f22173f = strMo59971b;
    }

    /* renamed from: i */
    private final InterfaceC21538e m26857i() {
        return (InterfaceC21538e) this.f22172e.getValue();
    }

    /* renamed from: j */
    private final void m26858j() {
        String str = this.f22173f;
        if (str != null) {
            InterfaceC21538e.b.m69139c(m26857i(), str, null, null, 6, null);
        } else {
            mo22134c(true);
        }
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
        m26858j();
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
