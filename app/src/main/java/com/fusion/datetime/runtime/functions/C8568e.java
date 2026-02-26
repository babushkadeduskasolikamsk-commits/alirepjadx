package com.fusion.datetime.runtime.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.datetime.runtime.extensions.StringKt;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.Instant;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.LocalTime;
import kw.AbstractC18807q;
import mw.C19252a;
import p724wx.C22840a;

/* renamed from: com.fusion.datetime.runtime.functions.e */
/* loaded from: classes.dex */
public final class C8568e implements FusionFunction {

    /* renamed from: a */
    public static final C8568e f26581a = new C8568e();

    /* renamed from: b */
    public static final C22840a f26582b = C19252a.f56374d.m61787h();

    /* renamed from: c */
    public static final boolean f26583c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Instant instantM32462a;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        String strM60513h = AbstractC18807q.m60513h(args.m32868b(0, fusionScope));
        String strM60513h2 = AbstractC18807q.m60513h(args.m32868b(1, fusionScope));
        Long lM60512g = AbstractC18807q.m60512g(args.m32868b(2, fusionScope));
        if (strM60513h != null && strM60513h2 != null && lM60512g != null) {
            long jLongValue = lM60512g.longValue();
            if (jLongValue == 0) {
                LocalDateTime localDateTimeM32464c = StringKt.m32464c(strM60513h, strM60513h2);
                if (localDateTimeM32464c != null) {
                    return com.fusion.datetime.runtime.units.LocalDateTime.m32511a(localDateTimeM32464c);
                }
                return null;
            }
            if (jLongValue == 1) {
                LocalDate localDateM32463b = StringKt.m32463b(strM60513h, strM60513h2);
                if (localDateM32463b != null) {
                    return com.fusion.datetime.runtime.units.LocalDate.m32498a(localDateM32463b);
                }
                return null;
            }
            if (jLongValue == 2) {
                LocalTime localTimeM32465d = StringKt.m32465d(strM60513h, strM60513h2);
                if (localTimeM32465d != null) {
                    return com.fusion.datetime.runtime.units.LocalTime.m32531b(localTimeM32465d);
                }
                return null;
            }
            if (jLongValue == 3 && (instantM32462a = StringKt.m32462a(strM60513h, strM60513h2)) != null) {
                return com.fusion.datetime.runtime.instant.Instant.m32482a(instantM32462a);
            }
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26583c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26582b;
    }
}
