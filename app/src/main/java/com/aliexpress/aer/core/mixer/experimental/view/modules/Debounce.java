package com.aliexpress.aer.core.mixer.experimental.view.modules;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;

/* loaded from: classes.dex */
public final class Debounce {

    /* renamed from: a */
    public final Map f17839a = new LinkedHashMap();

    /* renamed from: b */
    public final void m20907b() {
        if (this.f17839a.isEmpty()) {
            return;
        }
        Map map = this.f17839a;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            InterfaceC18512v1.a.m59396a((InterfaceC18512v1) it.next(), null, 1, null);
        }
        map.clear();
    }

    /* renamed from: c */
    public final void m20908c(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map map = this.f17839a;
        InterfaceC18512v1 interfaceC18512v1 = (InterfaceC18512v1) map.get(key);
        if (interfaceC18512v1 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        }
    }

    /* renamed from: d */
    public final void m20909d(InterfaceC18448n0 scope, long j11, String key, Function0 destinationFunction) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(destinationFunction, "destinationFunction");
        InterfaceC18512v1 interfaceC18512v1 = (InterfaceC18512v1) this.f17839a.get(key);
        if (interfaceC18512v1 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        }
        this.f17839a.put(key, AbstractC18431j.m59116d(scope, null, null, new Debounce$execute$1(j11, destinationFunction, this, key, null), 3, null));
    }
}
