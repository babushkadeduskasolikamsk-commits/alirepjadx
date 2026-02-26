package p660uw;

import android.content.Context;
import com.fusion.engine.FusionView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: uw.d */
/* loaded from: classes.dex */
public final class C22293d extends AbstractC22292c {

    /* renamed from: d */
    public static final C22293d f66136d = new C22293d();

    @Override // com.fusion.engine.atom.Layout
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public C22294e mo32574P(FusionView fusionView) {
        Intrinsics.checkNotNullParameter(fusionView, "fusionView");
        Context context = fusionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C22294e(context);
    }
}
