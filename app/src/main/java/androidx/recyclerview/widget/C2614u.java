package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.C1665a;
import androidx.core.view.ViewCompat;
import java.util.Map;
import java.util.WeakHashMap;
import p007a3.C0105y;
import p007a3.C0106z;

/* renamed from: androidx.recyclerview.widget.u */
/* loaded from: classes.dex */
public class C2614u extends C1665a {

    /* renamed from: d */
    public final RecyclerView f9541d;

    /* renamed from: e */
    public final a f9542e;

    /* renamed from: androidx.recyclerview.widget.u$a */
    public static class a extends C1665a {

        /* renamed from: d */
        public final C2614u f9543d;

        /* renamed from: e */
        public Map f9544e = new WeakHashMap();

        public a(C2614u c2614u) {
            this.f9543d = c2614u;
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: a */
        public boolean mo7526a(View view, AccessibilityEvent accessibilityEvent) {
            C1665a c1665a = (C1665a) this.f9544e.get(view);
            return c1665a != null ? c1665a.mo7526a(view, accessibilityEvent) : super.mo7526a(view, accessibilityEvent);
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: b */
        public C0106z mo7527b(View view) {
            C1665a c1665a = (C1665a) this.f9544e.get(view);
            return c1665a != null ? c1665a.mo7527b(view) : super.mo7527b(view);
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: f */
        public void mo7530f(View view, AccessibilityEvent accessibilityEvent) {
            C1665a c1665a = (C1665a) this.f9544e.get(view);
            if (c1665a != null) {
                c1665a.mo7530f(view, accessibilityEvent);
            } else {
                super.mo7530f(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: g */
        public void mo7531g(View view, C0105y c0105y) {
            if (this.f9543d.m12480o() || this.f9543d.f9541d.getLayoutManager() == null) {
                super.mo7531g(view, c0105y);
                return;
            }
            this.f9543d.f9541d.getLayoutManager().onInitializeAccessibilityNodeInfoForItem(view, c0105y);
            C1665a c1665a = (C1665a) this.f9544e.get(view);
            if (c1665a != null) {
                c1665a.mo7531g(view, c0105y);
            } else {
                super.mo7531g(view, c0105y);
            }
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: h */
        public void mo7532h(View view, AccessibilityEvent accessibilityEvent) {
            C1665a c1665a = (C1665a) this.f9544e.get(view);
            if (c1665a != null) {
                c1665a.mo7532h(view, accessibilityEvent);
            } else {
                super.mo7532h(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: i */
        public boolean mo7533i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            C1665a c1665a = (C1665a) this.f9544e.get(viewGroup);
            return c1665a != null ? c1665a.mo7533i(viewGroup, view, accessibilityEvent) : super.mo7533i(viewGroup, view, accessibilityEvent);
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: j */
        public boolean mo7534j(View view, int i11, Bundle bundle) {
            if (this.f9543d.m12480o() || this.f9543d.f9541d.getLayoutManager() == null) {
                return super.mo7534j(view, i11, bundle);
            }
            C1665a c1665a = (C1665a) this.f9544e.get(view);
            if (c1665a != null) {
                if (c1665a.mo7534j(view, i11, bundle)) {
                    return true;
                }
            } else if (super.mo7534j(view, i11, bundle)) {
                return true;
            }
            return this.f9543d.f9541d.getLayoutManager().performAccessibilityActionForItem(view, i11, bundle);
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: l */
        public void mo7536l(View view, int i11) {
            C1665a c1665a = (C1665a) this.f9544e.get(view);
            if (c1665a != null) {
                c1665a.mo7536l(view, i11);
            } else {
                super.mo7536l(view, i11);
            }
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: m */
        public void mo7537m(View view, AccessibilityEvent accessibilityEvent) {
            C1665a c1665a = (C1665a) this.f9544e.get(view);
            if (c1665a != null) {
                c1665a.mo7537m(view, accessibilityEvent);
            } else {
                super.mo7537m(view, accessibilityEvent);
            }
        }

        /* renamed from: n */
        public C1665a m12481n(View view) {
            return (C1665a) this.f9544e.remove(view);
        }

        /* renamed from: o */
        public void m12482o(View view) {
            C1665a c1665aM7285q = ViewCompat.m7285q(view);
            if (c1665aM7285q == null || c1665aM7285q == this) {
                return;
            }
            this.f9544e.put(view, c1665aM7285q);
        }
    }

    public C2614u(RecyclerView recyclerView) {
        this.f9541d = recyclerView;
        C1665a c1665aM12479n = m12479n();
        if (c1665aM12479n == null || !(c1665aM12479n instanceof a)) {
            this.f9542e = new a(this);
        } else {
            this.f9542e = (a) c1665aM12479n;
        }
    }

    @Override // androidx.core.view.C1665a
    /* renamed from: f */
    public void mo7530f(View view, AccessibilityEvent accessibilityEvent) {
        super.mo7530f(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || m12480o()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().onInitializeAccessibilityEvent(accessibilityEvent);
        }
    }

    @Override // androidx.core.view.C1665a
    /* renamed from: g */
    public void mo7531g(View view, C0105y c0105y) {
        super.mo7531g(view, c0105y);
        if (m12480o() || this.f9541d.getLayoutManager() == null) {
            return;
        }
        this.f9541d.getLayoutManager().onInitializeAccessibilityNodeInfo(c0105y);
    }

    @Override // androidx.core.view.C1665a
    /* renamed from: j */
    public boolean mo7534j(View view, int i11, Bundle bundle) {
        if (super.mo7534j(view, i11, bundle)) {
            return true;
        }
        if (m12480o() || this.f9541d.getLayoutManager() == null) {
            return false;
        }
        return this.f9541d.getLayoutManager().performAccessibilityAction(i11, bundle);
    }

    /* renamed from: n */
    public C1665a m12479n() {
        return this.f9542e;
    }

    /* renamed from: o */
    public boolean m12480o() {
        return this.f9541d.m11865v0();
    }
}
