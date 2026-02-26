package com.google.android.material.bottomsheet;

import a20.C0072c;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.DialogC0526m;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC1691m0;
import androidx.core.view.C1665a;
import androidx.core.view.InterfaceC1706u;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.AbstractC10945e;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.p125uc.webview.export.extension.UCCore;
import k10.AbstractC17635c;
import k10.AbstractC17639g;
import k10.AbstractC17641i;
import k10.AbstractC17644l;
import p007a3.C0105y;
import t10.AbstractC21671a;

/* renamed from: com.google.android.material.bottomsheet.a */
/* loaded from: classes.dex */
public class DialogC10825a extends DialogC0526m {

    /* renamed from: f */
    public BottomSheetBehavior f32963f;

    /* renamed from: g */
    public FrameLayout f32964g;

    /* renamed from: h */
    public CoordinatorLayout f32965h;

    /* renamed from: i */
    public FrameLayout f32966i;

    /* renamed from: j */
    public boolean f32967j;

    /* renamed from: k */
    public boolean f32968k;

    /* renamed from: l */
    public boolean f32969l;

    /* renamed from: m */
    public boolean f32970m;

    /* renamed from: n */
    public f f32971n;

    /* renamed from: o */
    public boolean f32972o;

    /* renamed from: p */
    public C0072c f32973p;

    /* renamed from: q */
    public BottomSheetBehavior.AbstractC10821g f32974q;

    /* renamed from: com.google.android.material.bottomsheet.a$a */
    /* loaded from: classes5.dex */
    public class a implements InterfaceC1706u {
        public a() {
        }

