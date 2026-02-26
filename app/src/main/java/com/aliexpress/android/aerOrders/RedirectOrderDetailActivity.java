package com.aliexpress.android.aerOrders;

import android.os.Bundle;
import android.util.Log;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.text.StringsKt;
import p271hi.AbstractC15137a;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;
import ru.aliexpress.buyer.core.activity.CoreActivity;
import s30.C21415i;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, m57991d2 = {"Lcom/aliexpress/android/aerOrders/RedirectOrderDetailActivity;", "Lru/aliexpress/buyer/core/activity/CoreActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "i2", "j2", "", "D", "Ljava/lang/String;", "tag", "OrderIdNotFoundException", "module-aer-orders_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class RedirectOrderDetailActivity extends CoreActivity {

    /* renamed from: D, reason: from kotlin metadata */
    public final String tag;

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Lcom/aliexpress/android/aerOrders/RedirectOrderDetailActivity$OrderIdNotFoundException;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "<init>", "()V", "module-aer-orders_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class OrderIdNotFoundException extends IllegalStateException {
    }

    /* renamed from: com.aliexpress.android.aerOrders.RedirectOrderDetailActivity$a */
    /* loaded from: classes4.dex */
    public static final class C7632a implements InterfaceC22816b {
        public C7632a() {
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
            RedirectOrderDetailActivity.this.finish();
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            RedirectOrderDetailActivity.this.m28974j2();
        }
    }

    public RedirectOrderDetailActivity() {
        super(0, 1, null);
        this.tag = "RedirectOrderDetails";
    }

    /* renamed from: i2 */
    public final void m28973i2() {
        if (C7039f.f22165a.mo26839a()) {
            m28974j2();
        } else {
            AbstractC22815a.m72456b(this, new C7632a());
        }
    }

    /* renamed from: j2 */
    public final void m28974j2() {
        String strM52868a = AbstractC15137a.m52868a(this, "orderId");
        String strM52868a2 = AbstractC15137a.m52868a(this, "mixerId");
        if (strM52868a2 == null) {
            strM52868a2 = "mixerIdValue";
        }
        if (strM52868a == null || StringsKt.isBlank(strM52868a)) {
            C21415i.m68740b().m68743e(new OrderIdNotFoundException());
            finish();
            Log.e(this.tag, "Redirect failed. OrderId not found");
            return;
        }
        MixerArgs.Builder builder = new MixerArgs.Builder("/mobile-layout/order-details-redesign23");
        builder.m20734o("{\"orderId\":\"" + strM52868a + "\"}");
        builder.m20727h(new MixerArgs.Builder.C4989a("OrderDetail", true));
        builder.m20733n(MapsKt.mapOf(TuplesKt.m57998to("mixerId", strM52868a2), TuplesKt.m57998to("isNeedDisplayTabbar", Boolean.TRUE)));
        Nav.m30740h(this).m30750D(builder.m20723c(MixerArgs.Builder.ScreenType.FULLSCREEN));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m28973i2();
        finish();
    }
}
