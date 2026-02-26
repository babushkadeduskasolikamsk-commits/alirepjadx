package androidx.core.view;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: androidx.core.view.a0 */
/* loaded from: classes.dex */
public final class C1666a0 {

    /* renamed from: a */
    public final c f6390a;

    /* renamed from: androidx.core.view.a0$a */
    public static class a extends c {

        /* renamed from: a */
        public final View f6391a;

        public a(View view) {
            this.f6391a = view;
        }

        @Override // androidx.core.view.C1666a0.c
        /* renamed from: a */
        public void mo7543a() {
            View view = this.f6391a;
            if (view != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f6391a.getWindowToken(), 0);
            }
        }

        @Override // androidx.core.view.C1666a0.c
        /* renamed from: b */
        public void mo7544b() {
            final View viewFindViewById = this.f6391a;
            if (viewFindViewById == null) {
                return;
            }
            if (viewFindViewById.isInEditMode() || viewFindViewById.onCheckIsTextEditor()) {
                viewFindViewById.requestFocus();
            } else {
                viewFindViewById = viewFindViewById.getRootView().findFocus();
            }
            if (viewFindViewById == null) {
                viewFindViewById = this.f6391a.getRootView().findViewById(R.id.content);
            }
            if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
                return;
            }
            viewFindViewById.post(new Runnable() { // from class: androidx.core.view.z
                @Override // java.lang.Runnable
                public final void run() {
                    View view = viewFindViewById;
                    ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                }
            });
        }
    }

    /* renamed from: androidx.core.view.a0$c */
    public static class c {
        /* renamed from: a */
        public abstract void mo7543a();

        /* renamed from: b */
        public abstract void mo7544b();
    }

    public C1666a0(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f6390a = new b(view);
        } else {
            this.f6390a = new a(view);
        }
    }

    /* renamed from: a */
    public void m7540a() {
        this.f6390a.mo7543a();
    }

    /* renamed from: b */
    public void m7541b() {
        this.f6390a.mo7544b();
    }

    /* renamed from: androidx.core.view.a0$b */
    public static class b extends a {

        /* renamed from: b */
        public View f6392b;

        /* renamed from: c */
        public WindowInsetsController f6393c;

        public b(View view) {
            super(view);
            this.f6392b = view;
        }

        @Override // androidx.core.view.C1666a0.a, androidx.core.view.C1666a0.c
        /* renamed from: a */
        public void mo7543a() {
            View view;
            WindowInsetsController windowInsetsController = this.f6393c;
            if (windowInsetsController == null) {
                View view2 = this.f6392b;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController == null) {
                super.mo7543a();
                return;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListener = new WindowInsetsController.OnControllableInsetsChangedListener() { // from class: androidx.core.view.b0
                @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController2, int i11) {
                    atomicBoolean.set((i11 & 8) != 0);
                }
            };
            windowInsetsController.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            if (!atomicBoolean.get() && (view = this.f6392b) != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f6392b.getWindowToken(), 0);
            }
            windowInsetsController.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
            windowInsetsController.hide(WindowInsets.Type.ime());
        }

        @Override // androidx.core.view.C1666a0.a, androidx.core.view.C1666a0.c
        /* renamed from: b */
        public void mo7544b() {
            View view = this.f6392b;
            if (view != null && Build.VERSION.SDK_INT < 33) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).isActive();
            }
            WindowInsetsController windowInsetsController = this.f6393c;
            if (windowInsetsController == null) {
                View view2 = this.f6392b;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController != null) {
                windowInsetsController.show(WindowInsets.Type.ime());
            } else {
                super.mo7544b();
            }
        }

        public b(WindowInsetsController windowInsetsController) {
            super(null);
            this.f6393c = windowInsetsController;
        }
    }

    public C1666a0(WindowInsetsController windowInsetsController) {
        this.f6390a = new b(windowInsetsController);
    }
}
