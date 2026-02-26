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

/* renamed from: qv.j */
/* loaded from: classes.dex */
public abstract class AbstractC20535j extends AbstractC20526a {

    /* renamed from: f */
    public static boolean f60361f;

    /* renamed from: g */
    public static int f60362g = AbstractC8303g.f25536a;

    /* renamed from: a */
    public final View f60363a;

    /* renamed from: b */
    public final a f60364b;

    /* renamed from: c */
    public View.OnAttachStateChangeListener f60365c;

    /* renamed from: d */
    public boolean f60366d;

    /* renamed from: e */
    public boolean f60367e;

    /* renamed from: qv.j$a */
    public static final class a {

        /* renamed from: e */
        public static Integer f60368e;

        /* renamed from: a */
        public final View f60369a;

        /* renamed from: b */
        public final List f60370b = new ArrayList();

        /* renamed from: c */
        public boolean f60371c;

        /* renamed from: d */
        public ViewTreeObserverOnPreDrawListenerC23818a f60372d;

        /* renamed from: qv.j$a$a, reason: collision with other inner class name */
        public static final class ViewTreeObserverOnPreDrawListenerC23818a implements ViewTreeObserver.OnPreDrawListener {

            /* renamed from: a */
            public final WeakReference f60373a;

            public ViewTreeObserverOnPreDrawListenerC23818a(a aVar) {
                this.f60373a = new WeakReference(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                Log.isLoggable("ViewTarget", 2);
                a aVar = (a) this.f60373a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.m65611a();
                return true;
            }
        }

        public a(View view) {
            this.f60369a = view;
        }

        /* renamed from: c */
        public static int m65610c(Context context) {
            if (f60368e == null) {
                Display defaultDisplay = ((WindowManager) AbstractC21945k.m70053d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f60368e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f60368e.intValue();
        }

        /* renamed from: a */
        public void m65611a() {
            if (this.f60370b.isEmpty()) {
                return;
            }
            int iM65616g = m65616g();
            int iM65615f = m65615f();
            if (m65618i(iM65616g, iM65615f)) {
                m65619j(iM65616g, iM65615f);
                m65612b();
            }
        }

        /* renamed from: b */
        public void m65612b() {
            ViewTreeObserver viewTreeObserver = this.f60369a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f60372d);
            }
            this.f60372d = null;
            this.f60370b.clear();
        }

        /* renamed from: d */
        public void m65613d(InterfaceC20533h interfaceC20533h) {
            int iM65616g = m65616g();
            int iM65615f = m65615f();
            if (m65618i(iM65616g, iM65615f)) {
                interfaceC20533h.mo31815d(iM65616g, iM65615f);
                return;
            }
            if (!this.f60370b.contains(interfaceC20533h)) {
                this.f60370b.add(interfaceC20533h);
            }
            if (this.f60372d == null) {
                ViewTreeObserver viewTreeObserver = this.f60369a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC23818a viewTreeObserverOnPreDrawListenerC23818a = new ViewTreeObserverOnPreDrawListenerC23818a(this);
                this.f60372d = viewTreeObserverOnPreDrawListenerC23818a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC23818a);
            }
        }

        /* renamed from: e */
        public final int m65614e(int i11, int i12, int i13) {
            int i14 = i12 - i13;
            if (i14 > 0) {
                return i14;
            }
            if (this.f60371c && this.f60369a.isLayoutRequested()) {
                return 0;
            }
            int i15 = i11 - i13;
            if (i15 > 0) {
                return i15;
            }
            if (this.f60369a.isLayoutRequested() || i12 != -2) {
                return 0;
            }
            Log.isLoggable("ViewTarget", 4);
            return m65610c(this.f60369a.getContext());
        }

        /* renamed from: f */
        public final int m65615f() {
            int paddingTop = this.f60369a.getPaddingTop() + this.f60369a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f60369a.getLayoutParams();
            return m65614e(this.f60369a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        /* renamed from: g */
        public final int m65616g() {
            int paddingLeft = this.f60369a.getPaddingLeft() + this.f60369a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f60369a.getLayoutParams();
            return m65614e(this.f60369a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        /* renamed from: h */
        public final boolean m65617h(int i11) {
            return i11 > 0 || i11 == Integer.MIN_VALUE;
        }

        /* renamed from: i */
        public final boolean m65618i(int i11, int i12) {
            return m65617h(i11) && m65617h(i12);
        }

        /* renamed from: j */
        public final void m65619j(int i11, int i12) {
            Iterator it = new ArrayList(this.f60370b).iterator();
            while (it.hasNext()) {
                ((InterfaceC20533h) it.next()).mo31815d(i11, i12);
            }
        }

        /* renamed from: k */
        public void m65620k(InterfaceC20533h interfaceC20533h) {
            this.f60370b.remove(interfaceC20533h);
        }
    }

    public AbstractC20535j(View view) {
        this.f60363a = (View) AbstractC21945k.m70053d(view);
        this.f60364b = new a(view);
    }

    /* renamed from: o */
    public static void m65605o(int i11) {
        if (f60361f) {
            throw new IllegalArgumentException("You cannot set the tag id more than once or change the tag id after the first request has been made");
        }
        f60362g = i11;
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: a */
    public InterfaceC8445d mo31909a() {
        Object objM65606j = m65606j();
        if (objM65606j == null) {
            return null;
        }
        if (objM65606j instanceof InterfaceC8445d) {
            return (InterfaceC8445d) objM65606j;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // p533qv.AbstractC20526a, p533qv.InterfaceC20534i
    /* renamed from: d */
    public void mo31910d(Drawable drawable) {
        super.mo31910d(drawable);
        m65607l();
    }

    @Override // p533qv.AbstractC20526a, p533qv.InterfaceC20534i
    /* renamed from: e */
    public void mo28296e(Drawable drawable) {
        super.mo28296e(drawable);
        this.f60364b.m65612b();
        if (this.f60366d) {
            return;
        }
        m65608m();
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: g */
    public void mo31911g(InterfaceC8445d interfaceC8445d) {
        m65609n(interfaceC8445d);
    }

    public View getView() {
        return this.f60363a;
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: h */
    public void mo31912h(InterfaceC20533h interfaceC20533h) {
        this.f60364b.m65613d(interfaceC20533h);
    }

    /* renamed from: j */
    public final Object m65606j() {
        return this.f60363a.getTag(f60362g);
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: k */
    public void mo31913k(InterfaceC20533h interfaceC20533h) {
        this.f60364b.m65620k(interfaceC20533h);
    }

    /* renamed from: l */
    public final void m65607l() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f60365c;
        if (onAttachStateChangeListener == null || this.f60367e) {
            return;
        }
        this.f60363a.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f60367e = true;
    }

    /* renamed from: m */
    public final void m65608m() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f60365c;
        if (onAttachStateChangeListener == null || !this.f60367e) {
            return;
        }
        this.f60363a.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f60367e = false;
    }

    /* renamed from: n */
    public final void m65609n(Object obj) {
        f60361f = true;
        this.f60363a.setTag(f60362g, obj);
    }

    public String toString() {
        return "Target for: " + this.f60363a;
    }
}
