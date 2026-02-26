package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.Rd */
/* loaded from: classes6.dex */
public final class C15914Rd {
    /* renamed from: a */
    public static List m54194a(Context context, List list) {
        List listMo54148a = new C16436mi(context, new SafePackageManager()).mo54148a();
        if (CollectionUtils.areCollectionsEqual(listMo54148a, list)) {
            return null;
        }
        return listMo54148a;
    }
}
