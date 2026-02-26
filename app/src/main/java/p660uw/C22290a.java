package p660uw;

import android.content.Context;
import com.fusion.engine.FusionView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: uw.a */
/* loaded from: classes.dex */
public final class C22290a extends AbstractC22292c {

    /* renamed from: d */
    public static final C22290a f66135d = new C22290a();

    @Override // com.fusion.engine.atom.Layout
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public C22291b mo32574P(FusionView fusionView) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C22291b(context);
    }
}
