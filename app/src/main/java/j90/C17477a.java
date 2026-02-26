package j90;

import android.app.Activity;
import android.view.Window;
import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import fusion.biz.structure.C14569a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kw.AbstractC18807q;
import p724wx.C22840a;

/* renamed from: j90.a */
/* loaded from: classes3.dex */
public final class C17477a implements FusionFunction {

    /* renamed from: a */
    public static final C17477a f50531a = new C17477a();

    /* renamed from: b */
    public static final C22840a f50532b = C14569a.f43033d.m51180t();

    /* renamed from: c */
    public static final boolean f50533c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objMo32411b = context.mo32411b(Reflection.getOrCreateKotlinClass(Activity.class));
        if (objMo32411b == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.app.Activity");
        }
        Window window = ((Activity) objMo32411b).getWindow();
        Object objM32868b = args.m32868b(0, fusionScope);
        if (objM32868b != null) {
            if (AbstractC18807q.m60508c(objM32868b)) {
                window.clearFlags(16);
            } else {
                window.setFlags(16, 16);
            }
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f50533c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f50532b;
    }
}
