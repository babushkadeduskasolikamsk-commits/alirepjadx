package com.aliexpress.aer.notifications.onboarding;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt;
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
public final class NotificationOnboardingStep extends AbstractC19824d {

    /* renamed from: g */
    public static final C7123a f22434g = new C7123a(null);

    /* renamed from: d */
    public final FragmentActivity f22435d;

    /* renamed from: e */
    public final InterfaceC14511a f22436e;

    /* renamed from: f */
    public final InterfaceC22780a f22437f;

    /* renamed from: com.aliexpress.aer.notifications.onboarding.NotificationOnboardingStep$a */
    public static final class C7123a {
        public /* synthetic */ C7123a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7123a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationOnboardingStep(InterfaceC5141d presenter) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.f22435d = PresenterExtensionsKt.m20984j(presenter);
        this.f22436e = InterfaceC14511a.f42893a.m51065a();
        AgreementInfoRepository.Companion companion = AgreementInfoRepository.f22453c;
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        this.f22437f = (InterfaceC22780a) companion.m49732a(contextM30717b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public final InterfaceC22782c m27191o() {
        return this.f22437f;
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: d */
    public void mo22135d() {
        m64049f(AbstractC18431j.m59116d(C18457p1.f53675a, null, null, new NotificationOnboardingStep$prepare$1(this, null), 3, null));
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: g */
    public void mo22136g() {
        AbstractC18431j.m59116d(C18457p1.f53675a, null, null, new NotificationOnboardingStep$start$1(this, null), 3, null);
    }
}
