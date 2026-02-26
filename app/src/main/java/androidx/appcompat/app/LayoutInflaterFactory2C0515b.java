package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.AbstractC1680h;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p364kf.C17759a;
import p646uf.C22216b;
import p646uf.C22217c;

/* renamed from: androidx.appcompat.app.b */
/* loaded from: classes.dex */
public final class LayoutInflaterFactory2C0515b extends AppCompatDelegate implements LayoutInflater.Factory2 {

    /* renamed from: m */
    public static final a f1495m = new a(null);

    /* renamed from: j */
    public final Context f1496j;

    /* renamed from: k */
    public final AppCompatDelegate f1497k;

    /* renamed from: l */
    public final Lazy f1498l;

    /* renamed from: androidx.appcompat.app.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final AppCompatDelegate m1511a(Context context, AppCompatDelegate delegate) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            boolean zM57812H0 = C17759a.m57812H0();
            if (zM57812H0) {
                return new LayoutInflaterFactory2C0515b(context, delegate, null);
            }
            if (zM57812H0) {
                throw new NoWhenBranchMatchedException();
            }
            return delegate;
        }

        public a() {
        }
    }

    public /* synthetic */ LayoutInflaterFactory2C0515b(Context context, AppCompatDelegate appCompatDelegate, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, appCompatDelegate);
    }

    /* renamed from: R */
    public static final AppCompatDelegate m1507R(Context context, AppCompatDelegate appCompatDelegate) {
        return f1495m.m1511a(context, appCompatDelegate);
    }

    /* renamed from: T */
    public static final C22217c m1508T(LayoutInflaterFactory2C0515b layoutInflaterFactory2C0515b) {
        return new C22217c(layoutInflaterFactory2C0515b.f1497k);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: A */
    public void mo1363A() {
        this.f1497k.mo1363A();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: B */
    public void mo1364B(Bundle bundle) {
        this.f1497k.mo1364B(bundle);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: C */
    public void mo1365C() {
        this.f1497k.mo1365C();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: D */
    public void mo1366D() {
        this.f1497k.mo1366D();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: G */
    public boolean mo1367G(int i11) {
        return this.f1497k.mo1367G(i11);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: H */
    public void mo1368H(int i11) {
        this.f1497k.mo1368H(i11);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: I */
    public void mo1369I(View view) {
        this.f1497k.mo1369I(view);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: J */
    public void mo1370J(View view, ViewGroup.LayoutParams layoutParams) {
        this.f1497k.mo1370J(view, layoutParams);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: L */
    public void mo1372L(Toolbar toolbar) {
        this.f1497k.mo1372L(toolbar);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: M */
    public void mo1373M(int i11) {
        this.f1497k.mo1373M(i11);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: N */
    public void mo1374N(CharSequence charSequence) {
        this.f1497k.mo1374N(charSequence);
    }

    /* renamed from: S */
    public final C22217c m1509S() {
        return (C22217c) this.f1498l.getValue();
    }

    /* renamed from: U */
    public final Context m1510U(Context context) {
        return new C22216b(context);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: e */
    public void mo1375e(View view, ViewGroup.LayoutParams layoutParams) {
        this.f1497k.mo1375e(view, layoutParams);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: g */
    public Context mo1377g(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context contextMo1377g = this.f1497k.mo1377g(super.mo1377g(context));
        Intrinsics.checkNotNullExpressionValue(contextMo1377g, "attachBaseContext2(...)");
        return m1510U(contextMo1377g);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: j */
    public View mo1378j(View view, String name, Context context, AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        return m1509S().m70861a(view, name, context, attrs);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: k */
    public View mo1379k(int i11) {
        return this.f1497k.mo1379k(i11);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: o */
    public int mo1381o() {
        return this.f1497k.mo1381o();
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String name, Context context, AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        return mo1378j(view, name, context, attrs);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: q */
    public MenuInflater mo1382q() {
        return this.f1497k.mo1382q();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: s */
    public ActionBar mo1383s() {
        return this.f1497k.mo1383s();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: t */
    public void mo1384t() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f1496j);
        if (layoutInflaterFrom.getFactory() == null) {
            AbstractC1680h.m7610a(layoutInflaterFrom, this);
        } else {
            layoutInflaterFrom.getFactory2();
        }
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: u */
    public void mo1385u() {
        this.f1497k.mo1385u();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: w */
    public void mo1386w(Configuration configuration) {
        this.f1497k.mo1386w(configuration);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: x */
    public void mo1387x(Bundle bundle) {
        this.f1497k.mo1387x(bundle);
        AppCompatDelegate.m1350E(this.f1497k);
        AppCompatDelegate.m1355d(this);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: y */
    public void mo1388y() {
        this.f1497k.mo1388y();
        AppCompatDelegate.m1350E(this);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    /* renamed from: z */
    public void mo1389z(Bundle bundle) {
        this.f1497k.mo1389z(bundle);
    }

    public LayoutInflaterFactory2C0515b(Context context, AppCompatDelegate appCompatDelegate) {
        this.f1496j = context;
        this.f1497k = appCompatDelegate;
        this.f1498l = LazyKt.lazy(new Function0() { // from class: androidx.appcompat.app.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LayoutInflaterFactory2C0515b.m1508T(this.f1494a);
            }
        });
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String name, Context context, AttributeSet attrs) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        return onCreateView(null, name, context, attrs);
    }
}
