package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.w */
/* loaded from: classes.dex */
public abstract class AbstractC2616w extends RecyclerView.ItemAnimator {

    /* renamed from: g */
    public boolean f9545g = true;

    /* renamed from: A */
    public final void m12486A(RecyclerView.AbstractC2584z abstractC2584z) {
        m12494I(abstractC2584z);
        m11906h(abstractC2584z);
    }

    /* renamed from: B */
    public final void m12487B(RecyclerView.AbstractC2584z abstractC2584z) {
        m12495J(abstractC2584z);
    }

    /* renamed from: C */
    public final void m12488C(RecyclerView.AbstractC2584z abstractC2584z, boolean z11) {
        m12496K(abstractC2584z, z11);
        m11906h(abstractC2584z);
    }

    /* renamed from: D */
    public final void m12489D(RecyclerView.AbstractC2584z abstractC2584z, boolean z11) {
        m12497L(abstractC2584z, z11);
    }

    /* renamed from: E */
    public final void m12490E(RecyclerView.AbstractC2584z abstractC2584z) {
        m12498M(abstractC2584z);
        m11906h(abstractC2584z);
    }

    /* renamed from: F */
    public final void m12491F(RecyclerView.AbstractC2584z abstractC2584z) {
        m12499N(abstractC2584z);
    }

    /* renamed from: G */
    public final void m12492G(RecyclerView.AbstractC2584z abstractC2584z) {
        m12500O(abstractC2584z);
        m11906h(abstractC2584z);
    }

    /* renamed from: H */
    public final void m12493H(RecyclerView.AbstractC2584z abstractC2584z) {
        m12501P(abstractC2584z);
    }

    /* renamed from: I */
    public void m12494I(RecyclerView.AbstractC2584z abstractC2584z) {
    }

    /* renamed from: J */
    public void m12495J(RecyclerView.AbstractC2584z abstractC2584z) {
    }

    /* renamed from: K */
    public void m12496K(RecyclerView.AbstractC2584z abstractC2584z, boolean z11) {
    }

    /* renamed from: L */
    public void m12497L(RecyclerView.AbstractC2584z abstractC2584z, boolean z11) {
    }

    /* renamed from: M */
    public void m12498M(RecyclerView.AbstractC2584z abstractC2584z) {
    }

    /* renamed from: N */
    public void m12499N(RecyclerView.AbstractC2584z abstractC2584z) {
    }

    /* renamed from: O */
    public void m12500O(RecyclerView.AbstractC2584z abstractC2584z) {
    }

    /* renamed from: P */
    public void m12501P(RecyclerView.AbstractC2584z abstractC2584z) {
    }

    /* renamed from: Q */
    public void m12502Q(boolean z11) {
        this.f9545g = z11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: a */
    public boolean mo11900a(RecyclerView.AbstractC2584z abstractC2584z, RecyclerView.ItemAnimator.C2554b c2554b, RecyclerView.ItemAnimator.C2554b c2554b2) {
        int i11;
        int i12;
        return (c2554b == null || ((i11 = c2554b.f9151a) == (i12 = c2554b2.f9151a) && c2554b.f9152b == c2554b2.f9152b)) ? mo12349w(abstractC2584z) : mo12351y(abstractC2584z, i11, c2554b.f9152b, i12, c2554b2.f9152b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: b */
    public boolean mo11901b(RecyclerView.AbstractC2584z abstractC2584z, RecyclerView.AbstractC2584z abstractC2584z2, RecyclerView.ItemAnimator.C2554b c2554b, RecyclerView.ItemAnimator.C2554b c2554b2) {
        int i11;
        int i12;
        int i13 = c2554b.f9151a;
        int i14 = c2554b.f9152b;
        if (abstractC2584z2.m12097L()) {
            int i15 = c2554b.f9151a;
            i12 = c2554b.f9152b;
            i11 = i15;
        } else {
            i11 = c2554b2.f9151a;
            i12 = c2554b2.f9152b;
        }
        return mo12350x(abstractC2584z, abstractC2584z2, i13, i14, i11, i12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: c */
    public boolean mo11902c(RecyclerView.AbstractC2584z abstractC2584z, RecyclerView.ItemAnimator.C2554b c2554b, RecyclerView.ItemAnimator.C2554b c2554b2) {
        int i11 = c2554b.f9151a;
        int i12 = c2554b.f9152b;
        View view = abstractC2584z.f9228a;
        int left = c2554b2 == null ? view.getLeft() : c2554b2.f9151a;
        int top = c2554b2 == null ? view.getTop() : c2554b2.f9152b;
        if (abstractC2584z.m12124x() || (i11 == left && i12 == top)) {
            return mo12352z(abstractC2584z);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return mo12351y(abstractC2584z, i11, i12, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: d */
    public boolean mo11903d(RecyclerView.AbstractC2584z abstractC2584z, RecyclerView.ItemAnimator.C2554b c2554b, RecyclerView.ItemAnimator.C2554b c2554b2) {
        int i11 = c2554b.f9151a;
        int i12 = c2554b2.f9151a;
        if (i11 != i12 || c2554b.f9152b != c2554b2.f9152b) {
            return mo12351y(abstractC2584z, i11, c2554b.f9152b, i12, c2554b2.f9152b);
        }
        m12490E(abstractC2584z);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    /* renamed from: f */
    public boolean mo11904f(RecyclerView.AbstractC2584z abstractC2584z) {
        return !this.f9545g || abstractC2584z.m12122v();
    }

    /* renamed from: w */
    public abstract boolean mo12349w(RecyclerView.AbstractC2584z abstractC2584z);

    /* renamed from: x */
    public abstract boolean mo12350x(RecyclerView.AbstractC2584z abstractC2584z, RecyclerView.AbstractC2584z abstractC2584z2, int i11, int i12, int i13, int i14);

    /* renamed from: y */
    public abstract boolean mo12351y(RecyclerView.AbstractC2584z abstractC2584z, int i11, int i12, int i13, int i14);

    /* renamed from: z */
    public abstract boolean mo12352z(RecyclerView.AbstractC2584z abstractC2584z);
}
