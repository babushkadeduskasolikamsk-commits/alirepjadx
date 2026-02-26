package com.google.android.gms.common.api;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.core.content.ContextCompat;
import b00.AbstractC3210u;
import b00.AbstractC3218w;
import b00.BinderC3232z1;
import b00.C3128a;
import b00.C3133b;
import b00.C3144d1;
import b00.C3150f;
import b00.C3168j1;
import b00.C3170k;
import b00.C3186o;
import b00.C3226y;
import b00.InterfaceC3202s;
import com.google.android.gms.common.api.C8907a;
import com.google.android.gms.common.api.internal.AbstractC8917a;
import com.google.android.gms.tasks.Task;
import d00.AbstractC13880c;
import d00.AbstractC13910m;
import d00.C13883d;
import i10.C15270j;
import java.util.Collections;
import p00.C19998a;

/* renamed from: com.google.android.gms.common.api.c */
/* loaded from: classes.dex */
public abstract class AbstractC8909c implements InterfaceC8911e {

    /* renamed from: a */
    public final Context f28148a;

    /* renamed from: b */
    public final String f28149b;

    /* renamed from: c */
    public final C19998a f28150c;

    /* renamed from: d */
    public final C8907a f28151d;

    /* renamed from: e */
    public final C8907a.d f28152e;

    /* renamed from: f */
    public final C3133b f28153f;

    /* renamed from: g */
    public final Looper f28154g;

    /* renamed from: h */
    public final int f28155h;

    /* renamed from: i */
    public final AbstractC8910d f28156i;

    /* renamed from: j */
    public final InterfaceC3202s f28157j;

    /* renamed from: k */
    public final C3150f f28158k;

    /* renamed from: com.google.android.gms.common.api.c$a */
    public static class a {

        /* renamed from: c */
        public static final a f28159c = new C23692a().m34058a();

        /* renamed from: a */
        public final InterfaceC3202s f28160a;

        /* renamed from: b */
        public final Looper f28161b;

        /* renamed from: com.google.android.gms.common.api.c$a$a, reason: collision with other inner class name */
        public static class C23692a {

            /* renamed from: a */
            public InterfaceC3202s f28162a;

            /* renamed from: b */
            public Looper f28163b;

            /* renamed from: a */
            public a m34058a() {
                if (this.f28162a == null) {
                    this.f28162a = new C3128a();
                }
                if (this.f28163b == null) {
                    this.f28163b = Looper.getMainLooper();
                }
                return new a(this.f28162a, null, this.f28163b, 0 == true ? 1 : 0);
            }

            /* renamed from: b */
            public C23692a m34059b(InterfaceC3202s interfaceC3202s) {
                AbstractC13910m.m49336m(interfaceC3202s, "StatusExceptionMapper must not be null.");
                this.f28162a = interfaceC3202s;
                return this;
            }
        }

        public a(InterfaceC3202s interfaceC3202s, Account account, Looper looper) {
            this.f28160a = interfaceC3202s;
            this.f28161b = looper;
        }

        public /* synthetic */ a(InterfaceC3202s interfaceC3202s, Account account, Looper looper, byte[] bArr) {
            this(interfaceC3202s, null, looper);
        }
    }

    public AbstractC8909c(Context context, Activity activity, C8907a c8907a, C8907a.d dVar, a aVar) {
        AbstractC13910m.m49336m(context, "Null context is not permitted.");
        AbstractC13910m.m49336m(c8907a, "Api must not be null.");
        AbstractC13910m.m49336m(aVar, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context context2 = (Context) AbstractC13910m.m49336m(context.getApplicationContext(), "The provided context did not have an application context.");
        this.f28148a = context2;
        int i11 = Build.VERSION.SDK_INT;
        String strM6899c = i11 >= 30 ? ContextCompat.m6899c(context) : m34049r(context);
        this.f28149b = strM6899c;
        this.f28150c = i11 >= 31 ? new C19998a(context.getAttributionSource()) : null;
        this.f28151d = c8907a;
        this.f28152e = dVar;
        this.f28154g = aVar.f28161b;
        C3133b c3133bM14598a = C3133b.m14598a(c8907a, dVar, strM6899c);
        this.f28153f = c3133bM14598a;
        this.f28156i = new C3168j1(this);
        C3150f c3150fM14674n = C3150f.m14674n(context2);
        this.f28158k = c3150fM14674n;
        this.f28155h = c3150fM14674n.m14691o();
        this.f28157j = aVar.f28160a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            C3226y.m14886t(activity, c3150fM14674n, c3133bM14598a);
        }
        c3150fM14674n.m14692p(this);
    }

