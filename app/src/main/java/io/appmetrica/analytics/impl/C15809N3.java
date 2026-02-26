package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.N3 */
/* loaded from: classes6.dex */
public final class C15809N3 implements InterfaceC16140an {
    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<C15904R3> invoke(@NotNull List<C15904R3> list, @NotNull C15904R3 c15904r3) {
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                EnumC15861P7 enumC15861P7 = ((C15904R3) it.next()).f46761b;
                EnumC15861P7 enumC15861P72 = c15904r3.f46761b;
                if (enumC15861P7 == enumC15861P72) {
                    if (enumC15861P72 != EnumC15861P7.f46652c) {
                        return null;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (((C15904R3) obj).f46761b != EnumC15861P7.f46652c) {
                            arrayList.add(obj);
                        }
                    }
                    return CollectionsKt.plus((Collection<? extends C15904R3>) arrayList, c15904r3);
                }
            }
        }
        return CollectionsKt.plus((Collection<? extends C15904R3>) list, c15904r3);
    }
}
