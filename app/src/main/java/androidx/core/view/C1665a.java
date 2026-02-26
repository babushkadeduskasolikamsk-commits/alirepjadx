package androidx.core.view;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import p007a3.C0105y;
import p007a3.C0106z;
import p421n2.AbstractC19339c;

/* renamed from: androidx.core.view.a */
/* loaded from: classes.dex */
public class C1665a {

    /* renamed from: c */
    public static final View.AccessibilityDelegate f6386c = new View.AccessibilityDelegate();

    /* renamed from: a */
    public final View.AccessibilityDelegate f6387a;

    /* renamed from: b */
    public final View.AccessibilityDelegate f6388b;

    /* renamed from: androidx.core.view.a$a */
    public static final class a extends View.AccessibilityDelegate {

        /* renamed from: a */
        public final C1665a f6389a;

        public a(C1665a c1665a) {
            this.f6389a = c1665a;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f6389a.mo7526a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            C0106z c0106zMo7527b = this.f6389a.mo7527b(view);
            if (c0106zMo7527b != null) {
                return (AccessibilityNodeProvider) c0106zMo7527b.m373e();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f6389a.mo7530f(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            C0105y c0105yM252W0 = C0105y.m252W0(accessibilityNodeInfo);
            c0105yM252W0.m279K0(ViewCompat.m7266g0(view));
            c0105yM252W0.m350y0(ViewCompat.m7251b0(view));
            c0105yM252W0.m269F0(ViewCompat.m7293u(view));
            c0105yM252W0.m291Q0(ViewCompat.m7227Q(view));
            this.f6389a.mo7531g(view, c0105yM252W0);
            c0105yM252W0.m313f(accessibilityNodeInfo.getText(), view);
            List listM7525c = C1665a.m7525c(view);
            for (int i11 = 0; i11 < listM7525c.size(); i11++) {
                c0105yM252W0.m307b((C0105y.a) listM7525c.get(i11));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f6389a.mo7532h(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f6389a.mo7533i(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i11, Bundle bundle) {
            return this.f6389a.mo7534j(view, i11, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i11) {
            this.f6389a.mo7536l(view, i11);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f6389a.mo7537m(view, accessibilityEvent);
        }
    }

    /* renamed from: androidx.core.view.a$b */
    public static class b {
        /* renamed from: a */
        public static AccessibilityNodeProvider m7538a(View.AccessibilityDelegate accessibilityDelegate, View view) {
            return accessibilityDelegate.getAccessibilityNodeProvider(view);
        }

        /* renamed from: b */
        public static boolean m7539b(View.AccessibilityDelegate accessibilityDelegate, View view, int i11, Bundle bundle) {
            return accessibilityDelegate.performAccessibilityAction(view, i11, bundle);
        }
    }

    public C1665a() {
        this(f6386c);
    }

    /* renamed from: c */
    public static List m7525c(View view) {
        List list = (List) view.getTag(AbstractC19339c.f56649H);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    /* renamed from: a */
    public boolean mo7526a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f6387a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: b */
    public C0106z mo7527b(View view) {
        AccessibilityNodeProvider accessibilityNodeProviderM7538a = b.m7538a(this.f6387a, view);
        if (accessibilityNodeProviderM7538a != null) {
            return new C0106z(accessibilityNodeProviderM7538a);
        }
        return null;
    }

    /* renamed from: d */
    public View.AccessibilityDelegate m7528d() {
        return this.f6388b;
    }

    /* renamed from: e */
    public final boolean m7529e(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] clickableSpanArrM257r = C0105y.m257r(view.createAccessibilityNodeInfo().getText());
            for (int i11 = 0; clickableSpanArrM257r != null && i11 < clickableSpanArrM257r.length; i11++) {
                if (clickableSpan.equals(clickableSpanArrM257r[i11])) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: f */
    public void mo7530f(View view, AccessibilityEvent accessibilityEvent) {
        this.f6387a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: g */
    public void mo7531g(View view, C0105y c0105y) {
        this.f6387a.onInitializeAccessibilityNodeInfo(view, c0105y.m301V0());
    }

    /* renamed from: h */
    public void mo7532h(View view, AccessibilityEvent accessibilityEvent) {
        this.f6387a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    /* renamed from: i */
    public boolean mo7533i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f6387a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* renamed from: j */
    public boolean mo7534j(View view, int i11, Bundle bundle) {
        List listM7525c = m7525c(view);
        boolean zM7539b = false;
        int i12 = 0;
        while (true) {
            if (i12 >= listM7525c.size()) {
                break;
            }
            C0105y.a aVar = (C0105y.a) listM7525c.get(i12);
            if (aVar.m354b() == i11) {
                zM7539b = aVar.m356d(view, bundle);
                break;
            }
            i12++;
        }
        if (!zM7539b) {
            zM7539b = b.m7539b(this.f6387a, view, i11, bundle);
        }
        return (zM7539b || i11 != AbstractC19339c.f56661a || bundle == null) ? zM7539b : m7535k(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
    }

    /* renamed from: k */
    public final boolean m7535k(int i11, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(AbstractC19339c.f56650I);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i11)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!m7529e(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    /* renamed from: l */
    public void mo7536l(View view, int i11) {
        this.f6387a.sendAccessibilityEvent(view, i11);
    }

    /* renamed from: m */
    public void mo7537m(View view, AccessibilityEvent accessibilityEvent) {
        this.f6387a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public C1665a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f6387a = accessibilityDelegate;
        this.f6388b = new a(this);
    }
}
