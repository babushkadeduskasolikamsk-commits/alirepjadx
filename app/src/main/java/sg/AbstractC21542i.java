package sg;

import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: sg.i */
/* loaded from: classes4.dex */
public abstract class AbstractC21542i {
    /* renamed from: b */
    public static final Lazy m69149b(final Function0 presenterProvider) {
        Intrinsics.checkNotNullParameter(presenterProvider, "presenterProvider");
        return LazyKt.lazy(new Function0() { // from class: sg.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AbstractC21542i.m69150c(presenterProvider);
            }
        });
    }

    /* renamed from: c */
    public static final InterfaceC21538e m69150c(Function0 function0) {
        return AbstractC21543j.m69151a(InterfaceC21538e.f63829a, (InterfaceC5141d) function0.invoke());
    }
}
