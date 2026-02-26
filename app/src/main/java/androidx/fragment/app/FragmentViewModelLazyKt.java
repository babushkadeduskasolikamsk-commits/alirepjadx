package androidx.fragment.app;

import androidx.view.C2169q0;
import androidx.view.InterfaceC2179v0;
import androidx.view.ViewModelLazy;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public abstract class FragmentViewModelLazyKt {
    /* renamed from: c */
    public static final Lazy m9859c(final Fragment fragment, KClass kClass, Function0 function0, Function0 function02, Function0 function03) {
        if (function03 == null) {
            function03 = new Function0<C2169q0.b>() { // from class: androidx.fragment.app.FragmentViewModelLazyKt$createViewModelLazy$factoryPromise$1
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final C2169q0.b invoke() {
                    return fragment.mo1136b1();
                }
            };
        }
        return new ViewModelLazy(kClass, function0, function03, function02);
    }

    /* renamed from: d */
    public static final InterfaceC2179v0 m9860d(Lazy lazy) {
        return (InterfaceC2179v0) lazy.getValue();
    }

    /* renamed from: e */
    public static final InterfaceC2179v0 m9861e(Lazy lazy) {
        return (InterfaceC2179v0) lazy.getValue();
    }
}
