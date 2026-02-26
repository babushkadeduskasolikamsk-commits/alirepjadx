package com.aliexpress.app.navigation;

import android.app.Application;
import android.os.Bundle;
import com.alibaba.aliexpress.android.search.nav.SuggestsScreenInterceptor;
import com.alibaba.aliexpresshd.channels.BigSaveCoordinator;
import com.alibaba.aliexpresshd.channels.ChannelGlobalInterceptor;
import com.alibaba.aliexpresshd.channels.ChoiceInterceptor;
import com.alibaba.aliexpresshd.channels.DisneylandCoordinator;
import com.alibaba.aliexpresshd.channels.FlashDealGlobalInterceptor;
import com.alibaba.aliexpresshd.channels.FlashDealInnerInterceptor;
import com.alibaba.aliexpresshd.channels.MainVenueCoordinator;
import com.alibaba.aliexpresshd.channels.OnePNNInterceptor;
import com.alibaba.aliexpresshd.qna.QnaInterceptor;
import com.aliexpress.aer.core.analytics.navigation.AnalyticsInterceptor;
import com.aliexpress.aer.core.mixer.experimental.MixerCoordinator;
import com.aliexpress.aer.core.navigation.presenter.C5144g;
import com.aliexpress.aer.core.redirect.GoToInterceptor;
import com.aliexpress.aer.core.redirect.NetworkRedirectCoordinator;
import com.aliexpress.aer.delivery.address.navigation.MapDeliveryAddressCoordinator;
import com.aliexpress.aer.gid.GidRedirectInterceptor;
import com.aliexpress.aer.home.HomeCoordinator;
import com.aliexpress.aer.module.onboarding.OnboardingQueueAppendCoordinator;
import com.aliexpress.aer.module.onboarding.OnboardingQueueCancelCoordinator;
import com.aliexpress.aer.module.onboarding.OnboardingQueueInsertCoordinator;
import com.aliexpress.aer.module.reviews.gallery.coordinator.ReviewsGalleryCoordinator;
import com.aliexpress.aer.notifications.settings.platform.presentation.p081ui.NotificationSettingsCoordinator;
import com.aliexpress.aer.passport.PassportFormInterceptor;
import com.aliexpress.aer.reviews.list.coordinator.ReviewsListCoordinator;
import com.aliexpress.aer.reviews.product.coordinator.ReviewDeliveryCreateCoordinator;
import com.aliexpress.aer.reviews.product.coordinator.ReviewProductCreateCoordinator;
import com.aliexpress.aer.reviews.product.interceptor.RedirectFusionReviewsListInterceptor;
import com.aliexpress.aer.reviews.product.interceptor.RedirectPushAddReviewInterceptor;
import com.aliexpress.aer.reviews.product.interceptor.RedirectReviewCreateInterceptor;
import com.aliexpress.aer.search.CategoriesListCoordinator;
import com.aliexpress.aer.search.SearchResultInterceptor;
import com.aliexpress.aer.search.image.MainCameraCoordinator;
import com.aliexpress.aer.search.image.result.SearchByPhotoResultsCoordinator;
import com.aliexpress.aer.webview.presentation.coordinator.AerInAppBrowserCoordinator;
import com.aliexpress.aer.webview.presentation.navigation.interceptor.AerInAppBrowserStoreOrShopInterceptor;
import com.aliexpress.aer.wishlist.tools.SharedWishlistInterceptor;
import com.aliexpress.aer.wishlist.tools.WishlistInterceptor;
import com.aliexpress.android.aerOrders.RedirectOrderDetailsInterceptor;
import com.aliexpress.android.aerOrders.RedirectOrderListInterceptor;
import com.aliexpress.module.imagesearch.irp.IrpActivityInterceptor;
import com.aliexpress.module.logout.LogoutCoordinator;
import com.aliexpress.module.profile.ProfileCoordinator;
import com.aliexpress.module.profileSettings.ProfileSettingsInterceptor;
import com.aliexpress.module.qrcode.view.QRCodeImageSearchInterceptor;
import com.aliexpress.module.settings.aboutApp.AboutAppCoordinator;
import com.aliexpress.module.shopcart.CartCoordinator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.aer.module.aer.pdp.redesign.interceptor.PdpInterceptor;
import ru.aliexpress.aer.module.aer.pdp.redesign.interceptor.PdpModalInterceptor;
import ru.aliexpress.aer.module.aer.promotions.PromotionInterceptor;
import ru.aliexpress.buyer.core.p566ug.affiliate.AffiliateReporterInterceptor;
import sg.C21540g;
import sj.C21572q;

