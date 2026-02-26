package ru.mail.libverify.api;

import ag0.AbstractC0224h;
import ag0.C0227k;
import ah0.C0235a;
import android.net.Network;
import android.text.TextUtils;
import bg0.C3380a;
import bg0.C3387h;
import bg0.C3390k;
import bg0.C3391l;
import bg0.C3395p;
import dg0.C14036a;
import dg0.C14037b;
import dg0.C14038c;
import dg0.C14045j;
import dg0.C14046k;
import fg0.InterfaceC14489a;
import gh0.C14855c;
import hh0.AbstractC15131a;
import ih0.InterfaceC15398a;
import io.michaelrocks.libphonenumber.android.NumberParseException;
import io.michaelrocks.libphonenumber.android.PhoneNumberUtil;
import io.michaelrocks.libphonenumber.android.Phonenumber$PhoneNumber;
import java.io.IOException;
import java.net.MalformedURLException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import lf0.AbstractC18921a;
import nf0.C19459b;
import p315j$.util.Objects;
import pf0.AbstractC20178c;
import pf0.C20181f;
import qg0.InterfaceC20476a;
import rg0.InterfaceC20816a;
import ru.mail.libverify.api.AbstractC21106v;
import ru.mail.libverify.api.C21094q;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.api.common.DetailStatus;
import ru.mail.libverify.api.common.Status;
import ru.mail.libverify.p568c.C21119d;
import ru.mail.libverify.p568c.InterfaceC21117b;
import ru.mail.libverify.p569e.EnumC21125b;
import ru.mail.libverify.p571g.C21127a;
import ru.mail.libverify.p576k.AbstractC21146a;
import ru.mail.libverify.p576k.C21149q;
import ru.mail.libverify.p577l.C21151o;
import ru.mail.libverify.p579m.C21163j;
import ru.mail.libverify.p579m.C21166m;
import ru.mail.libverify.p579m.InterfaceC21158e;
import ru.mail.libverify.p579m.InterfaceC21160g;
import ru.mail.libverify.p579m.InterfaceC21170q;
import ru.mail.libverify.p580n.C21176b;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p582o0.AbstractC21225i;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;
import ru.mail.libverify.p588t.C21242a0;
import ru.mail.libverify.p588t.InterfaceC21267y;
import ru.mail.libverify.storage.DecryptionError;
import ru.mail.verify.core.utils.ServerException;
import ru.mail.verify.core.utils.json.JsonParseException;
import vg0.AbstractC22499a;
import xf0.InterfaceC22983a;

/* renamed from: ru.mail.libverify.api.o1 */
/* loaded from: classes6.dex */
public final class C21090o1 {

    /* renamed from: a */
    public final InterfaceC21170q f62547a;

    /* renamed from: b */
    public final InterfaceC21160g f62548b;

    /* renamed from: c */
    public final InterfaceC20476a f62549c;

    /* renamed from: d */
    public final InterfaceC15398a f62550d;

    /* renamed from: e */
    public InterfaceC22983a f62551e;

    /* renamed from: f */
    public final InterfaceC21117b f62552f;

    /* renamed from: g */
    public final C21056d0 f62553g;

    /* renamed from: h */
    public final C21242a0 f62554h;

    /* renamed from: i */
    public InterfaceC21158e f62555i;

    /* renamed from: j */
    public InterfaceC21160g.a f62556j;

    /* renamed from: k */
    public InterfaceC21160g.a f62557k;

    /* renamed from: l */
    public InterfaceC20476a.a f62558l;

    /* renamed from: m */
    public Future f62559m;

    /* renamed from: n */
    public Future f62560n;

    /* renamed from: r */
    public final InterfaceC14489a f62564r;

    /* renamed from: s */
    public C21176b f62565s;

    /* renamed from: o */
    public Runnable f62561o = new b();

    /* renamed from: p */
    public Runnable f62562p = new c();

    /* renamed from: q */
    public C0235a f62563q = C0235a.m771a();

    /* renamed from: t */
    public boolean f62566t = false;

    /* renamed from: u */
    public boolean f62567u = false;

    /* renamed from: v */
    public String f62568v = null;

    /* renamed from: w */
    public String f62569w = null;

    /* renamed from: x */
    public String f62570x = null;

    /* renamed from: y */
    public String f62571y = null;

    /* renamed from: z */
    public String f62572z = null;

    /* renamed from: A */
    public String f62546A = null;

    /* renamed from: ru.mail.libverify.api.o1$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f62573a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f62574b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f62575c;

        /* renamed from: d */
        public static final /* synthetic */ int[] f62576d;

        /* renamed from: e */
        public static final /* synthetic */ int[] f62577e;

