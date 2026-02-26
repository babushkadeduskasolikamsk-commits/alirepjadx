package ie0;

import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.mixer.experimental.data.models.WidgetType;

/* renamed from: ie0.b */
/* loaded from: classes6.dex */
public final class C15383b {

    /* renamed from: a */
    public InterfaceC15382a f45445a;

    /* renamed from: ie0.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f45446a;

        static {
            int[] iArr = new int[WidgetType.values().length];
            try {
                iArr[WidgetType.FUSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f45446a = iArr;
        }
    }

    /* renamed from: a */
    public final InterfaceC15382a m53427a(WidgetType widgetType) {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        if (a.f45446a[widgetType.ordinal()] == 1) {
            return this.f45445a;
        }
        return null;
    }

    /* renamed from: b */
    public final void m53428b(InterfaceC15382a preRenderer) {
        Intrinsics.checkNotNullParameter(preRenderer, "preRenderer");
        this.f45445a = preRenderer;
    }
}
