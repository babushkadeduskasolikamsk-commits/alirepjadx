package com.aliexpress.aer.core.utils;

import dk.C14059a;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.utils.b */
/* loaded from: classes.dex */
public final class C5290b {

    /* renamed from: a */
    public final String f18287a;

    /* renamed from: b */
    public final String f18288b;

    /* renamed from: c */
    public final String f18289c;

    public C5290b(String name, String str, String propertyKey) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(str, "default");
        Intrinsics.checkNotNullParameter(propertyKey, "propertyKey");
        this.f18287a = name;
        this.f18288b = str;
        this.f18289c = propertyKey;
    }

    /* renamed from: a */
    public final String m21516a() {
        return this.f18288b;
    }

    /* renamed from: b */
    public final String m21517b() {
        String strM49710g = C14059a.m49704b().m49710g(this.f18289c, null);
        return strM49710g == null ? this.f18288b : strM49710g;
    }
}
