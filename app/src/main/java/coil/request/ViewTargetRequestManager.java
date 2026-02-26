package coil.request;

import android.view.View;
import coil.util.AbstractC3826j;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18457p1;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18468s0;
import kotlinx.coroutines.InterfaceC18512v1;

/* loaded from: classes3.dex */
public final class ViewTargetRequestManager implements View.OnAttachStateChangeListener {

    /* renamed from: a */
    public final View f12931a;

    /* renamed from: b */
    public C3805q f12932b;

    /* renamed from: c */
    public InterfaceC18512v1 f12933c;

    /* renamed from: d */
    public ViewTargetRequestDelegate f12934d;

    /* renamed from: e */
    public boolean f12935e;

    public ViewTargetRequestManager(View view) {
        this.f12931a = view;
    }

    /* renamed from: a */
    public final synchronized void m16350a() {
        try {
            InterfaceC18512v1 interfaceC18512v1 = this.f12933c;
            if (interfaceC18512v1 != null) {
                InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
            }
            this.f12933c = AbstractC18431j.m59116d(C18457p1.f53675a, C18527z0.m59438c().mo57683w0(), null, new ViewTargetRequestManager$dispose$1(this, null), 2, null);
            this.f12932b = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public final synchronized C3805q m16351b(InterfaceC18468s0 interfaceC18468s0) {
        C3805q c3805q = this.f12932b;
        if (c3805q != null && AbstractC3826j.m16546q() && this.f12935e) {
            this.f12935e = false;
            c3805q.m16475b(interfaceC18468s0);
            return c3805q;
        }
        InterfaceC18512v1 interfaceC18512v1 = this.f12933c;
        if (interfaceC18512v1 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        }
        this.f12933c = null;
        C3805q c3805q2 = new C3805q(this.f12931a, interfaceC18468s0);
        this.f12932b = c3805q2;
        return c3805q2;
    }

    /* renamed from: c */
    public final void m16352c(ViewTargetRequestDelegate viewTargetRequestDelegate) {
        ViewTargetRequestDelegate viewTargetRequestDelegate2 = this.f12934d;
        if (viewTargetRequestDelegate2 != null) {
            viewTargetRequestDelegate2.m16348e();
        }
        this.f12934d = viewTargetRequestDelegate;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        ViewTargetRequestDelegate viewTargetRequestDelegate = this.f12934d;
        if (viewTargetRequestDelegate == null) {
            return;
        }
        this.f12935e = true;
        viewTargetRequestDelegate.m16349f();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        ViewTargetRequestDelegate viewTargetRequestDelegate = this.f12934d;
        if (viewTargetRequestDelegate != null) {
            viewTargetRequestDelegate.m16348e();
        }
    }
}
