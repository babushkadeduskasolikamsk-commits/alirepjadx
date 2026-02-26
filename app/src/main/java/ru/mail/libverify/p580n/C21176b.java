package ru.mail.libverify.p580n;

import com.taobao.accs.flowcontrol.FlowControl;
import dg0.C14038c;
import f90.InterfaceC14459a;
import java.io.IOException;
import java.util.List;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import ru.mail.libverify.api.C21090o1;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.p571g.C21128b;
import ru.mail.libverify.p576k.AbstractC21146a;
import ru.mail.libverify.p576k.C21148k;
import ru.mail.verify.core.utils.ClientException;
import ru.mail.verify.core.utils.ServerException;
import xf0.InterfaceC22983a;

/* renamed from: ru.mail.libverify.n.b */
/* loaded from: classes6.dex */
public final class C21176b {

    /* renamed from: a */
    public final InterfaceC22983a f62934a;

    /* renamed from: b */
    public final InterfaceC14459a f62935b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: ru.mail.libverify.n.b$a */
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a NO_CALL_PERMISSION;
        public static final a NO_MATCHED_SIM;
        public static final a NO_READY_SIM;

        static {
            a aVar = new a("NO_CALL_PERMISSION", 0);
            NO_CALL_PERMISSION = aVar;
            a aVar2 = new a("NO_READY_SIM", 1);
            NO_READY_SIM = aVar2;
            a aVar3 = new a("NO_MATCHED_SIM", 2);
            NO_MATCHED_SIM = aVar3;
            a[] aVarArr = {aVar, aVar2, aVar3};
            $VALUES = aVarArr;
            $ENTRIES = EnumEntriesKt.enumEntries(aVarArr);
        }

