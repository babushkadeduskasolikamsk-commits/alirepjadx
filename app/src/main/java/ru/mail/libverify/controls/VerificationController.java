package ru.mail.libverify.controls;

import ah0.C0235a;
import android.content.Context;
import android.text.TextUtils;
import hh0.AbstractC15131a;
import hh0.InterfaceC15132b;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import mf0.AbstractC19128a;
import mf0.C19132c;
import mf0.InterfaceC19151l0;
import ru.mail.libverify.api.AbstractC21064g;
import ru.mail.libverify.api.C21067h;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.api.VerifyRoute;
import ru.mail.libverify.controls.VerificationController;
import ru.mail.libverify.controls.VerificationListener;

/* loaded from: classes6.dex */
public abstract class VerificationController implements InterfaceC19151l0 {

    /* renamed from: a */
    public String f62774a;

    /* renamed from: c */
    public VerificationApi f62776c;

    /* renamed from: d */
    public VerificationApi.C21045q f62777d;

    /* renamed from: e */
    public long f62778e;

    /* renamed from: f */
    public final C21124c f62779f;

    /* renamed from: g */
    public final VerificationApi.InterfaceC21036h f62780g;

    /* renamed from: h */
    public List f62781h;

    /* renamed from: j */
    public final Context f62783j;

    /* renamed from: l */
    public VerificationApi.C21031c f62785l;

    /* renamed from: m */
    public VerificationApi.C21030b f62786m;

    /* renamed from: n */
    public VerificationApi.C21034f f62787n;

    /* renamed from: o */
    public VerificationApi.C21033e f62788o;

    /* renamed from: p */
    public boolean f62789p;

    /* renamed from: q */
    public VerificationApi.C21045q f62790q;

    /* renamed from: b */
    public C0235a f62775b = C0235a.m773e(null);

    /* renamed from: i */
    public boolean f62782i = false;

    /* renamed from: k */
    public String f62784k = null;

    public enum State {
        ENTER_PHONE,
        ENTER_SMS_CODE
    }

    /* renamed from: ru.mail.libverify.controls.VerificationController$a */
    public static /* synthetic */ class C21122a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f62791a;

