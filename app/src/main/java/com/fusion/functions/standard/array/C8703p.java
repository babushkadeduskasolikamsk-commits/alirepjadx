package com.fusion.functions.standard.array;

import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.functions.standard.array.p */
/* loaded from: classes4.dex */
public final class C8703p {

    /* renamed from: a */
    public final int f26890a;

    /* renamed from: b */
    public final Object f26891b;

    /* renamed from: c */
    public final FusionFunction.Args f26892c;

    /* renamed from: d */
    public final FusionScope f26893d;

    public C8703p(int i11, Object obj, FusionFunction.Args args, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        this.f26890a = i11;
        this.f26891b = obj;
        this.f26892c = args;
        this.f26893d = fusionScope;
    }

    /* renamed from: a */
    public final Object m32895a() {
        return this.f26891b;
    }

    /* renamed from: b */
    public final int m32896b() {
        return this.f26890a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C8703p)) {
            return false;
        }
        FusionScope.C8809a c8809a = FusionScope.f27302j;
        FusionScope fusionScope = this.f26893d;
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        mapCreateMapBuilder.put("a", this.f26891b);
        mapCreateMapBuilder.put("b", ((C8703p) obj).f26891b);
        Unit unit = Unit.INSTANCE;
        Object objM32868b = this.f26892c.m32868b(1, c8809a.m33138b(fusionScope, MapsKt.build(mapCreateMapBuilder)));
        if (objM32868b instanceof Boolean) {
            return ((Boolean) objM32868b).booleanValue();
        }
        if (objM32868b instanceof Integer) {
            return Intrinsics.areEqual(objM32868b, (Object) 0);
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }
}
