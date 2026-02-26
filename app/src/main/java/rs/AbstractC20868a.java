package rs;

import androidx.fragment.app.FragmentActivity;
import bj.C3410b;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.geo.onBoarding.ConfirmGeoOnBoardingStepOldNav;
import com.aliexpress.aer.geo.onBoarding.SelectAddressOnBoardingStepOldNav;
import com.aliexpress.aer.geo.repository.GeoGetRepositoryImpl;
import com.aliexpress.aer.inappupdate.AppUpdateOnBoardingStepOldNav;
import com.aliexpress.aer.loyalty.platform.onboarding.C7041a;
import com.aliexpress.aer.notifications.onboarding.NotificationOnBoardingStepOldNav;
import com.aliexpress.aer.notifications.permission.NotificationPermissionStepOldNav;
import com.aliexpress.aer.passport.AddPassportOnBoardingStepOldNav;
import com.aliexpress.aer.passport.PersonalDataExistRepositoryImpl;
import com.aliexpress.framework.manager.shipTo.C7940a;
import kotlin.jvm.internal.Intrinsics;
import p340jr.C17534b;
import p465ol.AbstractC19824d;

/* renamed from: rs.a */
/* loaded from: classes.dex */
public abstract class AbstractC20868a {
    /* renamed from: a */
    public static final AbstractC19824d m66759a(String key, FragmentActivity activity, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(activity, "activity");
        switch (key.hashCode()) {
            case -900793262:
                if (key.equals("mediaKit")) {
                    return new C7041a(activity, obj);
                }
                return null;
            case 200421664:
                if (key.equals("updateAppVersion")) {
                    return new AppUpdateOnBoardingStepOldNav(activity);
                }
                return null;
            case 779739650:
                if (key.equals("notificationsAgreement")) {
                    return new NotificationPermissionStepOldNav(activity);
                }
                return null;
            case 897711654:
                if (key.equals("geoConfirmation")) {
                    return new ConfirmGeoOnBoardingStepOldNav(activity, new C3410b(), new C17534b(C7940a.f24493a));
                }
                return null;
            case 1272354024:
                if (key.equals("notifications")) {
                    return new NotificationOnBoardingStepOldNav(activity);
                }
                return null;
            case 1631761057:
                if (!key.equals("geoAddressList")) {
                    return null;
                }
                C7940a c7940a = C7940a.f24493a;
                return new SelectAddressOnBoardingStepOldNav(activity, c7940a, new GeoGetRepositoryImpl(C4603d.f16735t.m19291n()), new C17534b(c7940a));
            case 2054155313:
                if (key.equals("addPassportSuggest")) {
                    return new AddPassportOnBoardingStepOldNav(activity, new PersonalDataExistRepositoryImpl(C4603d.f16735t.m19291n()));
                }
                return null;
            default:
                return null;
        }
    }

    /* renamed from: b */
    public static /* synthetic */ AbstractC19824d m66760b(String str, FragmentActivity fragmentActivity, Object obj, int i11, Object obj2) {
        if ((i11 & 4) != 0) {
            obj = null;
        }
        return m66759a(str, fragmentActivity, obj);
    }
}
