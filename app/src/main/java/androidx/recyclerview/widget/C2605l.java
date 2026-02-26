package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.l */
/* loaded from: classes3.dex */
public class C2605l {

    /* renamed from: b */
    public int f9506b;

    /* renamed from: c */
    public int f9507c;

    /* renamed from: d */
    public int f9508d;

    /* renamed from: e */
    public int f9509e;

    /* renamed from: h */
    public boolean f9512h;

    /* renamed from: i */
    public boolean f9513i;

    /* renamed from: a */
    public boolean f9505a = true;

    /* renamed from: f */
    public int f9510f = 0;

    /* renamed from: g */
    public int f9511g = 0;

    /* renamed from: a */
    public boolean m12416a(RecyclerView.C2581w c2581w) {
        int i11 = this.f9507c;
        return i11 >= 0 && i11 < c2581w.m12074c();
    }

    /* renamed from: b */
    public View m12417b(RecyclerView.C2577s c2577s) {
        View viewM12036o = c2577s.m12036o(this.f9507c);
        this.f9507c += this.f9508d;
        return viewM12036o;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f9506b + ", mCurrentPosition=" + this.f9507c + ", mItemDirection=" + this.f9508d + ", mLayoutDirection=" + this.f9509e + ", mStartLine=" + this.f9510f + ", mEndLine=" + this.f9511g + '}';
    }
}
