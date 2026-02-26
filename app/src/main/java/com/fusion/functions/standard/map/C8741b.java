package com.fusion.functions.standard.map;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.json.JsonElement;
import p661ux.C22295a;
import p724wx.C22840a;
import uy.AbstractC22301e;

/* renamed from: com.fusion.functions.standard.map.b */
/* loaded from: classes.dex */
public final class C8741b implements FusionFunction {

    /* renamed from: a */
    public static final C8741b f27003a = new C8741b();

    /* renamed from: b */
    public static final C22840a f27004b = C22295a.f66207d.m71100u0();

    /* renamed from: c */
    public static final boolean f27005c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        if (args.m32874i() || args.m32873h() % 2 != 0) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, args.m32873h()), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                String strValueOf = String.valueOf(args.m32868b(first, fusionScope));
                Object objM32868b = args.m32868b(first + 1, fusionScope);
                if ((objM32868b instanceof Boolean) || (objM32868b instanceof Number) || (objM32868b instanceof String) || (objM32868b instanceof JsonElement) || (objM32868b instanceof List) || (objM32868b instanceof Map)) {
                    linkedHashMap.put(strValueOf, objM32868b);
                } else if (objM32868b instanceof AbstractC22301e.b) {
                    linkedHashMap.put(strValueOf, ((AbstractC22301e.b) objM32868b).toString());
                } else if (objM32868b == null) {
                    linkedHashMap.put(strValueOf, null);
                } else {
                    linkedHashMap.put(strValueOf, objM32868b);
                }
                if (first == last) {
                    break;
                }
                first += step;
            }
        }
        return linkedHashMap;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f27005c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f27004b;
    }
}
