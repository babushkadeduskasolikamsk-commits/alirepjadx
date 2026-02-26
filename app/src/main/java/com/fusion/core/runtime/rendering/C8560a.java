package com.fusion.core.runtime.rendering;

import com.fusion.core.identifiers.RegistrationException;
import com.fusion.engine.render.Rendering;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import p761xx.C23048a;

/* renamed from: com.fusion.core.runtime.rendering.a */
/* loaded from: classes.dex */
public final class C8560a extends FusionAtomRenderingProvider {
    public /* synthetic */ C8560a(byte b11, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(b11, list);
    }

    public /* synthetic */ C8560a(byte b11, FusionAtomRenderingProvider[] fusionAtomRenderingProviderArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(b11, fusionAtomRenderingProviderArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8560a(byte b11, List providers) {
        super(b11, null);
        Intrinsics.checkNotNullParameter(providers, "providers");
        List list = providers;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual((FusionAtomRenderingProvider) obj, FusionAtomRenderingProvider.f26558c.m32460a())) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!C23048a.m73010d(((FusionAtomRenderingProvider) it.next()).m32457c(), b11)) {
                    String str = "CompositeFusionAtomRenderingProvider could combine only providers of the same plugin";
                    Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
                    throw new RegistrationException(str, null, 2, null);
                }
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            for (Map.Entry entry : ((FusionAtomRenderingProvider) it2.next()).m32458d().entrySet()) {
                m32459e((KClass) entry.getKey(), (Rendering) entry.getValue());
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8560a(byte b11, FusionAtomRenderingProvider... providers) {
        this(b11, ArraysKt.toList(providers), (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(providers, "providers");
    }
}
