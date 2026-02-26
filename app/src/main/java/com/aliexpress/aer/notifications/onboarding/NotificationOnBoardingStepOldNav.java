package com.aliexpress.aer.notifications.onboarding;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.aliexpress.aer.notifications.onboarding.data.repository.AgreementInfoRepository;
import com.aliexpress.service.app.AbstractC8160a;
import fm.InterfaceC14511a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18457p1;
import p465ol.AbstractC19824d;
import p713wl.InterfaceC22780a;
import p713wl.InterfaceC22782c;

/* loaded from: classes4.dex */
public final class NotificationOnBoardingStepOldNav extends AbstractC19824d {

    /* renamed from: g */
    public static final C7121a f22430g = new C7121a(null);

    /* renamed from: d */
    public final FragmentActivity f22431d;

    /* renamed from: e */
    public final InterfaceC14511a f22432e;

    /* renamed from: f */
    public final InterfaceC22780a f22433f;

    /* renamed from: com.aliexpress.aer.notifications.onboarding.NotificationOnBoardingStepOldNav$a */
    public static final class C7121a {
        public /* synthetic */ C7121a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7121a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationOnBoardingStepOldNav(FragmentActivity hostActivity) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(hostActivity, "hostActivity");
        this.f22431d = hostActivity;
        this.f22432e = InterfaceC14511a.f42893a.m51065a();
        AgreementInfoRepository.Companion companion = AgreementInfoRepository.f22453c;
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        this.f22433f = (InterfaceC22780a) companion.m49732a(contextM30717b);
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: d */
    public void mo22135d() {
        m64049f(AbstractC18431j.m59116d(C18457p1.f53675a, null, null, new NotificationOnBoardingStepOldNav$prepare$1(this, null), 3, null));
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: g */
    public void mo22136g() {
        AbstractC18431j.m59116d(C18457p1.f53675a, null, null, new NotificationOnBoardingStepOldNav$start$1(this, null), 3, null);
    }

    /* renamed from: o */
    public final InterfaceC22782c m27183o() {
        return this.f22433f;
    }
}
