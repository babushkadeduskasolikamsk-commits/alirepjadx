package com.aliexpress.android.aerOrders;

import android.net.Uri;
import android.os.Bundle;
import com.aliexpress.aer.core.utils.C5294f;
import com.aliexpress.aer.core.utils.C5296h;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;
import ru.aliexpress.buyer.core.activity.CoreActivity;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 \u00172\u00020\u0001:\u0002\u0018\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0012¨\u0006\u001a"}, m57991d2 = {"Lcom/aliexpress/android/aerOrders/RedirectOrderListActivity;", "Lru/aliexpress/buyer/core/activity/CoreActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lkotlin/Function0;", "onAuthChecked", "i2", "(Lkotlin/jvm/functions/Function0;)V", "n2", "p2", "o2", "", "k2", "()Z", "j2", "hasOrderId", "l2", "isListForFeedback", "D", "a", "b", "module-aer-orders_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nRedirectOrderListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RedirectOrderListActivity.kt\ncom/aliexpress/android/aerOrders/RedirectOrderListActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n1#2:117\n*E\n"})
/* loaded from: classes.dex */
public final class RedirectOrderListActivity extends CoreActivity {

    /* renamed from: com.aliexpress.android.aerOrders.RedirectOrderListActivity$b */
    /* loaded from: classes4.dex */
    public static final class C7634b {

        /* renamed from: a */
        public static final C7634b f23650a = new C7634b();

        /* renamed from: a */
        public final String m28992a(String str) {
            String str2;
            if (str != null) {
                str2 = "{\"tab\":\"" + str + "\"}";
            } else {
                str2 = "";
            }
            return C5296h.m21563b(C5296h.m21563b(C5296h.m21563b(new C5296h("aliexpress://mixer/open/flow/fullscreen?interceptors=%5B%22mtop%22%2C%22mixer%22%5D"), "path", "/mobile-layout/" + C5294f.m21557j().m21517b(), false, 4, null), "query", str2, false, 4, null), "params", "{\"analyticsPageName\":\"OrderList\",\"mixerId\":\"mixerIdValue\",\"isNeedDisplayTabbar\":true}", false, 4, null).m21565c();
        }
    }

    /* renamed from: com.aliexpress.android.aerOrders.RedirectOrderListActivity$c */
    /* loaded from: classes4.dex */
    public static final class C7635c implements InterfaceC22816b {

        /* renamed from: a */
        public final /* synthetic */ Function0 f23651a;

        /* renamed from: b */
        public final /* synthetic */ RedirectOrderListActivity f23652b;

        public C7635c(Function0 function0, RedirectOrderListActivity redirectOrderListActivity) {
            this.f23651a = function0;
            this.f23652b = redirectOrderListActivity;
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
            this.f23652b.finish();
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            this.f23651a.invoke();
        }
    }

    public RedirectOrderListActivity() {
        super(0, 1, null);
    }

    /* renamed from: m2 */
    public static final Unit m28984m2(RedirectOrderListActivity redirectOrderListActivity) {
        if (redirectOrderListActivity.m28988l2()) {
            redirectOrderListActivity.m28989n2();
        } else if (redirectOrderListActivity.m28986j2()) {
            redirectOrderListActivity.m28990o2();
        } else {
            redirectOrderListActivity.m28991p2();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: i2 */
    public final void m28985i2(Function0 onAuthChecked) {
        if (C7039f.f22165a.mo26839a()) {
            onAuthChecked.invoke();
        } else {
            AbstractC22815a.m72456b(this, new C7635c(onAuthChecked, this));
        }
    }

    /* renamed from: j2 */
    public final boolean m28986j2() {
        String path;
        Uri data = getIntent().getData();
        if (data == null || (path = data.getPath()) == null) {
            return false;
        }
        return new Regex("/order-list/\\d+").matches(path);
    }

    /* renamed from: k2 */
    public final boolean m28987k2() {
        String host;
        Uri data;
        String path;
        Uri data2 = getIntent().getData();
        return (data2 == null || (host = data2.getHost()) == null || !StringsKt.contains$default((CharSequence) host, (CharSequence) "feedback.aliexpress.ru", false, 2, (Object) null) || (data = getIntent().getData()) == null || (path = data.getPath()) == null || !StringsKt.contains$default((CharSequence) path, (CharSequence) "management/feedbackBuyerList.htm", false, 2, (Object) null)) ? false : true;
    }

    /* renamed from: l2 */
    public final boolean m28988l2() {
        if (Intrinsics.areEqual(getIntent().getStringExtra("ORDERLIST_TYPE"), "aeWaitBuyerFeedbackOrders")) {
            return true;
        }
        Uri data = getIntent().getData();
        return Intrinsics.areEqual(data != null ? data.getQueryParameter("ORDERLIST_TYPE") : null, "aeWaitBuyerFeedbackOrders") || m28987k2();
    }

    /* renamed from: n2 */
    public final void m28989n2() {
        Nav.m30740h(this).m30750D("aliexpress://mixer/open/flow/fullscreen?path=mobile-layout%2Fmy-reviews&interceptors=%5B%22mtop%22%2C%22mixer%22%5D&params=%7B%22analyticsPageName%22%3A%22My_Reviews%22%7D");
    }

    /* renamed from: o2 */
    public final void m28990o2() {
        Uri data = getIntent().getData();
        String path = data != null ? data.getPath() : null;
        if (path == null) {
            throw new IllegalArgumentException("Path can not be null after hasOrderId() check");
        }
        Nav.m30740h(this).m30750D(C5296h.m21563b(C5296h.m21563b(new C5296h("aliexpress://mixer/open/flow/fullscreen?interceptors=%5B%22mtop%22%2C%22mixer%22%5D&params=%7B%22reloadOnAppear%22%3Atrue%2C%22analyticsPageName%22%3A%22OrderDetail%22%2C%22mixerId%22%3A%20%22mixerIdValue%22%2C%22isNeedDisplayTabbar%22%3Atrue%7D"), "path", "/mobile-layout/order-details-redesign23", false, 4, null), "query", "{\"orderId\":\"" + StringsKt.substringAfter$default(path, "order-list/", (String) null, 2, (Object) null) + "\",\"orderSource\":\"GlobalTrade\"}", false, 4, null).m21565c());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m28985i2(new Function0() { // from class: com.aliexpress.android.aerOrders.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RedirectOrderListActivity.m28984m2(this.f23659a);
            }
        });
        finish();
    }

    /* renamed from: p2 */
    public final void m28991p2() {
        Nav.m30740h(this).m30750D(C7634b.f23650a.m28992a(getIntent().getStringExtra("ORDERLIST_TAB")));
    }
}
