package com.aliexpress.module.navigation;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import com.adjust.sdk.Constants;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p317j0.InterfaceC17370c;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m57991d2 = {"Lcom/aliexpress/module/navigation/AEDispatcherReviewsPushRedirect;", "Lcom/aliexpress/module/navigation/AEDispatcher;", "", Constants.DEEPLINK, "<init>", "(Ljava/lang/String;)V", "Lj0/c;", "webView", "Landroid/app/Activity;", "activity", "url", "", "l", "(Lj0/c;Landroid/app/Activity;Ljava/lang/String;)V", "e", "Ljava/lang/String;", "module-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class AEDispatcherReviewsPushRedirect extends AEDispatcher {

    /* renamed from: e, reason: from kotlin metadata */
    public final String deeplink;

    public AEDispatcherReviewsPushRedirect(String deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        this.deeplink = deeplink;
    }

    @Override // com.aliexpress.module.navigation.AEDispatcher
    /* renamed from: l */
    public void mo30092l(InterfaceC17370c webView, Activity activity, String url) {
        String queryParameter = Uri.parse(url).getQueryParameter("orderLineId");
        Bundle bundle = new Bundle();
        bundle.putString("order_line_id", queryParameter);
        Nav.m30740h(activity).m30754H("android.intent.category.DEFAULT").m30755I(bundle).m30750D(this.deeplink);
    }
}
