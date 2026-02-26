package com.fusion.functions.standard.logic;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p690vy.AbstractC22598d;
import p724wx.C22840a;
import uy.AbstractC22301e;

/* renamed from: com.fusion.functions.standard.logic.c */
/* loaded from: classes.dex */
public final class C8736c implements FusionFunction {

    /* renamed from: a */
    public static final C8736c f26987a = new C8736c();

    /* renamed from: b */
    public static final C22840a f26988b = C22295a.f66207d.m71004I();

    /* renamed from: c */
    public static final boolean f26989c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        return Boolean.valueOf(m32913d(args.m32868b(0, fusionScope), args.m32868b(1, fusionScope)));
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26989c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    /* renamed from: d */
    public final boolean m32913d(Object obj, Object obj2) {
        return m32914e(obj != null ? AbstractC18807q.m60518m(obj) : null, obj2 != null ? AbstractC18807q.m60518m(obj2) : null);
    }

    /* renamed from: e */
    public final boolean m32914e(Object obj, Object obj2) {
        if (Intrinsics.areEqual(obj, obj2)) {
            return true;
        }
        if ((obj instanceof Map) && (obj2 instanceof Map)) {
            return m32916g((Map) obj, (Map) obj2);
        }
        if ((obj instanceof List) && (obj2 instanceof List)) {
            return m32915f((List) obj, (List) obj2);
        }
        if ((obj instanceof Character) || (obj2 instanceof Character)) {
            return Intrinsics.areEqual(AbstractC18807q.m60510e(obj), AbstractC18807q.m60510e(obj2));
        }
        if ((obj instanceof String) && (obj2 instanceof Number)) {
            Double doubleOrNull = StringsKt.toDoubleOrNull((String) obj);
            if (doubleOrNull != null) {
                return AbstractC22598d.m72001a(doubleOrNull.doubleValue(), ((Number) obj2).doubleValue());
            }
            return false;
        }
        if ((obj instanceof Number) && (obj2 instanceof String)) {
            Double doubleOrNull2 = StringsKt.toDoubleOrNull((String) obj2);
            if (doubleOrNull2 != null) {
                return AbstractC22598d.m72001a(doubleOrNull2.doubleValue(), ((Number) obj).doubleValue());
            }
            return false;
        }
        if ((obj instanceof Long) && (obj2 instanceof Double)) {
            return AbstractC22598d.m72001a(((Number) obj).longValue(), ((Number) obj2).doubleValue());
        }
        if ((obj instanceof Double) && (obj2 instanceof Long)) {
            return AbstractC22598d.m72001a(((Number) obj).doubleValue(), ((Number) obj2).longValue());
        }
        if (obj2 instanceof AbstractC22301e) {
            return Intrinsics.areEqual(obj2, obj);
        }
        return false;
    }

    /* renamed from: f */
    public final boolean m32915f(List list, List list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!m32913d(list.get(i11), list2.get(i11))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public final boolean m32916g(Map map, Map map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!m32913d(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26988b;
    }
}
