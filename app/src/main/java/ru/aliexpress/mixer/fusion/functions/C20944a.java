package ru.aliexpress.mixer.fusion.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import ne0.AbstractC19437f;
import p661ux.C22296b;
import p724wx.C22840a;

/* renamed from: ru.aliexpress.mixer.fusion.functions.a */
/* loaded from: classes3.dex */
public final class C20944a implements FusionFunction {

    /* renamed from: a */
    public static final C20944a f62154a = new C20944a();

    /* renamed from: b */
    public static final C22840a f62155b = C22296b.f66285d.m71125e();

    /* renamed from: c */
    public static final boolean f62156c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f62156c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public String mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        return AbstractC19437f.m62344b(context).m62338a();
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f62155b;
    }
}
