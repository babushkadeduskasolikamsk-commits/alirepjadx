package com.fusion.datetime.runtime.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.datetime.runtime.units.LocalDateTime;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.Instant;
import kotlinx.datetime.TimeZone;
import mw.C19252a;
import p724wx.C22840a;
import pw.C20296a;

/* renamed from: com.fusion.datetime.runtime.functions.b */
/* loaded from: classes.dex */
public final class C8565b implements FusionFunction {

    /* renamed from: a */
    public static final C8565b f26572a = new C8565b();

    /* renamed from: b */
    public static final boolean f26573b = true;

    /* renamed from: c */
    public static final C22840a f26574c = C19252a.f56374d.m61784e();

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        Instant instantM32494m = objM32868b instanceof com.fusion.datetime.runtime.instant.Instant ? ((com.fusion.datetime.runtime.instant.Instant) objM32868b).m32494m() : null;
        Object objM32868b2 = args.m32868b(1, fusionScope);
        TimeZone timeZoneM64976g = objM32868b2 instanceof C20296a ? ((C20296a) objM32868b2).m64976g() : null;
        if (instantM32494m == null || timeZoneM64976g == null) {
            return null;
        }
        return LocalDateTime.m32511a(com.fusion.datetime.runtime.instant.Instant.m32491j(instantM32494m, timeZoneM64976g));
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26573b;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26574c;
    }
}
