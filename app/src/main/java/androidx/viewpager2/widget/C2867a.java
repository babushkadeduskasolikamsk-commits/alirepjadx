package androidx.viewpager2.widget;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;

/* renamed from: androidx.viewpager2.widget.a */
/* loaded from: classes3.dex */
public final class C2867a {

    /* renamed from: b */
    public static final ViewGroup.MarginLayoutParams f10400b;

    /* renamed from: a */
    public LinearLayoutManager f10401a;

    /* renamed from: androidx.viewpager2.widget.a$a */
    public class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(int[] iArr, int[] iArr2) {
            return iArr[0] - iArr2[0];
        }
    }

    static {
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        f10400b = marginLayoutParams;
        marginLayoutParams.setMargins(0, 0, 0, 0);
    }

    public C2867a(LinearLayoutManager linearLayoutManager) {
        this.f10401a = linearLayoutManager;
    }

    /* renamed from: c */
    public static boolean m13527c(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null && layoutTransition.isChangingLayout()) {
                return true;
            }
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                if (m13527c(viewGroup.getChildAt(i11))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public final boolean m13528a() {
        int top;
        int i11;
        int bottom;
        int i12;
        int childCount = this.f10401a.getChildCount();
        if (childCount == 0) {
            return true;
        }
        boolean z11 = this.f10401a.getOrientation() == 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, childCount, 2);
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = this.f10401a.getChildAt(i13);
            if (childAt == null) {
                throw new IllegalStateException("null view contained in the view hierarchy");
            }
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : f10400b;
            int[] iArr2 = iArr[i13];
            if (z11) {
                top = childAt.getLeft();
                i11 = marginLayoutParams.leftMargin;
            } else {
                top = childAt.getTop();
                i11 = marginLayoutParams.topMargin;
            }
            iArr2[0] = top - i11;
            int[] iArr3 = iArr[i13];
            if (z11) {
                bottom = childAt.getRight();
                i12 = marginLayoutParams.rightMargin;
            } else {
                bottom = childAt.getBottom();
                i12 = marginLayoutParams.bottomMargin;
            }
            iArr3[1] = bottom + i12;
        }
        Arrays.sort(iArr, new a());
        for (int i14 = 1; i14 < childCount; i14++) {
            if (iArr[i14 - 1][1] != iArr[i14][0]) {
                return false;
            }
        }
        int[] iArr4 = iArr[0];
        int i15 = iArr4[1];
        int i16 = iArr4[0];
        return i16 <= 0 && iArr[childCount - 1][1] >= i15 - i16;
    }

    /* renamed from: b */
    public final boolean m13529b() {
        int childCount = this.f10401a.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            if (m13527c(this.f10401a.getChildAt(i11))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public boolean m13530d() {
        return (!m13528a() || this.f10401a.getChildCount() <= 1) && m13529b();
    }
}
