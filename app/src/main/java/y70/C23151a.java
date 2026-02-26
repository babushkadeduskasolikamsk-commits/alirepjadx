package y70;

import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC2602i;
import androidx.recyclerview.widget.AbstractC2608o;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import m60.AbstractC19044b;
import m60.C19046d;

/* renamed from: y70.a */
/* loaded from: classes4.dex */
public class C23151a extends AbstractC2608o {

    /* renamed from: f */
    public final C19046d f68656f;

    /* renamed from: g */
    public final List f68657g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23151a(AbstractC19044b[] delegates, AbstractC2602i.f diffCallback) {
        super(diffCallback);
        Intrinsics.checkNotNullParameter(delegates, "delegates");
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        this.f68656f = new C19046d((AbstractC19044b[]) Arrays.copyOf(delegates, delegates.length));
        this.f68657g = ArraysKt.asList(delegates);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: i */
    public int mo11317i(int i11) {
        C19046d c19046d = this.f68656f;
        List listM12435J = m12435J();
        Intrinsics.checkNotNullExpressionValue(listM12435J, "getCurrentList(...)");
        return c19046d.m61065d(listM12435J, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: x */
    public void mo11318x(RecyclerView.AbstractC2584z holder, int i11) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C19046d c19046d = this.f68656f;
        List listM12435J = m12435J();
        Intrinsics.checkNotNullExpressionValue(listM12435J, "getCurrentList(...)");
        c19046d.m61066e(listM12435J, i11, holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: z */
    public RecyclerView.AbstractC2584z mo11319z(ViewGroup parent, int i11) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return this.f68656f.m61068g(parent, i11);
    }
}
