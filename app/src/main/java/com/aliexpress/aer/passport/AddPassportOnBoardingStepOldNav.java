package com.aliexpress.aer.passport;

import android.app.Activity;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import com.aliexpress.service.nav.Nav;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18522y;
import kotlinx.coroutines.C18457p1;
import kotlinx.coroutines.InterfaceC18514w;
import org.jetbrains.annotations.Nullable;
import p465ol.AbstractC19824d;
import va0.AbstractC22453h;
import va0.C22471z;

/* loaded from: classes4.dex */
public final class AddPassportOnBoardingStepOldNav extends AbstractC19824d implements InterfaceC8163a {

    /* renamed from: g */
    public static final C7181a f22581g = new C7181a(null);

    /* renamed from: d */
    public final FragmentActivity f22582d;

    /* renamed from: e */
    public final InterfaceC7187d f22583e;

    /* renamed from: f */
    public final InterfaceC18514w f22584f;

    /* renamed from: com.aliexpress.aer.passport.AddPassportOnBoardingStepOldNav$a */
    public static final class C7181a {
        public /* synthetic */ C7181a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7181a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddPassportOnBoardingStepOldNav(FragmentActivity hostActivity, InterfaceC7187d personalDataExistRepository) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(hostActivity, "hostActivity");
        Intrinsics.checkNotNullParameter(personalDataExistRepository, "personalDataExistRepository");
        this.f22582d = hostActivity;
        this.f22583e = personalDataExistRepository;
        this.f22584f = AbstractC18522y.m59429b(null, 1, null);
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
        m64049f(AbstractC18431j.m59116d(C18457p1.f53675a, null, null, new AddPassportOnBoardingStepOldNav$prepare$1(this, null), 3, null));
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: g */
    public void mo22136g() {
        AbstractC18431j.m59116d(C18457p1.f53675a, null, null, new AddPassportOnBoardingStepOldNav$start$1(this, null), 3, null);
    }

    /* renamed from: l */
    public final void m27384l(Activity activity) {
        C22471z c22471z = new C22471z();
        AbstractC22453h.m71695a(c22471z, "isFullscreen", Boolean.TRUE);
        String string = Uri.parse("aliexpress://mixer/open/flow/fullscreen").buildUpon().appendQueryParameter("path", "mobile-layout/addPassportSuggest").appendQueryParameter("interceptors", "[\"mtop\",\"mixer\"]").appendQueryParameter("params", c22471z.m71745a().toString()).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Nav.m30740h(activity).m30750D(string);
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
