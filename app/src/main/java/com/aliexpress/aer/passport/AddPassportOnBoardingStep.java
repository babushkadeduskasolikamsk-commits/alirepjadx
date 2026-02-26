package com.aliexpress.aer.passport;

import android.net.Uri;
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
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18522y;
import kotlinx.coroutines.C18457p1;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18514w;
import org.jetbrains.annotations.Nullable;
import p465ol.AbstractC19824d;
import sg.AbstractC21542i;
import sg.InterfaceC21538e;
import va0.AbstractC22453h;
import va0.C22471z;

/* loaded from: classes4.dex */
public final class AddPassportOnBoardingStep extends AbstractC19824d implements InterfaceC8163a {

    /* renamed from: h */
    public static final C7180a f22576h = new C7180a(null);

    /* renamed from: d */
    public final InterfaceC5141d f22577d;

    /* renamed from: e */
    public final InterfaceC7187d f22578e;

    /* renamed from: f */
    public final Lazy f22579f;

    /* renamed from: g */
    public final InterfaceC18514w f22580g;

    /* renamed from: com.aliexpress.aer.passport.AddPassportOnBoardingStep$a */
    public static final class C7180a {
        public /* synthetic */ C7180a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7180a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddPassportOnBoardingStep(InterfaceC5141d presenter, InterfaceC7187d personalDataExistRepository) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(personalDataExistRepository, "personalDataExistRepository");
        this.f22577d = presenter;
        this.f22578e = personalDataExistRepository;
        this.f22579f = AbstractC21542i.m69149b(new PropertyReference0Impl(this) { // from class: com.aliexpress.aer.passport.AddPassportOnBoardingStep$navigator$2
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((AddPassportOnBoardingStep) this.receiver).f22577d;
            }
        });
        this.f22580g = AbstractC18522y.m59429b(null, 1, null);
    }

    /* renamed from: l */
    private final InterfaceC21538e m27378l() {
        return (InterfaceC21538e) this.f22579f.getValue();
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
        EventCenter.m30729a().m30735g(this, EventType.build("AddPassportSuggestOnboardingStepScreenClosed", 0));
        m64049f(AbstractC18431j.m59116d(C18457p1.f53675a, null, null, new AddPassportOnBoardingStep$prepare$1(this, null), 3, null));
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: g */
    public void mo22136g() {
        AbstractC18431j.m59116d(C18457p1.f53675a, C18527z0.m59438c(), null, new AddPassportOnBoardingStep$start$1(this, null), 2, null);
    }

    /* renamed from: m */
    public final void m27379m() {
        C22471z c22471z = new C22471z();
        AbstractC22453h.m71695a(c22471z, "isFullscreen", Boolean.TRUE);
        Uri uriBuild = Uri.parse("aliexpress://mixer/open/flow/fullscreen").buildUpon().appendQueryParameter("path", "mobile-layout/addPassportSuggest").appendQueryParameter("interceptors", "[\"mtop\",\"mixer\"]").appendQueryParameter("params", c22471z.m71745a().toString()).build();
        InterfaceC21538e interfaceC21538eM27378l = m27378l();
        Intrinsics.checkNotNull(uriBuild);
        InterfaceC21538e.b.m69138b(interfaceC21538eM27378l, uriBuild, null, null, 6, null);
    }

    @Override // com.aliexpress.service.eventcenter.InterfaceC8163a
    public void onEventHandler(@Nullable EventBean eventBean) {
        Object obj = eventBean != null ? eventBean.object : null;
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get("isFlowFinished") : null;
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        mo22134c(true);
    }
}
