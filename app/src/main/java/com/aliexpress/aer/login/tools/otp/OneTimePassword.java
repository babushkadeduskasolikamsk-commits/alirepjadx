package com.aliexpress.aer.login.tools.otp;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.view.AbstractC2180w;
import androidx.view.result.AbstractC0467d;
import androidx.view.result.InterfaceC0464a;
import com.aliexpress.aer.login.tools.otp.receivers.SmsReceiver;
import com.google.android.gms.tasks.Task;
import i10.InterfaceC15264g;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import p350k0.C17623f;
import uz.AbstractC22306a;

/* loaded from: classes4.dex */
public final class OneTimePassword {

    /* renamed from: a */
    public static final OneTimePassword f19836a = new OneTimePassword();

    /* renamed from: b */
    public static Function0 f19837b;

    /* renamed from: c */
    public static AbstractC0467d f19838c;

    /* renamed from: d */
    public static final String[] f19839d;

    /* renamed from: e */
    public static InterfaceC18448n0 f19840e;

    /* renamed from: f */
    public static Function1 f19841f;

    /* renamed from: g */
    public static final AtomicReference f19842g;

    static {
        f19839d = Build.VERSION.SDK_INT >= 26 ? new String[]{"android.permission.READ_PHONE_STATE", "android.permission.READ_PHONE_NUMBERS", "android.permission.READ_CALL_LOG"} : new String[]{"android.permission.READ_PHONE_STATE", "android.permission.READ_CALL_LOG"};
        f19842g = new AtomicReference(6);
    }

    /* renamed from: i */
    public static final void m23312i(Map map) {
        Function0 function0 = f19837b;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* renamed from: k */
    public static final Unit m23313k(final Fragment fragment, Function0 function0) {
        Task taskMo71192A = AbstractC22306a.m71191a(fragment.m9619r4()).mo71192A();
        final Function1 function1 = new Function1() { // from class: com.aliexpress.aer.login.tools.otp.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OneTimePassword.m23314l(fragment, (Void) obj);
            }
        };
        taskMo71192A.mo37723g(new InterfaceC15264g() { // from class: com.aliexpress.aer.login.tools.otp.e
            @Override // i10.InterfaceC15264g
            public final void onSuccess(Object obj) {
                OneTimePassword.m23315m(function1, obj);
            }
        });
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* renamed from: l */
    public static final Unit m23314l(Fragment fragment, Void r22) {
        OneTimePassword oneTimePassword = f19836a;
        Context contextM9619r4 = fragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        oneTimePassword.m23320o(contextM9619r4);
        return Unit.INSTANCE;
    }

    /* renamed from: m */
    public static final void m23315m(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* renamed from: n */
    public static final Unit m23316n() {
        Function0 function0 = f19837b;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* renamed from: g */
    public final int m23317g() {
        Integer num = (Integer) f19842g.get();
        if (num != null) {
            return num.intValue();
        }
        return 6;
    }

    /* renamed from: h */
    public final void m23318h(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        f19838c = fragment.mo1131M0(new C17623f(), new InterfaceC0464a() { // from class: com.aliexpress.aer.login.tools.otp.a
            @Override // androidx.view.result.InterfaceC0464a
            /* renamed from: a */
            public final void mo1255a(Object obj) {
                OneTimePassword.m23312i((Map) obj);
            }
        });
    }

    /* renamed from: j */
    public final void m23319j(final Fragment fragment, final Function0 listener) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(listener, "listener");
        f19837b = new Function0() { // from class: com.aliexpress.aer.login.tools.otp.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OneTimePassword.m23313k(fragment, listener);
            }
        };
        Context contextM9619r4 = fragment.m9619r4();
        Intrinsics.checkNotNullExpressionValue(contextM9619r4, "requireContext(...)");
        AbstractC5785f.m23326c(contextM9619r4, f19839d, f19838c, new Function0() { // from class: com.aliexpress.aer.login.tools.otp.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OneTimePassword.m23316n();
            }
        });
    }

    /* renamed from: o */
    public final void m23320o(Context context) {
        ContextCompat.m6911o(context, new SmsReceiver(), new IntentFilter("com.google.android.gms.auth.api.phone.SMS_RETRIEVED"), 2);
    }

    /* renamed from: p */
    public final void m23321p(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        InterfaceC18448n0 interfaceC18448n0 = f19840e;
        if (interfaceC18448n0 != null) {
            AbstractC18431j.m59116d(interfaceC18448n0, null, null, new OneTimePassword$setCode$1(code, null), 3, null);
        }
    }

    /* renamed from: q */
    public final void m23322q(Integer num) {
        if (num != null) {
            f19842g.set(num);
        } else {
            f19842g.set(6);
        }
    }

    /* renamed from: r */
    public final void m23323r(Fragment fragment, Function1 listener, int i11) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(listener, "listener");
        f19840e = AbstractC2180w.m10425a(fragment);
        f19841f = listener;
        m23322q(Integer.valueOf(i11));
    }
}
