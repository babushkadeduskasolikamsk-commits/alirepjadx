package ru.mail.libverify.api;

import android.os.Message;
import android.text.TextUtils;
import dg0.C14047l;
import hh0.AbstractC15131a;
import ih0.InterfaceC15398a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Future;
import java.util.regex.Pattern;
import ru.mail.libverify.api.AbstractC21106v;
import ru.mail.libverify.api.C21094q;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.p568c.InterfaceC21117b;
import ru.mail.libverify.p579m.C21157d;
import ru.mail.libverify.p579m.C21169p;
import ru.mail.libverify.p579m.InterfaceC21156c;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;
import ru.mail.verify.core.utils.json.JsonParseException;
import uf0.InterfaceC22226e;
import ug0.InterfaceC22243d;
import vg0.AbstractC22499a;
import xf0.InterfaceC22983a;

/* renamed from: ru.mail.libverify.api.m */
/* loaded from: classes6.dex */
public final class C21082m implements InterfaceC22243d, InterfaceC22226e {

    /* renamed from: i */
    public static final Pattern f62515i = Pattern.compile("^.*(\\d{4,}).*$");

    /* renamed from: a */
    public final InterfaceC21117b f62516a;

    /* renamed from: b */
    public final InterfaceC15398a f62517b;

    /* renamed from: c */
    public volatile C14047l f62518c;

    /* renamed from: d */
    public volatile List f62519d;

    /* renamed from: e */
    public String f62520e;

    /* renamed from: f */
    public HashMap f62521f;

    /* renamed from: g */
    public Future f62522g;

    /* renamed from: h */
    public InterfaceC22983a f62523h;

    /* renamed from: ru.mail.libverify.api.m$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C14047l c14047l = C21082m.this.f62518c;
            if (c14047l == null || c14047l.m49674d() == null || c14047l.m49674d().length == 0 || c14047l.m49675e() == null || c14047l.m49675e().isEmpty()) {
                C21082m.this.f62517b.mo53461a(AbstractC21235e.m68295a(EnumC21234a.ACCOUNT_CHECKER_NO_SMS_INFO_INTERNAL, null));
                return;
            }
            C21082m.this.f62517b.mo53461a(AbstractC21235e.m68295a(EnumC21234a.ACCOUNT_CHECKER_SMS_PARSING_STARTED, null));
            InterfaceC21156c knownSmsFinder = ((C21094q.h) C21082m.this.f62516a).mo67727e().getKnownSmsFinder();
            c cVar = new c();
            AbstractC21106v.a aVar = new AbstractC21106v.a();
            aVar.f62701b = c14047l.m49674d();
            try {
                cVar.f62528c = ((C21157d) knownSmsFinder).m68037a(new C21102t(aVar, cVar, c14047l));
                C21082m.this.f62517b.mo53461a(AbstractC21235e.m68295a(EnumC21234a.ACCOUNT_CHECKER_SMS_SEARCH_COMPLETED_INTERNAL, cVar));
            } catch (InterruptedException e11) {
                AbstractC15131a.m52854c("AccountChecker", "query user sms messages interrupted", e11);
            } catch (Throwable th2) {
                AbstractC15131a.m52858g("AccountChecker", "failed to query user sms messages", th2);
                C21082m.this.f62517b.mo53461a(AbstractC21235e.m68295a(EnumC21234a.ACCOUNT_CHECKER_GENERAL_ERROR_INTERNAL, null));
            }
        }
    }

    /* renamed from: ru.mail.libverify.api.m$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f62525a;

        static {
            int[] iArr = new int[EnumC21234a.values().length];
            f62525a = iArr;
            try {
                iArr[EnumC21234a.ACCOUNT_CHECKER_NO_SMS_INFO_INTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62525a[EnumC21234a.ACCOUNT_CHECKER_SMS_SEARCH_COMPLETED_INTERNAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62525a[EnumC21234a.ACCOUNT_CHECKER_GENERAL_ERROR_INTERNAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f62525a[EnumC21234a.ACCOUNT_CHECKER_MAX_SMS_INFO_WAIT_TIMEOUT_INTERNAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f62525a[EnumC21234a.VERIFY_API_RESET.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f62525a[EnumC21234a.API_RESET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* renamed from: ru.mail.libverify.api.m$c */
    public static class c {

