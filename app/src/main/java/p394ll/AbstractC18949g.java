package p394ll;

import android.content.Context;
import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.aliexpress.aer.login.tools.LoginMethod;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pe.C20168e;
import pe.C20171h;

/* renamed from: ll.g */
/* loaded from: classes4.dex */
public abstract class AbstractC18949g {
    /* renamed from: b */
    public static final List m60857b(Context context, List socialList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(socialList, "socialList");
        if (((Number) C18946d.f55281a.m60852a().invoke(context)).intValue() == 0) {
            return socialList;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : socialList) {
            if (!Intrinsics.areEqual((LoginMethod.Social) obj, LoginMethod.Social.Google.f19757a)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static final void m60858c(String str) {
        AbstractC4737k.m19789b(new C20168e("google_services", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("status", str)), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }
}
