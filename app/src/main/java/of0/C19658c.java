package of0;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import eg0.InterfaceC14247g;
import f90.InterfaceC14459a;
import hh0.AbstractC15131a;
import ih0.InterfaceC15398a;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import pg0.InterfaceC20186b;
import rg0.InterfaceC20816a;
import ru.mail.libverify.api.AbstractC21064g;
import ru.mail.libverify.p568c.C21121g;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.p582o0.EnumC21220d;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;
import uf0.InterfaceC22225d;
import ug0.InterfaceC22243d;
import vf0.InterfaceC22497a;

/* renamed from: of0.c */
/* loaded from: classes6.dex */
public final class C19658c implements InterfaceC22497a, InterfaceC22243d {

    /* renamed from: c */
    public final InterfaceC15398a f57633c;

    /* renamed from: d */
    public final InterfaceC22225d f57634d;

    /* renamed from: e */
    public final C21121g f57635e;

    /* renamed from: f */
    public final Context f57636f;

    /* renamed from: g */
    public final InterfaceC14247g f57637g;

    /* renamed from: h */
    public final InterfaceC14459a f57638h;

    /* renamed from: a */
    public final AtomicBoolean f57631a = new AtomicBoolean(false);

    /* renamed from: b */
    public final AtomicBoolean f57632b = new AtomicBoolean(false);

    /* renamed from: i */
    public InterfaceC20186b.a f57639i = new a();

    /* renamed from: of0.c$a */
    public class a implements InterfaceC20186b.a {
        public a() {
        }

        @Override // pg0.InterfaceC20186b.a
        /* renamed from: a */
        public final void mo62779a(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            AbstractC15131a.m52863l("GcmRegistrar", "GCM registration id %s was received and stored in shared preferences", str);
            C19658c c19658c = C19658c.this;
            synchronized (c19658c) {
                int iM68271a = AbstractC21229m.m68271a(c19658c.f57636f);
                AbstractC15131a.m52863l("GcmRegistrar", "save GCM token %s on app version %s", str, Integer.valueOf(iM68271a));
                ((InterfaceC20816a) c19658c.f57638h.get()).mo50320d("gcm_registration_id" + c19658c.f57635e.m67770e(), str).mo50320d("gcm_app_version" + c19658c.f57635e.m67770e(), Integer.toString(iM68271a)).mo50310f();
            }
            C19658c.this.f57633c.mo53461a(AbstractC21235e.m68295a(EnumC21234a.GCM_TOKEN_UPDATED, str));
        }

        @Override // pg0.InterfaceC20186b.a
        /* renamed from: b */
        public final void mo62780b(Throwable th2) {
            AbstractC15131a.m52858g("GcmRegistrar", "GCM service access error", th2);
            AbstractC15131a.m52858g("GcmRegistrar", "not enough permissions to register GCM channel or other error", th2);
            C19658c.this.f57633c.mo53461a(AbstractC21235e.m68296b(EnumC21234a.GCM_TOKEN_UPDATE_FAILED, th2, Boolean.FALSE));
            AbstractC21064g.m67481f(C19658c.this.f57636f).isServiceAvailable(C19658c.this.f57636f, new Function1() { // from class: of0.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return this.f57630a.m62781d((String) obj);
                }
            });
        }

        /* renamed from: d */
        public final /* synthetic */ Unit m62781d(String str) {
            if (C19658c.this.f57632b.compareAndSet(false, true)) {
                C19658c.this.f57633c.mo53461a(AbstractC21235e.m68295a(EnumC21234a.GCM_NO_GOOGLE_PLAY_SERVICES_INSTALLED, str));
            }
            AbstractC15131a.m52859h("GcmRegistrar", "fatal play services check status: %s", str);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: of0.c$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f57641a;

        static {
            int[] iArr = new int[EnumC21234a.values().length];
            f57641a = iArr;
            try {
                iArr[EnumC21234a.API_RESET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57641a[EnumC21234a.GCM_REFRESH_TOKEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C19658c(Context context, InterfaceC14247g interfaceC14247g, InterfaceC22225d interfaceC22225d, InterfaceC15398a interfaceC15398a, C21121g c21121g, InterfaceC14459a interfaceC14459a) {
        this.f57636f = context;
        this.f57637g = interfaceC14247g;
        this.f57638h = interfaceC14459a;
        this.f57633c = interfaceC15398a;
        this.f57634d = interfaceC22225d;
        this.f57635e = c21121g;
    }

    /* renamed from: i */
    private synchronized void m62774i() {
        AbstractC15131a.m52861j("GcmRegistrar", "clear GCM token");
        ((InterfaceC20816a) this.f57638h.get()).removeValue("gcm_registration_id" + this.f57635e.m67770e()).removeValue("gcm_app_version" + this.f57635e.m67770e()).mo50310f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m62775j() {
        try {
            m62774i();
            Context context = this.f57636f;
            AbstractC21064g.m67481f(context).getIdProviderService().mo61461a(context, this.f57635e.m67770e(), this.f57639i);
        } catch (Throwable th2) {
            try {
                AbstractC21222f.m68250c("GcmRegistrar", "failed to register GCM", th2);
            } finally {
                this.f57637g.mo50315a(this);
                this.f57631a.set(false);
            }
        }
    }

    /* renamed from: k */
    private void m62776k() {
        if (this.f57632b.get() || AbstractC21064g.m67481f(this.f57636f) == null || !this.f57631a.compareAndSet(false, true)) {
            return;
        }
        this.f57637g.mo50316a(this, false, 0);
        AbstractC15131a.m52863l("GcmRegistrar", "initialize registration for %s", this.f57635e.m67770e());
        this.f57634d.mo52135d().submit(new Runnable() { // from class: of0.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f57629a.m62775j();
            }
        });
    }

    @Override // uf0.InterfaceC22226e
    /* renamed from: a */
    public final void mo711a() {
        this.f57633c.mo53462b(Arrays.asList(EnumC21234a.API_RESET, EnumC21234a.GCM_REFRESH_TOKEN), this);
        mo62777g();
    }

    @Override // ug0.InterfaceC22243d
    public final boolean handleMessage(Message message) {
        int i11 = b.f57641a[AbstractC21235e.m68299e(message, "GcmRegistrar", AbstractC21235e.b.NORMAL).ordinal()];
        if (i11 == 1) {
            m62774i();
            return true;
        }
        if (i11 != 2) {
            return false;
        }
        AbstractC15131a.m52863l("GcmRegistrar", "refresh token with type: %s", EnumC21220d.valueOf(((Bundle) AbstractC21235e.m68297c(message)).getString("gcm_token_check_type")));
        m62774i();
        mo62777g();
        this.f57633c.mo53461a(AbstractC21235e.m68295a(EnumC21234a.GCM_TOKEN_REFRESHED, null));
        return true;
    }

    @Override // vf0.InterfaceC22497a
    /* renamed from: g */
    public final String mo62777g() {
        String value = ((InterfaceC20816a) this.f57638h.get()).getValue("gcm_registration_id" + this.f57635e.m67770e());
        if (TextUtils.isEmpty(value)) {
            AbstractC15131a.m52861j("GcmRegistrar", "GCM token not found");
            m62776k();
            return null;
        }
        if (TextUtils.equals(((InterfaceC20816a) this.f57638h.get()).getValue("gcm_app_version" + this.f57635e.m67770e()), Integer.toString(AbstractC21229m.m68271a(this.f57636f)))) {
            return value;
        }
        AbstractC15131a.m52861j("GcmRegistrar", "app version changed");
        m62776k();
        return null;
    }
}