        /* renamed from: a */
        public boolean f62526a;

        /* renamed from: b */
        public boolean f62527b;

        /* renamed from: c */
        public List f62528c;

        public c() {
            this.f62526a = false;
            this.f62527b = false;
            this.f62528c = null;
        }
    }

    public C21082m(InterfaceC21117b interfaceC21117b) {
        this.f62516a = interfaceC21117b;
        C21094q.h hVar = (C21094q.h) interfaceC21117b;
        this.f62517b = hVar.mo67724b();
        this.f62523h = hVar.mo67727e().getTimeProvider();
    }

    /* renamed from: n */
    private void m67504n() {
        ((C21094q.h) this.f62516a).mo67723a().removeMessages(EnumC21234a.ACCOUNT_CHECKER_MAX_SMS_INFO_WAIT_TIMEOUT_INTERNAL.ordinal());
        ((C21094q.h) this.f62516a).mo67725c().removeValue("account_check_app_json").removeValue("account_check_intercepted_sms").commit();
        this.f62520e = null;
        this.f62521f = null;
    }

    @Override // uf0.InterfaceC22226e
    /* renamed from: a */
    public final void mo711a() {
        this.f62517b.mo53462b(Arrays.asList(EnumC21234a.ACCOUNT_CHECKER_NO_SMS_INFO_INTERNAL, EnumC21234a.ACCOUNT_CHECKER_SMS_SEARCH_COMPLETED_INTERNAL, EnumC21234a.ACCOUNT_CHECKER_GENERAL_ERROR_INTERNAL, EnumC21234a.ACCOUNT_CHECKER_MAX_SMS_INFO_WAIT_TIMEOUT_INTERNAL, EnumC21234a.API_RESET, EnumC21234a.VERIFY_API_RESET), this);
        m67511p();
        if (TextUtils.isEmpty(this.f62520e)) {
            return;
        }
        m67506j(this.f62520e, null);
    }

