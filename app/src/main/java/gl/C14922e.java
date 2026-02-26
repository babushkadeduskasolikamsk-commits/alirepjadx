package gl;

import androidx.recyclerview.widget.AbstractC2602i;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: gl.e */
/* loaded from: classes4.dex */
public final class C14922e extends AbstractC2602i.f {

    /* renamed from: a */
    public final Function2 f44089a;

    public C14922e(Function2 areSame) {
        Intrinsics.checkNotNullParameter(areSame, "areSame");
        this.f44089a = areSame;
    }

    @Override // androidx.recyclerview.widget.AbstractC2602i.f
    /* renamed from: a */
    public boolean mo12371a(Object oldItem, Object newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(oldItem, newItem);
    }

    @Override // androidx.recyclerview.widget.AbstractC2602i.f
    /* renamed from: b */
    public boolean mo12372b(Object oldItem, Object newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return ((Boolean) this.f44089a.invoke(oldItem, newItem)).booleanValue();
    }
}
