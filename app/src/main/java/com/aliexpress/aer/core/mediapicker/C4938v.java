package com.aliexpress.aer.core.mediapicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.app.AbstractC1528b;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.ComponentActivity;
import androidx.view.result.AbstractC0467d;
import androidx.view.result.InterfaceC0464a;
import com.aliexpress.common.util.AbstractC7863e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p350k0.C17624g;
import p365kj.AbstractC17781e;
import p393lj.C18940l;
import p417mj.C19184a;
import p563rq.AbstractC20861f;
import tj.C21883c;
import wf.AbstractC22741a;

/* renamed from: com.aliexpress.aer.core.mediapicker.v */
/* loaded from: classes4.dex */
public final class C4938v {

    /* renamed from: a */
    public final Fragment f17493a;

    /* renamed from: b */
    public final ComponentActivity f17494b;

    public C4938v(Fragment fragment, ComponentActivity componentActivity) {
        this.f17493a = fragment;
        this.f17494b = componentActivity;
    }

    /* renamed from: j */
    public static final void m20443j(Function0 function0, C21883c c21883c, View view) {
        function0.invoke();
        c21883c.getClose().invoke();
    }

    /* renamed from: l */
    public static final Unit m20444l(C4938v c4938v) {
        AbstractC7863e.m29445g(c4938v.m20447e(), c4938v.m20447e().getPackageName());
        return Unit.INSTANCE;
    }

    /* renamed from: c */
    public final int m20445c() {
        return ContextCompat.m6897a(m20446d(), "android.permission.CAMERA");
    }

    /* renamed from: d */
    public final Context m20446d() {
        Context contextM9619r4 = this.f17494b;
        if (contextM9619r4 == null) {
            Fragment fragment = this.f17493a;
            Intrinsics.checkNotNull(fragment);
            contextM9619r4 = fragment.m9619r4();
        }
        Intrinsics.checkNotNull(contextM9619r4);
        return contextM9619r4;
    }

    /* renamed from: e */
    public final ComponentActivity m20447e() {
        ComponentActivity componentActivity = this.f17494b;
        if (componentActivity != null) {
            return componentActivity;
        }
        Fragment fragment = this.f17493a;
        Intrinsics.checkNotNull(fragment);
        FragmentActivity fragmentActivityM9613p4 = fragment.m9613p4();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
        return fragmentActivityM9613p4;
    }

    /* renamed from: f */
    public final AbstractC0467d m20448f(AbstractC22741a contract, InterfaceC0464a callback) {
        AbstractC0467d abstractC0467dMo1131M0;
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Fragment fragment = this.f17493a;
        if (fragment != null && (abstractC0467dMo1131M0 = fragment.mo1131M0(contract, callback)) != null) {
            return abstractC0467dMo1131M0;
        }
        ComponentActivity componentActivity = this.f17494b;
        AbstractC0467d abstractC0467dMo1131M02 = componentActivity != null ? componentActivity.mo1131M0(contract, callback) : null;
        Intrinsics.checkNotNull(abstractC0467dMo1131M02);
        return abstractC0467dMo1131M02;
    }

    /* renamed from: g */
    public final AbstractC0467d m20449g(C17624g contract, InterfaceC0464a callback) {
        AbstractC0467d abstractC0467dMo1131M0;
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Fragment fragment = this.f17493a;
        if (fragment != null && (abstractC0467dMo1131M0 = fragment.mo1131M0(contract, callback)) != null) {
            return abstractC0467dMo1131M0;
        }
        ComponentActivity componentActivity = this.f17494b;
        AbstractC0467d abstractC0467dMo1131M02 = componentActivity != null ? componentActivity.mo1131M0(contract, callback) : null;
        Intrinsics.checkNotNull(abstractC0467dMo1131M02);
        return abstractC0467dMo1131M02;
    }

    /* renamed from: h */
    public final boolean m20450h() {
        return AbstractC1528b.m6731z(m20447e(), "android.permission.CAMERA");
    }

    /* renamed from: i */
    public final void m20451i(String str, String str2, String str3, final Function0 function0) {
        FragmentManager fragmentManagerM9661l1;
        C18940l c18940l = new C18940l(m20446d());
        c18940l.setRightNavigationIcon(AbstractC17781e.f52825a);
        View viewInflate = LayoutInflater.from(m20446d()).inflate(AbstractC4934r.f17477a, (ViewGroup) null, false);
        C21883c.a aVarM69927d = new C21883c.a().m69926c(c18940l).m69927d(C19184a.f55915a.m61491a(m20446d(), str));
        Intrinsics.checkNotNull(viewInflate);
        final C21883c c21883cM69924a = aVarM69927d.m69925b(viewInflate).m69924a();
        c18940l.setOnRightNavigationClick(c21883cM69924a.getClose());
        ((TextView) viewInflate.findViewById(AbstractC4933q.f17469h)).setText(str2);
        Button button = (Button) viewInflate.findViewById(AbstractC4933q.f17462a);
        button.setText(str3);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.core.mediapicker.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C4938v.m20443j(function0, c21883cM69924a, view);
            }
        });
        ComponentActivity componentActivity = this.f17494b;
        FragmentActivity fragmentActivity = componentActivity instanceof FragmentActivity ? (FragmentActivity) componentActivity : null;
        if (fragmentActivity == null || (fragmentManagerM9661l1 = fragmentActivity.m9661l1()) == null) {
            Fragment fragment = this.f17493a;
            FragmentManager fragmentManagerM9502A2 = fragment != null ? fragment.m9502A2() : null;
            Intrinsics.checkNotNull(fragmentManagerM9502A2);
            fragmentManagerM9661l1 = fragmentManagerM9502A2;
        }
        c21883cM69924a.mo75d5(fragmentManagerM9661l1, "CameraDialog");
    }

    /* renamed from: k */
    public final void m20452k() {
        String string = m20446d().getString(AbstractC20861f.f61783u);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = m20446d().getString(AbstractC20861f.f61781s);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = m20446d().getString(AbstractC4935s.f17489h);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        m20451i(string, string2, string3, new Function0() { // from class: com.aliexpress.aer.core.mediapicker.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4938v.m20444l(this.f17490a);
            }
        });
    }

    /* renamed from: m */
    public final void m20453m(Function0 acton) {
        Intrinsics.checkNotNullParameter(acton, "acton");
        String string = m20446d().getString(AbstractC20861f.f61783u);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = m20446d().getString(AbstractC4935s.f17488g);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = m20446d().getString(AbstractC4935s.f17483b);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        m20451i(string, string2, string3, acton);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4938v(Fragment fragment) {
        this(fragment, null);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4938v(ComponentActivity activity) {
        this(null, activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
