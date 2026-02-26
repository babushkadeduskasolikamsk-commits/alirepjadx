package ce0;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.mixer.experimental.InterfaceC20933k;

/* renamed from: ce0.b */
/* loaded from: classes6.dex */
public abstract class AbstractC3674b {
    /* renamed from: a */
    public static final void m15893a(View view, String widgetId) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(widgetId, "widgetId");
        view.setId(C3673a.f12540a.m15892a(new InterfaceC20933k.b(widgetId)));
    }

    /* renamed from: b */
    public static final void m15894b(View view, InterfaceC20933k key) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        view.setId(C3673a.f12540a.m15892a(key));
    }
}
