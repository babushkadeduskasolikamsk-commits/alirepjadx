package p387l9;

import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.vlayout.InterfaceC4255b;
import com.alibaba.android.vlayout.VirtualLayoutManager;

/* renamed from: l9.d */
/* loaded from: classes4.dex */
public abstract class AbstractC18895d extends AbstractC18892a {

    /* renamed from: i */
    public int f55150i;

    public AbstractC18895d() {
        this(0);
    }

    @Override // p387l9.AbstractC18892a
    /* renamed from: b */
    public void mo60741b(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, VirtualLayoutManager.C4253e c4253e, C18894c c18894c, InterfaceC4255b interfaceC4255b) {
        throw null;
    }

    /* renamed from: d */
    public void m60744d(int i11) {
        if (i11 < 0) {
            i11 = 0;
        }
        this.f55150i = i11;
    }

    public AbstractC18895d(int i11) {
        this(i11, 0);
    }

    public AbstractC18895d(int i11, int i12) {
        this.f55150i = 0;
        m60742c(i12);
        m60744d(i11);
    }
}
