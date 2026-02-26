package p401lx;

import android.content.Context;
import androidx.core.view.WindowInsetsCompat;
import com.fusion.InterfaceC8554b;
import com.fusion.engine.AbstractC8638f;
import com.fusion.engine.FusionView;
import com.fusion.engine.utils.AbstractC8661e;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p598s2.C21374c;

/* renamed from: lx.b */
/* loaded from: classes.dex */
public final class C18996b extends AbstractC18995a {

    /* renamed from: c */
    public static final C18996b f55363c = new C18996b();

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Long lM60512g;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        if (objM32868b == null || (lM60512g = AbstractC18807q.m60512g(objM32868b)) == null) {
            return null;
        }
        int iLongValue = (int) lM60512g.longValue();
        FusionView fusionViewM32741b = AbstractC8638f.m32741b(context);
        Object objM60489a = fusionViewM32741b.getObservableInsets().m60489a(context);
        Intrinsics.checkNotNullExpressionValue(objM60489a, "readValue(...)");
        C21374c c21374cM7460f = ((WindowInsetsCompat) objM60489a).m7460f(iLongValue);
        Intrinsics.checkNotNullExpressionValue(c21374cM7460f, "getInsets(...)");
        int i11 = c21374cM7460f.f63317b;
        Context context2 = fusionViewM32741b.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        double dM32802d = AbstractC8661e.m32802d(i11, context2);
        int i12 = c21374cM7460f.f63316a;
        Context context3 = fusionViewM32741b.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        double dM32802d2 = AbstractC8661e.m32802d(i12, context3);
        int i13 = c21374cM7460f.f63319d;
        Context context4 = fusionViewM32741b.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        double dM32802d3 = AbstractC8661e.m32802d(i13, context4);
        int i14 = c21374cM7460f.f63318c;
        Context context5 = fusionViewM32741b.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        return m60951d(dM32802d, dM32802d2, dM32802d3, AbstractC8661e.m32802d(i14, context5));
    }
}
