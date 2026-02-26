package ru.mail.libverify.api;

import android.text.TextUtils;
import java.util.List;
import java.util.Map;
import java.util.Set;
import pf0.AbstractC20178c;
import ru.mail.libverify.api.common.DetailStatus;
import ru.mail.libverify.p576k.C21149q;
import ru.mail.libverify.p577l.C21151o;
import ru.mail.verify.core.utils.Gsonable;

/* loaded from: classes6.dex */
public interface VerificationApi {

    public enum AccountCheckResult {
        OK,
        NO_SMS_PERMISSION,
        NO_SMS_FOUND,
        NO_SMS_FOUND_HAS_SOURCE_MATCH,
        NO_SMS_FOUND_HAS_CODE,
        NO_SMS_INFO,
        EMPTY_ACCOUNT_DATA,
        GENERAL_ERROR
    }

    public enum CancelReason {
        TOKEN_SWAP_GENERAL_ERROR,
        TOKEN_SWAP_NETWORK_ERROR,
        CANCELLED_BY_USER,
        PHONE_EDIT_BY_USER,
        GENERAL_ERROR,
        OK
    }

    public enum FailReason {
        OK,
        GENERAL_ERROR,
        UNSUPPORTED_NUMBER,
        INCORRECT_PHONE_NUMBER,
        INCORRECT_SMS_CODE,
        RATELIMIT,
        NETWORK_ERROR,
        NO_NETWORK,
        NO_MORE_ROUTES;

        private String description;

        /* renamed from: a */
        public final FailReason m67402a(String str) {
            this.description = str;
            return this;
        }

        public String getDescription() {
            return this.description;
        }
    }

    public interface PhoneCheckResult {

        public enum State {
            VALID,
            INVALID,
            UNKNOWN
        }

        /* renamed from: ru.mail.libverify.api.VerificationApi$PhoneCheckResult$a */
        public interface InterfaceC21028a {
            /* renamed from: a */
            boolean mo67406a();

            /* renamed from: b */
            boolean mo67407b();
        }

        /* renamed from: a */
        boolean mo67403a();

        /* renamed from: b */
        InterfaceC21028a mo67404b();

        /* renamed from: c */
        FailReason mo67405c();

        State getState();

        boolean isValid();
    }

    public enum RateLimitType {
        UNKNOWN,
        VERIFY,
        ATTEMPT
    }

    public enum VerificationSource implements Gsonable {
        UNKNOWN,
        SMS,
        CALL,
        SMS_RETRIEVER,
        USER_INPUT,
        ALREADY_VERIFIED,
        APPLICATION_LOCAL,
        APPLICATION_EXTERNAL,
        MOBILEID_OK,
        CALLIN
    }

    public enum VerificationState {
        INITIAL,
        VERIFYING_PHONE_NUMBER,
        WAITING_FOR_SMS_CODE,
        VERIFYING_SMS_CODE,
        SUCCEEDED,
        FAILED,
        SUSPENDED,
        FINAL
    }

    /* renamed from: ru.mail.libverify.api.VerificationApi$a */
    public interface InterfaceC21029a {
    }

    /* renamed from: ru.mail.libverify.api.VerificationApi$b */
    public static class C21030b {

        /* renamed from: a */
        public final String f62380a;

        /* renamed from: b */
        public final int f62381b;

        /* renamed from: c */
        public final int f62382c;

        /* renamed from: d */
        public final boolean f62383d;

        /* renamed from: e */
        public final boolean f62384e;

        public C21030b(String str, int i11, int i12, boolean z11, boolean z12) {
            this.f62380a = str;
            this.f62381b = i11;
            this.f62382c = i12;
            this.f62383d = z11;
            this.f62384e = z12;
        }

        /* renamed from: a */
        public String m67408a() {
            return this.f62380a;
        }
    }

    /* renamed from: ru.mail.libverify.api.VerificationApi$c */
    public static class C21031c {

        /* renamed from: a */
        public final String f62385a;

        /* renamed from: b */
        public final String f62386b;

        /* renamed from: c */
        public final String f62387c;

        /* renamed from: d */
        public final int f62388d;

        /* renamed from: e */
        public final int f62389e;

        public C21031c(String str, String str2, String str3, int i11, int i12) {
            this.f62385a = str3;
            this.f62386b = str;
            this.f62387c = str2;
            this.f62388d = i11;
            this.f62389e = i12;
        }
    }

    /* renamed from: ru.mail.libverify.api.VerificationApi$d */
    public interface InterfaceC21032d {
        /* renamed from: a */
        void m67409a(FailReason failReason);
    }

