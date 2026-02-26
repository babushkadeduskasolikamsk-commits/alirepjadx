package ru.mail.libverify.api;

import android.os.Message;
import android.text.TextUtils;
import hh0.AbstractC15131a;
import ih0.InterfaceC15398a;
import java.util.Arrays;
import java.util.concurrent.Future;
import jg0.InterfaceC17507f;
import pf0.C20179d;
import ru.mail.libverify.api.C21094q;
import ru.mail.libverify.p568c.InterfaceC21117b;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;
import ru.mail.libverify.p588t.C21242a0;
import ru.mail.libverify.platform.api.AttestationFailedException;
import ru.mail.libverify.platform.api.GAPIClientFailedException;
import ru.mail.libverify.platform.core.PlatformCoreService;
import uf0.InterfaceC22226e;
import ug0.InterfaceC22243d;
import vg0.AbstractC22499a;
import xf0.InterfaceC22983a;

/* renamed from: ru.mail.libverify.api.u */
/* loaded from: classes6.dex */
public final class C21104u implements InterfaceC22243d, InterfaceC22226e {

    /* renamed from: a */
    public final InterfaceC21117b f62672a;

    /* renamed from: b */
    public final InterfaceC15398a f62673b;

    /* renamed from: c */
    public Future f62674c;

    /* renamed from: d */
    public String f62675d;

    /* renamed from: e */
    public C21242a0 f62676e;

    /* renamed from: f */
    public InterfaceC22983a f62677f;

    /* renamed from: ru.mail.libverify.api.u$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f62678a;

        /* renamed from: b */
        public final /* synthetic */ String f62679b;

        /* renamed from: ru.mail.libverify.api.u$a$a, reason: collision with other inner class name */
        public class C23822a implements InterfaceC17507f {
            public C23822a() {
            }

            @Override // jg0.InterfaceC17507f
            public final void onFailure(Exception exc) {
                if (exc instanceof AttestationFailedException) {
                    AbstractC15131a.m52858g("ApplicationChecker", "application check failed", exc);
                    ((C21094q.h) C21104u.this.f62672a).mo67723a().sendMessage(AbstractC21235e.m68296b(EnumC21234a.APPLICATION_CHECKER_COMPLETED_INTERNAL, null, EnumC21061f.ATTESTATION_FAILED));
                } else if (exc instanceof GAPIClientFailedException) {
                    AbstractC15131a.m52858g("ApplicationChecker", "application check failed", exc);
                    ((C21094q.h) C21104u.this.f62672a).mo67723a().sendMessage(AbstractC21235e.m68296b(EnumC21234a.APPLICATION_CHECKER_COMPLETED_INTERNAL, null, EnumC21061f.GP_SERVICE_NOT_AVAILABLE));
                } else if (exc instanceof InterruptedException) {
                    AbstractC15131a.m52858g("ApplicationChecker", "application check interrupted", exc);
                } else {
                    AbstractC15131a.m52858g("ApplicationChecker", "application check failed", exc);
                    ((C21094q.h) C21104u.this.f62672a).mo67723a().sendMessage(AbstractC21235e.m68296b(EnumC21234a.APPLICATION_CHECKER_COMPLETED_INTERNAL, null, EnumC21061f.GENERAL_ERROR));
                }
            }
        }

