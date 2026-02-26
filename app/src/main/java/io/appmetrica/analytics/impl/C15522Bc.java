package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.service.event.ModuleEventServiceHandlerFactory;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;

/* renamed from: io.appmetrica.analytics.impl.Bc */
/* loaded from: classes6.dex */
public final class C15522Bc {

    /* renamed from: a */
    public final LinkedHashMap f45918a = new LinkedHashMap();

    /* renamed from: a */
    public final LinkedHashMap m53679a(String str) {
        LinkedHashMap linkedHashMap = this.f45918a;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry.getKey(), ((ModuleEventServiceHandlerFactory) entry.getValue()).createEventHandler(str));
        }
        return linkedHashMap2;
    }
}
