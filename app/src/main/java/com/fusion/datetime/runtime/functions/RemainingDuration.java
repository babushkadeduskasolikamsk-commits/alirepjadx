package com.fusion.datetime.runtime.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.datetime.identifiers.TimerPrecision;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.datetime.Instant;
import kw.AbstractC18807q;
import kw.InterfaceC18791a;
import mw.C19252a;
import p440nw.C19522a;
import p724wx.C22840a;

/* loaded from: classes.dex */
public final class RemainingDuration implements FusionFunction {

    /* renamed from: a */
    public static final RemainingDuration f26564a = new RemainingDuration();

    /* renamed from: b */
    public static final C22840a f26565b = C19252a.f56374d.m61782A();

    /* renamed from: c */
    public static final boolean f26566c = false;

    /* renamed from: com.fusion.datetime.runtime.functions.RemainingDuration$a */
    /* loaded from: classes4.dex */
    public /* synthetic */ class C8562a {

        /* renamed from: a */
        public static final /* synthetic */ EnumEntries f26567a = EnumEntriesKt.enumEntries(TimerPrecision.values());
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        TimerPrecision timerPrecisionM32471d = m32471d(args.m32868b(0, fusionScope));
        Object objM32868b = args.m32868b(1, fusionScope);
        Instant instantM32494m = objM32868b instanceof com.fusion.datetime.runtime.instant.Instant ? ((com.fusion.datetime.runtime.instant.Instant) objM32868b).m32494m() : null;
        if (instantM32494m == null) {
            return null;
        }
        long jM32489h = com.fusion.datetime.runtime.instant.Instant.m32489h(instantM32494m, com.fusion.datetime.runtime.instant.Instant.f26639b.m32497c());
        InterfaceC18791a interfaceC18791aMo32414e = context.mo32414e();
        if (interfaceC18791aMo32414e == null) {
            return C19522a.m62540a(jM32489h);
        }
        AbstractC18431j.m59116d(context.mo32424p(), null, null, new RemainingDuration$eval$1(timerPrecisionM32471d, interfaceC18791aMo32414e, null), 3, null);
        return C19522a.m62540a(jM32489h);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26566c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    /* renamed from: d */
    public final TimerPrecision m32471d(Object obj) {
        Object next;
        Long lM60512g = AbstractC18807q.m60512g(obj);
        if (lM60512g == null) {
            return TimerPrecision.Seconds;
        }
        int iLongValue = (int) lM60512g.longValue();
        Iterator<E> it = C8562a.f26567a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((TimerPrecision) next).getCode() == iLongValue) {
                break;
            }
        }
        TimerPrecision timerPrecision = (TimerPrecision) next;
        return timerPrecision == null ? TimerPrecision.Seconds : timerPrecision;
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26565b;
    }
}
