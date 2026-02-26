package com.aliexpress.aer.wishlist.tools;

import android.net.Uri;
import android.os.Bundle;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;
import ru.aliexpress.buyer.core.activity.CoreActivity;
import s30.C21415i;

@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u000b2\u00020\u0001:\u0003\f\r\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003¨\u0006\u000f"}, m57991d2 = {"Lcom/aliexpress/aer/wishlist/tools/WishListRedirectActivity;", "Lru/aliexpress/buyer/core/activity/CoreActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "j2", "i2", "D", "UserAuthorizedOldWishListDeeplinkHandled", "UserUnauthorizedFromOldWishListDeeplinkHandled", "a", "module-wishlist-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class WishListRedirectActivity extends CoreActivity {

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Lcom/aliexpress/aer/wishlist/tools/WishListRedirectActivity$UserAuthorizedOldWishListDeeplinkHandled;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "<init>", "()V", "module-wishlist-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class UserAuthorizedOldWishListDeeplinkHandled extends RuntimeException {
        public UserAuthorizedOldWishListDeeplinkHandled() {
            super("Handle old wishlist deeplink with user authorized");
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Lcom/aliexpress/aer/wishlist/tools/WishListRedirectActivity$UserUnauthorizedFromOldWishListDeeplinkHandled;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "<init>", "()V", "module-wishlist-tools_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class UserUnauthorizedFromOldWishListDeeplinkHandled extends RuntimeException {
        public UserUnauthorizedFromOldWishListDeeplinkHandled() {
            super("Handle old wishlist deeplink with user unauthorized");
        }
    }

    /* renamed from: com.aliexpress.aer.wishlist.tools.WishListRedirectActivity$b */
    /* loaded from: classes4.dex */
    public static final class C7627b implements InterfaceC22816b {
        public C7627b() {
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            WishListRedirectActivity.this.m28965i2();
        }
    }

    public WishListRedirectActivity() {
        super(0, 1, null);
    }

    /* renamed from: i2 */
    public final void m28965i2() {
        Bundle extras = getIntent().getExtras();
        String string = extras != null ? extras.getString("analyticsPageName", "Favourites") : null;
        String string2 = new JSONObject(MapsKt.mapOf(TuplesKt.m57998to("analyticsPageName", string != null ? string : "Favourites"))).toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        String string3 = Uri.parse("aliexpress://mixer/open/flow/fullscreen").buildUpon().appendQueryParameter("path", "mobile-layout/profile/wishlist").appendQueryParameter("interceptors", "[\"mtop\",\"mixer\"]").appendQueryParameter("params", string2).build().toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        Nav.m30740h(this).m30750D(string3);
    }

    /* renamed from: j2 */
    public final void m28966j2() {
        AbstractC22815a.m72456b(this, new C7627b());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (C7039f.f22165a.mo26839a()) {
            C21415i.m68740b().m68743e(new UserAuthorizedOldWishListDeeplinkHandled());
            m28965i2();
        } else {
            C21415i.m68740b().m68743e(new UserUnauthorizedFromOldWishListDeeplinkHandled());
            m28966j2();
        }
        finish();
    }
}
