package p488p8;

import android.content.Context;
import com.alibaba.aliexpresshd.firebase.repositories.C4164b;
import com.alibaba.aliexpresshd.firebase.repositories.C4166d;
import com.alibaba.aliexpresshd.firebase.repositories.InterfaceC4163a;
import com.alibaba.aliexpresshd.firebase.repositories.InterfaceC4165c;
import com.alibaba.aliexpresshd.firebase.repositories.InterfaceC4167e;
import com.alibaba.aliexpresshd.firebase.repositories.SendFirebaseMobileDataImpl;
import com.alibaba.aliexpresshd.firebase.repositories.SendFirebaseMobileDataV2Impl;
import com.aliexpress.service.app.AbstractC8160a;
import dk.C14060b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p364kf.C17759a;
import p427n8.C19400b;
import p427n8.InterfaceC19399a;

/* renamed from: p8.g */
/* loaded from: classes.dex */
public final class C20102g {

    /* renamed from: a */
    public static final C20102g f59005a = new C20102g();

    /* renamed from: b */
    public static final Lazy f59006b = LazyKt.lazy(new Function0() { // from class: p8.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C20102g.m64455g();
        }
    });

    /* renamed from: c */
    public static final Lazy f59007c = LazyKt.lazy(new Function0() { // from class: p8.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C20102g.m64458p();
        }
    });

    /* renamed from: d */
    public static final Lazy f59008d = LazyKt.lazy(new Function0() { // from class: p8.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C20102g.m64457i();
        }
    });

    /* renamed from: e */
    public static final Lazy f59009e = LazyKt.lazy(new Function0() { // from class: p8.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C20102g.m64456h();
        }
    });

    /* renamed from: f */
    public static final Lazy f59010f = LazyKt.lazy(new Function0() { // from class: p8.e
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C20102g.m64465w();
        }
    });

    /* renamed from: g */
    public static final Lazy f59011g = LazyKt.lazy(new Function0() { // from class: p8.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C20102g.m64464v();
        }
    });

    /* renamed from: g */
    public static final Context m64455g() {
        return AbstractC8160a.m30717b();
    }

    /* renamed from: h */
    public static final C4164b m64456h() {
        Context contextM64466j = f59005a.m64466j();
        Intrinsics.checkNotNullExpressionValue(contextM64466j, "<get-context>(...)");
        return new C4164b(contextM64466j);
    }

    /* renamed from: i */
    public static final C4166d m64457i() {
        return new C4166d(f59005a.m64469m());
    }

    /* renamed from: p */
    public static final C14060b m64458p() {
        return new C14060b(f59005a.m64466j());
    }

    /* renamed from: q */
    public static final InterfaceC4163a m64459q() {
        return f59005a.m64467k();
    }

    /* renamed from: r */
    public static final InterfaceC4165c m64460r() {
        return f59005a.m64468l();
    }

    /* renamed from: s */
    public static final C14060b m64461s() {
        return f59005a.m64469m();
    }

    /* renamed from: t */
    public static final InterfaceC19399a m64462t() {
        return f59005a.m64470n();
    }

    /* renamed from: u */
    public static final InterfaceC4167e m64463u() {
        return f59005a.m64471o();
    }

    /* renamed from: v */
    public static final C19400b m64464v() {
        return new C19400b();
    }

    /* renamed from: w */
    public static final InterfaceC4167e m64465w() {
        if (C17759a.f52695a.m57877i()) {
            C20102g c20102g = f59005a;
            Context contextM64466j = c20102g.m64466j();
            Intrinsics.checkNotNullExpressionValue(contextM64466j, "<get-context>(...)");
            return new SendFirebaseMobileDataV2Impl(contextM64466j, c20102g.m64468l());
        }
        C20102g c20102g2 = f59005a;
        Context contextM64466j2 = c20102g2.m64466j();
        Intrinsics.checkNotNullExpressionValue(contextM64466j2, "<get-context>(...)");
        return new SendFirebaseMobileDataImpl(contextM64466j2, c20102g2.m64468l());
    }

    /* renamed from: j */
    public final Context m64466j() {
        return (Context) f59006b.getValue();
    }

    /* renamed from: k */
    public final InterfaceC4163a m64467k() {
        return (InterfaceC4163a) f59009e.getValue();
    }

    /* renamed from: l */
    public final InterfaceC4165c m64468l() {
        return (InterfaceC4165c) f59008d.getValue();
    }

    /* renamed from: m */
    public final C14060b m64469m() {
        return (C14060b) f59007c.getValue();
    }

    /* renamed from: n */
    public final InterfaceC19399a m64470n() {
        return (InterfaceC19399a) f59011g.getValue();
    }

    /* renamed from: o */
    public final InterfaceC4167e m64471o() {
        return (InterfaceC4167e) f59010f.getValue();
    }
}
