package com.fusion.datetime.runtime.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.datetime.runtime.units.LocalDate;
import com.fusion.datetime.runtime.units.LocalTime;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;
import kw.AbstractC18807q;
import mw.C19252a;
import p724wx.C22840a;

/* renamed from: com.fusion.datetime.runtime.functions.t */
/* loaded from: classes.dex */
public final class C8583t implements FusionFunction {

    /* renamed from: a */
    public static final C8583t f26624a = new C8583t();

    /* renamed from: b */
    public static final boolean f26625b = true;

    /* renamed from: c */
    public static final C22840a f26626c = C19252a.f56374d.m61801v();

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        LocalDateTime localDateTimeM32527q = objM32868b instanceof com.fusion.datetime.runtime.units.LocalDateTime ? ((com.fusion.datetime.runtime.units.LocalDateTime) objM32868b).m32527q() : null;
        Object objM32868b2 = args.m32868b(1, fusionScope);
        Long lM60512g = objM32868b2 != null ? AbstractC18807q.m60512g(objM32868b2) : null;
        if (localDateTimeM32527q != null && lM60512g != null) {
            long jLongValue = lM60512g.longValue();
            if (jLongValue == 0) {
                return Integer.valueOf(com.fusion.datetime.runtime.units.LocalDateTime.m32522l(localDateTimeM32527q));
            }
            if (jLongValue == 1) {
                return Integer.valueOf(com.fusion.datetime.runtime.units.LocalDateTime.m32518h(localDateTimeM32527q));
            }
            if (jLongValue == 2) {
                return Integer.valueOf(com.fusion.datetime.runtime.units.LocalDateTime.m32515e(localDateTimeM32527q));
            }
            if (jLongValue == 3) {
                return Integer.valueOf(com.fusion.datetime.runtime.units.LocalDateTime.m32516f(localDateTimeM32527q));
            }
            if (jLongValue == 4) {
                return Integer.valueOf(com.fusion.datetime.runtime.units.LocalDateTime.m32517g(localDateTimeM32527q));
            }
            if (jLongValue == 5) {
                return Integer.valueOf(com.fusion.datetime.runtime.units.LocalDateTime.m32520j(localDateTimeM32527q));
            }
            if (jLongValue == 6) {
                return Integer.valueOf(com.fusion.datetime.runtime.units.LocalDateTime.m32519i(localDateTimeM32527q));
            }
            if (jLongValue == 7) {
                return LocalDate.m32498a(com.fusion.datetime.runtime.units.LocalDateTime.m32514d(localDateTimeM32527q));
            }
            if (jLongValue == 8) {
                return LocalTime.m32531b(com.fusion.datetime.runtime.units.LocalDateTime.m32521k(localDateTimeM32527q));
            }
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26625b;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26626c;
    }
}