    @Override // ug0.InterfaceC22243d
    public final boolean handleMessage(Message message) {
        switch (b.f62525a[AbstractC21235e.m68299e(message, "AccountChecker", AbstractC21235e.b.NORMAL).ordinal()]) {
            case 1:
                this.f62522g = null;
                m67508l(VerificationApi.AccountCheckResult.NO_SMS_INFO);
                return true;
            case 2:
                c cVar = (c) AbstractC21235e.m68297c(message);
                try {
                    List list = cVar.f62528c;
                    if (list != null && !list.isEmpty()) {
                        this.f62519d = cVar.f62528c;
                        m67507k(this.f62519d);
                    } else if (cVar.f62527b) {
                        m67508l(VerificationApi.AccountCheckResult.NO_SMS_FOUND_HAS_CODE);
                    } else if (cVar.f62526a) {
                        m67508l(VerificationApi.AccountCheckResult.NO_SMS_FOUND_HAS_SOURCE_MATCH);
                    } else {
                        m67508l(VerificationApi.AccountCheckResult.NO_SMS_FOUND);
                    }
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            case 3:
                try {
                    this.f62519d = new ArrayList();
                    m67508l(VerificationApi.AccountCheckResult.GENERAL_ERROR);
                    return true;
                } finally {
                    this.f62522g = null;
                    this.f62517b.mo53461a(AbstractC21235e.m68295a(EnumC21234a.ACCOUNT_CHECKER_SMS_PARSING_COMPLETED, null));
                }
            case 4:
                AbstractC15131a.m52857f("AccountChecker", "sms info request timeout expired");
                m67508l(VerificationApi.AccountCheckResult.NO_SMS_INFO);
                return true;
            case 5:
            case 6:
                m67512q();
                return false;
            default:
                return false;
        }
    }

    /* renamed from: i */
    public final void m67505i(C14047l c14047l) {
        this.f62518c = c14047l;
        m67510o();
        HashMap map = this.f62521f;
        if (map == null || map.isEmpty()) {
            AbstractC15131a.m52853b("AccountChecker", "no intercepted sms");
            return;
        }
        C14047l c14047l2 = this.f62518c;
        if (c14047l2 == null || c14047l2.m49674d() == null || c14047l2.m49674d().length == 0 || c14047l2.m49675e() == null || c14047l2.m49675e().isEmpty()) {
            return;
        }
        m67504n();
    }

    /* renamed from: j */
    public final void m67506j(String str, VerificationApi.InterfaceC21029a interfaceC21029a) {
        if (TextUtils.isEmpty(str)) {
            m67508l(VerificationApi.AccountCheckResult.EMPTY_ACCOUNT_DATA);
            return;
        }
        String value = ((C21094q.h) this.f62516a).mo67725c().getValue("account_check_time");
        if (!TextUtils.isEmpty(value)) {
            long jMo72843b = this.f62523h.mo72843b() - Long.parseLong(value);
            if (jMo72843b >= 0 && jMo72843b < 43200000) {
                AbstractC15131a.m52855d("AccountChecker", "account data %s check dismissed by timeout", str);
                return;
            }
        }
        AbstractC15131a.m52855d("AccountChecker", "account data %s check started", str);
        this.f62520e = str;
        m67513r();
        if (!AbstractC21229m.m68283m(((C21094q.h) this.f62516a).mo67727e().getContext(), "android.permission.READ_SMS")) {
            m67508l(VerificationApi.AccountCheckResult.NO_SMS_PERMISSION);
        } else if (this.f62518c != null) {
            m67510o();
        } else {
            this.f62517b.mo53461a(AbstractC21235e.m68295a(EnumC21234a.ACCOUNT_CHECKER_REQUEST_SMS_INFO, null));
            ((C21094q.h) this.f62516a).mo67723a().sendMessageDelayed(AbstractC21235e.m68295a(EnumC21234a.ACCOUNT_CHECKER_MAX_SMS_INFO_WAIT_TIMEOUT_INTERNAL, null), 1800000L);
        }
    }

    /* renamed from: k */
    public final void m67507k(List list) {
        AbstractC15131a.m52855d("AccountChecker", "account data %s check completed, sms found %d", this.f62520e, Integer.valueOf(list.size()));
        InterfaceC15398a interfaceC15398a = this.f62517b;
        EnumC21234a enumC21234a = EnumC21234a.ACCOUNT_CHECKER_COMPLETED;
        String str = this.f62520e;
        String strM71810q = null;
        if (!list.isEmpty()) {
            try {
                strM71810q = AbstractC22499a.m71810q(new C21076k((List<C21169p>) list));
            } catch (JsonParseException e11) {
                AbstractC21222f.m68250c("AccountChecker", "failed to format json", e11);
            }
        }
        interfaceC15398a.mo53461a(AbstractC21235e.m68296b(enumC21234a, str, strM71810q, VerificationApi.AccountCheckResult.OK));
        ((C21094q.h) this.f62516a).mo67725c().mo50320d("account_check_time", Long.toString(this.f62523h.mo72843b())).commit();
        m67504n();
    }

    /* renamed from: l */
    public final void m67508l(VerificationApi.AccountCheckResult accountCheckResult) {
        String strM71810q;
        AbstractC15131a.m52859h("AccountChecker", "failed to check account data %s, error %s", this.f62520e, accountCheckResult);
        InterfaceC15398a interfaceC15398a = this.f62517b;
        EnumC21234a enumC21234a = EnumC21234a.ACCOUNT_CHECKER_COMPLETED;
        String str = this.f62520e;
        try {
            strM71810q = AbstractC22499a.m71810q(new C21076k(accountCheckResult));
        } catch (JsonParseException e11) {
            AbstractC21222f.m68250c("AccountChecker", "failed to format json", e11);
            strM71810q = null;
        }
        interfaceC15398a.mo53461a(AbstractC21235e.m68296b(enumC21234a, str, strM71810q, accountCheckResult));
        if (accountCheckResult == VerificationApi.AccountCheckResult.GENERAL_ERROR) {
            m67512q();
        } else {
            ((C21094q.h) this.f62516a).mo67725c().mo50320d("account_check_time", Long.toString(this.f62523h.mo72843b())).commit();
            m67504n();
        }
    }

    /* renamed from: m */
    public final void m67509m(C21169p c21169p) {
        AbstractC15131a.m52863l("AccountChecker", "process alien sms from %s with text %s", c21169p.m68089b(), c21169p.m68088a());
        m67511p();
        if (this.f62521f == null) {
            this.f62521f = new HashMap();
        }
        this.f62521f.put(c21169p.m68089b(), c21169p);
        m67513r();
        if (this.f62518c == null) {
            this.f62517b.mo53461a(AbstractC21235e.m68295a(EnumC21234a.ACCOUNT_CHECKER_REQUEST_SMS_INFO, null));
            ((C21094q.h) this.f62516a).mo67723a().sendMessageDelayed(AbstractC21235e.m68295a(EnumC21234a.ACCOUNT_CHECKER_MAX_SMS_INFO_WAIT_TIMEOUT_INTERNAL, null), 1800000L);
            return;
        }
        HashMap map = this.f62521f;
        if (map == null || map.isEmpty()) {
            AbstractC15131a.m52853b("AccountChecker", "no intercepted sms");
            return;
        }
        C14047l c14047l = this.f62518c;
        if (c14047l == null || c14047l.m49674d() == null || c14047l.m49674d().length == 0 || c14047l.m49675e() == null || c14047l.m49675e().isEmpty()) {
            return;
        }
        m67504n();
    }

    /* renamed from: o */
    public final void m67510o() {
        if (TextUtils.isEmpty(this.f62520e)) {
            AbstractC15131a.m52853b("AccountChecker", "no application json");
            return;
        }
        if (this.f62519d != null) {
            AbstractC15131a.m52853b("AccountChecker", "application check has been already completed");
            m67507k(this.f62519d);
        } else if (this.f62522g != null) {
            AbstractC15131a.m52855d("AccountChecker", "sms finding process for the account data %s has been already started", this.f62520e);
        } else {
            AbstractC15131a.m52855d("AccountChecker", "start sms finding process for the account data %s", this.f62520e);
            this.f62522g = ((C21094q.h) this.f62516a).mo67726d().submit(new a());
        }
    }

    /* renamed from: p */
    public final void m67511p() {
        if (this.f62520e == null) {
            this.f62520e = ((C21094q.h) this.f62516a).mo67725c().getValue("account_check_app_json");
        }
        if (this.f62521f == null) {
            try {
                String value = ((C21094q.h) this.f62516a).mo67725c().getValue("account_check_intercepted_sms");
                if (TextUtils.isEmpty(value)) {
                    return;
                }
                this.f62521f = AbstractC22499a.m71807n(value, C21169p.class);
            } catch (Throwable unused) {
                AbstractC15131a.m52857f("AccountChecker", "failed to restore intercepted sms");
                ((C21094q.h) this.f62516a).mo67725c().removeValue("account_check_intercepted_sms").commit();
            }
        }
    }

    /* renamed from: q */
    public final void m67512q() {
        AbstractC15131a.m52853b("AccountChecker", "reset started");
        m67504n();
        this.f62516a.mo67725c().removeValue("account_check_time").commit();
        this.f62518c = null;
        this.f62519d = null;
        Future future = this.f62522g;
        if (future != null) {
            future.cancel(true);
            this.f62522g = null;
        }
        AbstractC15131a.m52853b("AccountChecker", "reset completed");
    }

    /* renamed from: r */
    public final void m67513r() {
        if (this.f62520e != null) {
            ((C21094q.h) this.f62516a).mo67725c().mo50320d("account_check_app_json", this.f62520e);
        } else {
            ((C21094q.h) this.f62516a).mo67725c().removeValue("account_check_time");
        }
        if (this.f62521f != null) {
            try {
                ((C21094q.h) this.f62516a).mo67725c().mo50320d("account_check_intercepted_sms", AbstractC22499a.m71810q(this.f62521f));
            } catch (Throwable unused) {
                AbstractC15131a.m52857f("AccountChecker", "failed to save intercepted sms");
                this.f62521f = null;
            }
        } else {
            ((C21094q.h) this.f62516a).mo67725c().removeValue("account_check_intercepted_sms");
        }
        ((C21094q.h) this.f62516a).mo67725c().commit();
    }
}