    @Override // com.google.android.gms.common.api.InterfaceC8911e
    /* renamed from: a */
    public final C3133b mo34040a() {
        return this.f28153f;
    }

    /* renamed from: j */
    public AbstractC8910d m34041j() {
        return this.f28156i;
    }

    /* renamed from: k */
    public C13883d.a m34042k() {
        C13883d.a aVar = new C13883d.a();
        aVar.m49264c(null);
        aVar.m49265d(Collections.EMPTY_SET);
        Context context = this.f28148a;
        aVar.m49266e(context.getClass().getName());
        aVar.m49263b(context.getPackageName());
        return aVar;
    }

    /* renamed from: l */
    public Task m34043l(AbstractC3210u abstractC3210u) {
        return m34057z(2, abstractC3210u);
    }

    /* renamed from: m */
    public Task m34044m(AbstractC3210u abstractC3210u) {
        return m34057z(0, abstractC3210u);
    }

    /* renamed from: n */
    public Task m34045n(C3186o c3186o) {
        AbstractC13910m.m49335l(c3186o);
        AbstractC13910m.m49336m(c3186o.f11501a.m14765b(), "Listener has already been released.");
        AbstractC3218w abstractC3218w = c3186o.f11502b;
        AbstractC13910m.m49336m(abstractC3218w.m14868a(), "Listener has already been released.");
        return this.f28158k.m14700x(this, c3186o.f11501a, abstractC3218w, c3186o.f11503c);
    }

    /* renamed from: o */
    public Task m34046o(C3170k.a aVar, int i11) {
        AbstractC13910m.m49336m(aVar, "Listener key cannot be null.");
        return this.f28158k.m14701y(this, aVar, i11);
    }

    /* renamed from: p */
    public AbstractC8917a m34047p(AbstractC8917a abstractC8917a) {
        m34056y(1, abstractC8917a);
        return abstractC8917a;
    }

    /* renamed from: q */
    public Task m34048q(AbstractC3210u abstractC3210u) {
        return m34057z(1, abstractC3210u);
    }

    /* renamed from: r */
    public String m34049r(Context context) {
        return null;
    }

    /* renamed from: s */
    public Context m34050s() {
        return this.f28148a;
    }

    /* renamed from: t */
    public String m34051t() {
        return this.f28149b;
    }

    /* renamed from: u */
    public Looper m34052u() {
        return this.f28154g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v */
    public final C8907a.f m34053v(Looper looper, C3144d1 c3144d1) {
        C13883d c13883dM49262a = m34042k().m49262a();
        C8907a.f fVarMo34020d = ((C8907a.a) AbstractC13910m.m49335l(this.f28151d.m34016b())).mo34020d(this.f28148a, looper, c13883dM49262a, this.f28152e, c3144d1, c3144d1);
        C19998a c19998a = this.f28150c;
        if (c19998a != null && (fVarMo34020d instanceof AbstractC13880c)) {
            ((AbstractC13880c) fVarMo34020d).m49208T(c19998a);
            return fVarMo34020d;
        }
        String strM34051t = m34051t();
        if (strM34051t != null && (fVarMo34020d instanceof AbstractC13880c)) {
            ((AbstractC13880c) fVarMo34020d).m49209U(strM34051t);
        }
        return fVarMo34020d;
    }

    /* renamed from: w */
    public final int m34054w() {
        return this.f28155h;
    }

    /* renamed from: x */
    public final BinderC3232z1 m34055x(Context context, Handler handler) {
        return new BinderC3232z1(context, handler, m34042k().m49262a());
    }

    /* renamed from: y */
    public final AbstractC8917a m34056y(int i11, AbstractC8917a abstractC8917a) {
        abstractC8917a.m34080m();
        this.f28158k.m14697u(this, i11, abstractC8917a);
        return abstractC8917a;
    }

    /* renamed from: z */
    public final Task m34057z(int i11, AbstractC3210u abstractC3210u) {
        C15270j c15270j = new C15270j();
        this.f28158k.m14698v(this, i11, abstractC3210u, c15270j, this.f28157j);
        return c15270j.m53167a();
    }

    public AbstractC8909c(Context context, C8907a c8907a, C8907a.d dVar, a aVar) {
        this(context, null, c8907a, dVar, aVar);
    }
}
