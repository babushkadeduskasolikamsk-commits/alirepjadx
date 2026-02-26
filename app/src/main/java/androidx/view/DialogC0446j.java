package androidx.view;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.view.AbstractC2181w0;
import androidx.view.AbstractC2771f;
import androidx.view.C2182x;
import androidx.view.C2768c;
import androidx.view.C2769d;
import androidx.view.InterfaceC2178v;
import androidx.view.InterfaceC2770e;
import androidx.view.Lifecycle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.activity.j */
/* loaded from: classes.dex */
public class DialogC0446j extends Dialog implements InterfaceC2178v, InterfaceC0475w, InterfaceC2770e {

    /* renamed from: a */
    public C2182x f1203a;

    /* renamed from: b */
    public final C2769d f1204b;

    /* renamed from: c */
    public final OnBackPressedDispatcher f1205c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC0446j(Context context, int i11) {
        super(context, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f1204b = C2769d.f9937d.m13086a(this);
        this.f1205c = new OnBackPressedDispatcher(new Runnable() { // from class: androidx.activity.i
            @Override // java.lang.Runnable
            public final void run() {
                DialogC0446j.m1210d(this.f1202a);
            }
        });
    }

    /* renamed from: d */
    public static final void m1210d(DialogC0446j this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        super.onBackPressed();
    }

    @Override // androidx.view.InterfaceC0475w
    /* renamed from: N0 */
    public final OnBackPressedDispatcher mo1132N0() {
        return this.f1205c;
    }

    @Override // androidx.view.InterfaceC2178v
    /* renamed from: U1 */
    public Lifecycle mo1133U1() {
        return m1211b();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        m1212c();
        super.addContentView(view, layoutParams);
    }

    /* renamed from: b */
    public final C2182x m1211b() {
        C2182x c2182x = this.f1203a;
        if (c2182x != null) {
            return c2182x;
        }
        C2182x c2182x2 = new C2182x(this);
        this.f1203a = c2182x2;
        return c2182x2;
    }

    /* renamed from: c */
    public void m1212c() {
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        View decorView = window.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "window!!.decorView");
        AbstractC2181w0.m10426a(decorView, this);
        Window window2 = getWindow();
        Intrinsics.checkNotNull(window2);
        View decorView2 = window2.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView2, "window!!.decorView");
        AbstractC0435c0.m1202a(decorView2, this);
        Window window3 = getWindow();
        Intrinsics.checkNotNull(window3);
        View decorView3 = window3.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView3, "window!!.decorView");
        AbstractC2771f.m13087a(decorView3, this);
    }

    @Override // androidx.view.InterfaceC2770e
    /* renamed from: e0 */
    public C2768c mo1138e0() {
        return this.f1204b.m13082b();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.f1205c.m1175l();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackPressedDispatcher onBackPressedDispatcher = this.f1205c;
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            Intrinsics.checkNotNullExpressionValue(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            onBackPressedDispatcher.m1178o(onBackInvokedDispatcher);
        }
        this.f1204b.m13084d(bundle);
        m1211b().m10431i(Lifecycle.Event.ON_CREATE);
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        Intrinsics.checkNotNullExpressionValue(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.f1204b.m13085e(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        m1211b().m10431i(Lifecycle.Event.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        m1211b().m10431i(Lifecycle.Event.ON_DESTROY);
        this.f1203a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i11) {
        m1212c();
        super.setContentView(i11);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        m1212c();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        m1212c();
        super.setContentView(view, layoutParams);
    }
}
