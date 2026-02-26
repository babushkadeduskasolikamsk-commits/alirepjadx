package p271hi;

import android.app.Activity;
import com.aliexpress.aer.core.utils.C5291c;
import com.aliexpress.service.app.BaseApplication;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: hi.f */
/* loaded from: classes.dex */
public abstract class AbstractC15142f {
    /* renamed from: a */
    public static final boolean m52873a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        return activity instanceof InterfaceC15141e;
    }

    /* renamed from: b */
    public static final boolean m52874b(Activity activity, Activity activity2) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        if (Intrinsics.areEqual(activity.getClass().getSimpleName(), "ProductDetailActivity")) {
            return Intrinsics.areEqual(activity2 != null ? activity2.getClass().getSimpleName() : null, "SimpleWebViewActivity");
        }
        return false;
    }

    /* renamed from: c */
    public static final boolean m52875c(Activity activity) {
        List listEmptyList;
        String[] strArr = (String[]) ArraysKt.plus((Object[]) new String[]{"DispatcherActivity", "ProductListActivity", "SearchActivity", "QRCodeImageSearchActivity"}, (Object[]) (C5291c.m21529l().m21498c() ? new String[]{"AerInAppBrowserActivity"} : new String[0]));
        List listM30689f = BaseApplication.m30689f();
        boolean z11 = listM30689f.size() <= 1;
        Intrinsics.checkNotNull(listM30689f);
        Activity activity2 = (Activity) CollectionsKt.firstOrNull(listM30689f);
        boolean z12 = activity2 != null ? activity2 instanceof InterfaceC15141e : false;
        if (z11 && !z12) {
            return true;
        }
        if (activity != null && m52874b(activity, (Activity) CollectionsKt.lastOrNull(listM30689f))) {
            return true;
        }
        if (listM30689f.isEmpty()) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            ListIterator listIterator = listM30689f.listIterator(listM30689f.size());
            while (listIterator.hasPrevious()) {
                Activity activity3 = (Activity) listIterator.previous();
                if (!ArraysKt.contains(strArr, Reflection.getOrCreateKotlinClass(activity3.getClass()).getSimpleName()) && !activity3.isFinishing()) {
                    listEmptyList = CollectionsKt.take(listM30689f, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listEmptyList = CollectionsKt.emptyList();
        }
        Activity activity4 = (Activity) CollectionsKt.lastOrNull(listEmptyList);
        if (activity4 == null) {
            return false;
        }
        return activity4 instanceof InterfaceC15141e;
    }

    /* renamed from: d */
    public static /* synthetic */ boolean m52876d(Activity activity, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            activity = null;
        }
        return m52875c(activity);
    }
}
