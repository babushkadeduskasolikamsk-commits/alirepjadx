package com.aliexpress.module.navigation;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import com.adjust.sdk.Constants;
import com.aliexpress.service.nav.Nav;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import p317j0.InterfaceC17370c;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m57991d2 = {"Lcom/aliexpress/module/navigation/AEDispatcherReviewsCreate;", "Lcom/aliexpress/module/navigation/AEDispatcher;", "", Constants.DEEPLINK, "<init>", "(Ljava/lang/String;)V", "Lj0/c;", "webView", "Landroid/app/Activity;", "activity", "url", "", "l", "(Lj0/c;Landroid/app/Activity;Ljava/lang/String;)V", "e", "Ljava/lang/String;", "module-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAEDispatcherReviews.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AEDispatcherReviews.kt\ncom/aliexpress/module/navigation/AEDispatcherReviewsCreate\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,62:1\n37#2:63\n36#2,3:64\n*S KotlinDebug\n*F\n+ 1 AEDispatcherReviews.kt\ncom/aliexpress/module/navigation/AEDispatcherReviewsCreate\n*L\n32#1:63\n32#1:64,3\n*E\n"})
/* loaded from: classes.dex */
public final class AEDispatcherReviewsCreate extends AEDispatcher {

    /* renamed from: e, reason: from kotlin metadata */
    public final String deeplink;

    public AEDispatcherReviewsCreate(String deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        this.deeplink = deeplink;
    }

    /* renamed from: o */
    public static final boolean m30120o(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !Intrinsics.areEqual(it, "null");
    }

    @Override // com.aliexpress.module.navigation.AEDispatcher
    /* renamed from: l */
    public void mo30092l(InterfaceC17370c webView, Activity activity, String url) {
        Sequence sequenceSplitToSequence$default;
        Sequence sequenceFilter;
        Set set;
        Uri uri = Uri.parse(url);
        String queryParameter = uri.getQueryParameter("orderLineId");
        String queryParameter2 = uri.getQueryParameter("orderId");
        String queryParameter3 = uri.getQueryParameter("rating");
        boolean z11 = Boolean.parseBoolean(uri.getQueryParameter("fromPush"));
        String queryParameter4 = uri.getQueryParameter("from");
        boolean zContains = uri.getPathSegments().contains("additional");
        String queryParameter5 = uri.getQueryParameter("mixerId");
        String[] strArr = (queryParameter5 == null || (sequenceSplitToSequence$default = StringsKt.splitToSequence$default((CharSequence) queryParameter5, new String[]{","}, false, 0, 6, (Object) null)) == null || (sequenceFilter = SequencesKt.filter(sequenceSplitToSequence$default, new Function1() { // from class: com.aliexpress.module.navigation.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AEDispatcherReviewsCreate.m30120o((String) obj));
            }
        })) == null || (set = SequencesKt.toSet(sequenceFilter)) == null) ? null : (String[]) set.toArray(new String[0]);
        Bundle bundle = new Bundle();
        bundle.putString("order_line_id", queryParameter);
        bundle.putString("order_id", queryParameter2);
        bundle.putString("rating", queryParameter3);
        bundle.putBoolean("additional", zContains);
        bundle.putBoolean("fromPush", z11);
        bundle.putStringArray("mixerId", strArr);
        bundle.putString("from", queryParameter4);
        Nav.m30740h(activity).m30754H("android.intent.category.DEFAULT").m30755I(bundle).m30750D(this.deeplink);
    }
}
