package ru.aliexpress.mixer.fusion.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kw.AbstractC18803m;
import kw.AbstractC18807q;
import kw.C18798h;
import kw.InterfaceC18801k;
import oe0.C19643a;
import p252h.AbstractC14982b;
import p661ux.C22296b;
import p724wx.C22840a;

/* renamed from: ru.aliexpress.mixer.fusion.functions.q */
/* loaded from: classes3.dex */
public final class C20960q implements FusionFunction {

    /* renamed from: a */
    public static final C20960q f62202a = new C20960q();

    /* renamed from: b */
    public static final C22840a f62203b = C22296b.f66285d.m71132l();

    /* renamed from: c */
    public static final boolean f62204c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        String strM60513h;
        Map mapM67180e;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        if (objM32868b != null && (strM60513h = AbstractC18807q.m60513h(objM32868b)) != null) {
            if (args.m32873h() == 2) {
                mapM67180e = m67179d(args, fusionScope);
                if (mapM67180e == null) {
                    return strM60513h;
                }
            } else {
                mapM67180e = m67180e(args, fusionScope);
            }
            try {
                return C19643a.f57603a.m62733a(strM60513h, mapM67180e);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f62204c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    /* renamed from: d */
    public final Map m67179d(FusionFunction.Args args, FusionScope fusionScope) {
        LinkedHashMap linkedHashMap;
        Map mapM60488d;
        Object objM60518m;
        Object objM32868b = args.m32868b(1, fusionScope);
        InterfaceC18801k interfaceC18801kM60500a = (objM32868b == null || (objM60518m = AbstractC18807q.m60518m(objM32868b)) == null) ? null : AbstractC18803m.m60500a(objM60518m);
        C18798h c18798h = interfaceC18801kM60500a instanceof C18798h ? (C18798h) interfaceC18801kM60500a : null;
        if (c18798h == null || (mapM60488d = c18798h.m60488d()) == null) {
            linkedHashMap = null;
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(mapM60488d.size()));
            for (Map.Entry entry : mapM60488d.entrySet()) {
                linkedHashMap2.put(entry.getKey(), f62202a.m67181f(entry.getValue()));
            }
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                if (entry2.getValue() != null) {
                    linkedHashMap.put(entry2.getKey(), entry2.getValue());
                }
            }
        }
        if (AbstractC14982b.m52392a(linkedHashMap)) {
            return linkedHashMap;
        }
        return null;
    }

    /* renamed from: e */
    public final Map m67180e(FusionFunction.Args args, FusionScope fusionScope) {
        Object objM32868b;
        Object objM67181f;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(1, args.m32873h()), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                String strM60513h = AbstractC18807q.m60513h(args.m32868b(first, fusionScope));
                if (strM60513h != null && (objM32868b = args.m32868b(first + 1, fusionScope)) != null && (objM67181f = f62202a.m67181f(objM32868b)) != null) {
                    linkedHashMap.put(strM60513h, objM67181f);
                }
                if (first == last) {
                    break;
                }
                first += step;
            }
        }
        return MapsKt.toMap(linkedHashMap);
    }

    /* renamed from: f */
    public final Object m67181f(Object obj) {
        Long lM60512g;
        return (obj == null || (lM60512g = AbstractC18807q.m60512g(obj)) == null) ? AbstractC18807q.m60513h(obj) : Integer.valueOf((int) lM60512g.longValue());
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f62203b;
    }
}
