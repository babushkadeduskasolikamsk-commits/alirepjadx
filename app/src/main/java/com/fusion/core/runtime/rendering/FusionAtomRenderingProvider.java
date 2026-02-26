package com.fusion.core.runtime.rendering;

import com.fusion.engine.render.Rendering;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import p761xx.C23048a;

/* loaded from: classes.dex */
public abstract class FusionAtomRenderingProvider {

    /* renamed from: c */
    public static final C8559b f26558c = new C8559b(null);

    /* renamed from: d */
    public static final FusionAtomRenderingProvider f26559d = new C8558a(FusionAtomRenderingProvider$Companion$noRenderings$2.INSTANCE);

    /* renamed from: a */
    public final Function0 f26560a;

    /* renamed from: b */
    public final HashMap f26561b;

    /* renamed from: com.fusion.core.runtime.rendering.FusionAtomRenderingProvider$a */
    public static final class C8558a extends FusionAtomRenderingProvider {
        public C8558a(FusionAtomRenderingProvider$Companion$noRenderings$2 fusionAtomRenderingProvider$Companion$noRenderings$2) {
            super(fusionAtomRenderingProvider$Companion$noRenderings$2);
        }
    }

    /* renamed from: com.fusion.core.runtime.rendering.FusionAtomRenderingProvider$b */
    public static final class C8559b {
        public /* synthetic */ C8559b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final FusionAtomRenderingProvider m32460a() {
            return FusionAtomRenderingProvider.f26559d;
        }

        public C8559b() {
        }
    }

    public /* synthetic */ FusionAtomRenderingProvider(byte b11, DefaultConstructorMarker defaultConstructorMarker) {
        this(b11);
    }

    /* renamed from: c */
    public final byte m32457c() {
        return ((C23048a) this.f26560a.invoke()).m73013g();
    }

    /* renamed from: d */
    public final Map m32458d() {
        return MapsKt.toMap(this.f26561b);
    }

    /* renamed from: e */
    public final void m32459e(KClass factoryClass, Rendering rendering) {
        Intrinsics.checkNotNullParameter(factoryClass, "factoryClass");
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        byte bM73013g = ((C23048a) this.f26560a.invoke()).m73013g();
        if (this.f26561b.put(factoryClass, rendering) == null) {
            return;
        }
        throw new IllegalStateException(("Rendering for " + factoryClass + " for plugin " + C23048a.m73012f(bM73013g) + " has already been registered").toString());
    }

    public FusionAtomRenderingProvider(Function0 pluginIdProvider) {
        Intrinsics.checkNotNullParameter(pluginIdProvider, "pluginIdProvider");
        this.f26560a = pluginIdProvider;
        this.f26561b = new HashMap();
    }

    public FusionAtomRenderingProvider(final byte b11) {
        this(new Function0<C23048a>() { // from class: com.fusion.core.runtime.rendering.FusionAtomRenderingProvider.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C23048a invoke() {
                return C23048a.m73007a(m74277invokerF2u4tw());
            }

            /* renamed from: invoke-rF2u4tw, reason: not valid java name */
            public final byte m74277invokerF2u4tw() {
                return b11;
            }
        });
    }
}
