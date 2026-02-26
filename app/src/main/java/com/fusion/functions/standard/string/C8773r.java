package com.fusion.functions.standard.string;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.string.r */
/* loaded from: classes.dex */
public final class C8773r implements FusionFunction {

    /* renamed from: a */
    public static final C8773r f27101a = new C8773r();

    /* renamed from: b */
    public static final C22840a f27102b = C22295a.f66207d.m71077m1();

    /* renamed from: c */
    public static final boolean f27103c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        CharSequence charSequenceSubSequence;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        int i11 = 0;
        String strM60513h = AbstractC18807q.m60513h(args.m32868b(0, fusionScope));
        if (strM60513h == null) {
            return null;
        }
        int length = strM60513h.length();
        while (true) {
            if (i11 >= length) {
                charSequenceSubSequence = "";
                break;
            }
            if (!AbstractC18807q.m60508c(args.m32868b(1, FusionScope.f27302j.m33138b(fusionScope, Character.valueOf(strM60513h.charAt(i11)))))) {
                charSequenceSubSequence = strM60513h.subSequence(i11, strM60513h.length());
                break;
            }
            i11++;
        }
        return charSequenceSubSequence.toString();
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f27103c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f27102b;
    }
}
