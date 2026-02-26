package gh0;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import fh0.AbstractC14498a;
import gh0.C14855c;
import hh0.AbstractC15131a;
import hh0.InterfaceC15133c;
import ih0.InterfaceC15398a;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import ru.mail.libverify.p572g0.EnumC21130s;
import ru.mail.libverify.p582o0.EnumC21223g;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;
import ru.mail.verify.core.utils.network.NetworkStateReceiver;
import uf0.InterfaceC22236o;
import ug0.InterfaceC22243d;

/* renamed from: gh0.u */
/* loaded from: classes6.dex */
public abstract class AbstractC14873u implements InterfaceC22236o, InterfaceC22243d {

    /* renamed from: a */
    public final Context f43980a;

    /* renamed from: b */
    public final InterfaceC15398a f43981b;

    /* renamed from: c */
    public final C14855c.a f43982c;

    /* renamed from: d */
    public EnumC21130s f43983d = EnumC21130s.DEFAULT;

    /* renamed from: gh0.u$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f43984a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f43985b;

        static {
            int[] iArr = new int[EnumC21223g.values().length];
            f43985b = iArr;
            try {
                iArr[EnumC21223g.BEFORE_DOWNLOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43985b[EnumC21223g.BEFORE_UPLOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f43985b[EnumC21223g.AFTER_DOWNLOAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f43985b[EnumC21223g.AFTER_UPLOAD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[EnumC21130s.values().length];
            f43984a = iArr2;
            try {
                iArr2[EnumC21130s.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f43984a[EnumC21130s.WIFI_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f43984a[EnumC21130s.CELLULAR_IF_NOT_METERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f43984a[EnumC21130s.DISABLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public AbstractC14873u(Context context, InterfaceC15398a interfaceC15398a, C14855c.a aVar, InterfaceC15133c interfaceC15133c) {
        this.f43980a = context;
        this.f43981b = interfaceC15398a;
        this.f43982c = aVar;
    }

    @Override // uf0.InterfaceC22226e
    /* renamed from: a */
    public final void mo711a() {
        this.f43981b.mo53462b(Collections.singletonList(EnumC21234a.API_APPLICATION_START_CONFIG_CHANGED), this);
    }

    @Override // uf0.InterfaceC22236o
    /* renamed from: b */
    public final boolean mo52149b() {
        return NetworkStateReceiver.m68404h(this.f43980a);
    }

    @Override // uf0.InterfaceC22236o
    /* renamed from: c */
    public final boolean mo52150c() {
        EnumC21130s enumC21130sM52118c = this.f43982c.m52118c();
        this.f43983d = enumC21130sM52118c;
        return m52151c(enumC21130sM52118c);
    }

    @Override // uf0.InterfaceC22236o
    /* renamed from: d */
    public final void mo52152d() {
        NetworkStateReceiver.m68406j(this.f43980a);
    }

    @Override // uf0.InterfaceC22236o
    /* renamed from: e */
    public final boolean mo52153e() {
        Context context = this.f43980a;
        AtomicReference atomicReference = NetworkStateReceiver.f63151a;
        if (ContextCompat.m6897a(context, "android.permission.ACCESS_NETWORK_STATE") == 0) {
            try {
                return AbstractC14498a.a.m51035a(context, null).m51032o();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    @Override // uf0.InterfaceC22236o
    /* renamed from: f */
    public final boolean mo52154f() {
        try {
            AbstractC15131a.m52855d("Utils", "proxy host %s", System.getProperty("http.proxyHost"));
            return !TextUtils.isEmpty(r2);
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("Utils", "Failed to check proxy settings", th2);
            return false;
        }
    }

    /* renamed from: h */
    public final void m52155h() {
        this.f43982c.m52117b();
    }

    @Override // ug0.InterfaceC22243d
    public final boolean handleMessage(Message message) {
        if (AbstractC21235e.m68299e(message, "NetworkManager", AbstractC21235e.b.NORMAL) != EnumC21234a.API_APPLICATION_START_CONFIG_CHANGED) {
            return false;
        }
        EnumC21130s enumC21130sM52118c = this.f43982c.m52118c();
        if (enumC21130sM52118c != this.f43983d) {
            boolean zM52151c = m52151c(enumC21130sM52118c);
            this.f43981b.mo53461a(AbstractC21235e.m68295a(EnumC21234a.NETWORK_STATE_CHANGED, Boolean.valueOf(zM52151c)));
            AbstractC15131a.m52863l("NetworkManager", "Network sync mode changed from %s to %s (online = %s)", this.f43983d, enumC21130sM52118c, Boolean.valueOf(zM52151c));
            this.f43983d = enumC21130sM52118c;
        }
        return true;
    }

    /* renamed from: c */
    public final boolean m52151c(EnumC21130s enumC21130s) {
        int i11 = a.f43984a[enumC21130s.ordinal()];
        if (i11 == 1) {
            return NetworkStateReceiver.m68403g(this.f43980a);
        }
        if (i11 == 2) {
            return NetworkStateReceiver.m68403g(this.f43980a) && NetworkStateReceiver.m68400d(this.f43980a);
        }
        if (i11 == 3) {
            return (!NetworkStateReceiver.m68403g(this.f43980a) || NetworkStateReceiver.m68397a(this.f43980a).booleanValue() || NetworkStateReceiver.m68405i(this.f43980a)) ? false : true;
        }
        if (i11 == 4) {
            return false;
        }
        AbstractC15131a.m52857f("NetworkManager", "Illegal mode: " + enumC21130s.name());
        throw new IllegalArgumentException("Illegal mode");
    }
}
