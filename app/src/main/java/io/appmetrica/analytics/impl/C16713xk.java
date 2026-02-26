package io.appmetrica.analytics.impl;

import android.annotation.TargetApi;
import android.content.Context;
import android.telephony.SubscriptionInfo;
import io.appmetrica.analytics.coreapi.internal.annotations.DoNotInline;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import p449o5.C19568a;

@DoNotInline
@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\t"}, m57991d2 = {"Lio/appmetrica/analytics/impl/xk;", "", "Landroid/content/Context;", "context", "", "Lio/appmetrica/analytics/impl/qk;", "a", "<init>", "()V", "analytics_binaryProdRelease"}, m57992k = 1, m57993mv = {1, 6, 0})
@TargetApi(23)
/* renamed from: io.appmetrica.analytics.impl.xk */
/* loaded from: classes6.dex */
public final class C16713xk {

    /* renamed from: a */
    @NotNull
    public static final C16713xk f48869a = new C16713xk();

    private C16713xk() {
    }

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final List<C16538qk> m55569a(@NotNull Context context) {
        List list = (List) SystemServiceUtils.accessSystemServiceByNameSafely(context, "telephony_subscription_service", "getting active subcription info list", "SubscriptionManager", C16688wk.f48831a);
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SubscriptionInfo subscriptionInfoM62596a = C19568a.m62596a(it.next());
            Integer numM55586a = AndroidUtils.isApiAchieved(29) ? C16738yk.m55586a(subscriptionInfoM62596a) : Integer.valueOf(subscriptionInfoM62596a.getMcc());
            Integer numM55587b = AndroidUtils.isApiAchieved(29) ? C16738yk.m55587b(subscriptionInfoM62596a) : Integer.valueOf(subscriptionInfoM62596a.getMnc());
            boolean z11 = subscriptionInfoM62596a.getDataRoaming() == 1;
            CharSequence carrierName = subscriptionInfoM62596a.getCarrierName();
            arrayList.add(new C16538qk(numM55586a, numM55587b, z11, carrierName != null ? carrierName.toString() : null));
        }
        return arrayList;
    }
}
