package androidx.fragment.app;

import androidx.view.InterfaceC2164o;
import androidx.view.InterfaceC2179v0;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p483p3.AbstractC20042a;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"Landroidx/lifecycle/o0;", "VM", "Lp3/a;", "invoke", "()Lp3/a;", "<anonymous>"}, m57992k = 3, m57993mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$7\n*L\n1#1,222:1\n*E\n"})
/* loaded from: classes3.dex */
public final class FragmentViewModelLazyKt$viewModels$7 extends Lambda implements Function0<AbstractC20042a> {
    final /* synthetic */ Function0<AbstractC20042a> $extrasProducer;
    final /* synthetic */ Lazy<InterfaceC2179v0> $owner$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FragmentViewModelLazyKt$viewModels$7(Function0<? extends AbstractC20042a> function0, Lazy<? extends InterfaceC2179v0> lazy) {
        super(0);
        this.$extrasProducer = function0;
        this.$owner$delegate = lazy;
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final AbstractC20042a invoke() {
        AbstractC20042a abstractC20042aInvoke;
        Function0<AbstractC20042a> function0 = this.$extrasProducer;
        if (function0 != null && (abstractC20042aInvoke = function0.invoke()) != null) {
            return abstractC20042aInvoke;
        }
        InterfaceC2179v0 interfaceC2179v0M9861e = FragmentViewModelLazyKt.m9861e(this.$owner$delegate);
        InterfaceC2164o interfaceC2164o = interfaceC2179v0M9861e instanceof InterfaceC2164o ? (InterfaceC2164o) interfaceC2179v0M9861e : null;
        return interfaceC2164o != null ? interfaceC2164o.mo1137c1() : AbstractC20042a.a.f58777b;
    }
}
