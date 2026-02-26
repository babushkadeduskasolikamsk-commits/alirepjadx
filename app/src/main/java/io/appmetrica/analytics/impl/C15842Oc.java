package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.service.event.ModuleServiceEventHandler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import p252h.AbstractC14982b;

/* renamed from: io.appmetrica.analytics.impl.Oc */
/* loaded from: classes6.dex */
public final class C15842Oc extends AbstractC16534qg {

    /* renamed from: b */
    public final ArrayList f46632b;

    public C15842Oc(@NotNull C16348j5 c16348j5) {
        super(c16348j5);
        String strM54652a = c16348j5.mo54116b().m54652a();
        strM54652a = strM54652a == null ? "empty" : strM54652a;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String.format("[ModulesEventHandler-%s]", Arrays.copyOf(new Object[]{strM54652a}, 1));
        LinkedHashMap linkedHashMapM53679a = C16278ga.m54855h().m54867l().m53679a(strM54652a);
        ArrayList arrayList = new ArrayList(linkedHashMapM53679a.size());
        for (Map.Entry entry : linkedHashMapM53679a.entrySet()) {
            arrayList.add(TuplesKt.m57998to(entry.getValue(), new C15497Ac(c16348j5, (String) entry.getKey())));
        }
        this.f46632b = arrayList;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16534qg
    /* renamed from: a */
    public final boolean mo53706a(@NotNull C15954T5 c15954t5) {
        ArrayList arrayList = this.f46632b;
        if (AbstractC14982b.m52392a(arrayList) && arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            ModuleServiceEventHandler moduleServiceEventHandler = (ModuleServiceEventHandler) pair.component1();
            C15497Ac c15497Ac = (C15497Ac) pair.component2();
            if (moduleServiceEventHandler.handle(new C15572Dc(c15497Ac.f45878b, c15497Ac.f45877a, new C15547Cc(c15497Ac.f45879c, c15954t5)), c15954t5)) {
                return true;
            }
        }
        return false;
    }
}
