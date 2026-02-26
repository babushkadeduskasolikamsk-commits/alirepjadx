package p725wy;

import android.view.View;
import androidx.recyclerview.widget.AbstractC2607n;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: wy.b */
/* loaded from: classes4.dex */
public class C22844b extends AbstractC2607n {

    /* renamed from: f */
    public C22843a f67774f;

    /* renamed from: wy.b$a */
    public interface a {
    }

    public C22844b(int i11) {
        this(i11, false, null);
    }

    @Override // androidx.recyclerview.widget.AbstractC2617x
    /* renamed from: b */
    public void mo12503b(RecyclerView recyclerView) {
        this.f67774f.m72483d(recyclerView);
        super.mo12503b(recyclerView);
    }

    @Override // androidx.recyclerview.widget.AbstractC2617x
    /* renamed from: c */
    public int[] mo12472c(RecyclerView.LayoutManager layoutManager, View view) {
        return this.f67774f.m72484e(layoutManager, view);
    }

    @Override // androidx.recyclerview.widget.AbstractC2607n, androidx.recyclerview.widget.AbstractC2617x
    /* renamed from: h */
    public View mo12429h(RecyclerView.LayoutManager layoutManager) {
        return this.f67774f.m72488i(layoutManager);
    }

    public C22844b(int i11, boolean z11, a aVar) {
        this.f67774f = new C22843a(i11, z11, aVar);
    }
}