        static {
            int[] iArr = new int[VerificationApi.VerificationState.values().length];
            f62791a = iArr;
            try {
                iArr[VerificationApi.VerificationState.INITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62791a[VerificationApi.VerificationState.VERIFYING_PHONE_NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62791a[VerificationApi.VerificationState.SUSPENDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f62791a[VerificationApi.VerificationState.VERIFYING_SMS_CODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f62791a[VerificationApi.VerificationState.WAITING_FOR_SMS_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f62791a[VerificationApi.VerificationState.FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f62791a[VerificationApi.VerificationState.FINAL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f62791a[VerificationApi.VerificationState.SUCCEEDED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* renamed from: ru.mail.libverify.controls.VerificationController$b */
    public final class C21123b implements VerificationApi.InterfaceC21036h {
        /* renamed from: b */
        public static /* synthetic */ void m67851b(C21123b c21123b, final List list) {
            VerificationController.this.f62781h = list;
            if (list.size() == 1) {
                VerificationController.this.f62775b.m774b(new C0235a.a() { // from class: mf0.i0
                    @Override // ah0.C0235a.a
                    public final void accept(Object obj) {
                        ((VerificationListener) obj).onPhoneNumberSearchResult(((VerificationApi.C21035g) list.get(0)).f62395a);
                    }
                });
            }
        }

        @Override // ru.mail.libverify.api.VerificationApi.InterfaceC21036h
        /* renamed from: a */
        public void mo67410a(final List list) {
            AbstractC19128a.f55832a.post(new Runnable() { // from class: mf0.h0
                @Override // java.lang.Runnable
                public final void run() {
                    VerificationController.C21123b.m67851b(this.f55855a, list);
                }
            });
        }

        public C21123b() {
        }
    }

    /* renamed from: ru.mail.libverify.controls.VerificationController$c */
    public final class C21124c implements VerificationApi.InterfaceC21044p {
        @Override // ru.mail.libverify.api.VerificationApi.InterfaceC21044p
        /* renamed from: a */
        public void mo67415a(final String str, final VerificationApi.C21045q c21045q) {
            AbstractC19128a.f55832a.post(new Runnable() { // from class: mf0.j0
                @Override // java.lang.Runnable
                public final void run() {
                    VerificationController.this.m67841q0(str, c21045q);
                }
            });
        }

        public C21124c() {
        }
    }

    public VerificationController(Context context) {
        this.f62779f = new C21124c();
        this.f62780g = new C21123b();
        this.f62783j = context;
    }

    /* renamed from: B */
    public static /* synthetic */ void m67772B(VerificationController verificationController, VerificationApi.C21045q c21045q, VerificationListener verificationListener) {
        verificationController.getClass();
        verificationListener.onProgress(true);
        verificationListener.onStateChanged(verificationController.m67820U());
        if (c21045q.m67425j() == null || TextUtils.isEmpty(c21045q.m67425j().f62422c)) {
            return;
        }
        verificationListener.onSmsCodeReceived(c21045q.m67425j().f62422c);
    }

    /* renamed from: C */
    public static /* synthetic */ void m67773C(VerificationController verificationController, VerificationApi.C21045q c21045q, VerificationListener verificationListener) {
        verificationController.getClass();
        verificationListener.onProgress(false);
        verificationListener.onStateChanged(verificationController.m67820U());
        if (c21045q.m67425j() != null && !TextUtils.isEmpty(c21045q.m67425j().f62422c)) {
            verificationListener.onSmsCodeReceived(c21045q.m67425j().f62422c);
        }
        if (c21045q.m67424i() != VerificationApi.FailReason.OK) {
            verificationListener.onError(c21045q.m67424i());
        }
    }

    /* renamed from: D */
    public static /* synthetic */ State m67774D(VerificationController verificationController) {
        return verificationController.m67826b0() ? State.ENTER_SMS_CODE : State.ENTER_PHONE;
    }

    /* renamed from: F */
    public static /* synthetic */ void m67776F(VerificationController verificationController, VerificationApi.C21045q c21045q, VerificationListener verificationListener) {
        VerificationApi.C21034f c21034fM67819T = verificationController.m67819T(c21045q);
        if (verificationController.f62787n != c21034fM67819T) {
            verificationController.f62787n = c21034fM67819T;
            if (verificationController.m67824Y(verificationListener.getClass(), "OnMobileIdDescriptorChanged", VerificationApi.C21034f.class)) {
                verificationListener.OnMobileIdDescriptorChanged(verificationController.f62787n);
            }
        }
    }

    /* renamed from: G */
    public static /* synthetic */ void m67777G(VerificationController verificationController, VerificationListener verificationListener) {
        verificationController.getClass();
        verificationListener.onProgress(true);
        verificationListener.onStateChanged(verificationController.m67820U());
    }

    /* renamed from: H */
    public static /* synthetic */ void m67778H(VerificationController verificationController, VerificationListener verificationListener) {
        verificationController.getClass();
        verificationListener.onProgress(true);
        verificationListener.onStateChanged(verificationController.m67820U());
    }

    /* renamed from: a0 */
    public static boolean m67782a0(CharSequence charSequence) {
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            if (!Character.isDigit(charSequence.charAt(i11))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public static /* synthetic */ void m67783g(VerificationController verificationController, VerificationApi.C21045q c21045q, VerificationListener verificationListener) {
        VerificationApi.C21030b c21030bM67816Q = verificationController.m67816Q(c21045q);
        if (verificationController.f62786m != c21030bM67816Q) {
            verificationController.f62786m = c21030bM67816Q;
            if (verificationController.m67824Y(verificationListener.getClass(), "OnCallInDescriptorChanged", VerificationApi.C21030b.class)) {
                verificationListener.OnCallInDescriptorChanged(verificationController.f62786m);
            }
        }
    }

    /* renamed from: i */
    public static /* synthetic */ void m67785i(VerificationController verificationController, VerificationApi.C21045q c21045q, VerificationListener verificationListener) {
        VerificationApi.C21031c c21031cM67817R = verificationController.m67817R(c21045q);
        if (verificationController.f62785l != c21031cM67817R) {
            verificationController.f62785l = c21031cM67817R;
            verificationListener.OnCallUIDescriptorChanged(c21031cM67817R);
        }
    }

    /* renamed from: j */
    public static /* synthetic */ void m67786j(VerificationController verificationController, VerificationApi.C21045q c21045q, VerificationListener verificationListener) {
        VerificationApi.C21033e c21033eM67818S = verificationController.m67818S(c21045q);
        if (verificationController.f62788o != c21033eM67818S) {
            verificationController.f62788o = c21033eM67818S;
            if (verificationController.m67824Y(verificationListener.getClass(), "OnMessengerDescriptorChanged", VerificationApi.C21033e.class)) {
                verificationListener.OnMessengerDescriptorChanged(verificationController.f62788o);
            }
        }
    }

    /* renamed from: k */
    public static /* synthetic */ void m67787k(AtomicReference atomicReference, Function0 function0, CountDownLatch countDownLatch) {
        atomicReference.set(function0.invoke());
        countDownLatch.countDown();
    }

    /* renamed from: o */
    public static /* synthetic */ void m67791o(VerificationController verificationController, VerificationApi.C21045q c21045q, VerificationListener verificationListener) {
        verificationController.getClass();
        if (c21045q.m67428m() == null || !TextUtils.equals(c21045q.m67428m(), verificationController.f62784k)) {
            verificationController.f62784k = c21045q.m67428m();
            verificationListener.onProgress(false);
            verificationController.f62790q = c21045q;
            verificationController.m67832h0();
        }
    }

    /* renamed from: p */
    public static /* synthetic */ void m67792p(VerificationController verificationController, VerificationApi.C21045q c21045q, VerificationListener verificationListener) {
        verificationController.getClass();
        verificationListener.onProgress(false);
        if (TextUtils.isEmpty(c21045q.m67428m())) {
            verificationListener.onError(c21045q.m67424i());
        } else {
            verificationController.m67832h0();
        }
    }

    /* renamed from: q */
    public static /* synthetic */ void m67793q(VerificationController verificationController, VerificationApi.C21045q c21045q, VerificationListener verificationListener) {
        verificationController.getClass();
        boolean zM67419d = c21045q.m67419d();
        if (verificationController.f62789p != zM67419d) {
            verificationController.f62789p = zM67419d;
            if (verificationController.m67824Y(verificationListener.getClass(), "OnIsLastRouteChanged", Boolean.TYPE)) {
                verificationListener.OnIsLastRouteChanged(zM67419d);
            }
        }
    }

    /* renamed from: t */
    public static /* synthetic */ Boolean m67796t(VerificationController verificationController) {
        VerificationApi.C21045q c21045q = verificationController.f62777d;
        return Boolean.valueOf((c21045q == null || c21045q.m67425j() == null) ? verificationController.mo23283a() : verificationController.f62777d.m67425j().f62421b);
    }

    /* renamed from: u */
    public static /* synthetic */ void m67797u(VerificationController verificationController, VerificationApi.C21045q c21045q, VerificationListener verificationListener) {
        verificationController.getClass();
        verificationListener.onProgress(false);
        verificationListener.onError(c21045q.m67424i());
        if (c21045q.m67424i() == VerificationApi.FailReason.GENERAL_ERROR) {
            verificationController.m67812L(VerificationApi.CancelReason.GENERAL_ERROR);
        } else {
            verificationController.m67812L(VerificationApi.CancelReason.OK);
        }
    }

    /* renamed from: A0 */
    public void m67803A0() {
        if (TextUtils.isEmpty(this.f62774a)) {
            this.f62775b.m774b(new C0235a.a() { // from class: mf0.d
                @Override // ah0.C0235a.a
                public final void accept(Object obj) {
                    ((VerificationListener) obj).onError(VerificationApi.FailReason.GENERAL_ERROR);
                }
            });
            return;
        }
        this.f62778e = System.nanoTime();
        this.f62775b.m774b(new C19132c());
        m67821V().mo67385d(this.f62774a);
    }

    /* renamed from: B0 */
    public final void m67804B0() {
        this.f62777d = null;
        this.f62774a = null;
        this.f62778e = 0L;
        this.f62784k = null;
        this.f62790q = null;
        mo23286d().edit().putString("verification_session_id", null).apply();
        this.f62775b.m774b(new C0235a.a() { // from class: mf0.f0
            @Override // ah0.C0235a.a
            public final void accept(Object obj) {
                ((VerificationListener) obj).onStateChanged(VerificationController.State.ENTER_PHONE);
            }
        });
    }

    /* renamed from: C0 */
    public final void m67805C0(final VerificationListener verificationListener) {
        m67843s0(new Runnable() { // from class: mf0.x
            @Override // java.lang.Runnable
            public final void run() {
                this.f55885a.m67823X(verificationListener);
            }
        });
    }

    /* renamed from: D0 */
    public void m67806D0(final String str, final String str2, final String str3, final boolean z11, final VerifyRoute verifyRoute, final C21067h c21067h) {
        m67843s0(new Runnable() { // from class: mf0.d0
            @Override // java.lang.Runnable
            public final void run() {
                this.f55839a.m67807E0(str, str2, str3, z11, verifyRoute, c21067h);
            }
        });
    }

    /* renamed from: E0 */
    public void m67807E0(String str, String str2, String str3, boolean z11, VerifyRoute verifyRoute, C21067h c21067h) {
        if (!TextUtils.isEmpty(this.f62774a)) {
            InterfaceC15132b interfaceC15132bMo23285c = mo23285c();
            if (interfaceC15132bMo23285c != null) {
                interfaceC15132bMo23285c.mo23293e("VerificationController", "Previous session must be stopped properly. Please, ensure that your code calls cancel() or complete() methods.");
            }
            m67812L(VerificationApi.CancelReason.GENERAL_ERROR);
        }
        this.f62778e = System.nanoTime();
        String[] strArrMo23282P = mo23282P();
        AbstractC15131a.m52863l("VerificationController", "getSuggestedPhoneNumber: allowed permission %s", Arrays.toString(strArrMo23282P));
        if (strArrMo23282P != null) {
            m67821V().mo67394m(strArrMo23282P);
        }
        this.f62784k = null;
        m67810H0(z11 ? m67821V().mo67395n(mo23288f(), str, str2, mo23284b(), str3, c21067h) : m67821V().mo67398q(mo23288f(), str, str2, mo23284b(), verifyRoute, c21067h));
        this.f62775b.m774b(new C0235a.a() { // from class: mf0.g
            @Override // ah0.C0235a.a
            public final void accept(Object obj) {
                ((VerificationListener) obj).onProgress(true);
            }
        });
    }

    /* renamed from: F0 */
    public void m67808F0(final VerificationApi.InterfaceC21038j interfaceC21038j) {
        m67843s0(new Runnable() { // from class: mf0.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f55835a.m67821V().mo67397p(interfaceC21038j);
            }
        });
    }

    /* renamed from: G0 */
    public void m67809G0(final VerificationApi.InterfaceC21038j interfaceC21038j) {
        m67843s0(new Runnable() { // from class: mf0.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f55865a.m67821V().mo67401t(interfaceC21038j);
            }
        });
    }

    /* renamed from: H0 */
    public final void m67810H0(String str) {
        this.f62774a = str;
        mo23286d().edit().putString("verification_session_id", this.f62774a).apply();
    }

    /* renamed from: I0 */
    public void m67811I0(String str) {
        if (TextUtils.isEmpty(this.f62774a) || !m67827c0(str)) {
            this.f62775b.m774b(new C0235a.a() { // from class: mf0.c0
                @Override // ah0.C0235a.a
                public final void accept(Object obj) {
                    ((VerificationListener) obj).onError(VerificationApi.FailReason.GENERAL_ERROR);
                }
            });
            return;
        }
        VerificationApi.C21045q c21045q = this.f62777d;
        if (c21045q == null || TextUtils.isEmpty(c21045q.m67428m())) {
            m67821V().mo67399r(this.f62774a, str);
        } else {
            m67847w0(this.f62777d);
        }
    }

    /* renamed from: L */
    public boolean m67812L(VerificationApi.CancelReason cancelReason) {
        boolean z11;
        if (TextUtils.isEmpty(this.f62774a)) {
            z11 = false;
        } else {
            m67821V().mo67386e(this.f62774a, cancelReason);
            z11 = true;
        }
        m67804B0();
        return z11;
    }

    /* renamed from: M */
    public final void m67813M(VerificationApi.C21045q c21045q, VerificationApi.C21045q c21045q2) {
        if (c21045q2 == null || c21045q == null || c21045q.m67420e() == null || c21045q2.m67420e() == null || c21045q.m67420e().f62418b == c21045q2.m67420e().f62418b) {
            return;
        }
        this.f62775b.m774b(new C19132c());
    }

    /* renamed from: N */
    public void m67814N() {
        if (!TextUtils.isEmpty(this.f62774a)) {
            m67821V().mo67389h(this.f62774a);
        }
        m67804B0();
    }

    /* renamed from: O */
    public void m67815O() {
        if (TextUtils.isEmpty(this.f62774a)) {
            return;
        }
        m67821V().mo67387f(this.f62774a);
    }

    /* renamed from: P */
    public abstract String[] mo23282P();

    /* renamed from: Q */
    public final VerificationApi.C21030b m67816Q(VerificationApi.C21045q c21045q) {
        if (c21045q == null) {
            return null;
        }
        return c21045q.m67417b();
    }

    /* renamed from: R */
    public final VerificationApi.C21031c m67817R(VerificationApi.C21045q c21045q) {
        if (c21045q == null) {
            return null;
        }
        return c21045q.m67418c();
    }

    /* renamed from: S */
    public final VerificationApi.C21033e m67818S(VerificationApi.C21045q c21045q) {
        if (c21045q == null) {
            return null;
        }
        return c21045q.m67421f();
    }

    /* renamed from: T */
    public final VerificationApi.C21034f m67819T(VerificationApi.C21045q c21045q) {
        if (c21045q == null) {
            return null;
        }
        return c21045q.m67422g();
    }

    /* renamed from: U */
    public final State m67820U() {
        return (State) m67842r0(new Function0() { // from class: mf0.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VerificationController.m67774D(this.f55889a);
            }
        });
    }

    /* renamed from: V */
    public final VerificationApi m67821V() {
        if (this.f62776c == null) {
            VerificationApi verificationApiM67480e = AbstractC21064g.m67480e(this.f62783j);
            this.f62776c = verificationApiM67480e;
            verificationApiM67480e.mo67391j(this.f62779f);
        }
        return this.f62776c;
    }

    /* renamed from: W */
    public final boolean m67822W(CharSequence charSequence) {
        if (this.f62777d == null || TextUtils.isEmpty(charSequence)) {
            return false;
        }
        int iMo23287e = (this.f62777d.m67425j() == null || this.f62777d.m67425j().f62420a <= 0) ? mo23287e() : this.f62777d.m67425j().f62420a;
        if (charSequence.length() != iMo23287e) {
            return false;
        }
        return iMo23287e == 0 || !m67825Z() || m67782a0(charSequence);
    }

    /* renamed from: X */
    public final void m67823X(VerificationListener verificationListener) {
        this.f62775b = C0235a.m773e(verificationListener);
        if (verificationListener != null) {
            m67828d0();
            VerificationApi verificationApiM67821V = m67821V();
            if (TextUtils.isEmpty(this.f62774a)) {
                verificationListener.onStateChanged(State.ENTER_PHONE);
            } else {
                verificationApiM67821V.mo67393l(this.f62774a, this.f62779f);
            }
        }
    }

    /* renamed from: Y */
    public final boolean m67824Y(Class cls, String str, Class... clsArr) throws NoSuchMethodException, SecurityException {
        if (!this.f62775b.m775c()) {
            return false;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
            AbstractC15131a.m52855d("VerificationController", "Method %s is declared.", declaredMethod.toString());
            if (!Modifier.isAbstract(declaredMethod.getModifiers())) {
                return true;
            }
            AbstractC15131a.m52855d("VerificationController", "Method %s is declared in %s but it is abstract", str, cls);
            return false;
        } catch (Exception unused) {
            AbstractC15131a.m52855d("VerificationController", "Method %s is not declared in %s", str, cls);
            return false;
        }
    }

    /* renamed from: Z */
    public final boolean m67825Z() {
        return ((Boolean) m67842r0(new Function0() { // from class: mf0.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VerificationController.m67796t(this.f55857a);
            }
        })).booleanValue();
    }

    /* renamed from: b0 */
    public final boolean m67826b0() {
        VerificationApi.C21045q c21045q = this.f62777d;
        if (c21045q == null) {
            return false;
        }
        return !((TextUtils.isEmpty(c21045q.m67423h()) && TextUtils.isEmpty(this.f62777d.m67429n())) || this.f62777d.m67425j() == null || this.f62777d.m67420e() == null) || this.f62777d.m67431p();
    }

    /* renamed from: c0 */
    public final boolean m67827c0(final CharSequence charSequence) {
        return ((Boolean) m67842r0(new Function0() { // from class: mf0.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(this.f55853a.m67822W(charSequence));
            }
        })).booleanValue();
    }

    /* renamed from: d0 */
    public final void m67828d0() {
        if (TextUtils.isEmpty(this.f62774a)) {
            this.f62774a = mo23286d().getString("verification_session_id", null);
        }
    }

    /* renamed from: e0 */
    public final void m67829e0(final VerificationApi.C21045q c21045q) {
        this.f62775b.m774b(new C0235a.a() { // from class: mf0.s
            @Override // ah0.C0235a.a
            public final void accept(Object obj) {
                VerificationController.m67783g(this.f55875a, c21045q, (VerificationListener) obj);
            }
        });
    }

    /* renamed from: f0 */
    public final void m67830f0(final VerificationApi.C21045q c21045q) {
        this.f62775b.m774b(new C0235a.a() { // from class: mf0.u
            @Override // ah0.C0235a.a
            public final void accept(Object obj) {
                VerificationController.m67785i(this.f55879a, c21045q, (VerificationListener) obj);
            }
        });
    }

    /* renamed from: g0 */
    public boolean m67831g0(final VerificationApi.CancelReason cancelReason) {
        return ((Boolean) m67842r0(new Function0() { // from class: mf0.b0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(this.f55837a.m67812L(cancelReason));
            }
        })).booleanValue();
    }

    /* renamed from: h0 */
    public final void m67832h0() {
        if (!TextUtils.isEmpty(this.f62774a)) {
            if (!TextUtils.isEmpty(this.f62777d.m67429n())) {
                this.f62775b.m774b(new C0235a.a() { // from class: mf0.j
                    @Override // ah0.C0235a.a
                    public final void accept(Object obj) {
                        VerificationController verificationController = this.f55859a;
                        ((VerificationListener) obj).onCompletedWithUserId(verificationController.f62777d.m67429n(), verificationController.f62774a, verificationController.f62777d.m67428m());
                    }
                });
                return;
            } else if (!TextUtils.isEmpty(this.f62777d.m67423h())) {
                this.f62775b.m774b(new C0235a.a() { // from class: mf0.k
                    @Override // ah0.C0235a.a
                    public final void accept(Object obj) {
                        VerificationController verificationController = this.f55863a;
                        ((VerificationListener) obj).onCompleted(verificationController.f62777d.m67423h(), verificationController.f62774a, verificationController.f62777d.m67428m());
                    }
                });
                return;
            }
        }
        if (this.f62777d.m67430o()) {
            return;
        }
        AbstractC15131a.m52857f("VerificationController", "Phone number and userId is empty!");
    }

    /* renamed from: i0 */
    public void m67833i0() {
        m67843s0(new Runnable() { // from class: mf0.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f55864a.m67814N();
            }
        });
    }

    /* renamed from: j0 */
    public void m67834j0(final String str) {
        m67843s0(new Runnable() { // from class: mf0.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.f55833a.m67811I0(str);
            }
        });
    }

    /* renamed from: k0 */
    public void m67835k0() {
        m67843s0(new Runnable() { // from class: mf0.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f55846a.m67815O();
            }
        });
    }

    /* renamed from: l0 */
    public final void m67836l0(final VerificationApi.C21045q c21045q) {
        this.f62775b.m774b(new C0235a.a() { // from class: mf0.v
            @Override // ah0.C0235a.a
            public final void accept(Object obj) {
                VerificationController.m67793q(this.f55881a, c21045q, (VerificationListener) obj);
            }
        });
    }

    /* renamed from: m0 */
    public final void m67837m0(final VerificationApi.C21045q c21045q) {
        this.f62775b.m774b(new C0235a.a() { // from class: mf0.t
            @Override // ah0.C0235a.a
            public final void accept(Object obj) {
                VerificationController.m67786j(this.f55877a, c21045q, (VerificationListener) obj);
            }
        });
    }

    /* renamed from: n0 */
    public final void m67838n0(final VerificationApi.C21045q c21045q) {
        this.f62775b.m774b(new C0235a.a() { // from class: mf0.w
            @Override // ah0.C0235a.a
            public final void accept(Object obj) {
                VerificationController.m67776F(this.f55883a, c21045q, (VerificationListener) obj);
            }
        });
    }

    /* renamed from: o0 */
    public void m67839o0() {
        m67843s0(new Runnable() { // from class: mf0.e0
            @Override // java.lang.Runnable
            public final void run() {
                this.f55847a.m67803A0();
            }
        });
    }

    /* renamed from: p0 */
    public void m67840p0(String str) {
        m67806D0(str, null, null, false, null, null);
    }

    /* renamed from: q0 */
    public final void m67841q0(String str, VerificationApi.C21045q c21045q) {
        if (TextUtils.equals(str, this.f62774a)) {
            if (c21045q == null) {
                m67804B0();
                return;
            }
            m67830f0(c21045q);
            m67829e0(c21045q);
            m67838n0(c21045q);
            m67837m0(c21045q);
            m67836l0(c21045q);
            m67813M(this.f62777d, c21045q);
            this.f62777d = c21045q;
            switch (C21122a.f62791a[c21045q.m67427l().ordinal()]) {
                case 1:
                case 2:
                    m67846v0();
                    return;
                case 3:
                    m67848x0(this.f62777d);
                    return;
                case 4:
                    m67849y0(this.f62777d);
                    return;
                case 5:
                    m67850z0(this.f62777d);
                    return;
                case 6:
                    m67844t0(this.f62777d);
                    return;
                case 7:
                    m67845u0(this.f62777d);
                    return;
                case 8:
                    m67847w0(this.f62777d);
                    return;
                default:
                    AbstractC15131a.m52857f("VerificationController", String.format(Locale.US, "Handler for %s state is not defined", this.f62777d.m67427l()));
                    throw new IllegalStateException("Handler for state is not defined");
            }
        }
    }

    /* renamed from: r0 */
    public final Object m67842r0(final Function0 function0) throws InterruptedException {
        if (Thread.currentThread().equals(AbstractC19128a.f55832a.getLooper().getThread())) {
            return function0.invoke();
        }
        final AtomicReference atomicReference = new AtomicReference();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        AbstractC19128a.f55832a.post(new Runnable() { // from class: mf0.g0
            @Override // java.lang.Runnable
            public final void run() {
                VerificationController.m67787k(atomicReference, function0, countDownLatch);
            }
        });
        try {
            countDownLatch.await();
            return atomicReference.get();
        } catch (InterruptedException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: s0 */
    public final void m67843s0(Runnable runnable) {
        if (Thread.currentThread().equals(AbstractC19128a.f55832a.getLooper().getThread())) {
            runnable.run();
        } else {
            AbstractC19128a.f55832a.post(runnable);
        }
    }

    /* renamed from: t0 */
    public void m67844t0(final VerificationApi.C21045q c21045q) {
        this.f62775b.m774b(new C0235a.a() { // from class: mf0.q
            @Override // ah0.C0235a.a
            public final void accept(Object obj) {
                VerificationController.m67797u(this.f55871a, c21045q, (VerificationListener) obj);
            }
        });
    }

    /* renamed from: u0 */
    public void m67845u0(final VerificationApi.C21045q c21045q) {
        VerificationApi.C21045q c21045q2 = this.f62790q;
        if (c21045q2 == null || !c21045q2.m67416a()) {
            this.f62775b.m774b(new C0235a.a() { // from class: mf0.r
                @Override // ah0.C0235a.a
                public final void accept(Object obj) {
                    VerificationController.m67792p(this.f55873a, c21045q, (VerificationListener) obj);
                }
            });
        } else {
            AbstractC15131a.m52853b("VerificationController", "Early return from onVerificationFinalized(): listener.onCompleted() has already been called with successful descriptor.");
        }
    }

    /* renamed from: v0 */
    public void m67846v0() {
        this.f62775b.m774b(new C0235a.a() { // from class: mf0.o
            @Override // ah0.C0235a.a
            public final void accept(Object obj) {
                VerificationController.m67778H(this.f55869a, (VerificationListener) obj);
            }
        });
    }

    /* renamed from: w0 */
    public void m67847w0(final VerificationApi.C21045q c21045q) {
        this.f62775b.m774b(new C0235a.a() { // from class: mf0.f
            @Override // ah0.C0235a.a
            public final void accept(Object obj) {
                VerificationController.m67791o(this.f55848a, c21045q, (VerificationListener) obj);
            }
        });
    }

    /* renamed from: x0 */
    public void m67848x0(VerificationApi.C21045q c21045q) {
        this.f62775b.m774b(new C0235a.a() { // from class: mf0.p
            @Override // ah0.C0235a.a
            public final void accept(Object obj) {
                VerificationController.m67777G(this.f55870a, (VerificationListener) obj);
            }
        });
    }

    /* renamed from: y0 */
    public void m67849y0(final VerificationApi.C21045q c21045q) {
        this.f62775b.m774b(new C0235a.a() { // from class: mf0.n
            @Override // ah0.C0235a.a
            public final void accept(Object obj) {
                VerificationController.m67772B(this.f55867a, c21045q, (VerificationListener) obj);
            }
        });
    }

    /* renamed from: z0 */
    public void m67850z0(final VerificationApi.C21045q c21045q) {
        this.f62775b.m774b(new C0235a.a() { // from class: mf0.y
            @Override // ah0.C0235a.a
            public final void accept(Object obj) {
                VerificationController.m67773C(this.f55887a, c21045q, (VerificationListener) obj);
            }
        });
    }
}
