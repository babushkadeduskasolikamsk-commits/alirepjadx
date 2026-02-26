package com.fusion.datetime.runtime.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.TimeZone;
import kw.AbstractC18807q;
import mw.C19252a;
import p724wx.C22840a;
import pw.C20296a;

/* renamed from: com.fusion.datetime.runtime.functions.l */
/* loaded from: classes.dex */
public final class C8575l implements FusionFunction {

    /* renamed from: a */
    public static final C8575l f26602a = new C8575l();

    /* renamed from: b */
    public static final boolean f26603b = true;

    /* renamed from: c */
    public static final C22840a f26604c = C19252a.f56374d.m61794o();

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        String strM60513h;
        TimeZone timeZoneM64977a;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        if (objM32868b == null || (strM60513h = AbstractC18807q.m60513h(objM32868b)) == null || (timeZoneM64977a = C20296a.f59740b.m64977a(strM60513h)) == null) {
            return null;
        }
        return C20296a.m64970a(timeZoneM64977a);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26603b;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26604c;
    }
}