    /* renamed from: ru.mail.libverify.api.VerificationApi$e */
    public static class C21033e {

        /* renamed from: a */
        public final String f62390a;

        /* renamed from: b */
        public final String f62391b;

        /* renamed from: c */
        public final String f62392c;

        /* renamed from: d */
        public final int f62393d;

        public C21033e(String str, String str2, String str3, int i11) {
            this.f62390a = str;
            this.f62391b = str2;
            this.f62392c = str3;
            this.f62393d = i11;
        }
    }

    /* renamed from: ru.mail.libverify.api.VerificationApi$f */
    public static class C21034f {

        /* renamed from: a */
        public final int f62394a;

        public C21034f(int i11) {
            this.f62394a = i11;
        }
    }

    /* renamed from: ru.mail.libverify.api.VerificationApi$g */
    public static class C21035g {

        /* renamed from: a */
        public final String f62395a;

        /* renamed from: b */
        public final String f62396b;

        public C21035g(String str, String str2) {
            this.f62395a = str;
            this.f62396b = str2;
        }
    }

    /* renamed from: ru.mail.libverify.api.VerificationApi$h */
    public interface InterfaceC21036h {
        /* renamed from: a */
        void mo67410a(List list);
    }

    /* renamed from: ru.mail.libverify.api.VerificationApi$i */
    public interface InterfaceC21037i {
        /* renamed from: a */
        void m67411a(String str, PhoneCheckResult phoneCheckResult);
    }

    /* renamed from: ru.mail.libverify.api.VerificationApi$j */
    public interface InterfaceC21038j {
        /* renamed from: a */
        void mo16010a(String str);
    }

    /* renamed from: ru.mail.libverify.api.VerificationApi$k */
    public interface InterfaceC21039k {
        /* renamed from: a */
        void mo67412a(InterfaceC21040l interfaceC21040l);
    }

    /* renamed from: ru.mail.libverify.api.VerificationApi$l */
    public interface InterfaceC21040l extends Comparable {
        /* renamed from: f */
        boolean mo15971f();

        /* renamed from: g */
        String mo15972g();

        String getFrom();

        long getId();

        /* renamed from: h */
        long mo15973h();
    }

    /* renamed from: ru.mail.libverify.api.VerificationApi$m */
    public interface InterfaceC21041m {
        /* renamed from: a */
        void mo67413a(List list);

        void onError();
    }

    /* renamed from: ru.mail.libverify.api.VerificationApi$n */
    public interface InterfaceC21042n {
        String getFrom();

        long getId();

        String getText();

        long getTimestamp();
    }

    /* renamed from: ru.mail.libverify.api.VerificationApi$o */
    public interface InterfaceC21043o {
        /* renamed from: a */
        void mo67414a(List list);

        void onError();
    }

    /* renamed from: ru.mail.libverify.api.VerificationApi$p */
    public interface InterfaceC21044p {
        /* renamed from: a */
        void mo67415a(String str, C21045q c21045q);
    }

    /* renamed from: a */
    void mo67382a(String str, Long l11, Long l12, Integer num, InterfaceC21043o interfaceC21043o);

    /* renamed from: b */
    void mo67383b(String str, Long l11);

    /* renamed from: c */
    void mo67384c(InterfaceC21039k interfaceC21039k);

    /* renamed from: d */
    void mo67385d(String str);

    /* renamed from: e */
    void mo67386e(String str, CancelReason cancelReason);

    /* renamed from: f */
    void mo67387f(String str);

    /* renamed from: g */
    void mo67388g(String str, Long l11, long j11);

    /* renamed from: h */
    void mo67389h(String str);

    /* renamed from: i */
    void mo67390i();

    /* renamed from: j */
    void mo67391j(InterfaceC21044p interfaceC21044p);

    /* renamed from: k */
    void mo67392k(InterfaceC21041m interfaceC21041m);

    /* renamed from: l */
    void mo67393l(String str, InterfaceC21044p interfaceC21044p);

    /* renamed from: m */
    void mo67394m(String[] strArr);

    /* renamed from: n */
    String mo67395n(String str, String str2, String str3, Map map, String str4, C21067h c21067h);

    /* renamed from: o */
    void mo67396o(InterfaceC21039k interfaceC21039k);

    /* renamed from: p */
    void mo67397p(InterfaceC21038j interfaceC21038j);

    /* renamed from: q */
    String mo67398q(String str, String str2, String str3, Map map, VerifyRoute verifyRoute, C21067h c21067h);

