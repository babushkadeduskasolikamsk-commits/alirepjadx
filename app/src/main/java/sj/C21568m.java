package sj;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import androidx.appcompat.app.DialogInterfaceC0516c;
import androidx.core.view.C1665a;
import androidx.core.view.ViewCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p007a3.C0105y;

/* renamed from: sj.m */
/* loaded from: classes4.dex */
public final class C21568m {

    /* renamed from: a */
    public final String f63879a;

    /* renamed from: b */
    public final String f63880b;

    /* renamed from: c */
    public String f63881c;

    /* renamed from: e */
    public String f63883e;

    /* renamed from: g */
    public Boolean f63885g;

    /* renamed from: d */
    public Function0 f63882d = new Function0() { // from class: sj.e
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C21568m.m69176j();
        }
    };

    /* renamed from: f */
    public Function0 f63884f = new Function0() { // from class: sj.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C21568m.m69175i();
        }
    };

    /* renamed from: sj.m$a */
    public static final class a extends C1665a {

        /* renamed from: d */
        public final /* synthetic */ String f63886d;

        public a(String str) {
            this.f63886d = str;
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: g */
        public void mo7531g(View host, C0105y info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.mo7531g(host, info);
            info.m297T0(this.f63886d);
        }
    }

    public C21568m(String str, String str2) {
        this.f63879a = str;
        this.f63880b = str2;
    }

    /* renamed from: i */
    public static final Unit m69175i() {
        return Unit.INSTANCE;
    }

    /* renamed from: j */
    public static final Unit m69176j() {
        return Unit.INSTANCE;
    }

    /* renamed from: p */
    public static final void m69177p(C21568m c21568m, DialogInterface dialogInterface, int i11) {
        dialogInterface.cancel();
        c21568m.f63882d.invoke();
    }

    /* renamed from: q */
    public static final void m69178q(C21568m c21568m, DialogInterface dialogInterface, int i11) {
        dialogInterface.cancel();
        c21568m.f63884f.invoke();
    }

    /* renamed from: r */
    public static final boolean m69179r(C21568m c21568m, final DialogInterfaceC0516c dialogInterfaceC0516c, DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        if (i11 != 4 || keyEvent.getRepeatCount() != 0) {
            return false;
        }
        if (Intrinsics.areEqual(c21568m.f63885g, Boolean.TRUE)) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: sj.l
                @Override // java.lang.Runnable
                public final void run() {
                    C21568m.m69180s(dialogInterfaceC0516c);
                }
            }, 50L);
        } else {
            dialogInterface.cancel();
        }
        c21568m.f63884f.invoke();
        return true;
    }

    /* renamed from: s */
    public static final void m69180s(DialogInterfaceC0516c dialogInterfaceC0516c) {
        dialogInterfaceC0516c.cancel();
    }

    /* renamed from: t */
    public static final void m69181t(C21568m c21568m, final DialogInterfaceC0516c dialogInterfaceC0516c, View view) {
        c21568m.f63884f.invoke();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: sj.k
            @Override // java.lang.Runnable
            public final void run() {
                C21568m.m69182u(dialogInterfaceC0516c);
            }
        }, 50L);
    }

    /* renamed from: u */
    public static final void m69182u(DialogInterfaceC0516c dialogInterfaceC0516c) {
        dialogInterfaceC0516c.cancel();
    }

    /* renamed from: k */
    public final void m69183k(View view, String str) {
        ViewCompat.m7196A0(view, new a(str));
    }

    /* renamed from: l */
    public final void m69184l(String str, Function0 onTap) {
        Intrinsics.checkNotNullParameter(onTap, "onTap");
        if (str == null || str.length() == 0) {
            return;
        }
        this.f63883e = str;
        this.f63884f = onTap;
    }

    /* renamed from: m */
    public final void m69185m(String str, Function0 onTap) {
        Intrinsics.checkNotNullParameter(onTap, "onTap");
        if (str == null || str.length() == 0) {
            return;
        }
        this.f63881c = str;
        this.f63882d = onTap;
    }

    /* renamed from: n */
    public final Unit m69186n(DialogInterfaceC0516c dialogInterfaceC0516c) {
        View decorView;
        View rootView;
        Button buttonM1513k = dialogInterfaceC0516c.m1513k(-1);
        Intrinsics.checkNotNullExpressionValue(buttonM1513k, "getButton(...)");
        m69183k(buttonM1513k, "alertDialog_positiveAction");
        Button buttonM1513k2 = dialogInterfaceC0516c.m1513k(-2);
        Intrinsics.checkNotNullExpressionValue(buttonM1513k2, "getButton(...)");
        m69183k(buttonM1513k2, "alertDialog_negativeAction");
        Window window = dialogInterfaceC0516c.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null || (rootView = decorView.getRootView()) == null) {
            return null;
        }
        m69183k(rootView, "alertDialog");
        return Unit.INSTANCE;
    }

    /* renamed from: o */
    public final void m69187o(Context context) {
        String str;
        Window window;
        Intrinsics.checkNotNullParameter(context, "context");
        String str2 = this.f63879a;
        if ((str2 == null || str2.length() == 0) && ((str = this.f63880b) == null || str.length() == 0)) {
            return;
        }
        final DialogInterfaceC0516c dialogInterfaceC0516cM1515a = new DialogInterfaceC0516c.a(context).m1534t(this.f63879a).m1524j(this.f63880b).m1531q(this.f63881c, new DialogInterface.OnClickListener() { // from class: sj.g
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                C21568m.m69177p(this.f63871a, dialogInterface, i11);
            }
        }).m1526l(this.f63883e, new DialogInterface.OnClickListener() { // from class: sj.h
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                C21568m.m69178q(this.f63872a, dialogInterface, i11);
            }
        }).m1518d(false).m1515a();
        Intrinsics.checkNotNullExpressionValue(dialogInterfaceC0516cM1515a, "create(...)");
        dialogInterfaceC0516cM1515a.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: sj.i
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
                return C21568m.m69179r(this.f63873a, dialogInterfaceC0516cM1515a, dialogInterface, i11, keyEvent);
            }
        });
        Boolean bool = this.f63885g;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2) && (window = dialogInterfaceC0516cM1515a.getWindow()) != null) {
            window.setDimAmount(0.95f);
        }
        dialogInterfaceC0516cM1515a.show();
        if (Intrinsics.areEqual(this.f63885g, bool2)) {
            dialogInterfaceC0516cM1515a.m1513k(-2).setOnClickListener(new View.OnClickListener() { // from class: sj.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C21568m.m69181t(this.f63875a, dialogInterfaceC0516cM1515a, view);
                }
            });
        }
        m69186n(dialogInterfaceC0516cM1515a);
    }

    /* renamed from: v */
    public final void m69188v(Boolean bool) {
        this.f63885g = bool;
    }
}
