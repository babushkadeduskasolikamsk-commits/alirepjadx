package com.fusion.datetime.runtime.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.datetime.runtime.units.LocalTime;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import mw.C19252a;
import p724wx.C22840a;

/* renamed from: com.fusion.datetime.runtime.functions.v */
/* loaded from: classes.dex */
public final class C8585v implements FusionFunction {

    /* renamed from: a */
    public static final C8585v f26630a = new C8585v();

    /* renamed from: b */
    public static final boolean f26631b = true;

    /* renamed from: c */
    public static final C22840a f26632c = C19252a.f56374d.m61803x();

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Object mo15831a(FusionFunction.Args args, InterfaceC8554b interfaceC8554b, FusionScope fusionScope) {
        return LocalTime.m32531b(m32481d(args, interfaceC8554b, fusionScope));
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26631b;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    /* renamed from: d */
    public kotlinx.datetime.LocalTime m32481d(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        return LocalTime.f26645b.m32542a();
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26632c;
    }
}
