package ce0;

import android.view.View;
import androidx.collection.AbstractC1380b0;
import androidx.collection.C1407u;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.mixer.experimental.InterfaceC20933k;

/* renamed from: ce0.a */
/* loaded from: classes6.dex */
public final class C3673a {

    /* renamed from: a */
    public static final C3673a f12540a = new C3673a();

    /* renamed from: b */
    public static final C1407u f12541b = AbstractC1380b0.m5489a();

    /* renamed from: a */
    public final int m15892a(InterfaceC20933k widgetId) {
        Intrinsics.checkNotNullParameter(widgetId, "widgetId");
        C1407u c1407u = f12541b;
        int iM5474a = c1407u.m5474a(widgetId);
        if (iM5474a >= 0) {
            return c1407u.f4782c[iM5474a];
        }
        int iGenerateViewId = View.generateViewId();
        c1407u.m5598n(widgetId, iGenerateViewId);
        return iGenerateViewId;
    }
}
