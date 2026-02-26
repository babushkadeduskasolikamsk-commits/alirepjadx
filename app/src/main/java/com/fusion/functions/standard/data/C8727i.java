package com.fusion.functions.standard.data;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kw.C18794d;
import p400lw.C18991e;
import p661ux.C22295a;
import p724wx.C22840a;
import uy.AbstractC22301e;

/* renamed from: com.fusion.functions.standard.data.i */
/* loaded from: classes.dex */
public final class C8727i implements FusionFunction {

    /* renamed from: a */
    public static final C8727i f26963a = new C8727i();

    /* renamed from: b */
    public static final C22840a f26964b = C22295a.f66207d.m71041Z0();

    /* renamed from: c */
    public static final boolean f26965c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!args.m32875j() || args.m32873h() % 2 != 0) {
            return null;
        }
        C18794d c18794dMo32421m = context.mo32421m();
        List listEmptyList = CollectionsKt.emptyList();
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, args.m32873h()), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return null;
        }
        while (true) {
            String strValueOf = String.valueOf(args.m32868b(first, fusionScope));
            Object objM32868b = args.m32868b(first + 1, fusionScope);
            if (objM32868b instanceof AbstractC22301e.b) {
                c18794dMo32421m.m60475c().m60920j(context, C18991e.m60937b(CollectionsKt.listOf(strValueOf)), ((AbstractC22301e.b) objM32868b).toString(), listEmptyList);
            } else {
                c18794dMo32421m.m60475c().m60920j(context, C18991e.m60937b(CollectionsKt.listOf(strValueOf)), objM32868b, listEmptyList);
            }
            if (first == last) {
                return null;
            }
            first += step;
        }
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26965c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26964b;
    }
}