        private a(String str, int i11) {
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: ru.mail.libverify.n.b$b */
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b ALL;
        public static final b SMS;
        public static final b SMS_DIALOG;

        static {
            b bVar = new b(FlowControl.SERVICE_ALL, 0);
            ALL = bVar;
            b bVar2 = new b("SMS", 1);
            SMS = bVar2;
            b bVar3 = new b("SMS_DIALOG", 2);
            SMS_DIALOG = bVar3;
            b[] bVarArr = {bVar, bVar2, bVar3};
            $VALUES = bVarArr;
            $ENTRIES = EnumEntriesKt.enumEntries(bVarArr);
        }

        private b(String str, int i11) {
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    public C21176b(InterfaceC22983a interfaceC22983a, InterfaceC14459a interfaceC14459a) {
        this.f62934a = interfaceC22983a;
        this.f62935b = interfaceC14459a;
    }

    /* renamed from: A */
    public final void m68094A() {
        ((InterfaceC21178d) this.f62935b.get()).mo57887b(EnumC21175a.INSTANCE_FETCHER_STARTED, new C21183i().m68156a());
    }

    /* renamed from: B */
    public final void m68095B(String str) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.NOTIFICATION_HISTORY_OPENED;
        C21183i c21183i = new C21183i();
        if (str == null) {
            str = "List";
        }
        c21183i.m68159d("PushSender", str);
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: C */
    public final void m68096C(C21090o1 c21090o1) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.SESSION_MOBILEID_REDIRECT_ERROR;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("ServiceName", c21090o1.m67578L0());
        c21183i.m68159d("SessionId", c21090o1.m67572I0());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: D */
    public final void m68097D(C21128b c21128b) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.POPUP_EQUAL_SMS_RECEIVED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("PushSender", c21128b.m67937h());
        c21183i.m68159d("SmsTime", AbstractC21177c.m68151a(this.f62934a.mo72843b() - c21128b.m67935f()));
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: E */
    public final void m68098E() {
        ((InterfaceC21178d) this.f62935b.get()).mo57887b(EnumC21175a.INSTANCE_FETCHER_STOPPED, new C21183i().m68156a());
    }

    /* renamed from: F */
    public final void m68099F(String str) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.NOTIFICATION_HISTORY_REQUESTED;
        C21183i c21183i = new C21183i();
        if (str == null) {
            str = "List";
        }
        c21183i.m68159d("PushSender", str);
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: G */
    public final void m68100G(C21090o1 c21090o1) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.SESSION_MOBILEID_REDIRECT_LIMIT_REACHED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("ServiceName", c21090o1.m67578L0());
        c21183i.m68159d("SessionId", c21090o1.m67572I0());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: H */
    public final void m68101H(C21128b c21128b) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.POPUP_FULLSCREEN_OPENED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("PushSender", c21128b.m67937h());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: I */
    public final void m68102I() {
        ((InterfaceC21178d) this.f62935b.get()).mo57887b(EnumC21175a.INSTANCE_RESET, new C21183i().m68156a());
    }

    /* renamed from: J */
    public final void m68103J(String str) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.VERIFICATION_COMPLETED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("SessionId", str);
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: K */
    public final void m68104K(C21090o1 c21090o1) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.VERIFICATION_COMPLETED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("ServiceName", c21090o1.m67578L0());
        c21183i.m68159d("VerificationSource", c21090o1.m67582N0().m67426k().toString());
        c21183i.m68159d("VerificationResult", c21090o1.m67582N0().m67424i().toString());
        c21183i.m68159d("VerificationTime", AbstractC21177c.m68151a(this.f62934a.mo72843b() - c21090o1.m67584O0()));
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: L */
    public final void m68105L(C21128b c21128b) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.POPUP_SETTINGS_OPENED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("PushSender", c21128b.m67937h());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: M */
    public final void m68106M() {
        ((InterfaceC21178d) this.f62935b.get()).mo57887b(EnumC21175a.INSTANCE_SOFT_SIGNOUT, new C21183i().m68156a());
    }

    /* renamed from: N */
    public final void m68107N(C21090o1 c21090o1) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.VERIFICATION_COMPLETED_BACKGROUND;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("ServiceName", c21090o1.m67578L0());
        c21183i.m68159d("VerificationSource", c21090o1.m67582N0().m67426k().toString());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: O */
    public final void m68108O(C21128b c21128b) {
        C21128b.a aVarM67936g = c21128b.m67936g();
        if (aVarM67936g == null) {
            return;
        }
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.PUSH_RECEIVED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("PushSender", c21128b.m67937h());
        c21183i.m68159d("PushType", aVarM67936g.m67957r().toString());
        c21183i.m68159d("PushDelivery", c21128b.m67930a().toString());
        c21183i.m68157b("PushWithConfirm", Boolean.valueOf(aVarM67936g.m67960u()));
        Set setM67946g = aVarM67936g.m67946g();
        if (setM67946g != null) {
            c21183i.m68159d("PushFlags", setM67946g.toString());
        }
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: P */
    public final void m68109P() {
        ((InterfaceC21178d) this.f62935b.get()).mo57887b(EnumC21175a.PHONECHECKER_NEW_CHECK_STARTED, new C21183i().m68156a());
    }

    /* renamed from: Q */
    public final void m68110Q(C21090o1 c21090o1) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.VERIFICATION_IVR_REQUESTED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("ServiceName", c21090o1.m67578L0());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: R */
    public final void m68111R(C21128b c21128b) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.PUSH_SERVER_COMPLETED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("PushSender", c21128b.m67937h());
        c21183i.m68159d("PushDelivery", c21128b.m67930a().toString());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: S */
    public final void m68112S() {
        ((InterfaceC21178d) this.f62935b.get()).mo57887b(EnumC21175a.PUSHTOKEN_FAILED_TO_OBTAIN, new C21183i().m68156a());
    }

    /* renamed from: T */
    public final void m68113T(C21090o1 c21090o1) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.VERIFICATION_NEWSMSCODE_REQUESTED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("ServiceName", c21090o1.m67578L0());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: U */
    public final void m68114U(C21128b c21128b) {
        C21128b.a aVarM67936g = c21128b.m67936g();
        if (aVarM67936g == null) {
            return;
        }
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.SETTINGS_REPORT_REUSE_CLICKED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("PushSender", c21128b.m67937h());
        c21183i.m68159d("PushFlags", aVarM67936g.m67946g().toString());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: V */
    public final void m68115V() {
        ((InterfaceC21178d) this.f62935b.get()).mo57887b(EnumC21175a.PUSHTOKEN_RECEIVED_FIRST, new C21183i().m68156a());
    }

    /* renamed from: W */
    public final void m68116W(C21090o1 c21090o1) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.VERIFICATION_PHONE_VALIDATED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("ServiceName", c21090o1.m67578L0());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: X */
    public final void m68117X(C21128b c21128b) {
        C21128b.a aVarM67936g = c21128b.m67936g();
        if (aVarM67936g == null) {
            return;
        }
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.SETTINGS_TEMPORARY_BLOCK_CLICKED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("PushSender", c21128b.m67937h());
        c21183i.m68159d("PushFlags", aVarM67936g.m67946g().toString());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: Y */
    public final void m68118Y() {
        ((InterfaceC21178d) this.f62935b.get()).mo57887b(EnumC21175a.PUSHTOKEN_SERVICE_ERROR, new C21183i().m68156a());
    }

    /* renamed from: Z */
    public final void m68119Z(C21090o1 c21090o1) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.VERIFICATION_STARTED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("ServiceName", c21090o1.m67578L0());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: a */
    public final void m68120a() {
        ((InterfaceC21178d) this.f62935b.get()).mo57887b(EnumC21175a.CHECK_ACCOUNT_STARTED, new C21183i().m68156a());
    }

    /* renamed from: a0 */
    public final void m68121a0() {
        ((InterfaceC21178d) this.f62935b.get()).mo57887b(EnumC21175a.SERVER_API_HOST_OVERRIDDEN, new C21183i().m68156a());
    }

    /* renamed from: b */
    public final void m68122b(long j11) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.PUSH_STATUS_SUBMITTED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("SubmitTime", AbstractC21177c.m68151a(this.f62934a.mo72843b() - j11));
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: b0 */
    public final void m68123b0(C21090o1 c21090o1) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.VERIFICATION_SWITCHED_BACKGROUND;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("ServiceName", c21090o1.m67578L0());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: c */
    public final void m68124c(C14038c c14038c) {
        if (c14038c.m15933a() == null) {
            throw new IllegalArgumentException("Response must have non null owner");
        }
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.API_REQUEST_FAILURE;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("Method", ((AbstractC21146a) c14038c.m15933a()).m753m());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c14038c.mo49643j());
        sb2.append('_');
        sb2.append(c14038c.m49641h());
        c21183i.m68159d("StatusCode", sb2.toString());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: c0 */
    public final void m68125c0() {
        ((InterfaceC21178d) this.f62935b.get()).mo57887b(EnumC21175a.SMS_RETRIEVER_FAILURE, new C21183i().m68156a());
    }

    /* renamed from: d */
    public final void m68126d(String str) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.CHECK_APPLICATION_COMPLETED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("Result", str);
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: d0 */
    public final void m68127d0() {
        ((InterfaceC21178d) this.f62935b.get()).mo57887b(EnumC21175a.SMS_RETRIEVER_INITIALIZED, new C21183i().m68156a());
    }

    /* renamed from: e */
    public final void m68128e(String str, C21090o1 c21090o1) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.SESSION_MOBILEID_URL_RECEIVED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("ServiceName", c21090o1.m67578L0());
        c21183i.m68159d("Location", str);
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: e0 */
    public final void m68129e0() {
        ((InterfaceC21178d) this.f62935b.get()).mo57887b(EnumC21175a.SMS_RETRIEVER_TIMEOUT, new C21183i().m68156a());
    }

    /* renamed from: f */
    public final void m68130f(Throwable th2) {
        ((InterfaceC21178d) this.f62935b.get()).mo57886a(th2, false);
    }

    /* renamed from: g */
    public final void m68131g(VerificationApi.AccountCheckResult accountCheckResult, boolean z11) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.CHECK_ACCOUNT_COMPLETED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("Result", accountCheckResult.toString());
        c21183i.m68157b("SmsFound", Boolean.valueOf(z11));
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: h */
    public final void m68132h(C21090o1 c21090o1) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.SESSION_CALL_IN_CLICKED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("ServiceName", c21090o1.m67578L0());
        c21183i.m68159d("SessionId", c21090o1.m67572I0());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: i */
    public final void m68133i(C21090o1 c21090o1, String str, int i11) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.SESSION_MOBILEID_REDIRECT;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("ServiceName", c21090o1.m67578L0());
        c21183i.m68159d("SessionId", c21090o1.m67572I0());
        c21183i.m68159d("RedirectLocation", str);
        c21183i.m68158c("maxRedirectsCount", Integer.valueOf(i11));
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: j */
    public final void m68134j(C21090o1 c21090o1, VerificationApi.CancelReason cancelReason) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.VERIFICATION_CANCELLED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("ServiceName", c21090o1.m67578L0());
        c21183i.m68159d("VerificationCancelReason", cancelReason.toString());
        c21183i.m68157b("Success", Boolean.valueOf(c21090o1.m67582N0().m67416a()));
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: k */
    public final void m68135k(C21090o1 c21090o1, C21148k.c cVar) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.SESSION_CALL_INFO_RECEIVED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("PushDelivery", cVar.toString());
        c21183i.m68159d("PushTime", AbstractC21177c.m68151a(this.f62934a.mo72843b() - c21090o1.m67584O0()));
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: l */
    public final void m68136l(C21128b c21128b) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.POPUP_CONFIRM_CLICKED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("PushSender", c21128b.m67937h());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: m */
    public final void m68137m(C21128b c21128b, List list) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.PUSH_COMPLETED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("PushSender", c21128b.m67937h());
        c21183i.m68159d("PushCompletion", list.toString());
        c21183i.m68159d("PushDelivery", c21128b.m67930a().toString());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: n */
    public final void m68138n(C21128b c21128b, C21128b c21128b2) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.PUSH_DUPLICATION;
        C21183i c21183i = new C21183i();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c21128b.m67930a());
        sb2.append('_');
        sb2.append(c21128b2.m67930a());
        c21183i.m68159d("PushDelivery", sb2.toString());
        c21183i.m68159d("PushTime", AbstractC21177c.m68151a(c21128b2.m67935f() - c21128b.m67935f()));
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: o */
    public final void m68139o(AbstractC21146a abstractC21146a, IOException iOException) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.SERVER_SWITCHED_TO_NEXT_API_HOST;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("Code", iOException.toString());
        c21183i.m68159d("Method", abstractC21146a.m753m());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: p */
    public final void m68140p(AbstractC21146a abstractC21146a, ClientException clientException) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.SERVER_FAILURE;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("Code", clientException.toString());
        c21183i.m68159d("Method", abstractC21146a.m753m());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: q */
    public final void m68141q(AbstractC21146a abstractC21146a, ServerException serverException) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.SERVER_FAILURE;
        C21183i c21183i = new C21183i();
        c21183i.m68158c("Code", Integer.valueOf(serverException.m68370a()));
        c21183i.m68159d("Method", abstractC21146a.m753m());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: r */
    public final void m68142r(a aVar) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.SESSION_CALL_REJECTED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("CallRejectReason", aVar.toString());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: s */
    public final void m68143s(b bVar, String str) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.NOTIFICATION_HISTORY_ERASED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("PushSender", str);
        c21183i.m68159d("Type", bVar.toString());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: t */
    public final void m68144t(boolean z11) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.NOTIFICATION_HISTORY_SHORTCUT_CREATED;
        C21183i c21183i = new C21183i();
        c21183i.m68157b("Result", Boolean.valueOf(z11));
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: u */
    public final void m68145u() {
        ((InterfaceC21178d) this.f62935b.get()).mo57887b(EnumC21175a.INITIAL_VERIFICATION_RECEIVED, new C21183i().m68156a());
    }

    /* renamed from: v */
    public final void m68146v(String str) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.NOTIFICATION_HISTORY_ADDED;
        C21183i c21183i = new C21183i();
        if (str == null) {
            str = "List";
        }
        c21183i.m68159d("PushSender", str);
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: w */
    public final void m68147w(Throwable th2) {
        ((InterfaceC21178d) this.f62935b.get()).mo57886a(th2, true);
    }

    /* renamed from: x */
    public final void m68148x(C21090o1 c21090o1) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.SESSION_CALL_IN_PROCESS;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("ServiceName", c21090o1.m67578L0());
        c21183i.m68159d("SessionId", c21090o1.m67572I0());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: y */
    public final void m68149y(C21090o1 c21090o1, C21148k.c cVar) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.SESSION_MOBILEID_CODE_RECEIVED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("PushDelivery", cVar.toString());
        c21183i.m68159d("PushTime", AbstractC21177c.m68151a(this.f62934a.mo72843b() - c21090o1.m67584O0()));
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }

    /* renamed from: z */
    public final void m68150z(C21128b c21128b) {
        InterfaceC21178d interfaceC21178d = (InterfaceC21178d) this.f62935b.get();
        EnumC21175a enumC21175a = EnumC21175a.POPUP_DISMISSED;
        C21183i c21183i = new C21183i();
        c21183i.m68159d("PushSender", c21128b.m67937h());
        interfaceC21178d.mo57887b(enumC21175a, c21183i.m68156a());
    }
}
