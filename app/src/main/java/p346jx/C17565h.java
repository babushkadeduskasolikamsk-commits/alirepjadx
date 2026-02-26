package p346jx;

import android.app.Activity;
import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: jx.h */
/* loaded from: classes.dex */
public final class C17565h implements FusionFunction {

    /* renamed from: a */
    public static final C17565h f50721a = new C17565h();

    /* renamed from: b */
    public static final C22840a f50722b = C22295a.f66207d.m71042a0();

    /* renamed from: c */
    public static final boolean f50723c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f50723c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Double mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.mo32411b(Reflection.getOrCreateKotlinClass(Activity.class)) != null) {
            return Double.valueOf(((Activity) r1).getResources().getConfiguration().screenWidthDp);
        }
        throw new NullPointerException("null cannot be cast to non-null type android.app.Activity");
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f50722b;
    }
}
