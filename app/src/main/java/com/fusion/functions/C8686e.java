package com.fusion.functions;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.functions.e */
/* loaded from: classes.dex */
public final class C8686e implements InterfaceC8685d {

    /* renamed from: a */
    public final Map f26839a = new LinkedHashMap();

    @Override // com.fusion.functions.InterfaceC8685d
    /* renamed from: a */
    public void mo32889a(InterfaceC8684c function) {
        Intrinsics.checkNotNullParameter(function, "function");
        String name = function.getName();
        if (this.f26839a.get(name) == null) {
            this.f26839a.put(name, function);
        }
    }

    @Override // com.fusion.functions.InterfaceC8685d
    /* renamed from: b */
    public void mo32890b(InterfaceC8684c function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.f26839a.remove(function.getName());
    }

    @Override // com.fusion.functions.InterfaceC8685d
    /* renamed from: c */
    public void mo32891c(List functions) {
        Intrinsics.checkNotNullParameter(functions, "functions");
        Iterator it = functions.iterator();
        while (it.hasNext()) {
            mo32889a((InterfaceC8684c) it.next());
        }
    }

    @Override // com.fusion.functions.InterfaceC8685d
    public void clearAll() {
        this.f26839a.clear();
    }

    @Override // com.fusion.functions.InterfaceC8685d
    public InterfaceC8684c get(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return (InterfaceC8684c) this.f26839a.get(name);
    }
}