/* renamed from: com.aliexpress.app.navigation.m */
/* loaded from: classes.dex */
public final class C7810m {

    /* renamed from: a */
    public static final C7810m f23940a = new C7810m();

    /* renamed from: c */
    public static final C21572q m29391c(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<unused var>");
        return new C21572q(null, false, 2, null);
    }

    /* renamed from: b */
    public final void m29392b(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        C5144g.m21016i(NavigationLocaleActivity.class);
        C5144g.m21015h(new Function1() { // from class: com.aliexpress.app.navigation.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C7810m.m29391c((Bundle) obj);
            }
        });
        C21540g c21540g = C21540g.f63831a;
        C21540g.m69142f(new C7798a(application));
        C21540g.m69143g(new FallbackCoordinator(new AerInAppBrowserCoordinator()));
        C21540g.m69141e(new LoggingInterceptor());
        C21540g.m69141e(new AntiAttackNavigationInterceptor());
        C21540g.m69141e(new SessionVerifyInterceptor());
        C21540g.m69141e(new AffiliateReporterInterceptor());
        C21540g.m69141e(new AnalyticsInterceptor());
        C21540g.m69141e(new LoginInterceptor());
        C21540g.m69141e(new GoToInterceptor());
        C21540g.m69141e(new IntentSchemeInterceptor());
        C21540g.m69141e(new PdpInterceptor());
        C21540g.m69141e(new RedirectOrderListInterceptor());
        C21540g.m69141e(new RedirectOrderDetailsInterceptor());
        C21540g.m69141e(new WishlistInterceptor());
        C21540g.m69141e(new SharedWishlistInterceptor());
        C21540g.m69141e(new ChannelGlobalInterceptor());
        C21540g.m69141e(new OnePNNInterceptor());
        C21540g.m69141e(new ChoiceInterceptor());
        C21540g.m69141e(new FlashDealInnerInterceptor());
        C21540g.m69141e(new FlashDealGlobalInterceptor());
        C21540g.m69141e(new GidRedirectInterceptor());
        C21540g.m69141e(new StarsInterceptor());
        C21540g.m69141e(new ProfileSettingsInterceptor());
        C21540g.m69141e(new RedirectFusionReviewsListInterceptor());
        C21540g.m69141e(new RedirectPushAddReviewInterceptor());
        C21540g.m69141e(new RedirectReviewCreateInterceptor());
        C21540g.m69141e(new PdpModalInterceptor());
        C21540g.m69141e(new PromotionInterceptor());
        C21540g.m69141e(new IrpActivityInterceptor());
        C21540g.m69141e(new QRCodeImageSearchInterceptor());
        C21540g.m69141e(new SuggestsScreenInterceptor());
        C21540g.m69141e(new ChatInterceptor());
        C21540g.m69141e(new SearchResultInterceptor());
        C21540g.m69141e(new QnaInterceptor());
        C21540g.m69141e(new PassportFormInterceptor());
        C21540g.m69141e(new AerInAppBrowserStoreOrShopInterceptor());
        C21540g.m69140d(new MixerCoordinator());
        C21540g.m69140d(new AboutAppCoordinator());
        C21540g.m69140d(new NotificationSettingsCoordinator());
        C21540g.m69140d(new MapDeliveryAddressCoordinator());
        C21540g.m69140d(new ReturnToAppCoordinator());
        C21540g.m69140d(new CartCoordinator());
        C21540g.m69140d(new NetworkRedirectCoordinator());
        C21540g.m69140d(new LogoutCoordinator());
        C21540g.m69140d(new ProfileCoordinator());
        C21540g.m69140d(new ReviewsListCoordinator());
        C21540g.m69140d(new ReviewProductCreateCoordinator());
        C21540g.m69140d(new ReviewDeliveryCreateCoordinator());
        C21540g.m69140d(new ReviewsGalleryCoordinator());
        C21540g.m69140d(new MainCameraCoordinator());
        C21540g.m69140d(new SearchByPhotoResultsCoordinator());
        C21540g.m69140d(new HomeCoordinator());
        C21540g.m69140d(new CategoriesListCoordinator());
        C21540g.m69140d(new DisneylandCoordinator());
        C21540g.m69140d(new BigSaveCoordinator());
        C21540g.m69140d(new MainVenueCoordinator());
        C21540g.m69140d(new AerInAppBrowserCoordinator());
        C7812o c7812o = new C7812o();
        C21540g.m69140d(new OnboardingQueueAppendCoordinator(c7812o));
        C21540g.m69140d(new OnboardingQueueInsertCoordinator(c7812o));
        C21540g.m69140d(new OnboardingQueueCancelCoordinator());
    }
}
