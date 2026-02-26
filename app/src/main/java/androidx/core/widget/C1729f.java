package androidx.core.widget;

import android.widget.ListView;

/* renamed from: androidx.core.widget.f */
/* loaded from: classes3.dex */
public class C1729f extends AbstractViewOnTouchListenerC1724a {

    /* renamed from: s */
    public final ListView f6509s;

    public C1729f(ListView listView) {
        super(listView);
        this.f6509s = listView;
    }

    @Override // androidx.core.widget.AbstractViewOnTouchListenerC1724a
    /* renamed from: a */
    public boolean mo7832a(int i11) {
        return false;
    }

    @Override // androidx.core.widget.AbstractViewOnTouchListenerC1724a
    /* renamed from: b */
    public boolean mo7833b(int i11) {
        ListView listView = this.f6509s;
        int count = listView.getCount();
        if (count == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i12 = firstVisiblePosition + childCount;
        if (i11 > 0) {
            if (i12 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (i11 >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.core.widget.AbstractViewOnTouchListenerC1724a
    /* renamed from: j */
    public void mo7839j(int i11, int i12) {
        AbstractC1730g.m7898b(this.f6509s, i12);
    }
}
