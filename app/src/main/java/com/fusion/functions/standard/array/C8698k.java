package com.fusion.functions.standard.array;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p315j$.util.Comparator;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.array.k */
/* loaded from: classes.dex */
public final class C8698k implements FusionFunction {

    /* renamed from: a */
    public static final C8698k f26875a = new C8698k();

    /* renamed from: b */
    public static final C22840a f26876b = C22295a.f66207d.m71090r();

    /* renamed from: c */
    public static final boolean f26877c = false;

    /* renamed from: e */
    public static final int m32894e(FusionScope fusionScope, FusionFunction.Args args, Object obj, Object obj2) {
        String string;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(args, "$args");
        FusionScope.C8809a c8809a = FusionScope.f27302j;
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("a", obj);
        mapCreateMapBuilder.put("b", obj2);
        Unit unit = Unit.INSTANCE;
        Object objM32868b = args.m32868b(2, c8809a.m33138b(fusionScope, MapsKt.build(mapCreateMapBuilder)));
        if (objM32868b == null || (string = objM32868b.toString()) == null || (intOrNull = StringsKt.toIntOrNull(string)) == null) {
            return 0;
        }
        return intOrNull.intValue();
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(final FusionFunction.Args args, InterfaceC8554b context, final FusionScope fusionScope) {
        List listSortedWith;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32870e = args.m32870e(0, fusionScope);
        List list = objM32870e instanceof List ? (List) objM32870e : null;
        if (list == null) {
            return null;
        }
        Object objM32868b = args.m32868b(1, fusionScope);
        boolean zBooleanValue = objM32868b instanceof Boolean ? ((Boolean) objM32868b).booleanValue() : true;
        Comparator comparator = new Comparator() { // from class: com.fusion.functions.standard.array.j
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C8698k.m32894e(fusionScope, args, obj, obj2);
            }
        };
        if (zBooleanValue) {
            listSortedWith = CollectionsKt.sortedWith(list, comparator);
        } else {
            Comparator comparatorReversed = Comparator.EL.reversed(comparator);
            Intrinsics.checkNotNullExpressionValue(comparatorReversed, "reversed(...)");
            listSortedWith = CollectionsKt.sortedWith(list, comparatorReversed);
        }
        return CollectionsKt.toMutableList((Collection) listSortedWith);
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26877c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26876b;
    }
}
