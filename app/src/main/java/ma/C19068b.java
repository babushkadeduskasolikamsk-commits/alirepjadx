package ma;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: ma.b */
/* loaded from: classes4.dex */
public class C19068b extends RecyclerView.AbstractC2570l {

    /* renamed from: a */
    public final int f55536a;

    public C19068b(int i11) {
        this.f55536a = i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2570l
    /* renamed from: e */
    public void mo11979e(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C2581w c2581w) {
        rect.bottom = this.f55536a;
    }
}
