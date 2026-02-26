package ca;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.preference.PreferenceManager;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import p620t9.AbstractC21818k;

/* renamed from: ca.a */
/* loaded from: classes4.dex */
public class DialogC3636a extends Dialog {

    /* renamed from: a */
    public View.OnTouchListener f12486a;

    /* renamed from: ca.a$a */
    public static class a {

        /* renamed from: a */
        public Drawable f12487a;

        /* renamed from: b */
        public float f12488b;

        /* renamed from: c */
        public float f12489c;

        /* renamed from: d */
        public int f12490d;

        /* renamed from: e */
        public int f12491e;

        /* renamed from: f */
        public int f12492f = -872415232;

        /* renamed from: g */
        public boolean f12493g;

        /* renamed from: h */
        public View f12494h;

        public a(View view, int i11, int i12) {
            this.f12494h = view;
            this.f12490d = i11;
            this.f12491e = i12;
        }

        /* renamed from: a */
        public int m15823a() {
            return this.f12492f;
        }

        /* renamed from: b */
        public Drawable m15824b() {
            return this.f12487a;
        }

        /* renamed from: c */
        public float m15825c() {
            if (this.f12487a == null) {
                return 0.0f;
            }
            return r0.getIntrinsicWidth() * this.f12488b;
        }

        /* renamed from: d */
        public float m15826d() {
            if (this.f12487a == null) {
                return 0.0f;
            }
            return r0.getIntrinsicHeight() * this.f12489c;
        }

        /* renamed from: e */
        public View m15827e() {
            return this.f12494h;
        }

        /* renamed from: f */
        public int m15828f() {
            return this.f12490d;
        }

        /* renamed from: g */
        public int m15829g() {
            return this.f12491e;
        }

        /* renamed from: h */
        public boolean m15830h() {
            return this.f12493g;
        }
    }

    public DialogC3636a(Context context) {
        this(context, AbstractC21818k.f64466c);
    }

    /* renamed from: a */
    public static View m15815a(Context context, a aVar, Point point) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setBackgroundColor(aVar.m15823a());
        if (aVar.m15824b() != null) {
            View imageView = new ImageView(context);
            float fM15825c = point.x - aVar.m15825c();
            float fM15826d = point.y - aVar.m15826d();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 51;
            layoutParams.leftMargin = (int) fM15825c;
            layoutParams.topMargin = (int) fM15826d;
            imageView.setLayoutParams(layoutParams);
            frameLayout.addView(imageView);
            return frameLayout;
        }
        if (aVar.m15827e() != null) {
            View viewM15827e = aVar.m15827e();
            float fM15825c2 = point.x - aVar.m15825c();
            float fM15826d2 = point.y - aVar.m15826d();
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 51;
            layoutParams2.leftMargin = ((int) fM15825c2) + aVar.m15828f();
            layoutParams2.topMargin = ((int) fM15826d2) + aVar.m15829g();
            viewM15827e.setLayoutParams(layoutParams2);
            frameLayout.addView(viewM15827e);
        }
        return frameLayout;
    }

    /* renamed from: b */
    public static SharedPreferences m15816b(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context);
    }

    /* renamed from: c */
    public static Point m15817c(View view, Window window) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        Rect rect2 = new Rect();
        window.getDecorView().getWindowVisibleDisplayFrame(rect2);
        Point point = new Point();
        point.x = rect.left;
        point.y = rect.top - rect2.top;
        return point;
    }

    /* renamed from: d */
    public static void m15818d(Context context, String str) {
        m15816b(context).edit().putBoolean(str + "_shown", false).commit();
    }

    /* renamed from: f */
    public static boolean m15819f(Context context, String str) {
        return m15816b(context).getBoolean(str + "_shown", true);
    }

    /* renamed from: g */
    public static Dialog m15820g(Context context, String str, a aVar, View view, Window window) {
        return m15821h(context, str, aVar, view, window, null);
    }

    /* renamed from: h */
    public static Dialog m15821h(Context context, String str, a aVar, View view, Window window, DialogInterface.OnCancelListener onCancelListener) {
        DialogC3636a dialogC3636a = new DialogC3636a(context);
        dialogC3636a.setContentView(m15815a(context, aVar, m15817c(view, window)));
        m15818d(context.getApplicationContext(), str);
        if (onCancelListener != null) {
            dialogC3636a.setOnCancelListener(onCancelListener);
        }
        if (aVar.m15830h()) {
            dialogC3636a.getWindow().setFlags(131072, 131072);
        }
        try {
            dialogC3636a.show();
        } catch (Exception unused) {
        }
        return dialogC3636a;
    }

    /* renamed from: e */
    public void m15822e(View.OnTouchListener onTouchListener) {
        this.f12486a = onTouchListener;
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent motionEvent) {
        View.OnTouchListener onTouchListener = this.f12486a;
        if (onTouchListener != null && onTouchListener.onTouch(getWindow().getDecorView(), motionEvent)) {
            return true;
        }
        if (motionEvent.getAction() != 0) {
            return super.onTouchEvent(motionEvent);
        }
        Context context = getContext();
        if (context == null || !(context instanceof Activity)) {
            if (isShowing()) {
                cancel();
            }
        } else if (!((Activity) context).isFinishing() && isShowing()) {
            cancel();
        }
        return true;
    }

    public DialogC3636a(Context context, int i11) {
        super(context, i11);
    }
}
