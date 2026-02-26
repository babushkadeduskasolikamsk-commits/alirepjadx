package com.aliexpress.module.navigation.onboarding.dispatcher;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.aliexpress.module.navigation.AEDispatcher;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import p317j0.InterfaceC17370c;
import p465ol.AbstractC19824d;
import p465ol.C19823c;
import rs.AbstractC20868a;

@Metadata(m57990d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m57991d2 = {"Lcom/aliexpress/module/navigation/onboarding/dispatcher/OnBoardingQueueInsertDispatcher;", "Lcom/aliexpress/module/navigation/AEDispatcher;", "<init>", "()V", "Lj0/c;", "webView", "Landroid/app/Activity;", "activity", "Landroid/content/Context;", "context", "", "url", "", "k", "(Lj0/c;Landroid/app/Activity;Landroid/content/Context;Ljava/lang/String;)V", "e", "a", "module-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class OnBoardingQueueInsertDispatcher extends AEDispatcher {
    @Override // com.aliexpress.module.navigation.AEDispatcher
    /* renamed from: k */
    public void mo30107k(InterfaceC17370c webView, Activity activity, Context context, String url) {
        Uri uri;
        String queryParameter;
        if ((activity instanceof FragmentActivity) && (queryParameter = (uri = Uri.parse(url)).getQueryParameter("stepKey")) != null) {
            String queryParameter2 = uri.getQueryParameter("index");
            Integer intOrNull = queryParameter2 != null ? StringsKt.toIntOrNull(queryParameter2) : null;
            AbstractC19824d abstractC19824dM66760b = AbstractC20868a.m66760b(queryParameter, (FragmentActivity) activity, null, 4, null);
            if (abstractC19824dM66760b == null) {
                return;
            }
            if (intOrNull != null) {
                C19823c.f58553a.m64035b(intOrNull.intValue(), abstractC19824dM66760b);
            } else {
                C19823c.f58553a.m64036c(abstractC19824dM66760b);
            }
        }
    }
}
