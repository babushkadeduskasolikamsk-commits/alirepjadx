package com.fusion.functions;

import com.fusion.core.identifiers.RegistrationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.b */
/* loaded from: classes.dex */
public final class C8683b {

    /* renamed from: a */
    public final Map f26835a = new LinkedHashMap();

    /* renamed from: a */
    public final FusionFunction m32880a(C22840a id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return (FusionFunction) this.f26835a.get(id2);
    }

    /* renamed from: b */
    public final void m32881b(List functions) {
        Intrinsics.checkNotNullParameter(functions, "functions");
        Iterator it = functions.iterator();
        while (it.hasNext()) {
            FusionFunction fusionFunction = (FusionFunction) it.next();
            FusionFunction fusionFunction2 = (FusionFunction) this.f26835a.put(fusionFunction.getId(), fusionFunction);
            if (fusionFunction2 != null) {
                throw new RegistrationException("Function " + fusionFunction2 + " with id " + fusionFunction.getId() + " is already registered. Tried to register " + fusionFunction + " with this id.", null, 2, null);
            }
        }
    }
}
