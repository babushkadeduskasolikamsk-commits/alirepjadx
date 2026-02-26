package u60;

import android.content.Context;
import android.widget.ImageView;
import coil.ImageLoader;
import coil.request.C3795g;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18512v1;
import t60.C21779a;

/* renamed from: u60.b */
/* loaded from: classes4.dex */
public abstract class AbstractC22047b {
    /* renamed from: b */
    public static final InterfaceC18512v1 m70289b(ImageView imageView, Object obj, final int i11) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        return m70291d(imageView, obj, new Function1() { // from class: u60.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return AbstractC22047b.m70290c(i11, (C3795g.a) obj2);
            }
        });
    }

    /* renamed from: c */
    public static final Unit m70290c(int i11, C3795g.a loadImageWith) {
        Intrinsics.checkNotNullParameter(loadImageWith, "$this$loadImageWith");
        loadImageWith.m16435d(i11);
        return Unit.INSTANCE;
    }

    /* renamed from: d */
    public static final InterfaceC18512v1 m70291d(ImageView imageView, Object obj, Function1 builder) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(builder, "builder");
        C21779a c21779a = C21779a.f64214a;
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ImageLoader imageLoaderM69646a = c21779a.m69646a(context);
        C3795g.a aVarM16441j = new C3795g.a(imageView.getContext()).m16433b(obj).m16441j(imageView);
        builder.invoke(aVarM16441j);
        return imageLoaderM69646a.mo16060a(aVarM16441j.m16432a()).mo16383a();
    }
}
