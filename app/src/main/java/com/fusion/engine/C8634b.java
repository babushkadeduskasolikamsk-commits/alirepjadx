package com.fusion.engine;

import com.fusion.engine.render.Rendering;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: com.fusion.engine.b */
/* loaded from: classes.dex */
public final class C8634b {

    /* renamed from: a */
    public static final C8634b f26787a = new C8634b();

    /* renamed from: b */
    public static final Map f26788b = new LinkedHashMap();

    /* renamed from: a */
    public final void m32734a(KClass factoryClass, Rendering rendering) {
        Intrinsics.checkNotNullParameter(factoryClass, "factoryClass");
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        String name = JvmClassMappingKt.getJavaClass(factoryClass).getName();
        Map map = f26788b;
        Intrinsics.checkNotNull(name);
        map.put(name, rendering);
    }

    /* renamed from: b */
    public final Rendering m32735b(ViewNodeFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (Rendering) f26788b.get(factory.getClass().getName());
    }
}
