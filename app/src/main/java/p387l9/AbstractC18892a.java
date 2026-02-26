package p387l9;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.vlayout.InterfaceC4255b;
import com.alibaba.android.vlayout.VirtualLayoutManager;

/* renamed from: l9.a */
/* loaded from: classes4.dex */
public abstract class AbstractC18892a extends AbstractC18896e {

    /* renamed from: f */
    public Rect f55143f = new Rect();

    /* renamed from: g */
    public float f55144g = Float.NaN;

    /* renamed from: h */
    public int f55145h = 0;

    @Override // com.alibaba.android.vlayout.AbstractC4254a
    /* renamed from: a */
    public void mo17943a(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, VirtualLayoutManager.C4253e c4253e, C18894c c18894c, InterfaceC4255b interfaceC4255b) {
        mo60741b(c2577s, c2581w, c4253e, c18894c, interfaceC4255b);
    }

    /* renamed from: b */
    public abstract void mo60741b(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, VirtualLayoutManager.C4253e c4253e, C18894c c18894c, InterfaceC4255b interfaceC4255b);

    /* renamed from: c */
    public void m60742c(int i11) {
        this.f55145h = i11;
    }
}
