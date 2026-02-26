package com.fusion.datetime.runtime.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.TimeZone;
import mw.C19252a;
import p724wx.C22840a;
import pw.C20296a;

/* renamed from: com.fusion.datetime.runtime.functions.k */
/* loaded from: classes.dex */
public final class C8574k implements FusionFunction {

    /* renamed from: b */
    public static final boolean f26600b = false;

    /* renamed from: a */
    public static final C8574k f26599a = new C8574k();

    /* renamed from: c */
    public static final C22840a f26601c = C19252a.f56374d.m61793n();

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Object mo15831a(FusionFunction.Args args, InterfaceC8554b interfaceC8554b, FusionScope fusionScope) {
        return C20296a.m64970a(m32474d(args, interfaceC8554b, fusionScope));
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26600b;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    /* renamed from: d */
    public TimeZone m32474d(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        return C20296a.f59740b.m64978b();
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26601c;
    }
}