        @Override // androidx.core.view.InterfaceC1706u
        /* renamed from: x0 */
        public WindowInsetsCompat mo1472x0(View view, WindowInsetsCompat windowInsetsCompat) {
            if (DialogC10825a.this.f32971n != null) {
                DialogC10825a.this.f32963f.m38161F0(DialogC10825a.this.f32971n);
            }
            if (windowInsetsCompat != null) {
                DialogC10825a dialogC10825a = DialogC10825a.this;
                dialogC10825a.f32971n = new f(dialogC10825a.f32966i, windowInsetsCompat, null);
                DialogC10825a.this.f32971n.m38248e(DialogC10825a.this.getWindow());
                DialogC10825a.this.f32963f.m38184c0(DialogC10825a.this.f32971n);
            }
            return windowInsetsCompat;
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.a$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DialogC10825a dialogC10825a = DialogC10825a.this;
            if (dialogC10825a.f32968k && dialogC10825a.isShowing() && DialogC10825a.this.m38244s()) {
                DialogC10825a.this.cancel();
            }
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.a$c */
    public class c extends C1665a {
        public c() {
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: g */
        public void mo7531g(View view, C0105y c0105y) {
            super.mo7531g(view, c0105y);
            if (!DialogC10825a.this.f32968k) {
                c0105y.m340t0(false);
            } else {
                c0105y.m306a(UCCore.VERIFY_POLICY_WITH_MD5);
                c0105y.m340t0(true);
            }
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: j */
        public boolean mo7534j(View view, int i11, Bundle bundle) {
            if (i11 == 1048576) {
                DialogC10825a dialogC10825a = DialogC10825a.this;
                if (dialogC10825a.f32968k) {
                    dialogC10825a.cancel();
                    return true;
                }
            }
            return super.mo7534j(view, i11, bundle);
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.a$d */
    public class d implements View.OnTouchListener {
        public d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.a$e */
    public class e extends BottomSheetBehavior.AbstractC10821g {
        public e() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC10821g
        /* renamed from: b */
        public void mo28294b(View view, float f11) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC10821g
        /* renamed from: c */
        public void mo28196c(View view, int i11) {
            if (i11 == 5) {
                DialogC10825a.this.cancel();
            }
        }
    }

    /* renamed from: com.google.android.material.bottomsheet.a$f */
    /* loaded from: classes5.dex */
    public static class f extends BottomSheetBehavior.AbstractC10821g {

        /* renamed from: a */
        public final Boolean f32980a;

        /* renamed from: b */
        public final WindowInsetsCompat f32981b;

        /* renamed from: c */
        public Window f32982c;

        /* renamed from: d */
        public boolean f32983d;

        public /* synthetic */ f(View view, WindowInsetsCompat windowInsetsCompat, a aVar) {
            this(view, windowInsetsCompat);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC10821g
        /* renamed from: a */
        public void mo38222a(View view) {
            m38247d(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC10821g
        /* renamed from: b */
        public void mo28294b(View view, float f11) {
            m38247d(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC10821g
        /* renamed from: c */
        public void mo28196c(View view, int i11) {
            m38247d(view);
        }

        /* renamed from: d */
        public final void m38247d(View view) {
            if (view.getTop() < this.f32981b.m7466l()) {
                Window window = this.f32982c;
                if (window != null) {
                    Boolean bool = this.f32980a;
                    AbstractC10945e.m39113f(window, bool == null ? this.f32983d : bool.booleanValue());
                }
                view.setPadding(view.getPaddingLeft(), this.f32981b.m7466l() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
                return;
            }
            if (view.getTop() != 0) {
                Window window2 = this.f32982c;
                if (window2 != null) {
                    AbstractC10945e.m39113f(window2, this.f32983d);
                }
                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            }
        }

        /* renamed from: e */
        public void m38248e(Window window) {
            if (this.f32982c == window) {
                return;
            }
            this.f32982c = window;
            if (window != null) {
                this.f32983d = AbstractC1691m0.m7660a(window, window.getDecorView()).m7708c();
            }
        }

        public f(View view, WindowInsetsCompat windowInsetsCompat) {
            this.f32981b = windowInsetsCompat;
            MaterialShapeDrawable materialShapeDrawableM38211t0 = BottomSheetBehavior.m38155q0(view).m38211t0();
            ColorStateList fillColor = materialShapeDrawableM38211t0 != null ? materialShapeDrawableM38211t0.getFillColor() : ViewCompat.m7299x(view);
            if (fillColor != null) {
                this.f32980a = Boolean.valueOf(AbstractC21671a.m69424i(fillColor.getDefaultColor()));
                return;
            }
            Integer numM39121h = AbstractC10946e0.m39121h(view);
            if (numM39121h != null) {
                this.f32980a = Boolean.valueOf(AbstractC21671a.m69424i(numM39121h.intValue()));
            } else {
                this.f32980a = null;
            }
        }
    }

    public DialogC10825a(Context context, int i11) {
        super(context, m38235f(context, i11));
        this.f32968k = true;
        this.f32969l = true;
        this.f32974q = new e();
        m1546j(1);
        this.f32972o = getContext().getTheme().obtainStyledAttributes(new int[]{AbstractC17635c.f50903y}).getBoolean(0, false);
    }

    /* renamed from: f */
    public static int m38235f(Context context, int i11) {
        if (i11 != 0) {
            return i11;
        }
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(AbstractC17635c.f50866e, typedValue, true) ? typedValue.resourceId : AbstractC17644l.f51230g;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        BottomSheetBehavior bottomSheetBehaviorM38241p = m38241p();
        if (!this.f32967j || bottomSheetBehaviorM38241p.m38212u0() == 5) {
            super.cancel();
        } else {
            bottomSheetBehaviorM38241p.m38180Z0(5);
        }
    }

    /* renamed from: o */
    public final FrameLayout m38240o() {
        if (this.f32964g == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), AbstractC17641i.f51128b, null);
            this.f32964g = frameLayout;
            this.f32965h = (CoordinatorLayout) frameLayout.findViewById(AbstractC17639g.f51073e);
            FrameLayout frameLayout2 = (FrameLayout) this.f32964g.findViewById(AbstractC17639g.f51075f);
            this.f32966i = frameLayout2;
            BottomSheetBehavior bottomSheetBehaviorM38155q0 = BottomSheetBehavior.m38155q0(frameLayout2);
            this.f32963f = bottomSheetBehaviorM38155q0;
            bottomSheetBehaviorM38155q0.m38184c0(this.f32974q);
            this.f32963f.m38172R0(this.f32968k);
            this.f32973p = new C0072c(this.f32963f, this.f32966i);
        }
        return this.f32964g;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z11 = this.f32972o && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.f32964g;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z11);
            }
            CoordinatorLayout coordinatorLayout = this.f32965h;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z11);
            }
            AbstractC1691m0.m7661b(window, !z11);
            f fVar = this.f32971n;
            if (fVar != null) {
                fVar.m38248e(window);
            }
        }
        m38245t();
    }

    @Override // androidx.appcompat.app.DialogC0526m, androidx.view.DialogC0446j, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            int i11 = Build.VERSION.SDK_INT;
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            if (i11 < 23) {
                window.addFlags(67108864);
            }
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        f fVar = this.f32971n;
        if (fVar != null) {
            fVar.m38248e(null);
        }
        C0072c c0072c = this.f32973p;
        if (c0072c != null) {
            c0072c.m177f();
        }
    }

    @Override // androidx.view.DialogC0446j, android.app.Dialog
    public void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.f32963f;
        if (bottomSheetBehavior == null || bottomSheetBehavior.m38212u0() != 5) {
            return;
        }
        this.f32963f.m38180Z0(4);
    }

    /* renamed from: p */
    public BottomSheetBehavior m38241p() {
        if (this.f32963f == null) {
            m38240o();
        }
        return this.f32963f;
    }

    /* renamed from: q */
    public boolean m38242q() {
        return this.f32967j;
    }

    /* renamed from: r */
    public void m38243r() {
        this.f32963f.m38161F0(this.f32974q);
    }

    /* renamed from: s */
    public boolean m38244s() {
        if (!this.f32970m) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            this.f32969l = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.f32970m = true;
        }
        return this.f32969l;
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z11) {
        super.setCancelable(z11);
        if (this.f32968k != z11) {
            this.f32968k = z11;
            BottomSheetBehavior bottomSheetBehavior = this.f32963f;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.m38172R0(z11);
            }
            if (getWindow() != null) {
                m38245t();
            }
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z11) {
        super.setCanceledOnTouchOutside(z11);
        if (z11 && !this.f32968k) {
            this.f32968k = true;
        }
        this.f32969l = z11;
        this.f32970m = true;
    }

    @Override // androidx.appcompat.app.DialogC0526m, androidx.view.DialogC0446j, android.app.Dialog
    public void setContentView(int i11) {
        super.setContentView(m38246u(i11, null, null));
    }

    /* renamed from: t */
    public final void m38245t() {
        C0072c c0072c = this.f32973p;
        if (c0072c == null) {
            return;
        }
        if (this.f32968k) {
            c0072c.m174c();
        } else {
            c0072c.m177f();
        }
    }

    /* renamed from: u */
    public final View m38246u(int i11, View view, ViewGroup.LayoutParams layoutParams) {
        m38240o();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f32964g.findViewById(AbstractC17639g.f51073e);
        if (i11 != 0 && view == null) {
            view = getLayoutInflater().inflate(i11, (ViewGroup) coordinatorLayout, false);
        }
        if (this.f32972o) {
            ViewCompat.m7230R0(this.f32966i, new a());
        }
        this.f32966i.removeAllViews();
        if (layoutParams == null) {
            this.f32966i.addView(view);
        } else {
            this.f32966i.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(AbstractC17639g.f51106u0).setOnClickListener(new b());
        ViewCompat.m7196A0(this.f32966i, new c());
        this.f32966i.setOnTouchListener(new d());
        return this.f32964g;
    }

    @Override // androidx.appcompat.app.DialogC0526m, androidx.view.DialogC0446j, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(m38246u(0, view, null));
    }

    @Override // androidx.appcompat.app.DialogC0526m, androidx.view.DialogC0446j, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(m38246u(0, view, layoutParams));
    }
}
