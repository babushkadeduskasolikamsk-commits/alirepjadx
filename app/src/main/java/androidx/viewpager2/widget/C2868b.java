package androidx.viewpager2.widget;

import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* renamed from: androidx.viewpager2.widget.b */
/* loaded from: classes.dex */
public final class C2868b extends ViewPager2.AbstractC2861i {

    /* renamed from: a */
    public final List f10403a;

    public C2868b(int i11) {
        this.f10403a = new ArrayList(i11);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2861i
    /* renamed from: a */
    public void mo13501a(int i11) {
        try {
            Iterator it = this.f10403a.iterator();
            while (it.hasNext()) {
                ((ViewPager2.AbstractC2861i) it.next()).mo13501a(i11);
            }
        } catch (ConcurrentModificationException e11) {
            m13534f(e11);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2861i
    /* renamed from: b */
    public void mo13522b(int i11, float f11, int i12) {
        try {
            Iterator it = this.f10403a.iterator();
            while (it.hasNext()) {
                ((ViewPager2.AbstractC2861i) it.next()).mo13522b(i11, f11, i12);
            }
        } catch (ConcurrentModificationException e11) {
            m13534f(e11);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2861i
    /* renamed from: c */
    public void mo13502c(int i11) {
        try {
            Iterator it = this.f10403a.iterator();
            while (it.hasNext()) {
                ((ViewPager2.AbstractC2861i) it.next()).mo13502c(i11);
            }
        } catch (ConcurrentModificationException e11) {
            m13534f(e11);
        }
    }

    /* renamed from: d */
    public void m13532d(ViewPager2.AbstractC2861i abstractC2861i) {
        this.f10403a.add(abstractC2861i);
    }

    /* renamed from: e */
    public void m13533e(ViewPager2.AbstractC2861i abstractC2861i) {
        this.f10403a.remove(abstractC2861i);
    }

    /* renamed from: f */
    public final void m13534f(ConcurrentModificationException concurrentModificationException) {
        throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", concurrentModificationException);
    }
}
