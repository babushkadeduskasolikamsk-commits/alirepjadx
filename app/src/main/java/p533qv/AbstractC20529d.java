package p533qv;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.bumptech.glide.AbstractC8303g;
import com.bumptech.glide.request.InterfaceC8445d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import tv.AbstractC21945k;

/* renamed from: qv.d */
/* loaded from: classes.dex */
public abstract class AbstractC20529d implements InterfaceC20534i {

    /* renamed from: f */
    public static final int f60348f = AbstractC8303g.f25536a;

    /* renamed from: a */
    public final a f60349a;

    /* renamed from: b */
    public final View f60350b;

    /* renamed from: c */
    public View.OnAttachStateChangeListener f60351c;

    /* renamed from: d */
    public boolean f60352d;

    /* renamed from: e */
    public boolean f60353e;

    /* renamed from: qv.d$a */
    public static final class a {

        /* renamed from: e */
        public static Integer f60354e;

        /* renamed from: a */
        public final View f60355a;

        /* renamed from: b */
        public final List f60356b = new ArrayList();

        /* renamed from: c */
        public boolean f60357c;

        /* renamed from: d */
        public ViewTreeObserverOnPreDrawListenerC23817a f60358d;

        /* renamed from: qv.d$a$a, reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class ViewTreeObserverOnPreDrawListenerC23817a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a */
            public final WeakReference f60359a;

            public ViewTreeObserverOnPreDrawListenerC23817a(a aVar) {
                this.f60359a = new WeakReference(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                Log.isLoggable("CustomViewTarget", 2);
                a aVar = (a) this.f60359a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.m65589a();
                return true;
            }
        }

        public a(View view) {
            this.f60355a = view;
        }

        /* renamed from: c */
        public static int m65588c(Context context) {
            if (f60354e == null) {
                Display defaultDisplay = ((WindowManager) AbstractC21945k.m70053d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f60354e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f60354e.intValue();
        }

        /* renamed from: a */
        public void m65589a() {
            if (this.f60356b.isEmpty()) {
                return;
            }
            int iM65594g = m65594g();
            int iM65593f = m65593f();
            if (m65596i(iM65594g, iM65593f)) {
                m65597j(iM65594g, iM65593f);
                m65590b();
            }
        }

        /* renamed from: b */
        public void m65590b() {
            ViewTreeObserver viewTreeObserver = this.f60355a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f60358d);
            }
            this.f60358d = null;
            this.f60356b.clear();
        }

        /* renamed from: d */
        public void m65591d(InterfaceC20533h interfaceC20533h) {
            int iM65594g = m65594g();
            int iM65593f = m65593f();
            if (m65596i(iM65594g, iM65593f)) {
                interfaceC20533h.mo31815d(iM65594g, iM65593f);
                return;
            }
            if (!this.f60356b.contains(interfaceC20533h)) {
                this.f60356b.add(interfaceC20533h);
            }
            if (this.f60358d == null) {
                ViewTreeObserver viewTreeObserver = this.f60355a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC23817a viewTreeObserverOnPreDrawListenerC23817a = new ViewTreeObserverOnPreDrawListenerC23817a(this);
                this.f60358d = viewTreeObserverOnPreDrawListenerC23817a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC23817a);
            }
        }

        /* renamed from: e */
        public final int m65592e(int i11, int i12, int i13) {
            int i14 = i12 - i13;
            if (i14 > 0) {
                return i14;
            }
            if (this.f60357c && this.f60355a.isLayoutRequested()) {
                return 0;
            }
            int i15 = i11 - i13;
            if (i15 > 0) {
                return i15;
            }
            if (this.f60355a.isLayoutRequested() || i12 != -2) {
                return 0;
            }
            Log.isLoggable("CustomViewTarget", 4);
            return m65588c(this.f60355a.getContext());
        }

        /* renamed from: f */
        public final int m65593f() {
            int paddingTop = this.f60355a.getPaddingTop() + this.f60355a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f60355a.getLayoutParams();
            return m65592e(this.f60355a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        /* renamed from: g */
        public final int m65594g() {
            int paddingLeft = this.f60355a.getPaddingLeft() + this.f60355a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f60355a.getLayoutParams();
            return m65592e(this.f60355a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        /* renamed from: h */
        public final boolean m65595h(int i11) {
            return i11 > 0 || i11 == Integer.MIN_VALUE;
        }

        /* renamed from: i */
        public final boolean m65596i(int i11, int i12) {
            return m65595h(i11) && m65595h(i12);
        }

        /* renamed from: j */
        public final void m65597j(int i11, int i12) {
            Iterator it = new ArrayList(this.f60356b).iterator();
            while (it.hasNext()) {
                ((InterfaceC20533h) it.next()).mo31815d(i11, i12);
            }
        }

        /* renamed from: k */
        public void m65598k(InterfaceC20533h interfaceC20533h) {
            this.f60356b.remove(interfaceC20533h);
        }
    }

    public AbstractC20529d(View view) {
        this.f60350b = (View) AbstractC21945k.m70053d(view);
        this.f60349a = new a(view);
    }

    /* renamed from: b */
    private Object m65583b() {
        return this.f60350b.getTag(f60348f);
    }

    /* renamed from: c */
    private void m65584c() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f60351c;
        if (onAttachStateChangeListener == null || this.f60353e) {
            return;
        }
        this.f60350b.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f60353e = true;
    }

    /* renamed from: j */
    private void m65585j() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f60351c;
        if (onAttachStateChangeListener == null || !this.f60353e) {
            return;
        }
        this.f60350b.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f60353e = false;
    }

    /* renamed from: n */
    private void m65586n(Object obj) {
        this.f60350b.setTag(f60348f, obj);
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: a */
    public final InterfaceC8445d mo31909a() {
        Object objM65583b = m65583b();
        if (objM65583b == null) {
            return null;
        }
        if (objM65583b instanceof InterfaceC8445d) {
            return (InterfaceC8445d) objM65583b;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: d */
    public final void mo31910d(Drawable drawable) {
        m65584c();
        m65587m(drawable);
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: e */
    public final void mo28296e(Drawable drawable) {
        this.f60349a.m65590b();
        mo31333l(drawable);
        if (this.f60352d) {
            return;
        }
        m65585j();
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: g */
    public final void mo31911g(InterfaceC8445d interfaceC8445d) {
        m65586n(interfaceC8445d);
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: h */
    public final void mo31912h(InterfaceC20533h interfaceC20533h) {
        this.f60349a.m65591d(interfaceC20533h);
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: k */
    public final void mo31913k(InterfaceC20533h interfaceC20533h) {
        this.f60349a.m65598k(interfaceC20533h);
    }

    /* renamed from: l */
    public abstract void mo31333l(Drawable drawable);

    public String toString() {
        return "Target for: " + this.f60350b;
    }

    @Override // com.bumptech.glide.manager.InterfaceC8434k
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.InterfaceC8434k
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.InterfaceC8434k
    public void onStop() {
    }

    /* renamed from: m */
    public void m65587m(Drawable drawable) {
    }
}
