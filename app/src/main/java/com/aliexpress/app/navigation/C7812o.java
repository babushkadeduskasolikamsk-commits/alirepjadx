package com.aliexpress.app.navigation;

import bj.C3410b;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.geo.onBoarding.ConfirmGeoOnboardingStep;
import com.aliexpress.aer.geo.onBoarding.SelectAddressOnboardingStep;
import com.aliexpress.aer.geo.repository.GeoGetRepositoryImpl;
import com.aliexpress.aer.inappupdate.AppUpdateOnboardingStep;
import com.aliexpress.aer.loyalty.platform.onboarding.MediaKitOnboardingStep;
import com.aliexpress.aer.module.onboarding.InterfaceC7046a;
import com.aliexpress.aer.notifications.onboarding.NotificationOnboardingStep;
import com.aliexpress.aer.notifications.permission.NotificationPermissionStep;
import com.aliexpress.aer.passport.AddPassportOnBoardingStep;
import com.aliexpress.aer.passport.PersonalDataExistRepositoryImpl;
import com.aliexpress.framework.manager.shipTo.C7940a;
import kotlin.jvm.internal.Intrinsics;
import p340jr.C17534b;
import p465ol.AbstractC19824d;

/* renamed from: com.aliexpress.app.navigation.o */
/* loaded from: classes4.dex */
public final class C7812o implements InterfaceC7046a {
    @Override // com.aliexpress.aer.module.onboarding.InterfaceC7046a
    /* renamed from: a */
    public AbstractC19824d mo26880a(String key, InterfaceC5141d presenter, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        switch (key.hashCode()) {
            case -900793262:
                if (key.equals("mediaKit")) {
                    return new MediaKitOnboardingStep(presenter, obj);
                }
                return null;
            case 200421664:
                if (key.equals("updateAppVersion")) {
                    return new AppUpdateOnboardingStep(presenter);
                }
                return null;
            case 779739650:
                if (key.equals("notificationsAgreement")) {
                    return new NotificationPermissionStep(presenter);
                }
                return null;
            case 897711654:
                if (key.equals("geoConfirmation")) {
                    return new ConfirmGeoOnboardingStep(presenter, new C3410b(), new C17534b(C7940a.f24493a));
                }
                return null;
            case 1272354024:
                if (key.equals("notifications")) {
                    return new NotificationOnboardingStep(presenter);
                }
                return null;
            case 1631761057:
                if (!key.equals("geoAddressList")) {
                    return null;
                }
                C7940a c7940a = C7940a.f24493a;
                return new SelectAddressOnboardingStep(presenter, c7940a, new GeoGetRepositoryImpl(C4603d.f16735t.m19291n()), new C17534b(c7940a));
            case 2054155313:
                if (key.equals("addPassportSuggest")) {
                    return new AddPassportOnBoardingStep(presenter, new PersonalDataExistRepositoryImpl(C4603d.f16735t.m19291n()));
                }
                return null;
            default:
                return null;
        }
    }
}
