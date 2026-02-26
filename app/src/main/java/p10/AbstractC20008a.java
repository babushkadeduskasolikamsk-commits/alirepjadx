package p10;

import android.graphics.Canvas;
import android.os.Build;

/* renamed from: p10.a */
/* loaded from: classes5.dex */
public abstract class AbstractC20008a {

    /* renamed from: p10.a$a */
    public interface a {
        /* renamed from: a */
        void mo39304a(Canvas canvas);
    }

    /* renamed from: a */
    public static int m64295a(Canvas canvas, float f11, float f12, float f13, float f14, int i11) {
        return Build.VERSION.SDK_INT > 21 ? canvas.saveLayerAlpha(f11, f12, f13, f14, i11) : canvas.saveLayerAlpha(f11, f12, f13, f14, i11, 31);
    }
}
