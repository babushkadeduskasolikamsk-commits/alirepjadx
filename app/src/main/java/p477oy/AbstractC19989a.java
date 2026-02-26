package p477oy;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.fusion.engine.utils.AbstractC8659c;
import com.fusion.lottie.atom.LottieAnimationView;
import com.fusion.lottie.runtime.parser.node.LottieAnimationNode;
import kotlin.jvm.internal.Intrinsics;
import p613t2.AbstractC21672a;

/* renamed from: oy.a */
/* loaded from: classes4.dex */
public abstract class AbstractC19989a {
    /* renamed from: a */
    public static final void m64253a(LottieAnimationView lottieAnimationView, LottieAnimationNode.AbstractC8796b abstractC8796b, Long l11) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        if (abstractC8796b != null) {
            Context context = lottieAnimationView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Drawable drawableM64254b = m64254b(abstractC8796b, context);
            if (drawableM64254b == null) {
                return;
            }
            AbstractC21672a.m69444o(drawableM64254b, l11 != null ? ColorStateList.valueOf((int) l11.longValue()) : null);
            lottieAnimationView.setImageDrawable(drawableM64254b);
        }
    }

    /* renamed from: b */
    public static final Drawable m64254b(LottieAnimationNode.AbstractC8796b abstractC8796b, Context context) {
        Drawable drawableM32795b;
        Drawable drawableMutate;
        Intrinsics.checkNotNullParameter(abstractC8796b, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (abstractC8796b instanceof LottieAnimationNode.AbstractC8796b.b) {
            return new ColorDrawable((int) ((LottieAnimationNode.AbstractC8796b.b) abstractC8796b).m33048a());
        }
        if (!(abstractC8796b instanceof LottieAnimationNode.AbstractC8796b.a) || (drawableM32795b = AbstractC8659c.m32795b(context, ((LottieAnimationNode.AbstractC8796b.a) abstractC8796b).m33047a())) == null || (drawableMutate = drawableM32795b.mutate()) == null) {
            return null;
        }
        return AbstractC21672a.m69447r(drawableMutate);
    }
}
