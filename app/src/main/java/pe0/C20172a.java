package pe0;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import p598s2.C21374c;
import p661ux.C22296b;
import p724wx.C22840a;

/* renamed from: pe0.a */
/* loaded from: classes3.dex */
public final class C20172a implements FusionFunction {

    /* renamed from: a */
    public static final C20172a f59128a = new C20172a();

    /* renamed from: b */
    public static final C22840a f59129b = C22296b.f66285d.m71130j();

    /* renamed from: c */
    public static final boolean f59130c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objMo32411b = context.mo32411b(Reflection.getOrCreateKotlinClass(Activity.class));
        if (objMo32411b == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.app.Activity");
        }
        View decorView = ((Activity) objMo32411b).getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        WindowInsetsCompat windowInsetsCompatM7225P = ViewCompat.m7225P(decorView);
        C21374c c21374cM7460f = windowInsetsCompatM7225P != null ? windowInsetsCompatM7225P.m7460f(WindowInsetsCompat.Type.m7483g()) : null;
        Context context2 = decorView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Pair pairM57998to = TuplesKt.m57998to("top", Double.valueOf(m64617d(context2, c21374cM7460f != null ? Integer.valueOf(c21374cM7460f.f63317b) : null)));
        Context context3 = decorView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        Pair pairM57998to2 = TuplesKt.m57998to("left", Double.valueOf(m64617d(context3, c21374cM7460f != null ? Integer.valueOf(c21374cM7460f.f63316a) : null)));
        Context context4 = decorView.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        Pair pairM57998to3 = TuplesKt.m57998to("bottom", Double.valueOf(m64617d(context4, c21374cM7460f != null ? Integer.valueOf(c21374cM7460f.f63319d) : null)));
        Context context5 = decorView.getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        return MapsKt.mapOf(pairM57998to, pairM57998to2, pairM57998to3, TuplesKt.m57998to("right", Double.valueOf(m64617d(context5, c21374cM7460f != null ? Integer.valueOf(c21374cM7460f.f63318c) : null))));
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f59130c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    /* renamed from: d */
    public final double m64617d(Context context, Integer num) {
        double d11 = context.getResources().getDisplayMetrics().density;
        if (num != null) {
            return num.intValue() / d11;
        }
        return 0.0d;
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f59129b;
    }
}
