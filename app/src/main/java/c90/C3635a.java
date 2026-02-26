package c90;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import d90.AbstractC13992a;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import z80.AbstractC23370c;

/* renamed from: c90.a */
/* loaded from: classes4.dex */
public final class C3635a extends LayerDrawable {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3635a(boolean z11, boolean z12, boolean z13, Context context) {
        super(new Drawable[0]);
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator it = ((z11 && z12) ? CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(AbstractC23370c.f69599i), Integer.valueOf(AbstractC23370c.f69598h), Integer.valueOf(AbstractC23370c.f69600j)}) : (z11 && z13) ? CollectionsKt.listOf(Integer.valueOf(AbstractC23370c.f69602l)) : z11 ? CollectionsKt.listOf(Integer.valueOf(AbstractC23370c.f69601k)) : z12 ? CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(AbstractC23370c.f69595e), Integer.valueOf(AbstractC23370c.f69594d), Integer.valueOf(AbstractC23370c.f69593c)}) : z13 ? CollectionsKt.listOf(Integer.valueOf(AbstractC23370c.f69597g)) : CollectionsKt.listOf(Integer.valueOf(AbstractC23370c.f69596f))).iterator();
        while (it.hasNext()) {
            addLayer(AbstractC13992a.m49548a(context, ((Number) it.next()).intValue()));
        }
    }

    /* renamed from: a */
    public final void m15814a(float f11) {
        mutate();
        int numberOfLayers = getNumberOfLayers();
        for (int i11 = 0; i11 < numberOfLayers; i11++) {
            Drawable drawable = getDrawable(i11);
            GradientDrawable gradientDrawable = drawable instanceof GradientDrawable ? (GradientDrawable) drawable : null;
            if (gradientDrawable != null) {
                gradientDrawable.setCornerRadius(f11);
            }
        }
    }
}
