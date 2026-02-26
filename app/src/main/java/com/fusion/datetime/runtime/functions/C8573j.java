package com.fusion.datetime.runtime.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.datetime.runtime.instant.Instant;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import mw.C19252a;
import p724wx.C22840a;

/* renamed from: com.fusion.datetime.runtime.functions.j */
/* loaded from: classes.dex */
public final class C8573j implements FusionFunction {

    /* renamed from: a */
    public static final C8573j f26596a = new C8573j();

    /* renamed from: b */
    public static final C22840a f26597b = C19252a.f56374d.m61792m();

    /* renamed from: c */
    public static final boolean f26598c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Object mo15831a(FusionFunction.Args args, InterfaceC8554b interfaceC8554b, FusionScope fusionScope) {
        return Instant.m32482a(m32473d(args, interfaceC8554b, fusionScope));
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26598c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    /* renamed from: d */
    public kotlinx.datetime.Instant m32473d(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        return Instant.f26639b.m32497c();
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26597b;
    }
}
