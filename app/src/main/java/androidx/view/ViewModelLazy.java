package androidx.view;

import androidx.view.C2169q0;
import kotlin.Lazy;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import p483p3.AbstractC20042a;

/* loaded from: classes.dex */
public final class ViewModelLazy implements Lazy {

    /* renamed from: a */
    public final KClass f7777a;

    /* renamed from: b */
    public final Function0 f7778b;

    /* renamed from: c */
    public final Function0 f7779c;

    /* renamed from: d */
    public final Function0 f7780d;

    /* renamed from: e */
    public AbstractC2165o0 f7781e;

    public ViewModelLazy(KClass viewModelClass, Function0 storeProducer, Function0 factoryProducer, Function0 extrasProducer) {
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(storeProducer, "storeProducer");
        Intrinsics.checkNotNullParameter(factoryProducer, "factoryProducer");
        Intrinsics.checkNotNullParameter(extrasProducer, "extrasProducer");
        this.f7777a = viewModelClass;
        this.f7778b = storeProducer;
        this.f7779c = factoryProducer;
        this.f7780d = extrasProducer;
    }

    @Override // kotlin.Lazy
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC2165o0 getValue() {
        AbstractC2165o0 abstractC2165o0 = this.f7781e;
        if (abstractC2165o0 != null) {
            return abstractC2165o0;
        }
        AbstractC2165o0 abstractC2165o0M10405a = new C2169q0((C2177u0) this.f7778b.invoke(), (C2169q0.b) this.f7779c.invoke(), (AbstractC20042a) this.f7780d.invoke()).m10405a(JvmClassMappingKt.getJavaClass(this.f7777a));
        this.f7781e = abstractC2165o0M10405a;
        return abstractC2165o0M10405a;
    }

    @Override // kotlin.Lazy
    public boolean isInitialized() {
        return this.f7781e != null;
    }

    public /* synthetic */ ViewModelLazy(KClass kClass, Function0 function0, Function0 function02, Function0 function03, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(kClass, function0, function02, (i11 & 8) != 0 ? new Function0<AbstractC20042a.a>() { // from class: androidx.lifecycle.ViewModelLazy.1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AbstractC20042a.a invoke() {
                return AbstractC20042a.a.f58777b;
            }
        } : function03);
    }
}
