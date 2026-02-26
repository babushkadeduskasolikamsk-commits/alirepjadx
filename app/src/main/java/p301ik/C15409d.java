package p301ik;

import androidx.fragment.app.FragmentActivity;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.geo.onBoarding.SelectAddressOnBoardingStepOldNav;
import com.aliexpress.aer.geo.repository.GeoGetRepositoryImpl;
import com.aliexpress.aer.notifications.onboarding.NotificationOnBoardingStepOldNav;
import com.aliexpress.aer.passport.AddPassportOnBoardingStepOldNav;
import com.aliexpress.aer.passport.PersonalDataExistRepositoryImpl;
import com.aliexpress.framework.manager.shipTo.C7940a;
import kotlin.jvm.internal.Intrinsics;
import p340jr.C17534b;
import p364kf.C17759a;
import p394ll.AbstractC18945c;
import p464ok.C19680b;
import p465ol.C19823c;

/* renamed from: ik.d */
/* loaded from: classes4.dex */
public final class C15409d {

    /* renamed from: a */
    public final FragmentActivity f45493a;

    /* renamed from: b */
    public final NotificationOnBoardingStepOldNav f45494b;

    public C15409d(FragmentActivity hostActivity) {
        Intrinsics.checkNotNullParameter(hostActivity, "hostActivity");
        this.f45493a = hostActivity;
        this.f45494b = new NotificationOnBoardingStepOldNav(hostActivity);
    }

    /* renamed from: d */
    public static final void m53509d(C15409d c15409d) {
        AbstractC18945c.m60850a();
        new C19680b().mo62814a();
        c15409d.f45493a.finish();
    }

    /* renamed from: b */
    public final void m53510b(C19823c c19823c) {
        FragmentActivity fragmentActivity = this.f45493a;
        C7940a c7940a = C7940a.f24493a;
        C4603d.a aVar = C4603d.f16735t;
        c19823c.m64036c(new SelectAddressOnBoardingStepOldNav(fragmentActivity, c7940a, new GeoGetRepositoryImpl(aVar.m19291n()), new C17534b(c7940a)));
        if (C17759a.m57823S()) {
            c19823c.m64036c(new AddPassportOnBoardingStepOldNav(this.f45493a, new PersonalDataExistRepositoryImpl(aVar.m19291n())));
        }
        c19823c.m64036c(this.f45494b);
    }

    /* renamed from: c */
    public final void m53511c() {
        C19823c c19823c = C19823c.f58553a;
        c19823c.m64039f();
        c19823c.m64042i(new C19823c.a() { // from class: ik.c
            @Override // p465ol.C19823c.a
            /* renamed from: a */
            public final void mo53507a() {
                C15409d.m53509d(this.f45492a);
            }
        });
        m53510b(c19823c);
    }
}
