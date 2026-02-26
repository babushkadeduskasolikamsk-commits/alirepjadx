package p754xq;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.aliexpress.mobile.performance.AbstractC21011s;
import ru.aliexpress.mobile.performance.C21009q;
import ru.aliexpress.mobile.performance.InterfaceC20987c0;

/* renamed from: xq.d */
/* loaded from: classes.dex */
public final class C23030d {

    /* renamed from: a */
    public static final C23030d f68362a = new C23030d();

    /* renamed from: b */
    public static boolean f68363b;

    /* renamed from: c */
    public static boolean f68364c;

    /* renamed from: a */
    public static final void m72942a() {
        f68364c = true;
    }

    /* renamed from: b */
    public static final void m72943b(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (f68363b) {
            return;
        }
        f68363b = true;
        f68362a.m72945d("android_app_start_activity_created", MapsKt.mapOf(TuplesKt.m57998to("activity", activity.getClass().getSimpleName())));
    }

    /* renamed from: c */
    public static final void m72944c(Object contentSource, String str) {
        Object objM74317constructorimpl;
        InterfaceC2178v interfaceC2178v;
        Lifecycle lifecycleMo1133U1;
        Intrinsics.checkNotNullParameter(contentSource, "contentSource");
        if (f68364c) {
            return;
        }
        if (contentSource instanceof InterfaceC2178v) {
            interfaceC2178v = (InterfaceC2178v) contentSource;
        } else if (contentSource instanceof View) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(FragmentManager.m9687o0((View) contentSource));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
                objM74317constructorimpl = null;
            }
            interfaceC2178v = (InterfaceC2178v) objM74317constructorimpl;
        } else {
            interfaceC2178v = null;
        }
        Lifecycle.State stateMo10258b = (interfaceC2178v == null || (lifecycleMo1133U1 = interfaceC2178v.mo1133U1()) == null) ? null : lifecycleMo1133U1.mo10258b();
        if (stateMo10258b == null || stateMo10258b == Lifecycle.State.RESUMED) {
            f68364c = true;
            f68362a.m72945d("android_app_start_content_did_load", MapsKt.mapOf(TuplesKt.m57998to("source", contentSource.getClass().getSimpleName()), TuplesKt.m57998to("page_name", str != null ? StringsKt.take(str, 100) : null)));
        }
    }

    /* renamed from: d */
    public final void m72945d(String str, Map map) {
        InterfaceC20987c0 interfaceC20987c0M67327a = AbstractC21011s.m67327a();
        Set<Map.Entry> setEntrySet = map.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntrySet) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            C21009q c21009q = str3 == null ? null : new C21009q(str2, str3);
            if (c21009q != null) {
                arrayList.add(c21009q);
            }
        }
        InterfaceC20987c0.a.m67295a(interfaceC20987c0M67327a, str, null, arrayList, 0, 10, null);
    }
}
