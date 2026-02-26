package sm;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import mm.AbstractC19194a;

/* renamed from: sm.b */
/* loaded from: classes4.dex */
public final class C21578b extends RecyclerView.AbstractC2570l {

    /* renamed from: a */
    public final Context f63910a;

    /* renamed from: b */
    public Integer f63911b;

    /* renamed from: c */
    public final int f63912c;

    /* renamed from: d */
    public final int f63913d;

    /* renamed from: e */
    public final int f63914e;

    /* renamed from: f */
    public final int f63915f;

    /* renamed from: g */
    public final int f63916g;

    public C21578b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f63910a = context;
        this.f63912c = AbstractC21577a.m69207a(context, AbstractC19194a.f55978c);
        this.f63913d = AbstractC21577a.m69207a(context, AbstractC19194a.f55979d);
        this.f63914e = AbstractC21577a.m69207a(context, AbstractC19194a.f55980e);
        this.f63915f = AbstractC21577a.m69207a(context, AbstractC19194a.f55976a);
        this.f63916g = AbstractC21577a.m69207a(context, AbstractC19194a.f55977b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2570l
    /* renamed from: e */
    public void mo11979e(Rect rect, View view, RecyclerView parent, RecyclerView.C2581w state) {
        int iM11840l0;
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.Adapter adapter = parent.getAdapter();
        if (adapter == null || (iM11840l0 = parent.m11840l0(view)) == -1) {
            return;
        }
        int iMo11317i = adapter.mo11317i(iM11840l0);
        int i11 = iM11840l0 + 1;
        int iM69209k = 0;
        if (i11 < adapter.mo11122g()) {
            this.f63911b = Integer.valueOf(adapter.mo11317i(i11));
            if (iMo11317i == 0) {
                iM69209k = this.f63912c;
            } else if (iMo11317i == 1) {
                iM69209k = m69209k();
            } else if (iMo11317i == 2) {
                iM69209k = m69208j();
            }
        }
        rect.bottom = iM69209k;
    }

    /* renamed from: j */
    public final int m69208j() {
        Integer num = this.f63911b;
        return (num != null && num.intValue() == 0) ? this.f63915f : this.f63916g;
    }

    /* renamed from: k */
    public final int m69209k() {
        Integer num = this.f63911b;
        return (num != null && num.intValue() == 2) ? this.f63913d : this.f63914e;
    }
}
