package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.v */
/* loaded from: classes.dex */
public abstract class AbstractC2615v {
    /* renamed from: a */
    public static int m12483a(RecyclerView.C2581w c2581w, AbstractC2612s abstractC2612s, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z11) {
        if (layoutManager.getChildCount() == 0 || c2581w.m12074c() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z11) {
            return Math.abs(layoutManager.getPosition(view) - layoutManager.getPosition(view2)) + 1;
        }
        return Math.min(abstractC2612s.mo12464n(), abstractC2612s.mo12454d(view2) - abstractC2612s.mo12457g(view));
    }

    /* renamed from: b */
    public static int m12484b(RecyclerView.C2581w c2581w, AbstractC2612s abstractC2612s, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z11, boolean z12) {
        if (layoutManager.getChildCount() == 0 || c2581w.m12074c() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z12 ? Math.max(0, (c2581w.m12074c() - Math.max(layoutManager.getPosition(view), layoutManager.getPosition(view2))) - 1) : Math.max(0, Math.min(layoutManager.getPosition(view), layoutManager.getPosition(view2)));
        if (z11) {
            return Math.round((iMax * (Math.abs(abstractC2612s.mo12454d(view2) - abstractC2612s.mo12457g(view)) / (Math.abs(layoutManager.getPosition(view) - layoutManager.getPosition(view2)) + 1))) + (abstractC2612s.mo12463m() - abstractC2612s.mo12457g(view)));
        }
        return iMax;
    }

    /* renamed from: c */
    public static int m12485c(RecyclerView.C2581w c2581w, AbstractC2612s abstractC2612s, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z11) {
        if (layoutManager.getChildCount() == 0 || c2581w.m12074c() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z11) {
            return c2581w.m12074c();
        }
        return (int) (((abstractC2612s.mo12454d(view2) - abstractC2612s.mo12457g(view)) / (Math.abs(layoutManager.getPosition(view) - layoutManager.getPosition(view2)) + 1)) * c2581w.m12074c());
    }
}