        static {
            int[] iArr = new int[VerificationApi.VerificationSource.values().length];
            f62577e = iArr;
            try {
                iArr[VerificationApi.VerificationSource.APPLICATION_LOCAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62577e[VerificationApi.VerificationSource.SMS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62577e[VerificationApi.VerificationSource.CALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f62577e[VerificationApi.VerificationSource.APPLICATION_EXTERNAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f62577e[VerificationApi.VerificationSource.USER_INPUT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f62577e[VerificationApi.VerificationSource.ALREADY_VERIFIED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f62577e[VerificationApi.VerificationSource.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr2 = new int[VerificationApi.VerificationState.values().length];
            f62576d = iArr2;
            try {
                iArr2[VerificationApi.VerificationState.INITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f62576d[VerificationApi.VerificationState.VERIFYING_PHONE_NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f62576d[VerificationApi.VerificationState.SUSPENDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f62576d[VerificationApi.VerificationState.WAITING_FOR_SMS_CODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f62576d[VerificationApi.VerificationState.VERIFYING_SMS_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f62576d[VerificationApi.VerificationState.SUCCEEDED.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f62576d[VerificationApi.VerificationState.FAILED.ordinal()] = 7;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f62576d[VerificationApi.VerificationState.FINAL.ordinal()] = 8;
            } catch (NoSuchFieldError unused15) {
            }
            int[] iArr3 = new int[DetailStatus.values().length];
            f62575c = iArr3;
            try {
                iArr3[DetailStatus.NO_CALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f62575c[DetailStatus.INCORRECT_CODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            int[] iArr4 = new int[Status.values().length];
            f62574b = iArr4;
            try {
                iArr4[Status.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f62574b[Status.VERIFIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f62574b[Status.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f62574b[Status.NOT_ENOUGH_DATA.ordinal()] = 4;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f62574b[Status.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f62574b[Status.PHONE_NUMBER_IN_BLACK_LIST.ordinal()] = 6;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f62574b[Status.INCORRECT_PHONE_NUMBER.ordinal()] = 7;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f62574b[Status.PHONE_NUMBER_TYPE_NOT_ALLOWED.ordinal()] = 8;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f62574b[Status.UNSUPPORTED_NUMBER.ordinal()] = 9;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f62574b[Status.RATELIMIT.ordinal()] = 10;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f62574b[Status.ATTEMPTLIMIT.ordinal()] = 11;
            } catch (NoSuchFieldError unused28) {
            }
            int[] iArr5 = new int[C21149q.b.values().length];
            f62573a = iArr5;
            try {
                iArr5[C21149q.b.MESSENGER.ordinal()] = 1;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f62573a[C21149q.b.CALLIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f62573a[C21149q.b.CALLUI.ordinal()] = 3;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f62573a[C21149q.b.SMS.ordinal()] = 4;
            } catch (NoSuchFieldError unused32) {
            }
        }
    }

    /* renamed from: ru.mail.libverify.api.o1$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() throws NumberFormatException {
            C21090o1.this.m67587Q();
        }
    }

    /* renamed from: ru.mail.libverify.api.o1$c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (C21090o1.this.f62553g.m67471j() == null) {
                AbstractC15131a.m52857f("VerificationSession", "wait for verify answer timeout expired");
                C21090o1 c21090o1 = C21090o1.this;
                c21090o1.getClass();
                c21090o1.m67615h0(c21090o1.m67597V(VerificationApi.VerificationState.FAILED, VerificationApi.VerificationSource.UNKNOWN, AbstractC21114z.m67757d(), c21090o1.f62553g.m67471j()));
            }
        }
    }

    /* renamed from: ru.mail.libverify.api.o1$d */
    public class d implements C0227k.c {

        /* renamed from: a */
        public final /* synthetic */ C3380a f62580a;

        public d(C3380a c3380a) {
            this.f62580a = c3380a;
        }

        @Override // ag0.C0227k.c
        /* renamed from: a */
        public final void mo716a(Future future) {
            if (future.isCancelled()) {
                return;
            }
            C21090o1 c21090o1 = C21090o1.this;
            c21090o1.f62559m = null;
            c21090o1.m67615h0(c21090o1.m67599W(this.f62580a, new C21079l(c21090o1, future)));
        }
    }

    /* renamed from: ru.mail.libverify.api.o1$e */
    public interface e {
        /* renamed from: a */
        VerificationApi.C21045q mo67499a();
    }

    public C21090o1(InterfaceC21170q interfaceC21170q, InterfaceC21160g interfaceC21160g, InterfaceC20476a interfaceC20476a, InterfaceC21117b interfaceC21117b, String str, C20181f c20181f, String str2, String str3, InterfaceC22983a interfaceC22983a, Map map, String str4, C3395p c3395p, InterfaceC14489a interfaceC14489a, C21176b c21176b) {
        this.f62547a = interfaceC21170q;
        this.f62548b = interfaceC21160g;
        this.f62549c = interfaceC20476a;
        this.f62552f = interfaceC21117b;
        C21094q.h hVar = (C21094q.h) interfaceC21117b;
        this.f62550d = hVar.mo67724b();
        this.f62551e = interfaceC22983a;
        AbstractC21225i.m68261b();
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        this.f62553g = new C21056d0(str, c20181f, str2, str3, AbstractC21229m.m68278h(bArr), map, str4, c3395p);
        this.f62554h = new C21242a0(hVar);
        this.f62564r = interfaceC14489a;
        this.f62565s = c21176b;
    }

    /* renamed from: A0 */
    public final /* synthetic */ boolean m67563A0(String str) {
        if (str == null) {
            return false;
        }
        return this.f62553g.callInNumbers.contains(m67623p0(str));
    }

    /* renamed from: B0 */
    public final AbstractC21106v.a m67564B0() {
        AbstractC21106v.a aVar = new AbstractC21106v.a();
        aVar.f62703d = C21151o.a.NUMERIC;
        if (this.f62553g.m67471j() != null && this.f62553g.m67471j().m68019p() != null && this.f62553g.m67471j().m68019p().length != 0) {
            aVar.f62701b = this.f62553g.m67471j().m68019p();
            aVar.f62702c = this.f62553g.m67471j().m68021r();
            return aVar;
        }
        String value = ((C21094q.h) this.f62552f).mo67725c().getValue("verification_session_last_saved_call_template");
        if (TextUtils.isEmpty(value)) {
            AbstractC15131a.m52857f("VerificationSession", "getCallParseData - can't parse incoming call without pattern");
            return null;
        }
        try {
            aVar.f62701b = (String[]) AbstractC22499a.m71794a(value, String[].class);
        } catch (JsonParseException e11) {
            AbstractC21222f.m68250c("VerificationSession", "filed to read saved templates", e11);
        }
        String[] strArr = aVar.f62701b;
        if (strArr == null || strArr.length == 0) {
            AbstractC15131a.m52857f("VerificationSession", "getCallParseData - wrong saved pattern detected");
            return null;
        }
        String strM67593T = m67593T("verification_session_last_saved_code_length", ((C21094q.h) this.f62552f).mo67727e().getCurrentLocale().getLanguage());
        if (!TextUtils.isEmpty(strM67593T)) {
            try {
                aVar.f62702c = Integer.parseInt(strM67593T);
            } catch (NumberFormatException unused) {
            }
        }
        return aVar;
    }

    /* renamed from: C0 */
    public final void m67565C0(Integer num) {
        if (num != null) {
            if (this.f62570x != null) {
                AbstractC15131a.m52853b("VerificationSession", "End waiting sms time");
                this.f62564r.mo50991a(this.f62570x);
            }
            this.f62570x = this.f62564r.mo50990a(((C21094q.h) this.f62552f).mo67723a(), num.intValue(), new Runnable() { // from class: ru.mail.libverify.api.n1
                @Override // java.lang.Runnable
                public final void run() throws NumberFormatException {
                    this.f62532a.m67575K();
                }
            });
        }
    }

    /* renamed from: D0 */
    public final boolean m67566D0(String str) {
        if (str == null) {
            return false;
        }
        this.f62550d.mo53461a(AbstractC21235e.m68296b(EnumC21234a.VERIFICATION_SESSION_CALL_IN_EXECUTED, this.f62553g.f62476id, str));
        return true;
    }

    /* renamed from: E0 */
    public final C21056d0 m67567E0() {
        return this.f62553g;
    }

    /* renamed from: F0 */
    public final void m67568F0(String str) {
        m67622o0(str, true);
    }

    /* renamed from: G0 */
    public final VerificationApi.C21045q m67569G0() {
        return new VerificationApi.C21045q(VerificationApi.VerificationState.FAILED, AbstractC21114z.m67754a(), this.f62553g.m67474m());
    }

    /* renamed from: H0 */
    public final void m67570H0(String str) {
        m67612e0(str, null, VerificationApi.VerificationSource.USER_INPUT);
    }

    /* renamed from: I */
    public final /* synthetic */ Void m67571I() {
        C21056d0 c21056d0 = this.f62553g;
        if (c21056d0.state != VerificationApi.VerificationState.VERIFYING_PHONE_NUMBER || c21056d0.m67471j() == null) {
            return null;
        }
        this.f62563q.m774b(new C21072i1());
        m67615h0(m67597V(VerificationApi.VerificationState.WAITING_FOR_SMS_CODE, VerificationApi.VerificationSource.UNKNOWN, VerificationApi.FailReason.OK, this.f62553g.m67471j()));
        return null;
    }

    /* renamed from: I0 */
    public final String m67572I0() {
        return this.f62553g.f62476id;
    }

    /* renamed from: J */
    public final /* synthetic */ void m67573J() {
        AbstractC15131a.m52853b("VerificationSession", "End waiting route time because timeout is expired");
        this.f62553g.waitForRoutesTimestamp = null;
        Function0 function0 = new Function0() { // from class: ru.mail.libverify.api.e1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f62479a.m67571I();
            }
        };
        AbstractC20178c abstractC20178c = this.f62553g.f62474d;
        if (abstractC20178c != null) {
            m67618k0(abstractC20178c.m64623a(), function0);
        } else {
            function0.invoke();
        }
    }

    /* renamed from: J0 */
    public final ArrayList m67574J0() {
        return this.f62553g.mobileIdRoutes;
    }

    /* renamed from: K */
    public final /* synthetic */ void m67575K() throws NumberFormatException {
        C21056d0 c21056d0 = this.f62553g;
        if (c21056d0.state == VerificationApi.VerificationState.WAITING_FOR_SMS_CODE && (c21056d0.f62475e instanceof AbstractC20178c.f)) {
            AbstractC15131a.m52855d("VerificationSession", "Fallback timeout expired! In session %s clear route", this);
            m67628u0(null);
            m67589R();
            m67587Q();
        }
    }

    /* renamed from: K0 */
    public final String m67576K0() {
        return AbstractC22499a.m71810q(this.f62553g);
    }

    /* renamed from: L */
    public final void m67577L() {
        if (this.f62559m != null) {
            AbstractC15131a.m52861j("VerificationSession", "cancel main request");
            this.f62559m.cancel(true);
            this.f62559m = null;
        }
        AbstractC15131a.m52861j("VerificationSession", "onNetworkBecameAvailable");
        m67587Q();
    }

    /* renamed from: L0 */
    public final String m67578L0() {
        return this.f62553g.verificationService;
    }

    /* renamed from: M */
    public final void m67579M() {
        AbstractC15131a.m52863l("VerificationSession", "session %s verified from other instance", this.f62553g.f62476id);
        if (this.f62553g.m67468g()) {
            AbstractC15131a.m52857f("VerificationSession", "failed to modify session state after completion");
            return;
        }
        this.f62553g.m67465d(null);
        C21056d0 c21056d0 = this.f62553g;
        c21056d0.callFragmentTemplate = null;
        c21056d0.smsCodeSource = VerificationApi.VerificationSource.APPLICATION_EXTERNAL;
        m67589R();
        m67587Q();
    }

    /* renamed from: M0 */
    public final AbstractC21106v.a m67580M0() {
        AbstractC21106v.a aVar = new AbstractC21106v.a();
        HashSet hashSet = new HashSet();
        if (this.f62553g.m67471j() != null) {
            if (!TextUtils.isEmpty(this.f62553g.m67471j().m68008A())) {
                hashSet.add(this.f62553g.m67471j().m68008A());
            }
            if (!TextUtils.isEmpty(this.f62553g.m67471j().m68027x())) {
                hashSet.add(this.f62553g.m67471j().m68027x());
            }
        }
        int size = hashSet.size();
        String[] strArr = new String[size];
        hashSet.toArray(strArr);
        if (this.f62553g.m67471j() != null && size > 0) {
            aVar.f62701b = strArr;
            aVar.f62702c = this.f62553g.m67471j().m68021r();
            aVar.f62703d = this.f62553g.m67471j().m68022s();
            return aVar;
        }
        String language = ((C21094q.h) this.f62552f).mo67727e().getCurrentLocale().getLanguage();
        String strM67593T = m67593T("verification_session_last_saved_sms_template", language);
        if (TextUtils.isEmpty(strM67593T)) {
            AbstractC15131a.m52853b("VerificationSession", "getSmsCodeParseData - there is no saved pattern. try to get default one.");
            strM67593T = this.f62553g.m67462a(language);
            if (TextUtils.isEmpty(strM67593T)) {
                AbstractC15131a.m52857f("VerificationSession", "getSmsCodeParseData - can't parse incoming sms without pattern");
                return null;
            }
        }
        aVar.f62701b = new String[]{strM67593T};
        String strM67593T2 = m67593T("verification_session_last_saved_code_type", language);
        if (!TextUtils.isEmpty(strM67593T2)) {
            aVar.f62703d = C21151o.a.valueOf(strM67593T2);
        }
        String strM67593T3 = m67593T("verification_session_last_saved_code_length", language);
        if (!TextUtils.isEmpty(strM67593T3)) {
            try {
                aVar.f62702c = Integer.parseInt(strM67593T3);
            } catch (NumberFormatException unused) {
            }
        }
        return aVar;
    }

    /* renamed from: N */
    public final void m67581N() {
        if (this.f62556j == null) {
            InterfaceC21160g.a aVar = new InterfaceC21160g.a() { // from class: ru.mail.libverify.api.w0
                @Override // ru.mail.libverify.p579m.InterfaceC21160g.a
                /* renamed from: a */
                public final boolean mo67475a(String str) {
                    return this.f62716a.m67631x0(str);
                }
            };
            this.f62556j = aVar;
            ((C21163j) this.f62548b).m68049e(aVar);
        }
        if (this.f62557k == null) {
            this.f62557k = new InterfaceC21160g.a() { // from class: ru.mail.libverify.api.f1
                @Override // ru.mail.libverify.p579m.InterfaceC21160g.a
                /* renamed from: a */
                public final boolean mo67475a(String str) {
                    return this.f62482a.m67566D0(str);
                }
            };
            ((C21163j) this.f62548b).m68051h(new InterfaceC21160g.c() { // from class: ru.mail.libverify.api.g1
                @Override // ru.mail.libverify.p579m.InterfaceC21160g.c
                /* renamed from: a */
                public final boolean mo67486a(String str) {
                    return this.f62488a.m67563A0(str);
                }
            }, this.f62557k);
        }
    }

    /* renamed from: N0 */
    public final VerificationApi.C21045q m67582N0() {
        C21056d0 c21056d0 = this.f62553g;
        return m67597V(c21056d0.state, c21056d0.smsCodeSource, c21056d0.reason, c21056d0.m67471j());
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        if (((r0 == null || (r0 = r0.m68020q()) == null) ? null : (ru.mail.libverify.p576k.C21149q.b) kotlin.collections.ArraysKt.last(r0)) != ru.mail.libverify.p576k.C21149q.b.MESSENGER) goto L28;
     */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m67583O() {
        /*
            r7 = this;
            ru.mail.libverify.api.d0 r0 = r7.f62553g
            java.lang.String r0 = r0.f62476id
            r1 = 1
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r3 = 0
            r2[r3] = r0
            java.lang.String r0 = "session %s new sms code requested"
            java.lang.String r4 = "VerificationSession"
            hh0.AbstractC15131a.m52863l(r4, r0, r2)
            ru.mail.libverify.api.d0 r0 = r7.f62553g
            boolean r0 = r0.m67468g()
            if (r0 == 0) goto L1f
            java.lang.String r0 = "failed to modify session state after completion"
            hh0.AbstractC15131a.m52857f(r4, r0)
            return
        L1f:
            ru.mail.libverify.api.d0 r0 = r7.f62553g
            pf0.c r0 = r0.f62475e
            boolean r2 = r0 instanceof pf0.AbstractC20178c.b
            boolean r5 = r0 instanceof pf0.AbstractC20178c.a
            boolean r6 = r0 instanceof pf0.AbstractC20178c.e
            boolean r0 = r0 instanceof pf0.AbstractC20178c.d
            if (r2 != 0) goto La3
            if (r5 != 0) goto La3
            if (r6 != 0) goto La3
            r2 = 0
            if (r0 == 0) goto L51
            ru.mail.libverify.api.d0 r0 = r7.m67567E0()
            ru.mail.libverify.l.o r0 = r0.m67471j()
            if (r0 == 0) goto L4b
            ru.mail.libverify.k.q$b[] r0 = r0.m68020q()
            if (r0 == 0) goto L4b
            java.lang.Object r0 = kotlin.collections.ArraysKt.last(r0)
            ru.mail.libverify.k.q$b r0 = (ru.mail.libverify.p576k.C21149q.b) r0
            goto L4c
        L4b:
            r0 = r2
        L4c:
            ru.mail.libverify.k.q$b r5 = ru.mail.libverify.p576k.C21149q.b.MESSENGER
            if (r0 == r5) goto L51
            goto La3
        L51:
            ru.mail.libverify.api.d0 r0 = r7.f62553g
            r0.m67465d(r2)
            ru.mail.libverify.api.d0 r0 = r7.f62553g
            r0.callFragmentTemplate = r2
            ru.mail.libverify.api.VerificationApi$VerificationSource r5 = ru.mail.libverify.api.VerificationApi.VerificationSource.UNKNOWN
            r0.smsCodeSource = r5
            r0.smsCode = r2
            pf0.f r5 = pf0.C20181f.m64650c()
            r0.m67463b(r5)
            ru.mail.libverify.api.d0 r0 = r7.f62553g
            r0.f62474d = r2
            ru.mail.libverify.api.l1 r0 = new ru.mail.libverify.api.l1
            r0.<init>()
            ah0.a r0 = ah0.C0235a.m772d(r0)
            r7.f62563q = r0
            ru.mail.libverify.api.d0 r0 = r7.f62553g
            java.util.Set<java.lang.String> r0 = r0.rawSmsTexts
            r0.clear()
            ru.mail.libverify.api.d0 r0 = r7.f62553g
            java.lang.String r0 = r0.f62476id
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r3] = r0
            java.lang.String r0 = "session %s reset verification error"
            hh0.AbstractC15131a.m52863l(r4, r0, r1)
            ru.mail.libverify.api.d0 r0 = r7.f62553g
            ru.mail.libverify.api.VerificationApi$VerificationState r1 = r0.state
            ru.mail.libverify.api.VerificationApi$VerificationState r2 = ru.mail.libverify.api.VerificationApi.VerificationState.WAITING_FOR_SMS_CODE
            if (r1 != r2) goto L9c
            ru.mail.libverify.api.VerificationApi$FailReason r1 = r0.reason
            ru.mail.libverify.api.VerificationApi$FailReason r2 = ru.mail.libverify.api.VerificationApi.FailReason.INCORRECT_SMS_CODE
            if (r1 != r2) goto L9c
            ru.mail.libverify.api.VerificationApi$FailReason r1 = ru.mail.libverify.api.VerificationApi.FailReason.OK
            r0.reason = r1
        L9c:
            r7.m67589R()
            r7.m67587Q()
            return
        La3:
            ru.mail.libverify.api.d0 r0 = r7.f62553g
            pf0.c r0 = r0.f62475e
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getName()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r3] = r0
            java.lang.String r0 = "Route %s not permit resend!"
            hh0.AbstractC15131a.m52859h(r4, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mail.libverify.api.C21090o1.m67583O():void");
    }

    /* renamed from: O0 */
    public final long m67584O0() {
        return this.f62553g.startTimeStamp;
    }

    /* renamed from: P */
    public final void m67585P() {
        if (this.f62553g.m67468g()) {
            AbstractC15131a.m52857f("VerificationSession", "failed to modify session state after completion");
            return;
        }
        AbstractC15131a.m52863l("VerificationSession", "session %s reset verification error", this.f62553g.f62476id);
        C21056d0 c21056d0 = this.f62553g;
        if (c21056d0.state == VerificationApi.VerificationState.WAITING_FOR_SMS_CODE && c21056d0.reason == VerificationApi.FailReason.INCORRECT_SMS_CODE) {
            c21056d0.reason = VerificationApi.FailReason.OK;
            m67589R();
        }
    }

    /* renamed from: P0 */
    public final VerificationApi.C21045q m67586P0() {
        if (!((C21094q.h) this.f62552f).mo67727e().getNetwork().mo52150c()) {
            AbstractC15131a.m52853b("VerificationSession", "handleAttemptState start disallowed");
            return m67597V(VerificationApi.VerificationState.SUSPENDED, VerificationApi.VerificationSource.UNKNOWN, AbstractC21114z.m67757d(), this.f62553g.m67471j());
        }
        Future future = this.f62559m;
        if (future != null) {
            if (!future.isDone() && !this.f62559m.isCancelled()) {
                AbstractC15131a.m52853b("VerificationSession", "hasRunningRequest request has been already started");
                return null;
            }
            AbstractC15131a.m52853b("VerificationSession", "hasRunningRequest cancel previous request");
            this.f62559m.cancel(true);
        }
        if (this.f62553g.m67471j() != null) {
            C21056d0 c21056d0 = this.f62553g;
            if (c21056d0.smsCode != null) {
                if (TextUtils.isEmpty(c21056d0.m67471j().m68012E())) {
                    AbstractC15131a.m52857f("VerificationSession", "handleAttemptState not enough data to call attempt api method (verificationUrl is null)");
                    if (!TextUtils.isEmpty(this.f62553g.userId)) {
                        return null;
                    }
                    AbstractC15131a.m52857f("VerificationSession", "Verification url can be empty only on userid auth");
                    return m67569G0();
                }
                AbstractC15131a.m52853b("VerificationSession", "handleAttemptState start request");
                C21151o c21151oM67471j = this.f62553g.m67471j();
                C21056d0 c21056d02 = this.f62553g;
                C3380a c3380a = new C3380a(((C21094q.h) this.f62552f).mo67727e(), c21151oM67471j.m68012E(), c21056d02.smsCode, c21056d02.smsCodeSource);
                this.f62559m = c3380a.mo747f(((C21094q.h) this.f62552f).mo67726d(), ((C21094q.h) this.f62552f).mo67723a(), new d(c3380a));
                return null;
            }
        }
        AbstractC15131a.m52859h("VerificationSession", "handleAttemptState not enough data to call attempt api method (response: %s, code: %s)", this.f62553g.m67471j(), this.f62553g.smsCode);
        return null;
    }

    /* renamed from: Q */
    public final void m67587Q() throws NumberFormatException {
        VerificationApi.C21045q c21045qM67569G0 = null;
        switch (a.f62576d[this.f62553g.state.ordinal()]) {
            case 1:
                c21045qM67569G0 = new VerificationApi.C21045q(VerificationApi.VerificationState.VERIFYING_PHONE_NUMBER, this.f62553g.m67474m());
                ((C21094q.h) this.f62552f).mo67723a().postDelayed(this.f62562p, this.f62553g.m67469h());
                break;
            case 2:
                if (this.f62555i == null) {
                    this.f62555i = ((C21166m) this.f62547a).m68076o().m68083b(new C21070i(this)).m68082a();
                }
                m67581N();
                if (this.f62558l == null) {
                    C21096q1 c21096q1 = new C21096q1(this);
                    this.f62558l = c21096q1;
                    this.f62549c.mo53437c(c21096q1);
                }
                c21045qM67569G0 = m67588Q0();
                break;
            case 3:
            case 4:
                if (this.f62555i == null) {
                    this.f62555i = ((C21166m) this.f62547a).m68076o().m68083b(new C21070i(this)).m68082a();
                }
                m67581N();
                if (this.f62558l == null) {
                    C21096q1 c21096q12 = new C21096q1(this);
                    this.f62558l = c21096q12;
                    this.f62549c.mo53437c(c21096q12);
                }
                if (this.f62553g.m67471j() == null) {
                    c21045qM67569G0 = new VerificationApi.C21045q(VerificationApi.VerificationState.VERIFYING_PHONE_NUMBER, null, this.f62553g.m67474m(), this.f62553g.m67470i(), this.f62553g.f62475e);
                } else if (!TextUtils.isEmpty(this.f62553g.m67471j().m68010C())) {
                    VerificationApi.VerificationState verificationState = VerificationApi.VerificationState.SUCCEEDED;
                    C21056d0 c21056d0 = this.f62553g;
                    c21045qM67569G0 = m67597V(verificationState, c21056d0.smsCodeSource, VerificationApi.FailReason.OK, c21056d0.m67471j());
                } else if (!TextUtils.isEmpty(this.f62553g.smsCode)) {
                    VerificationApi.VerificationState verificationState2 = VerificationApi.VerificationState.VERIFYING_SMS_CODE;
                    C21056d0 c21056d02 = this.f62553g;
                    c21045qM67569G0 = m67597V(verificationState2, c21056d02.smsCodeSource, VerificationApi.FailReason.OK, c21056d02.m67471j());
                } else if (this.f62553g.rawSmsTexts.isEmpty()) {
                    C21056d0 c21056d03 = this.f62553g;
                    if (c21056d03.callFragmentTemplate != null) {
                        if (((C21163j) this.f62548b).m68052j(c21056d03.userProvidedPhoneNumber)) {
                            AbstractC15131a.m52853b("VerificationSession", "start checking last calls");
                            ((C21163j) this.f62548b).m68050f(new C21099r1(this));
                        } else {
                            AbstractC15131a.m52853b("VerificationSession", "skip checking last calls (call is not possible)");
                        }
                    }
                } else if (!this.f62553g.rawSmsTexts.isEmpty()) {
                    AbstractC15131a.m52855d("VerificationSession", "verifyRawText %s", Arrays.toString(this.f62553g.rawSmsTexts.toArray()));
                    Iterator<String> it = this.f62553g.rawSmsTexts.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String next = it.next();
                            int i11 = a.f62577e[this.f62553g.smsCodeSource.ordinal()];
                            if (i11 == 1 || i11 == 2) {
                                AbstractC18921a.m60818a().m52114n().getClass();
                                next = AbstractC21106v.m67746c(next, m67580M0());
                            } else if (i11 != 3) {
                                AbstractC15131a.m52859h("VerificationSession", "Illegal state %s for a sms code restoring from a raw text", this.f62553g.smsCodeSource);
                                next = null;
                            } else if (!AbstractC21106v.m67745b(next, m67632y0())) {
                                AbstractC18921a.m60818a().m52114n().getClass();
                                next = AbstractC21106v.m67746c(next, m67564B0());
                            }
                            if (!TextUtils.isEmpty(next)) {
                                m67612e0(next, null, this.f62553g.smsCodeSource);
                            }
                        }
                    }
                }
                if (this.f62553g.state == VerificationApi.VerificationState.WAITING_FOR_SMS_CODE) {
                    ((C21094q.h) this.f62552f).mo67723a().removeCallbacks(this.f62562p);
                    break;
                }
                break;
            case 5:
                try {
                    c21045qM67569G0 = m67586P0();
                    break;
                } catch (MalformedURLException e11) {
                    AbstractC15131a.m52858g("VerificationSession", "On verifying sms code handle exception", e11);
                    c21045qM67569G0 = m67569G0();
                    break;
                }
            case 6:
            case 7:
                VerificationApi.VerificationState verificationState3 = VerificationApi.VerificationState.FINAL;
                C21056d0 c21056d04 = this.f62553g;
                c21045qM67569G0 = m67597V(verificationState3, c21056d04.smsCodeSource, c21056d04.reason, c21056d04.m67471j());
                break;
            case 8:
                if (this.f62559m != null) {
                    AbstractC15131a.m52861j("VerificationSession", "cancel main request");
                    this.f62559m.cancel(true);
                    this.f62559m = null;
                }
                ((C21094q.h) this.f62552f).mo67723a().removeCallbacks(this.f62562p);
                InterfaceC21158e interfaceC21158e = this.f62555i;
                if (interfaceC21158e != null) {
                    interfaceC21158e.mo68038a();
                    this.f62555i = null;
                }
                InterfaceC21160g.a aVar = this.f62556j;
                if (aVar != null) {
                    ((C21163j) this.f62548b).m68053k(aVar);
                    this.f62556j = null;
                }
                InterfaceC21160g.a aVar2 = this.f62557k;
                if (aVar2 != null) {
                    ((C21163j) this.f62548b).m68055n(aVar2);
                    this.f62557k = null;
                }
                InterfaceC20476a.a aVar3 = this.f62558l;
                if (aVar3 != null) {
                    this.f62549c.mo53435a(aVar3);
                    this.f62558l = null;
                    break;
                }
                break;
            default:
                throw new IllegalArgumentException("Undefined state for current session");
        }
        m67615h0(c21045qM67569G0);
    }

    /* renamed from: Q0 */
    public final VerificationApi.C21045q m67588Q0() {
        if (this.f62553g.waitForRoutesTimestamp != null) {
            return null;
        }
        if (!((C21094q.h) this.f62552f).mo67727e().getNetwork().mo52150c()) {
            AbstractC15131a.m52855d("VerificationSession", "handleVerifyState start disallowed (verified before: %s)", Boolean.valueOf(this.f62553g.m67474m()));
            return this.f62553g.m67474m() ? m67597V(VerificationApi.VerificationState.SUSPENDED, VerificationApi.VerificationSource.UNKNOWN, AbstractC21114z.m67757d(), this.f62553g.m67471j()) : m67597V(VerificationApi.VerificationState.FAILED, VerificationApi.VerificationSource.UNKNOWN, AbstractC21114z.m67757d(), this.f62553g.m67471j());
        }
        Future future = this.f62559m;
        if (future != null) {
            if (!future.isDone() && !this.f62559m.isCancelled()) {
                AbstractC15131a.m52853b("VerificationSession", "hasRunningRequest request has been already started");
                return null;
            }
            AbstractC15131a.m52853b("VerificationSession", "hasRunningRequest cancel previous request");
            this.f62559m.cancel(true);
        }
        AbstractC15131a.m52853b("VerificationSession", "handleVerifyState start request");
        C21149q.b[] bVarArrM67765f = new C21119d(this.f62553g.m67473l(), this.f62553g.verifySessionSettings).m67761b(this.f62548b, this.f62553g.userProvidedPhoneNumber).m67764e().m67762c(((C21094q.h) this.f62552f).mo67727e()).m67760a().m67763d().m67765f();
        if (bVarArrM67765f.length == 0) {
            return m67597V(VerificationApi.VerificationState.FAILED, VerificationApi.VerificationSource.UNKNOWN, VerificationApi.FailReason.UNSUPPORTED_NUMBER.m67402a("Checks param should contain any items"), null);
        }
        final C21149q c21149qM67601X = m67601X(bVarArrM67765f, this.f62553g.m67473l().m64652e() == EnumC21125b.MANUAL, this.f62553g.m67473l().m64652e() == EnumC21125b.RESEND);
        this.f62559m = c21149qM67601X.mo747f(((C21094q.h) this.f62552f).mo67726d(), ((C21094q.h) this.f62552f).mo67723a(), new C0227k.c() { // from class: ru.mail.libverify.api.h1
            @Override // ag0.C0227k.c
            /* renamed from: a */
            public final void mo716a(Future future2) {
                this.f62490a.m67619l0(c21149qM67601X, future2);
            }
        });
        return null;
    }

    /* renamed from: R */
    public final void m67589R() throws NumberFormatException {
        C21056d0 c21056d0 = this.f62553g;
        this.f62550d.mo53461a(AbstractC21235e.m68296b(EnumC21234a.VERIFICATION_SESSION_STATE_CHANGED, this.f62553g.f62476id, m67597V(c21056d0.state, c21056d0.smsCodeSource, c21056d0.reason, c21056d0.m67471j())));
    }

    /* renamed from: R0 */
    public final /* synthetic */ Void m67590R0() {
        this.f62553g.f62474d = null;
        return null;
    }

    /* renamed from: S */
    public final void m67591S() {
        m67587Q();
    }

    /* renamed from: S0 */
    public final /* synthetic */ void m67592S0() {
        this.f62553g.f62475e = null;
        this.f62563q = C0235a.m771a();
    }

    /* renamed from: T */
    public final String m67593T(String str, String str2) {
        InterfaceC20816a interfaceC20816aMo67725c = ((C21094q.h) this.f62552f).mo67725c();
        Locale locale = Locale.US;
        return interfaceC20816aMo67725c.getValue(str + "_" + this.f62553g.verificationService + "_" + str2);
    }

    /* renamed from: T0 */
    public final /* synthetic */ void m67594T0() {
        C21056d0 c21056d0 = this.f62553g;
        if (c21056d0.state == VerificationApi.VerificationState.WAITING_FOR_SMS_CODE && (c21056d0.f62475e instanceof AbstractC20178c.a)) {
            AbstractC15131a.m52855d("VerificationSession", "Fallback timeout expired! In session %s clear route", this);
            m67618k0(C21149q.b.CALLIN, new Function0() { // from class: ru.mail.libverify.api.d1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.f62477a.m67596U0();
                }
            });
        }
    }

    /* renamed from: U */
    public final VerificationApi.C21045q m67595U(C14038c c14038c) {
        switch (a.f62574b[c14038c.mo49643j().ordinal()]) {
            case 3:
            case 4:
            case 5:
                return new VerificationApi.C21045q(VerificationApi.VerificationState.FAILED, TextUtils.isEmpty(c14038c.m49640g()) ? AbstractC21114z.m67754a() : VerificationApi.FailReason.GENERAL_ERROR.m67402a(c14038c.m49640g()), this.f62553g.m67474m());
            case 6:
            case 7:
                return new VerificationApi.C21045q(VerificationApi.VerificationState.FAILED, VerificationApi.FailReason.INCORRECT_PHONE_NUMBER.m67402a(c14038c.m49640g()), this.f62553g.m67474m());
            case 8:
            case 9:
                return new VerificationApi.C21045q(VerificationApi.VerificationState.FAILED, VerificationApi.FailReason.UNSUPPORTED_NUMBER.m67402a(c14038c.m49640g()), this.f62553g.m67474m());
            case 10:
            case 11:
                VerificationApi.RateLimitType rateLimitType = VerificationApi.RateLimitType.UNKNOWN;
                if (c14038c instanceof C21151o) {
                    rateLimitType = VerificationApi.RateLimitType.VERIFY;
                } else if (c14038c instanceof C14036a) {
                    rateLimitType = VerificationApi.RateLimitType.ATTEMPT;
                }
                return new VerificationApi.C21045q(VerificationApi.VerificationState.FAILED, VerificationApi.FailReason.RATELIMIT.m67402a(c14038c.m49640g()), this.f62553g.m67474m(), rateLimitType);
            default:
                throw new IllegalArgumentException("Undefined response status");
        }
    }

    /* renamed from: U0 */
    public final /* synthetic */ Void m67596U0() throws NumberFormatException {
        m67628u0(null);
        m67589R();
        m67587Q();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e1  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ru.mail.libverify.api.VerificationApi.C21045q m67597V(ru.mail.libverify.api.VerificationApi.VerificationState r23, ru.mail.libverify.api.VerificationApi.VerificationSource r24, ru.mail.libverify.api.VerificationApi.FailReason r25, ru.mail.libverify.p577l.C21151o r26) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mail.libverify.api.C21090o1.m67597V(ru.mail.libverify.api.VerificationApi$VerificationState, ru.mail.libverify.api.VerificationApi$VerificationSource, ru.mail.libverify.api.VerificationApi$FailReason, ru.mail.libverify.l.o):ru.mail.libverify.api.VerificationApi$q");
    }

    /* renamed from: V0 */
    public final /* synthetic */ Void m67598V0() throws NumberFormatException {
        m67628u0(null);
        m67589R();
        m67587Q();
        return null;
    }

    /* renamed from: W */
    public final VerificationApi.C21045q m67599W(AbstractC21146a abstractC21146a, e eVar) {
        try {
            return eVar.mo67499a();
        } catch (InterruptedException e11) {
            e = e11;
            AbstractC15131a.m52858g("VerificationSession", "apiMethodToNextState", e);
            return m67569G0();
        } catch (CancellationException e12) {
            e = e12;
            AbstractC15131a.m52858g("VerificationSession", "apiMethodToNextState", e);
            return m67569G0();
        } catch (ExecutionException e13) {
            Throwable cause = e13.getCause();
            if (cause == null) {
                AbstractC21222f.m68250c("VerificationSession", "apiMethodToNextState", e13);
                return m67569G0();
            }
            AbstractC15131a.m52854c("VerificationSession", "apiMethodToNextState", cause);
            this.f62550d.mo53461a(AbstractC21235e.m68296b(EnumC21234a.VERIFY_API_HANDLE_SERVER_FAILURE, abstractC21146a, cause));
            return ((cause instanceof ServerException) || (cause instanceof IOException)) ? m67597V(VerificationApi.VerificationState.SUSPENDED, VerificationApi.VerificationSource.UNKNOWN, AbstractC21114z.m67756c(), this.f62553g.m67471j()) : m67569G0();
        } catch (Throwable th2) {
            AbstractC21222f.m68250c("VerificationSession", "apiMethodToNextState", th2);
            return m67569G0();
        }
    }

    /* renamed from: W0 */
    public final /* synthetic */ void m67600W0() {
        C21056d0 c21056d0 = this.f62553g;
        if (c21056d0.state == VerificationApi.VerificationState.WAITING_FOR_SMS_CODE && (c21056d0.f62475e instanceof AbstractC20178c.b)) {
            AbstractC15131a.m52855d("VerificationSession", "Fallback timeout expired! In session %s clear route", this);
            m67618k0(C21149q.b.CALLUI, new Function0() { // from class: ru.mail.libverify.api.b1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.f62462a.m67598V0();
                }
            });
        }
    }

    /* renamed from: X */
    public final C21149q m67601X(C21149q.b[] bVarArr, boolean z11, boolean z12) {
        InterfaceC21267y interfaceC21267yMo67727e = ((C21094q.h) this.f62552f).mo67727e();
        C21056d0 c21056d0 = this.f62553g;
        String str = c21056d0.f62476id;
        String str2 = c21056d0.verificationService;
        String str3 = c21056d0.userProvidedPhoneNumber;
        String str4 = c21056d0.userId;
        this.f62549c.mo53436b();
        C21149q.a aVarM64653f = this.f62553g.m67473l().m64653f();
        String str5 = this.f62553g.srcApplication;
        String strM68312b = this.f62554h.m68312b();
        C3395p c3395p = this.f62553g.verifySessionSettings;
        return new C21149q(interfaceC21267yMo67727e, str, str2, str3, str4, bVarArr, aVarM64653f, str5, z11, strM68312b, c3395p == null ? null : c3395p.m15224d(), z12);
    }

    /* renamed from: X0 */
    public final /* synthetic */ Void m67602X0() throws NumberFormatException {
        m67628u0(null);
        m67589R();
        m67587Q();
        return null;
    }

    /* renamed from: Y */
    public final void m67603Y() {
        AbstractC15131a.m52861j("VerificationSession", "cancel session");
        if (this.f62572z != null) {
            AbstractC15131a.m52853b("VerificationSession", "End waiting callin time");
            this.f62564r.mo50991a(this.f62572z);
        }
        if (this.f62571y != null) {
            AbstractC15131a.m52853b("VerificationSession", "End waiting callui time");
            this.f62564r.mo50991a(this.f62571y);
        }
        if (this.f62570x != null) {
            AbstractC15131a.m52853b("VerificationSession", "End waiting sms time");
            this.f62564r.mo50991a(this.f62570x);
        }
        m67629v0();
        m67625r0();
        m67610c0(null);
        if (this.f62559m != null) {
            AbstractC15131a.m52861j("VerificationSession", "cancel main request");
            this.f62559m.cancel(true);
            this.f62559m = null;
        }
        if (this.f62560n != null) {
            AbstractC15131a.m52861j("VerificationSession", "cancel ivr request");
            this.f62560n.cancel(true);
            this.f62560n = null;
        }
        ((C21094q.h) this.f62552f).mo67723a().removeCallbacks(this.f62562p);
        this.f62553g.m67464c(VerificationApi.VerificationState.FINAL, VerificationApi.FailReason.OK, this.f62551e.mo72843b());
        m67587Q();
    }

    /* renamed from: Y0 */
    public final /* synthetic */ void m67604Y0() {
        C21056d0 c21056d0 = this.f62553g;
        if (c21056d0.state == VerificationApi.VerificationState.WAITING_FOR_SMS_CODE && (c21056d0.f62475e instanceof AbstractC20178c.d)) {
            AbstractC15131a.m52855d("VerificationSession", "Fallback timeout expired! In session %s clear route", this);
            m67618k0(C21149q.b.MESSENGER, new Function0() { // from class: ru.mail.libverify.api.c1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.f62469a.m67602X0();
                }
            });
        }
    }

    /* renamed from: Z */
    public final void m67605Z(int i11) {
        m67610c0(null);
        long j11 = i11;
        this.f62553g.waitForRoutesTimestamp = Long.valueOf(this.f62551e.mo72843b() + j11);
        AbstractC15131a.m52855d("VerificationSession", "Start waiting route %s ms", Integer.valueOf(i11));
        this.f62568v = this.f62564r.mo50990a(((C21094q.h) this.f62552f).mo67723a(), j11, new Runnable() { // from class: ru.mail.libverify.api.m1
            @Override // java.lang.Runnable
            public final void run() {
                this.f62530a.m67573J();
            }
        });
    }

    /* renamed from: Z0 */
    public final /* synthetic */ Void m67606Z0() throws NumberFormatException {
        m67628u0(null);
        m67589R();
        return null;
    }

    /* renamed from: a0 */
    public final void m67607a0(C14037b c14037b) {
        if (Arrays.equals(this.f62553g.callFragmentTemplate, c14037b.m49639a())) {
            AbstractC15131a.m52855d("VerificationSession", "call info update %s discarded (%s)", c14037b, "equal to current");
            return;
        }
        this.f62553g.callFragmentTemplate = c14037b.m49639a();
        AbstractC15131a.m52855d("VerificationSession", "call info updated %s", c14037b);
        m67589R();
        m67587Q();
    }

    /* renamed from: a1 */
    public final /* synthetic */ void m67608a1() {
        C21056d0 c21056d0 = this.f62553g;
        if (c21056d0.state == VerificationApi.VerificationState.WAITING_FOR_SMS_CODE && (c21056d0.f62475e instanceof AbstractC20178c.e)) {
            AbstractC15131a.m52855d("VerificationSession", "MobileID fallback timeout expired! In session %s clear route", this);
            m67618k0(C21149q.b.MOBILEID, new Function0() { // from class: ru.mail.libverify.api.a1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.f62445a.m67606Z0();
                }
            });
        }
    }

    /* renamed from: b0 */
    public final void m67609b0(C14045j c14045j) {
        C21149q.b bVar;
        C21149q.b bVarM64623a;
        C21149q.b[] bVarArrM68020q;
        AbstractC20178c abstractC20178c;
        AbstractC20178c abstractC20178c2;
        String strM49668l = c14045j.m49668l();
        C21149q.b[] bVarArrValues = C21149q.b.values();
        int length = bVarArrValues.length;
        int i11 = 0;
        while (true) {
            bVar = null;
            if (i11 >= length) {
                bVarM64623a = null;
                break;
            }
            bVarM64623a = bVarArrValues[i11];
            if (bVarM64623a.value.equalsIgnoreCase(strM49668l)) {
                break;
            } else {
                i11++;
            }
        }
        AbstractC15131a.m52855d("VerificationSession", "Received next_route: %s", bVarM64623a);
        if (bVarM64623a == null && (abstractC20178c2 = this.f62553g.f62474d) != null && (abstractC20178c2 instanceof AbstractC20178c.d) && Objects.equals(c14045j.m49668l(), ((AbstractC20178c.d) this.f62553g.f62474d).m64635d())) {
            bVarM64623a = this.f62553g.f62474d.m64623a();
        }
        if (bVarM64623a != null) {
            int i12 = a.f62573a[bVarM64623a.ordinal()];
            if (i12 == 1) {
                AbstractC20178c abstractC20178c3 = this.f62553g.f62474d;
                if (abstractC20178c3 != null && (abstractC20178c3 instanceof AbstractC20178c.d)) {
                    AbstractC20178c.d dVar = (AbstractC20178c.d) abstractC20178c3;
                    m67610c0(bVarM64623a.value);
                    if (this.f62571y != null) {
                        AbstractC15131a.m52853b("VerificationSession", "End waiting callui time");
                        this.f62564r.mo50991a(this.f62571y);
                    }
                    if (this.f62572z != null) {
                        AbstractC15131a.m52853b("VerificationSession", "End waiting callin time");
                        this.f62564r.mo50991a(this.f62572z);
                    }
                    if (this.f62570x != null) {
                        AbstractC15131a.m52853b("VerificationSession", "End waiting sms time");
                        this.f62564r.mo50991a(this.f62570x);
                    }
                    m67629v0();
                    m67628u0(dVar);
                    C21151o c21151oM67471j = m67567E0().m67471j();
                    if (c21151oM67471j != null && (bVarArrM68020q = c21151oM67471j.m68020q()) != null) {
                        bVar = (C21149q.b) ArraysKt.last(bVarArrM68020q);
                    }
                    if (dVar.m64634c() == 0 || bVar == C21149q.b.MESSENGER) {
                        m67625r0();
                    } else {
                        m67630w0(Integer.valueOf(dVar.m64634c()));
                    }
                }
            } else if (i12 == 2) {
                AbstractC20178c abstractC20178c4 = this.f62553g.f62474d;
                if (abstractC20178c4 != null && (abstractC20178c4 instanceof AbstractC20178c.a)) {
                    AbstractC20178c.a aVar = (AbstractC20178c.a) abstractC20178c4;
                    m67610c0(bVarM64623a.value);
                    if (this.f62571y != null) {
                        AbstractC15131a.m52853b("VerificationSession", "End waiting callui time");
                        this.f62564r.mo50991a(this.f62571y);
                    }
                    if (this.f62570x != null) {
                        AbstractC15131a.m52853b("VerificationSession", "End waiting sms time");
                        this.f62564r.mo50991a(this.f62570x);
                    }
                    m67629v0();
                    m67625r0();
                    if (!m67621n0(Integer.valueOf(aVar.m64624b()))) {
                        AbstractC15131a.m52853b("VerificationSession", "Fallback timeout for last push expired! Push ignored!");
                        m67628u0(null);
                        InterfaceC21267y interfaceC21267yMo67727e = ((C21094q.h) this.f62552f).mo67727e();
                        new C3390k(interfaceC21267yMo67727e, C3391l.m15210d("callin_expired", interfaceC21267yMo67727e.getRegistrar().mo62777g())).mo747f(((C21094q.h) this.f62552f).mo67726d(), ((C21094q.h) this.f62552f).mo67723a(), null);
                        return;
                    }
                    m67628u0(aVar);
                }
            } else if (i12 == 3) {
                AbstractC20178c abstractC20178c5 = this.f62553g.f62474d;
                if (abstractC20178c5 != null && (abstractC20178c5 instanceof AbstractC20178c.b)) {
                    AbstractC20178c.b bVar2 = (AbstractC20178c.b) abstractC20178c5;
                    m67610c0(bVarM64623a.value);
                    if (this.f62572z != null) {
                        AbstractC15131a.m52853b("VerificationSession", "End waiting callin time");
                        this.f62564r.mo50991a(this.f62572z);
                    }
                    if (this.f62570x != null) {
                        AbstractC15131a.m52853b("VerificationSession", "End waiting sms time");
                        this.f62564r.mo50991a(this.f62570x);
                    }
                    m67629v0();
                    m67625r0();
                    m67628u0(bVar2);
                    m67626s0(Integer.valueOf(bVar2.m64631d()));
                }
            } else if (i12 == 4 && (abstractC20178c = this.f62553g.f62474d) != null && (abstractC20178c instanceof AbstractC20178c.f)) {
                AbstractC20178c.f fVar = (AbstractC20178c.f) abstractC20178c;
                m67610c0(bVarM64623a.value);
                if (this.f62571y != null) {
                    AbstractC15131a.m52853b("VerificationSession", "End waiting callui time");
                    this.f62564r.mo50991a(this.f62571y);
                }
                if (this.f62572z != null) {
                    AbstractC15131a.m52853b("VerificationSession", "End waiting callin time");
                    this.f62564r.mo50991a(this.f62572z);
                }
                m67629v0();
                m67625r0();
                m67628u0(fVar);
                m67565C0(fVar.m64638b());
            }
        } else {
            AbstractC20178c abstractC20178c6 = this.f62553g.f62474d;
            if (abstractC20178c6 != null) {
                m67618k0(abstractC20178c6.m64623a(), new Function0() { // from class: ru.mail.libverify.api.j1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return this.f62506a.m67590R0();
                    }
                });
            }
        }
        m67589R();
        m67587Q();
    }

    /* renamed from: c0 */
    public final void m67610c0(String str) {
        if (this.f62568v != null) {
            if (str != null) {
                AbstractC15131a.m52855d("VerificationSession", "End waiting route time because route %s income", str);
            } else {
                AbstractC15131a.m52853b("VerificationSession", "End waiting route time");
            }
            this.f62564r.mo50991a(this.f62568v);
        }
        this.f62553g.waitForRoutesTimestamp = null;
    }

    /* renamed from: d0 */
    public final void m67611d0(String str, String str2, String str3) {
        InterfaceC20816a interfaceC20816aMo67725c = ((C21094q.h) this.f62552f).mo67725c();
        Locale locale = Locale.US;
        interfaceC20816aMo67725c.mo50320d(str + "_" + this.f62553g.verificationService + "_" + str3, str2);
    }

    /* renamed from: e0 */
    public final void m67612e0(String str, String str2, VerificationApi.VerificationSource verificationSource) throws NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            AbstractC15131a.m52853b("VerificationSession", "empty sms code received");
            if (TextUtils.isEmpty(str2) || this.f62553g.rawSmsTexts.contains(str2)) {
                return;
            }
            C21056d0 c21056d0 = this.f62553g;
            c21056d0.smsCodeSource = verificationSource;
            c21056d0.rawSmsTexts.add(str2);
            AbstractC15131a.m52855d("VerificationSession", "save raw sms text %s for further processing", Arrays.toString(this.f62553g.rawSmsTexts.toArray()));
            m67589R();
            return;
        }
        if (TextUtils.equals(this.f62553g.smsCode, str)) {
            AbstractC15131a.m52855d("VerificationSession", "provided sms code: %s is equal to the last stored one", str);
            return;
        }
        if (this.f62553g.m67468g()) {
            AbstractC15131a.m52857f("VerificationSession", "failed to modify session state after completion");
            return;
        }
        AbstractC15131a.m52863l("VerificationSession", "received code: %s", str);
        C21056d0 c21056d02 = this.f62553g;
        c21056d02.reason = VerificationApi.FailReason.OK;
        c21056d02.smsCode = str;
        c21056d02.smsCodeSource = verificationSource;
        c21056d02.rawSmsTexts.clear();
        m67589R();
        if (this.f62559m != null) {
            AbstractC15131a.m52861j("VerificationSession", "cancel main request");
            this.f62559m.cancel(true);
            this.f62559m = null;
        }
        m67587Q();
    }

    /* renamed from: f0 */
    public final void m67613f0(AbstractC20178c abstractC20178c) {
        this.f62553g.f62474d = abstractC20178c;
        AbstractC15131a.m52855d("VerificationSession", "unconfirmedRouteInfo info updated %s", abstractC20178c);
        if (abstractC20178c instanceof AbstractC20178c.a) {
            this.f62553g.callInNumbers.add(m67623p0(((AbstractC20178c.a) abstractC20178c).m64625c()));
        }
        if ((abstractC20178c instanceof AbstractC20178c.b) && (this.f62553g.f62475e instanceof AbstractC20178c.b)) {
            m67628u0(abstractC20178c);
        }
    }

    /* renamed from: g0 */
    public final void m67614g0(VerificationApi.InterfaceC21032d interfaceC21032d) {
        AbstractC15131a.m52863l("VerificationSession", "session %s ivr call requested", this.f62553g.f62476id);
        C21056d0 c21056d0 = this.f62553g;
        if (c21056d0.state != VerificationApi.VerificationState.WAITING_FOR_SMS_CODE) {
            AbstractC15131a.m52859h("VerificationSession", "session %s wrong state for ivr call detected", c21056d0.f62476id);
            if (interfaceC21032d != null) {
                interfaceC21032d.m67409a(AbstractC21114z.m67754a());
                return;
            }
            return;
        }
        if (!((C21094q.h) this.f62552f).mo67727e().getNetwork().mo52150c()) {
            AbstractC15131a.m52853b("VerificationSession", "ivr request start disallowed");
            if (interfaceC21032d != null) {
                interfaceC21032d.m67409a(AbstractC21114z.m67757d());
                return;
            }
            return;
        }
        if (this.f62560n != null) {
            AbstractC15131a.m52861j("VerificationSession", "cancel ivr request");
            this.f62560n.cancel(true);
            this.f62560n = null;
        }
        AbstractC15131a.m52853b("VerificationSession", "start ivr request");
        C21149q c21149qM67601X = m67601X(new C21149q.b[]{C21149q.b.IVR}, false, false);
        this.f62560n = c21149qM67601X.mo747f(((C21094q.h) this.f62552f).mo67726d(), ((C21094q.h) this.f62552f).mo67723a(), new C21091p(this, c21149qM67601X, interfaceC21032d));
    }

    /* renamed from: h0 */
    public final void m67615h0(VerificationApi.C21045q c21045q) {
        if (c21045q == null) {
            return;
        }
        this.f62550d.mo53461a(AbstractC21235e.m68296b(EnumC21234a.VERIFICATION_SESSION_STATE_CHANGED, this.f62553g.f62476id, c21045q));
        if (this.f62553g.state != c21045q.m67427l()) {
            this.f62553g.m67464c(c21045q.m67427l(), c21045q.m67424i(), this.f62551e.mo72843b());
            if (!this.f62553g.m67466e()) {
                AbstractC15131a.m52863l("VerificationSession", "Mark session = %s data as failed and run control loop", this.f62553g.f62476id);
                C21056d0 c21056d0 = this.f62553g;
                c21056d0.state = VerificationApi.VerificationState.FAILED;
                c21056d0.reason = AbstractC21114z.m67756c();
            }
            if (!this.f62553g.m67467f(this.f62551e.mo72843b())) {
                AbstractC15131a.m52863l("VerificationSession", "Stop control loop for session = %s", this.f62553g.f62476id);
                C21056d0 c21056d02 = this.f62553g;
                c21056d02.state = VerificationApi.VerificationState.FAILED;
                c21056d02.reason = AbstractC21114z.m67756c();
            }
            long jM67472k = this.f62553g.m67472k();
            AbstractC15131a.m52863l("VerificationSession", "Schedule control loop for session = %s delay %d", this.f62553g.f62476id, Long.valueOf(jM67472k));
            ((C21094q.h) this.f62552f).mo67723a().postDelayed(this.f62561o, jM67472k);
        }
    }

    /* renamed from: i0 */
    public final void m67616i0(C21127a.c cVar) {
        if (this.f62567u) {
            return;
        }
        this.f62567u = true;
        m67612e0(cVar.m67916a(), null, cVar.m67917b() == null ? VerificationApi.VerificationSource.MOBILEID_OK : cVar.m67917b());
    }

    /* renamed from: j0 */
    public final void m67617j0(C21127a.e eVar, Boolean bool) {
        if (this.f62566t) {
            return;
        }
        this.f62566t = true;
        if (!bool.booleanValue()) {
            this.f62553g.f62475e = new AbstractC20178c.e(eVar.m67926e(), eVar.m67925d(), eVar.m67922a());
            m67589R();
            m67633z0(Integer.valueOf(eVar.m67922a()));
        }
        C21176b c21176b = this.f62565s;
        if (c21176b != null) {
            c21176b.m68128e(eVar.m67926e(), this);
        }
        C14855c.d dVarM52114n = AbstractC18921a.m60818a().m52114n();
        InterfaceC21267y interfaceC21267yMo67727e = ((C21094q.h) this.f62552f).mo67727e();
        Network network = (Network) AbstractC0224h.m721a().get();
        AbstractC15131a.m52855d("ConnectivityHelper", "Result of cellular request: %s", network != null ? network.toString() : null);
        C3387h c3387h = new C3387h(interfaceC21267yMo67727e.getContext(), interfaceC21267yMo67727e.getNetwork(), dVarM52114n, eVar.m67926e(), network);
        if (network != null) {
            c3387h.mo747f(((C21094q.h) this.f62552f).mo67726d(), ((C21094q.h) this.f62552f).mo67723a(), new C21093p1(this, eVar));
        } else {
            this.f62553g.mobileIdRoutes.add(new C19459b(eVar.m67926e(), -3));
            this.f62550d.mo53461a(AbstractC21235e.m68296b(EnumC21234a.VERIFICATION_SESSION_MOBILEID_RESULTS_RECEIVED, this.f62553g.f62476id, -3));
        }
    }

    /* renamed from: k0 */
    public final void m67618k0(C21149q.b bVar, Function0 function0) {
        C21149q.b[] bVarArrM68020q;
        C21151o c21151oM67471j = m67567E0().m67471j();
        if (((c21151oM67471j == null || (bVarArrM68020q = c21151oM67471j.m68020q()) == null) ? null : (C21149q.b) ArraysKt.last(bVarArrM68020q)) == bVar) {
            m67615h0(new VerificationApi.C21045q(VerificationApi.VerificationState.FAILED, VerificationApi.FailReason.NO_MORE_ROUTES, this.f62553g.m67474m()));
        } else {
            function0.invoke();
        }
    }

    /* renamed from: l0 */
    public final void m67619l0(C21149q c21149q, Future future) {
        if (future.isCancelled()) {
            return;
        }
        this.f62559m = null;
        m67615h0(m67599W(c21149q, new C21107v0(this, future, this.f62554h)));
    }

    /* renamed from: m0 */
    public final void m67620m0(C21151o c21151o) {
        AbstractC15131a.m52863l("VerificationSession", "session %s verify delayed response: %s", this.f62553g.f62476id, c21151o);
        if (this.f62553g.m67468g()) {
            AbstractC15131a.m52857f("VerificationSession", "failed to modify session state after completion");
        } else if (TextUtils.equals(c21151o.m68029z(), this.f62553g.f62476id) || TextUtils.equals(c21151o.m68024u(), AbstractC21229m.m68292v(this.f62553g.f62476id))) {
            m67615h0(m67624q0(c21151o));
        } else {
            AbstractC15131a.m52859h("VerificationSession", "session %s didn't matched delayed verify response", this.f62553g.f62476id);
        }
    }

    /* renamed from: n0 */
    public final boolean m67621n0(Integer num) {
        String str = this.f62572z;
        if (str != null && !this.f62564r.mo50993b(str)) {
            return false;
        }
        if (this.f62572z != null) {
            AbstractC15131a.m52853b("VerificationSession", "End waiting callin time");
            this.f62564r.mo50991a(this.f62572z);
        }
        this.f62572z = this.f62564r.mo50990a(((C21094q.h) this.f62552f).mo67723a(), num.intValue(), new Runnable() { // from class: ru.mail.libverify.api.x0
            @Override // java.lang.Runnable
            public final void run() {
                this.f62750a.m67594T0();
            }
        });
        return true;
    }

    /* renamed from: o0 */
    public final boolean m67622o0(String str, boolean z11) throws NumberFormatException {
        AbstractC15131a.m52863l("VerificationSession", "try to verify phone %s", str);
        if (AbstractC21106v.m67745b(str, m67632y0())) {
            m67612e0(str, str, VerificationApi.VerificationSource.CALL);
            return true;
        }
        AbstractC18921a.m60818a().m52114n().getClass();
        String strM67746c = AbstractC21106v.m67746c(str, m67564B0());
        boolean zIsEmpty = TextUtils.isEmpty(strM67746c);
        boolean z12 = !zIsEmpty;
        if (zIsEmpty && !z11) {
            return z12;
        }
        m67612e0(strM67746c, str, VerificationApi.VerificationSource.CALL);
        return z12;
    }

    /* renamed from: p0 */
    public final String m67623p0(String str) throws NumberFormatException {
        PhoneNumberUtil phoneNumberUtil = ((C21094q.h) this.f62552f).mo67727e().getPhoneNumberUtil();
        try {
            Phonenumber$PhoneNumber phonenumber$PhoneNumberM55748U = phoneNumberUtil.m55748U(str, Locale.getDefault().getCountry());
            return phonenumber$PhoneNumberM55748U.getCountryCode() + phoneNumberUtil.m55765t(phonenumber$PhoneNumberM55748U);
        } catch (NumberParseException e11) {
            AbstractC15131a.m52854c("VerificationSession", "Failed to parse number", e11);
            return str;
        }
    }

    /* renamed from: q0 */
    public final VerificationApi.C21045q m67624q0(C21151o c21151o) throws NumberFormatException {
        boolean z11;
        boolean z12 = false;
        AbstractC15131a.m52863l("VerificationSession", "session with id = %s received VerifyApiResponse response = %s", this.f62553g.f62476id, c21151o.toString());
        this.f62550d.mo53461a(AbstractC21235e.m68295a(EnumC21234a.VERIFICATION_SESSION_FETCHER_INFO_RECEIVED, c21151o.m68023t()));
        this.f62553g.m67465d(c21151o);
        if (c21151o.mo49643j() == Status.VERIFIED) {
            C21056d0 c21056d0 = this.f62553g;
            if (c21056d0.smsCodeSource == VerificationApi.VerificationSource.UNKNOWN) {
                c21056d0.smsCodeSource = VerificationApi.VerificationSource.ALREADY_VERIFIED;
            }
        }
        if (this.f62553g.m67471j().m68018o() != null) {
            C21056d0 c21056d02 = this.f62553g;
            c21056d02.callFragmentTemplate = c21056d02.m67471j().m68018o();
        }
        String strM68277g = AbstractC21229m.m68277g(((C21094q.h) this.f62552f).mo67727e().getCurrentLocale());
        if (c21151o.m68019p() == null || c21151o.m68019p().length == 0) {
            z11 = false;
        } else {
            try {
                m67611d0("verification_session_last_saved_call_template", AbstractC22499a.m71810q(c21151o.m68019p()), strM68277g);
            } catch (JsonParseException e11) {
                AbstractC21222f.m68250c("VerificationSession", "failed to save call templates", e11);
            }
            z11 = true;
        }
        if (!TextUtils.isEmpty(c21151o.m68008A())) {
            m67611d0("verification_session_last_saved_sms_template", c21151o.m68008A(), strM68277g);
            z11 = true;
        }
        if (c21151o.m68022s() != null) {
            m67611d0("verification_session_last_saved_code_type", c21151o.m68022s().toString(), strM68277g);
            z11 = true;
        }
        if (c21151o.m68021r() != 0) {
            m67611d0("verification_session_last_saved_code_length", Integer.toString(c21151o.m68021r()), strM68277g);
            z11 = true;
        }
        if (z11) {
            ((C21094q.h) this.f62552f).mo67725c().commit();
        }
        m67589R();
        C14046k c14046kM68028y = c21151o.m68028y();
        if (c14046kM68028y != null) {
            try {
                this.f62550d.mo53461a(AbstractC21235e.m68295a(EnumC21234a.SAFETY_NET_RESPONE_RECEIVED, ((C21094q.h) this.f62552f).mo67727e().decryptServerMessage(c14046kM68028y.m49670b(), c14046kM68028y.m49669a())));
            } catch (DecryptionError e12) {
                AbstractC15131a.m52858g("VerificationSession", "decrypt SafetyNet error", e12);
            }
        }
        int i11 = a.f62574b[c21151o.mo49643j().ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                return TextUtils.isEmpty(c21151o.m68010C()) ? m67569G0() : m67597V(VerificationApi.VerificationState.WAITING_FOR_SMS_CODE, this.f62553g.smsCodeSource, VerificationApi.FailReason.OK, c21151o);
            }
            this.f62550d.mo53461a(AbstractC21235e.m68295a(EnumC21234a.VERIFY_API_HANDLE_REQUEST_FAILURE, c21151o));
            return m67595U(c21151o);
        }
        Integer numM68013F = c21151o.m68013F();
        if (numM68013F != null && numM68013F.intValue() > 0) {
            z12 = true;
        }
        if (z12) {
            m67605Z(numM68013F.intValue());
            return m67597V(VerificationApi.VerificationState.VERIFYING_PHONE_NUMBER, VerificationApi.VerificationSource.UNKNOWN, VerificationApi.FailReason.OK, c21151o);
        }
        this.f62563q.m774b(new C21072i1());
        return m67597V(VerificationApi.VerificationState.WAITING_FOR_SMS_CODE, VerificationApi.VerificationSource.UNKNOWN, VerificationApi.FailReason.OK, c21151o);
    }

    /* renamed from: r0 */
    public final void m67625r0() {
        if (this.f62546A != null) {
            AbstractC15131a.m52853b("VerificationSession", "End waiting messenger time");
            this.f62564r.mo50991a(this.f62546A);
        }
    }

    /* renamed from: s0 */
    public final void m67626s0(Integer num) {
        if (this.f62571y != null) {
            AbstractC15131a.m52853b("VerificationSession", "End waiting callui time");
            this.f62564r.mo50991a(this.f62571y);
        }
        this.f62571y = this.f62564r.mo50990a(((C21094q.h) this.f62552f).mo67723a(), num.intValue(), new Runnable() { // from class: ru.mail.libverify.api.z0
            @Override // java.lang.Runnable
            public final void run() {
                this.f62756a.m67600W0();
            }
        });
    }

    /* renamed from: t0 */
    public final void m67627t0(String str, boolean z11) {
        if (TextUtils.isEmpty(str)) {
            AbstractC15131a.m52857f("VerificationSession", "verifySmsText smsText can't be empty");
        } else {
            AbstractC18921a.m60818a().m52114n().getClass();
            m67612e0(AbstractC21106v.m67746c(str, m67580M0()), str, z11 ? VerificationApi.VerificationSource.APPLICATION_LOCAL : VerificationApi.VerificationSource.SMS);
        }
    }

    /* renamed from: u0 */
    public final void m67628u0(AbstractC20178c abstractC20178c) {
        C21056d0 c21056d0 = this.f62553g;
        c21056d0.f62475e = abstractC20178c;
        c21056d0.f62474d = null;
        if (abstractC20178c != null) {
            c21056d0.waitForRoutesTimestamp = null;
            if (c21056d0.state != VerificationApi.VerificationState.VERIFYING_PHONE_NUMBER || c21056d0.m67471j() == null) {
                return;
            }
            m67615h0(m67597V(VerificationApi.VerificationState.WAITING_FOR_SMS_CODE, VerificationApi.VerificationSource.UNKNOWN, VerificationApi.FailReason.OK, this.f62553g.m67471j()));
        }
    }

    /* renamed from: v0 */
    public final void m67629v0() {
        if (this.f62569w != null) {
            AbstractC15131a.m52853b("VerificationSession", "End waiting mobile_id time");
            this.f62564r.mo50991a(this.f62569w);
        }
    }

    /* renamed from: w0 */
    public final void m67630w0(Integer num) {
        m67625r0();
        this.f62546A = this.f62564r.mo50990a(((C21094q.h) this.f62552f).mo67723a(), num.intValue(), new Runnable() { // from class: ru.mail.libverify.api.y0
            @Override // java.lang.Runnable
            public final void run() {
                this.f62751a.m67604Y0();
            }
        });
    }

    /* renamed from: x0 */
    public final /* synthetic */ boolean m67631x0(String str) {
        return m67622o0(str, true);
    }

    /* renamed from: y0 */
    public final AbstractC21106v.a m67632y0() {
        AbstractC21106v.a aVar = new AbstractC21106v.a();
        AbstractC20178c abstractC20178c = this.f62553g.f62475e;
        if ((abstractC20178c instanceof AbstractC20178c.b) && !TextUtils.isEmpty(((AbstractC20178c.b) abstractC20178c).m64632e())) {
            aVar.f62700a = new String[]{((AbstractC20178c.b) this.f62553g.f62475e).m64632e()};
            return aVar;
        }
        String[] strArr = this.f62553g.callFragmentTemplate;
        if (strArr != null && strArr.length != 0) {
            aVar.f62700a = strArr;
        }
        return aVar;
    }

    /* renamed from: z0 */
    public final void m67633z0(Integer num) {
        m67629v0();
        this.f62569w = this.f62564r.mo50990a(((C21094q.h) this.f62552f).mo67723a(), num.intValue(), new Runnable() { // from class: ru.mail.libverify.api.k1
            @Override // java.lang.Runnable
            public final void run() {
                this.f62509a.m67608a1();
            }
        });
    }

    public C21090o1(InterfaceC21170q interfaceC21170q, InterfaceC21160g interfaceC21160g, InterfaceC20476a interfaceC20476a, InterfaceC22983a interfaceC22983a, InterfaceC21117b interfaceC21117b, String str, InterfaceC14489a interfaceC14489a, C21176b c21176b) {
        this.f62547a = interfaceC21170q;
        this.f62548b = interfaceC21160g;
        this.f62549c = interfaceC20476a;
        this.f62552f = interfaceC21117b;
        this.f62551e = interfaceC22983a;
        C21094q.h hVar = (C21094q.h) interfaceC21117b;
        this.f62550d = hVar.mo67724b();
        C21056d0 c21056d0 = (C21056d0) AbstractC22499a.m71794a(str, C21056d0.class);
        this.f62553g = c21056d0;
        if (c21056d0 != null) {
            this.f62554h = new C21242a0(hVar);
            this.f62564r = interfaceC14489a;
            this.f62565s = c21176b;
            return;
        }
        throw new IllegalStateException("data field must be initialized");
    }
}
