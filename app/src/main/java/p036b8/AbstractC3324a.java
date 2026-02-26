package p036b8;

import android.content.Context;
import com.alibaba.aliexpress.painter.image.shape.PainterShapeType;
import p197ev.InterfaceC14304h;

/* renamed from: b8.a */
/* loaded from: classes4.dex */
public abstract class AbstractC3324a {

    /* renamed from: b8.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f11819a;

        static {
            int[] iArr = new int[PainterShapeType.values().length];
            f11819a = iArr;
            try {
                iArr[PainterShapeType.CIRCLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11819a[PainterShapeType.ROUND_CORNER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public static AbstractC3324a m15049a(PainterShapeType painterShapeType) {
        if (painterShapeType == null) {
            return C3327d.m15054c();
        }
        int i11 = a.f11819a[painterShapeType.ordinal()];
        return i11 != 1 ? i11 != 2 ? C3327d.m15054c() : C3326c.m15052c() : C3325b.m15051c();
    }

    /* renamed from: b */
    public abstract InterfaceC14304h mo15050b(Context context);
}