    /* renamed from: r */
    void mo67399r(String str, String str2);

    /* renamed from: s */
    void mo67400s();

    /* renamed from: t */
    void mo67401t(InterfaceC21038j interfaceC21038j);

    /* renamed from: ru.mail.libverify.api.VerificationApi$q */
    public static class C21045q {

        /* renamed from: a */
        public VerificationState f62397a;

        /* renamed from: b */
        public boolean f62398b;

        /* renamed from: c */
        public VerificationSource f62399c;

        /* renamed from: d */
        public FailReason f62400d;

        /* renamed from: e */
        public boolean f62401e;

        /* renamed from: f */
        public String f62402f;

        /* renamed from: g */
        public String f62403g;

        /* renamed from: h */
        public String f62404h;

        /* renamed from: i */
        public DetailStatus f62405i;

        /* renamed from: j */
        public int f62406j;

        /* renamed from: k */
        public b f62407k;

        /* renamed from: l */
        public a f62408l;

        /* renamed from: m */
        public Map f62409m;

        /* renamed from: n */
        public RateLimitType f62410n;

        /* renamed from: o */
        public final C21031c f62411o;

        /* renamed from: p */
        public final C21030b f62412p;

        /* renamed from: q */
        public final C21033e f62413q;

        /* renamed from: r */
        public final C21034f f62414r;

        /* renamed from: s */
        public C21149q.b[] f62415s;

        /* renamed from: t */
        public final boolean f62416t;

        /* renamed from: ru.mail.libverify.api.VerificationApi$q$a */
        public class a {

            /* renamed from: a */
            public final Set f62417a;

            /* renamed from: b */
            public final int f62418b;

            /* renamed from: c */
            public final boolean f62419c;

            public a(Set set, int i11, boolean z11) {
                this.f62417a = set;
                this.f62418b = i11;
                this.f62419c = z11;
            }

            public String toString() {
                return "IvrInfo{supportedIvrLanguages=" + this.f62417a + ", ivrTimeoutSec=" + this.f62418b + ", defaultIvrTimeoutApplied=" + this.f62419c + '}';
            }
        }

        /* renamed from: ru.mail.libverify.api.VerificationApi$q$b */
        public class b {

            /* renamed from: a */
            public final int f62420a;

            /* renamed from: b */
            public final boolean f62421b;

            /* renamed from: c */
            public final String f62422c;

            public b(int i11, boolean z11, String str) {
                this.f62420a = i11;
                this.f62421b = z11;
                this.f62422c = str;
            }

