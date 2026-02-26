package if0;

import android.text.TextUtils;
import hh0.AbstractC15131a;
import java.util.HashMap;
import java.util.Iterator;
import jg0.InterfaceC17504c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import qg0.InterfaceC20476a;
import qg0.InterfaceC20477b;
import ru.mail.libverify.api.AbstractC21064g;
import ru.mail.libverify.p568c.InterfaceC21117b;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;
import ru.mail.libverify.platform.core.PlatformCoreService;

/* renamed from: if0.e */
/* loaded from: classes6.dex */
public final class C15388e implements InterfaceC20476a {

    /* renamed from: b */
    public final InterfaceC21117b f45453b;

    /* renamed from: a */
    public final HashMap f45452a = new HashMap();

    /* renamed from: c */
    public Boolean f45454c = null;

    /* renamed from: d */
    public boolean f45455d = false;

    /* renamed from: if0.e$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC15131a.m52853b("SmsRetrieverManager", "SmsRetrieverClient successfully subscribed");
            C15388e c15388e = C15388e.this;
            c15388e.f45455d = false;
            c15388e.f45453b.mo67724b().mo53461a(AbstractC21235e.m68295a(EnumC21234a.SMS_RETRIEVER_MANAGER_SUBSCRIBE_SUCCEEDED, null));
        }
    }

    /* renamed from: if0.e$b */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Exception f45457a;

        public b(Exception exc) {
            this.f45457a = exc;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC15131a.m52858g("SmsRetrieverManager", "SmsRetrieverClient failed to subscribe", this.f45457a);
            C15388e c15388e = C15388e.this;
            c15388e.f45455d = true;
            c15388e.f45453b.mo67724b().mo53461a(AbstractC21235e.m68295a(EnumC21234a.SMS_RETRIEVER_MANAGER_SUBSCRIBE_FAILED, null));
        }
    }

    public C15388e(InterfaceC21117b interfaceC21117b) {
        this.f45453b = interfaceC21117b;
    }

    @Override // qg0.InterfaceC20476a
    /* renamed from: a */
    public final void mo53435a(InterfaceC20476a.a aVar) {
        this.f45452a.remove(aVar);
    }

    @Override // qg0.InterfaceC20476a
    /* renamed from: b */
    public final boolean mo53436b() {
        PlatformCoreService platformCoreServiceM67481f = AbstractC21064g.m67481f(this.f45453b.mo67727e().getContext());
        if (platformCoreServiceM67481f == null) {
            return false;
        }
        InterfaceC17504c utils = platformCoreServiceM67481f.getUtils();
        if (AbstractC21229m.m68283m(this.f45453b.mo67727e().getContext(), "android.permission.RECEIVE_SMS") || AbstractC21229m.m68283m(this.f45453b.mo67727e().getContext(), "android.permission.READ_SMS")) {
            AbstractC15131a.m52853b("SmsRetrieverManager", "no reason to use sms retriever (has permissions)");
            return false;
        }
        if (this.f45455d) {
            AbstractC15131a.m52853b("SmsRetrieverManager", "there were an error in sms retriever api");
            return false;
        }
        if (this.f45454c == null) {
            this.f45454c = Boolean.valueOf(utils.mo57209a(this.f45453b.mo67727e().getContext()));
        }
        return this.f45454c.booleanValue();
    }

    @Override // qg0.InterfaceC20476a
    /* renamed from: c */
    public final void mo53437c(InterfaceC20476a.a aVar) {
        if (mo53436b()) {
            if (this.f45452a.containsKey(aVar)) {
                AbstractC15131a.m52857f("SmsRetrieverManager", "callback has been already registered");
            } else {
                this.f45452a.put(aVar, aVar);
                m53439k();
            }
        }
    }

    /* renamed from: j */
    public final /* synthetic */ Unit m53438j(Exception exc) {
        this.f45453b.mo67723a().post(new b(exc));
        return Unit.INSTANCE;
    }

    /* renamed from: k */
    public final void m53439k() {
        PlatformCoreService platformCoreServiceM67481f = AbstractC21064g.m67481f(this.f45453b.mo67727e().getContext());
        if (platformCoreServiceM67481f == null) {
            return;
        }
        platformCoreServiceM67481f.getSmsRetrieverPlatformManager().mo62399b(this.f45453b.mo67727e().getContext(), new Runnable() { // from class: if0.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f45447a.m53441m();
            }
        }, new Function1() { // from class: if0.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f45448a.m53438j((Exception) obj);
            }
        });
    }

    /* renamed from: l */
    public final /* synthetic */ void m53440l(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Iterator it = this.f45452a.values().iterator();
        while (it.hasNext()) {
            ((InterfaceC20476a.a) it.next()).mo65472a(str);
        }
    }

    /* renamed from: m */
    public final /* synthetic */ void m53441m() {
        this.f45453b.mo67723a().post(new a());
    }

    /* renamed from: n */
    public final /* synthetic */ void m53442n() {
        this.f45453b.mo67724b().mo53461a(AbstractC21235e.m68295a(EnumC21234a.SMS_RETRIEVER_MANAGER_WAIT_TIMEOUT, null));
    }

    /* renamed from: o */
    public final void m53443o(int i11, final String str) {
        PlatformCoreService platformCoreServiceM67481f = AbstractC21064g.m67481f(this.f45453b.mo67727e().getContext());
        if (platformCoreServiceM67481f == null) {
            return;
        }
        InterfaceC20477b smsRetrieverPlatformManager = platformCoreServiceM67481f.getSmsRetrieverPlatformManager();
        if (!this.f45452a.isEmpty()) {
            m53439k();
        }
        smsRetrieverPlatformManager.mo62398a(i11, str, new Runnable() { // from class: if0.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f45449a.m53440l(str);
            }
        }, new Runnable() { // from class: if0.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f45451a.m53442n();
            }
        });
    }
}
