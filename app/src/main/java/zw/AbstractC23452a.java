package zw;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.fusion.engine.utils.AbstractC8659c;
import com.fusion.nodes.standard.ImageNode;
import kotlin.jvm.internal.Intrinsics;
import p613t2.AbstractC21672a;

/* renamed from: zw.a */
/* loaded from: classes.dex */
public abstract class AbstractC23452a {
    /* renamed from: a */
    public static final Drawable m74208a(ImageNode.AbstractC8825b abstractC8825b, Context context) {
        Drawable drawableM32795b;
        Drawable drawableMutate;
        Intrinsics.checkNotNullParameter(abstractC8825b, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (abstractC8825b instanceof ImageNode.AbstractC8825b.b) {
            return new ColorDrawable((int) ((ImageNode.AbstractC8825b.b) abstractC8825b).m33208a());
        }
        if (!(abstractC8825b instanceof ImageNode.AbstractC8825b.a) || (drawableM32795b = AbstractC8659c.m32795b(context, ((ImageNode.AbstractC8825b.a) abstractC8825b).m33207a())) == null || (drawableMutate = drawableM32795b.mutate()) == null) {
            return null;
        }
        return AbstractC21672a.m69447r(drawableMutate);
    }
}
