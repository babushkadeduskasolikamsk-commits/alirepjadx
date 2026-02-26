package com.alibaba.felin.optional.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.alibaba.felin.optional.dialog.MaterialDialog;

/* renamed from: com.alibaba.felin.optional.dialog.c */
/* loaded from: classes4.dex */
public abstract class AbstractC4428c {

    /* renamed from: com.alibaba.felin.optional.dialog.c$a */
    public static class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ MaterialDialog f15566a;

        /* renamed from: b */
        public final /* synthetic */ MaterialDialog.C4417d f15567b;

        public a(MaterialDialog materialDialog, MaterialDialog.C4417d c4417d) {
            this.f15566a = materialDialog;
            this.f15567b = c4417d;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15566a.m18496f().requestFocus();
            InputMethodManager inputMethodManager = (InputMethodManager) this.f15567b.m18513j().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(this.f15566a.m18496f(), 1);
            }
        }
    }

    /* renamed from: com.alibaba.felin.optional.dialog.c$b */
    public static class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ MaterialDialog f15568a;

        /* renamed from: b */
        public final /* synthetic */ MaterialDialog.C4417d f15569b;

        public b(MaterialDialog materialDialog, MaterialDialog.C4417d c4417d) {
            this.f15568a = materialDialog;
            this.f15569b = c4417d;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15568a.m18496f().requestFocus();
            InputMethodManager inputMethodManager = (InputMethodManager) this.f15569b.m18513j().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(this.f15568a.m18496f().getWindowToken(), 0);
            }
        }
    }

    /* renamed from: com.alibaba.felin.optional.dialog.c$c */
    public static /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f15570a;

        static {
            int[] iArr = new int[GravityEnum.values().length];
            f15570a = iArr;
            try {
                iArr[GravityEnum.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15570a[GravityEnum.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public static int m18555a(int i11, float f11) {
        return Color.argb(Math.round(Color.alpha(i11) * f11), Color.red(i11), Color.green(i11), Color.blue(i11));
    }

    /* renamed from: b */
    public static int m18556b(GravityEnum gravityEnum) {
        int i11 = c.f15570a[gravityEnum.ordinal()];
        int i12 = 1;
        if (i11 != 1) {
            i12 = 2;
            if (i11 != 2) {
                return 0;
            }
        }
        return i12;
    }

    /* renamed from: c */
    public static void m18557c(DialogInterface dialogInterface, MaterialDialog.C4417d c4417d) {
        MaterialDialog materialDialog = (MaterialDialog) dialogInterface;
        if (materialDialog.m18496f() == null) {
            return;
        }
        materialDialog.m18496f().post(new b(materialDialog, c4417d));
    }

    /* renamed from: d */
    public static boolean m18558d(int i11) {
        return 1.0d - ((((((double) Color.red(i11)) * 0.299d) + (((double) Color.green(i11)) * 0.587d)) + (((double) Color.blue(i11)) * 0.114d)) / 255.0d) >= 0.5d;
    }

    /* renamed from: e */
    public static boolean m18559e(Context context, int i11) {
        return m18560f(context, i11, false);
    }

    /* renamed from: f */
    public static boolean m18560f(Context context, int i11, boolean z11) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i11});
        try {
            return typedArrayObtainStyledAttributes.getBoolean(0, z11);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: g */
    public static int m18561g(Context context, int i11) {
        return m18562h(context, i11, 0);
    }

    /* renamed from: h */
    public static int m18562h(Context context, int i11, int i12) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i11});
        try {
            return typedArrayObtainStyledAttributes.getColor(0, i12);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: i */
    public static int m18563i(Context context, int i11) {
        return m18564j(context, i11, -1);
    }

    /* renamed from: j */
    public static int m18564j(Context context, int i11, int i12) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i11});
        try {
            return typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i12);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: k */
    public static Drawable m18565k(Context context, int i11) {
        return m18566l(context, i11, null);
    }

    /* renamed from: l */
    public static Drawable m18566l(Context context, int i11, Drawable drawable) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i11});
        try {
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(0);
            if (drawable2 != null || drawable == null) {
                drawable = drawable2;
            }
            return drawable;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: m */
    public static GravityEnum m18567m(Context context, int i11, GravityEnum gravityEnum) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i11});
        try {
            int i12 = typedArrayObtainStyledAttributes.getInt(0, m18556b(gravityEnum));
            return i12 != 1 ? i12 != 2 ? GravityEnum.START : GravityEnum.END : GravityEnum.CENTER;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: n */
    public static void m18568n(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    /* renamed from: o */
    public static void m18569o(DialogInterface dialogInterface, MaterialDialog.C4417d c4417d) {
        MaterialDialog materialDialog = (MaterialDialog) dialogInterface;
        if (materialDialog.m18496f() == null) {
            return;
        }
        materialDialog.m18496f().post(new a(materialDialog, c4417d));
    }
}