            public String toString() {
                return "SmsCodeInfo{smsCodeLength=" + this.f62420a + ", isNumericSmsCode=" + this.f62421b + '}';
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x00cf  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public C21045q(ru.mail.libverify.api.VerificationApi.VerificationState r4, ru.mail.libverify.api.VerificationApi.VerificationSource r5, ru.mail.libverify.api.VerificationApi.FailReason r6, boolean r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, int r11, int r12, boolean r13, java.lang.String r14, java.util.Set r15, int r16, java.util.Map r17, boolean r18, ru.mail.libverify.api.common.DetailStatus r19, ru.mail.libverify.p576k.C21149q.b[] r20, boolean r21, pf0.AbstractC20178c r22) {
            /*
                r3 = this;
                r0 = r20
                r1 = r22
                r3.<init>()
                ru.mail.libverify.api.VerificationApi$VerificationState r2 = ru.mail.libverify.api.VerificationApi.VerificationState.INITIAL
                r3.f62397a = r2
                ru.mail.libverify.api.VerificationApi$VerificationSource r2 = ru.mail.libverify.api.VerificationApi.VerificationSource.UNKNOWN
                r3.f62402f = r8
                r3.f62399c = r5
                r3.f62400d = r6
                r3.f62404h = r10
                r3.f62401e = r7
                r3.f62406j = r11
                r3.f62397a = r4
                r4 = r21
                r3.f62398b = r4
                ru.mail.libverify.api.VerificationApi$q$b r4 = new ru.mail.libverify.api.VerificationApi$q$b
                r4.<init>(r12, r13, r14)
                r3.f62407k = r4
                ru.mail.libverify.api.VerificationApi$q$a r4 = new ru.mail.libverify.api.VerificationApi$q$a
                r7 = r16
                r8 = r18
                r4.<init>(r15, r7, r8)
                r3.f62408l = r4
                r4 = r17
                r3.f62409m = r4
                r3.f62403g = r9
                r4 = r19
                r3.f62405i = r4
                boolean r4 = r1 instanceof pf0.AbstractC20178c.b
                r2 = 0
                if (r4 == 0) goto L60
                r4 = r1
                pf0.c$b r4 = (pf0.AbstractC20178c.b) r4
                ru.mail.libverify.api.VerificationApi$c r6 = new ru.mail.libverify.api.VerificationApi$c
                java.lang.String r7 = r4.m64629b()
                java.lang.String r8 = r4.m64630c()
                java.lang.String r9 = r4.m64632e()
                int r4 = r4.m64631d()
                r10 = r4
                r5 = r6
                r6 = r7
                r7 = r8
                r8 = r9
                r9 = r12
                r5.<init>(r6, r7, r8, r9, r10)
                r6 = r5
                goto L61
            L60:
                r6 = r2
            L61:
                r3.f62411o = r6
                boolean r4 = r1 instanceof pf0.AbstractC20178c.a
                if (r4 == 0) goto L85
                r4 = r1
                pf0.c$a r4 = (pf0.AbstractC20178c.a) r4
                ru.mail.libverify.api.VerificationApi$b r5 = new ru.mail.libverify.api.VerificationApi$b
                java.lang.String r6 = r4.m64625c()
                int r7 = r4.m64624b()
                int r8 = r4.m64626d()
                boolean r9 = r4.m64627e()
                boolean r4 = r4.m64628f()
                r10 = r4
                r5.<init>(r6, r7, r8, r9, r10)
                goto L86
            L85:
                r5 = r2
            L86:
                r3.f62412p = r5
                boolean r4 = r1 instanceof pf0.AbstractC20178c.d
                if (r4 == 0) goto La5
                r4 = r1
                pf0.c$d r4 = (pf0.AbstractC20178c.d) r4
                ru.mail.libverify.api.VerificationApi$e r5 = new ru.mail.libverify.api.VerificationApi$e
                java.lang.String r6 = r4.m64636e()
                java.lang.String r7 = r4.m64633b()
                java.lang.String r8 = r4.m64635d()
                int r4 = r4.m64634c()
                r5.<init>(r6, r7, r8, r4)
                goto La6
            La5:
                r5 = r2
            La6:
                r3.f62413q = r5
                boolean r4 = r1 instanceof pf0.AbstractC20178c.e
                if (r4 == 0) goto Lb8
                r4 = r1
                pf0.c$e r4 = (pf0.AbstractC20178c.e) r4
                ru.mail.libverify.api.VerificationApi$f r2 = new ru.mail.libverify.api.VerificationApi$f
                int r4 = r4.m64637b()
                r2.<init>(r4)
            Lb8:
                r3.f62414r = r2
                r3.f62415s = r0
                if (r1 == 0) goto Lcf
                if (r0 == 0) goto Lcf
                int r4 = r0.length
                if (r4 <= 0) goto Lcf
                ru.mail.libverify.k.q$b r4 = r1.m64623a()
                int r5 = r0.length
                r6 = 1
                int r5 = r5 - r6
                r5 = r0[r5]
                if (r4 != r5) goto Lcf
                goto Ld0
            Lcf:
                r6 = 0
            Ld0:
                r3.f62416t = r6
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.mail.libverify.api.VerificationApi.C21045q.<init>(ru.mail.libverify.api.VerificationApi$VerificationState, ru.mail.libverify.api.VerificationApi$VerificationSource, ru.mail.libverify.api.VerificationApi$FailReason, boolean, java.lang.String, java.lang.String, java.lang.String, int, int, boolean, java.lang.String, java.util.Set, int, java.util.Map, boolean, ru.mail.libverify.api.common.DetailStatus, ru.mail.libverify.k.q$b[], boolean, pf0.c):void");
        }

        /* renamed from: a */
        public boolean m67416a() {
            VerificationState verificationState = this.f62397a;
            return (verificationState == VerificationState.FINAL || verificationState == VerificationState.SUCCEEDED) && this.f62400d == FailReason.OK && !TextUtils.isEmpty(this.f62404h);
        }

        /* renamed from: b */
        public C21030b m67417b() {
            return this.f62412p;
        }

        /* renamed from: c */
        public C21031c m67418c() {
            return this.f62411o;
        }

        /* renamed from: d */
        public boolean m67419d() {
            return this.f62416t;
        }

        /* renamed from: e */
        public a m67420e() {
            return this.f62408l;
        }

        /* renamed from: f */
        public C21033e m67421f() {
            return this.f62413q;
        }

        /* renamed from: g */
        public C21034f m67422g() {
            return this.f62414r;
        }

        /* renamed from: h */
        public String m67423h() {
            return this.f62402f;
        }

        /* renamed from: i */
        public FailReason m67424i() {
            return this.f62400d;
        }

        /* renamed from: j */
        public b m67425j() {
            return this.f62407k;
        }

        /* renamed from: k */
        public VerificationSource m67426k() {
            return this.f62399c;
        }

        /* renamed from: l */
        public VerificationState m67427l() {
            return this.f62397a;
        }

        /* renamed from: m */
        public String m67428m() {
            return this.f62404h;
        }

        /* renamed from: n */
        public String m67429n() {
            return this.f62403g;
        }

        /* renamed from: o */
        public boolean m67430o() {
            return this.f62398b;
        }

        /* renamed from: p */
        public boolean m67431p() {
            return this.f62401e;
        }

        public String toString() {
            return "VerificationStateDescriptor{state='" + this.f62397a + "', source='" + this.f62399c + "', reason='" + this.f62400d + "', modifiedPhoneNumber='" + this.f62402f + "', token='" + this.f62404h + "', smsCodeInfo='" + this.f62407k + "', ivrInfo='" + this.f62408l + "', appEndpoints='" + this.f62409m + "'}";
        }

        public C21045q(VerificationState verificationState, FailReason failReason, boolean z11, C21151o c21151o, AbstractC20178c abstractC20178c) {
            int i11;
            C21031c c21031c;
            C21030b c21030b;
            this.f62397a = VerificationState.INITIAL;
            this.f62399c = VerificationSource.UNKNOWN;
            this.f62400d = FailReason.OK;
            this.f62401e = z11;
            this.f62397a = verificationState;
            if (failReason != null) {
                this.f62400d = failReason;
            }
            C21033e c21033e = null;
            if (c21151o != null) {
                int iM68021r = c21151o.m68021r();
                this.f62407k = new b(c21151o.m68021r(), c21151o.m68022s() == C21151o.a.NUMERIC, null);
                i11 = iM68021r;
            } else {
                i11 = 0;
            }
            if (abstractC20178c instanceof AbstractC20178c.b) {
                AbstractC20178c.b bVar = (AbstractC20178c.b) abstractC20178c;
                c21031c = new C21031c(bVar.m64629b(), bVar.m64630c(), bVar.m64632e(), i11, bVar.m64631d());
            } else {
                c21031c = null;
            }
            this.f62411o = c21031c;
            if (abstractC20178c instanceof AbstractC20178c.a) {
                AbstractC20178c.a aVar = (AbstractC20178c.a) abstractC20178c;
                c21030b = new C21030b(aVar.m64625c(), aVar.m64624b(), aVar.m64626d(), aVar.m64627e(), aVar.m64628f());
            } else {
                c21030b = null;
            }
            this.f62412p = c21030b;
            this.f62414r = abstractC20178c instanceof AbstractC20178c.e ? new C21034f(((AbstractC20178c.e) abstractC20178c).m64637b()) : null;
            if (abstractC20178c instanceof AbstractC20178c.d) {
                AbstractC20178c.d dVar = (AbstractC20178c.d) abstractC20178c;
                c21033e = new C21033e(dVar.m64636e(), dVar.m64633b(), dVar.m64635d(), dVar.m64634c());
            }
            this.f62413q = c21033e;
            C21149q.b[] bVarArr = this.f62415s;
            this.f62416t = abstractC20178c != null && bVarArr != null && bVarArr.length > 0 && abstractC20178c.m64623a() == bVarArr[bVarArr.length - 1];
        }

        public C21045q(VerificationState verificationState, FailReason failReason, boolean z11, RateLimitType rateLimitType) {
            this.f62397a = VerificationState.INITIAL;
            this.f62399c = VerificationSource.UNKNOWN;
            this.f62400d = FailReason.OK;
            this.f62401e = z11;
            this.f62397a = verificationState;
            if (failReason != null) {
                this.f62400d = failReason;
            }
            this.f62410n = rateLimitType;
            this.f62411o = null;
            this.f62412p = null;
            this.f62414r = null;
            this.f62413q = null;
            this.f62416t = true;
        }

        public C21045q(VerificationState verificationState, boolean z11) {
            this(verificationState, null, z11, null);
        }

        public C21045q(VerificationState verificationState, FailReason failReason, boolean z11) {
            this(verificationState, failReason, z11, null);
        }
    }
}