        public a(String str, String str2) {
            this.f62678a = str;
            this.f62679b = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (Thread.interrupted()) {
                AbstractC15131a.m52853b("ApplicationChecker", "application check interrupted");
                return;
            }
            try {
                PlatformCoreService platformCoreServiceM67481f = AbstractC21064g.m67481f(((C21094q.h) C21104u.this.f62672a).mo67727e().getContext());
                if (platformCoreServiceM67481f == null) {
                    return;
                }
                platformCoreServiceM67481f.getJwsService().mo57212a(((C21094q.h) C21104u.this.f62672a).mo67727e().getContext(), AbstractC21229m.m68284n(this.f62678a), this.f62679b, new C23822a());
            } catch (Throwable th2) {
                AbstractC15131a.m52858g("ApplicationChecker", "application check failed", th2);
                ((C21094q.h) C21104u.this.f62672a).mo67723a().sendMessage(AbstractC21235e.m68296b(EnumC21234a.APPLICATION_CHECKER_COMPLETED_INTERNAL, null, EnumC21061f.GENERAL_ERROR));
            }
        }
    }

    /* renamed from: ru.mail.libverify.api.u$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f62682a;

        static {
            int[] iArr = new int[EnumC21234a.values().length];
            f62682a = iArr;
            try {
                iArr[EnumC21234a.APPLICATION_CHECKER_COMPLETED_INTERNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62682a[EnumC21234a.VERIFY_API_RESET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62682a[EnumC21234a.API_RESET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C21104u(InterfaceC21117b interfaceC21117b) {
        this.f62672a = interfaceC21117b;
        C21094q.h hVar = (C21094q.h) interfaceC21117b;
        this.f62673b = hVar.mo67724b();
        this.f62676e = new C21242a0(hVar);
        this.f62677f = hVar.mo67727e().getTimeProvider();
    }

    /* renamed from: i */
    private void m67741i() {
        if (TextUtils.isEmpty(((C21094q.h) this.f62672a).mo67725c().getValue("app_check_started"))) {
            AbstractC15131a.m52861j("ApplicationChecker", "no pending job");
            return;
        }
        String str = this.f62675d;
        if (str == null) {
            AbstractC15131a.m52853b("ApplicationChecker", "no safetyNetItem");
            return;
        }
        C20179d c20179d = (C20179d) AbstractC22499a.m71794a(str, C20179d.class);
        if (c20179d == null) {
            AbstractC15131a.m52853b("ApplicationChecker", "no safetyNetPair");
            return;
        }
        String strM64640b = c20179d.m64640b();
        String strM64639a = c20179d.m64639a();
        if (TextUtils.isEmpty(strM64640b)) {
            AbstractC15131a.m52853b("ApplicationChecker", "no nonce");
        } else if (TextUtils.isEmpty(strM64639a)) {
            AbstractC15131a.m52853b("ApplicationChecker", "apiKey");
        } else if (this.f62674c == null) {
            this.f62674c = ((C21094q.h) this.f62672a).mo67726d().submit(new a(strM64640b, strM64639a));
        }
    }

    @Override // uf0.InterfaceC22226e
    /* renamed from: a */
    public final void mo711a() {
        this.f62673b.mo53462b(Arrays.asList(EnumC21234a.APPLICATION_CHECKER_COMPLETED_INTERNAL, EnumC21234a.API_RESET, EnumC21234a.VERIFY_API_RESET), this);
        m67741i();
    }

    /* renamed from: d */
    public final void m67742d(String str) {
        AbstractC15131a.m52855d("ApplicationChecker", "application check server id %s received", str);
        this.f62675d = str;
        ((C21094q.h) this.f62672a).mo67725c().mo50320d("app_check_started", Long.toString(this.f62677f.mo72843b())).commit();
        m67741i();
    }

    /* renamed from: h */
    public final void m67743h() {
        AbstractC15131a.m52853b("ApplicationChecker", "application check requested");
        ((C21094q.h) this.f62672a).mo67725c().mo50320d("app_check_started", Long.toString(this.f62677f.mo72843b())).commit();
        Future future = this.f62674c;
        if (future != null) {
            future.cancel(true);
            this.f62674c = null;
        }
        this.f62675d = null;
        m67741i();
    }

    @Override // ug0.InterfaceC22243d
    public final boolean handleMessage(Message message) {
        int i11 = b.f62682a[AbstractC21235e.m68299e(message, "ApplicationChecker", AbstractC21235e.b.NORMAL).ordinal()];
        if (i11 == 1) {
            String str = (String) AbstractC21235e.m68298d(message, 0);
            EnumC21061f enumC21061f = (EnumC21061f) AbstractC21235e.m68298d(message, 1);
            AbstractC15131a.m52863l("ApplicationChecker", "application check completed jws %s, result %s", str, enumC21061f);
            this.f62674c = null;
            this.f62675d = null;
            ((C21094q.h) this.f62672a).mo67725c().removeValue("app_check_started").commit();
            this.f62673b.mo53461a(AbstractC21235e.m68296b(EnumC21234a.APPLICATION_CHECKER_COMPLETED, str, enumC21061f));
        } else {
            if (i11 != 2 && i11 != 3) {
                return false;
            }
            Future future = this.f62674c;
            if (future != null) {
                future.cancel(true);
                this.f62674c = null;
            }
            this.f62675d = null;
            ((C21094q.h) this.f62672a).mo67725c().removeValue("app_check_started").commit();
        }
        return true;
    }
}
