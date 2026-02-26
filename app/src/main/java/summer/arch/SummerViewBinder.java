package summer.arch;

import androidx.view.InterfaceC2172s;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import summer.LifecycleViewModel;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u000bJ\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u000bJ\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u000bR \u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u001e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001a¨\u0006\u001c"}, m57991d2 = {"Lsummer/arch/SummerViewBinder;", "TView", "Landroidx/lifecycle/s;", "", "Lkotlin/Function0;", "Lsummer/LifecycleViewModel;", "getLifecycleViewModel", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "", "e", "()V", "f", "Landroidx/lifecycle/v;", "source", "Landroidx/lifecycle/Lifecycle$Event;", "event", "g", "(Landroidx/lifecycle/v;Landroidx/lifecycle/Lifecycle$Event;)V", "d", "a", "c", "Lkotlin/jvm/functions/Function0;", "b", "bindGetView", "", "Z", "isViewCreating", "summer-arch-lifecycle_release"}, m57992k = 1, m57993mv = {1, 7, 1}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class SummerViewBinder<TView> implements InterfaceC2172s {

    /* renamed from: a, reason: from kotlin metadata */
    public final Function0 getLifecycleViewModel;

    /* renamed from: b, reason: from kotlin metadata */
    public Function0 bindGetView;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean isViewCreating;

    /* renamed from: summer.arch.SummerViewBinder$a */
    public /* synthetic */ class C21606a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f63980a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
            iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
            iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
            iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 5;
            f63980a = iArr;
        }
    }

    public SummerViewBinder(Function0 getLifecycleViewModel) {
        Intrinsics.checkNotNullParameter(getLifecycleViewModel, "getLifecycleViewModel");
        this.getLifecycleViewModel = getLifecycleViewModel;
        this.bindGetView = new Function0() { // from class: summer.arch.SummerViewBinder$bindGetView$1
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final Void invoke() {
                return null;
            }
        };
    }

    /* renamed from: e */
    private final void m69315e() {
        ((LifecycleViewModel) this.getLifecycleViewModel.invoke()).mo69297H();
    }

    /* renamed from: f */
    private final void m69316f() {
        ((LifecycleViewModel) this.getLifecycleViewModel.invoke()).mo69311v();
    }

    /* renamed from: a */
    public final void m69317a() {
        if (this.isViewCreating) {
            ((LifecycleViewModel) this.getLifecycleViewModel.invoke()).mo69304g(this.bindGetView);
            ((LifecycleViewModel) this.getLifecycleViewModel.invoke()).mo19573w();
            this.isViewCreating = false;
        }
    }

    /* renamed from: c */
    public final void m69318c() {
        ((LifecycleViewModel) this.getLifecycleViewModel.invoke()).mo69304g(new Function0() { // from class: summer.arch.SummerViewBinder$detachView$1
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final Void invoke() {
                return null;
            }
        });
        this.isViewCreating = false;
    }

    /* renamed from: d */
    public final void m69319d() {
        this.isViewCreating = true;
    }

    @Override // androidx.view.InterfaceC2172s
    /* renamed from: g */
    public void mo1155g(InterfaceC2178v source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i11 = C21606a.f63980a[event.ordinal()];
        if (i11 == 1) {
            m69319d();
            return;
        }
        if (i11 == 2) {
            m69317a();
            return;
        }
        if (i11 == 3) {
            m69315e();
        } else if (i11 == 4) {
            m69316f();
        } else {
            if (i11 != 5) {
                return;
            }
            m69318c();
        }
    }
}
