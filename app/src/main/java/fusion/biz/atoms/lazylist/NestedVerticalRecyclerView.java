package fusion.biz.atoms.lazylist;

import android.content.Context;
import android.os.Parcelable;
import androidx.core.view.C1704t;
import com.fusion.engine.atom.lazylist.LazyListLayoutManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public final class NestedVerticalRecyclerView extends AbstractC14550b {

    /* renamed from: b1 */
    public final Lazy f42951b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedVerticalRecyclerView(Context context) {
        super(context, true);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f42951b1 = LazyKt.lazy(new Function0<C1704t>() { // from class: fusion.biz.atoms.lazylist.NestedVerticalRecyclerView$helper$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C1704t invoke() {
                return new C1704t(this.this$0);
            }
        });
        setLayoutManager(new LazyListLayoutManager(this, context, 1, false, true));
    }

    @Override // fusion.biz.atoms.lazylist.AbstractC14550b
    @NotNull
    public C1704t getHelper() {
        return (C1704t) this.f42951b1.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public Parcelable onSaveInstanceState() {
        return super.onSaveInstanceState();
    }
}
