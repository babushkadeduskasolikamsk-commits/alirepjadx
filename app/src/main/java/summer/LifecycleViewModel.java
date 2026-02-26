package summer;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes6.dex */
public interface LifecycleViewModel extends InterfaceC21631f, InterfaceC21633h {

    public static final class DefaultImpls {
        /* renamed from: a */
        public static void m69292a(LifecycleViewModel lifecycleViewModel, final Function0 unsafeGetView) {
            Intrinsics.checkNotNullParameter(unsafeGetView, "unsafeGetView");
            lifecycleViewModel.mo69304g(new Function0<Object>() { // from class: summer.LifecycleViewModel$setViewProviderUnsafe$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final Object invoke() {
                    return unsafeGetView.invoke();
                }
            });
        }
    }
}
