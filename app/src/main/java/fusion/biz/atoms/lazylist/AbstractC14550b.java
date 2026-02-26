package fusion.biz.atoms.lazylist;

import android.content.Context;
import android.view.View;
import androidx.core.view.C1704t;
import androidx.core.view.InterfaceC1702s;
import com.fusion.engine.atom.lazylist.AbstractC8615e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: fusion.biz.atoms.lazylist.b */
/* loaded from: classes4.dex */
public abstract class AbstractC14550b extends AbstractC8615e implements InterfaceC1702s {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC14550b(Context context, boolean z11) {
        super(context, z11);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: a */
    public void mo1819a(View child, View target, int i11, int i12) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        getHelper().m7701c(child, target, i11, i12);
    }

    @NotNull
    public abstract C1704t getHelper();

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: j */
    public void mo1828j(View target, int i11) {
        Intrinsics.checkNotNullParameter(target, "target");
        getHelper().m7703e(target, i11);
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: k */
    public void mo1829k(View target, int i11, int i12, int[] consumed, int i13) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
    }

    @Override // androidx.core.view.InterfaceC1702s
    /* renamed from: m */
    public void mo1831m(View target, int i11, int i12, int i13, int i14, int i15, int[] consumed) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: n */
    public void mo1832n(View target, int i11, int i12, int i13, int i14, int i15) {
        Intrinsics.checkNotNullParameter(target, "target");
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: o */
    public boolean mo1833o(View child, View target, int i11, int i12) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        return true;
    }
}
