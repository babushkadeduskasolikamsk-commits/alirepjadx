package fj;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* renamed from: fj.b */
/* loaded from: classes.dex */
public abstract class AbstractC14504b {
    /* renamed from: a */
    public static final ViewGroup m51049a(ViewGroup viewGroup) {
        ViewGroup viewGroupM51049a;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        if (viewGroup instanceof ScrollView) {
            return viewGroup;
        }
        if (viewGroup instanceof ViewPager2) {
            Object objFirst = SequencesKt.first(ViewGroupKt.m7411a(viewGroup));
            RecyclerView recyclerView = objFirst instanceof RecyclerView ? (RecyclerView) objFirst : null;
            if (recyclerView == null) {
                return null;
            }
            RecyclerView.AbstractC2584z abstractC2584zM11822e0 = recyclerView.m11822e0(((ViewPager2) viewGroup).getCurrentItem());
            View view = abstractC2584zM11822e0 != null ? abstractC2584zM11822e0.f9228a : null;
            ViewGroup viewGroup2 = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup2 == null) {
                return null;
            }
            return m51049a(viewGroup2);
        }
        if (viewGroup instanceof RecyclerView) {
            RecyclerView.LayoutManager layoutManager = ((RecyclerView) viewGroup).getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                if (((GridLayoutManager) layoutManager).getOrientation() == 1) {
                    return viewGroup;
                }
            } else if ((layoutManager instanceof LinearLayoutManager) && ((LinearLayoutManager) layoutManager).getOrientation() == 1) {
                return viewGroup;
            }
        }
        for (View view2 : ViewGroupKt.m7411a(viewGroup)) {
            if ((view2 instanceof ViewGroup) && (viewGroupM51049a = m51049a((ViewGroup) view2)) != null) {
                return viewGroupM51049a;
            }
        }
        return null;
    }
}
