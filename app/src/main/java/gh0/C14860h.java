package gh0;

import android.os.Message;
import android.util.Pair;
import eg0.InterfaceC14247g;
import f90.InterfaceC14459a;
import gh0.C14855c;
import hh0.AbstractC15131a;
import ih0.InterfaceC15398a;
import java.lang.Thread;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import ru.mail.libverify.api.C21094q;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;
import ru.mail.verify.core.utils.SmartException;
import uf0.InterfaceC22224c;
import uf0.InterfaceC22225d;
import uf0.InterfaceC22226e;
import ug0.HandlerC22240a;
import ug0.InterfaceC22243d;

/* renamed from: gh0.h */
/* loaded from: classes6.dex */
public final class C14860h implements InterfaceC22243d, InterfaceC22225d {

    /* renamed from: a */
    public final HashSet f43942a = new HashSet();

    /* renamed from: b */
    public final C14855c.d f43943b;

    /* renamed from: c */
    public final InterfaceC14459a f43944c;

    /* renamed from: d */
    public final InterfaceC15398a f43945d;

    /* renamed from: e */
    public final C14864l f43946e;

    /* renamed from: gh0.h$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f43947a;

        static {
            int[] iArr = new int[EnumC21234a.values().length];
            f43947a = iArr;
            try {
                iArr[EnumC21234a.EMPTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43947a[EnumC21234a.API_INTERNAL_INITIALIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f43947a[EnumC21234a.API_INITIALIZE_API_GROUP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f43947a[EnumC21234a.API_INTERNAL_UNHANDLED_EXCEPTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f43947a[EnumC21234a.GCM_SERVER_INFO_RECEIVED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f43947a[EnumC21234a.GCM_REFRESH_TOKEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f43947a[EnumC21234a.GCM_FETCHER_INFO_RECEIVED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f43947a[EnumC21234a.GCM_MESSAGE_RECEIVED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f43947a[EnumC21234a.NETWORK_STATE_CHANGED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* renamed from: gh0.h$b */
    public class b implements AbstractC21222f.a {
        @Override // ru.mail.libverify.p582o0.AbstractC21222f.a
        /* renamed from: a */
        public final void mo52136a(String str, SmartException smartException) {
            Pair pair = new Pair(Thread.currentThread(), smartException);
            AbstractC15131a.m52860i("ApiManager", smartException, "Fatal error %s in thread: %s", str, pair.first);
            C14860h.this.f43946e.m52139c().sendMessage(AbstractC21235e.m68295a(EnumC21234a.API_INTERNAL_SILENT_EXCEPTION, pair));
        }

        public b() {
        }
    }

    public C14860h(InterfaceC15398a interfaceC15398a, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, C14855c.d dVar, RejectedExecutionHandler rejectedExecutionHandler, InterfaceC14459a interfaceC14459a) {
        this.f43943b = dVar;
        this.f43944c = interfaceC14459a;
        this.f43945d = interfaceC15398a;
        C14864l c14864l = new C14864l(uncaughtExceptionHandler, rejectedExecutionHandler, this);
        this.f43946e = c14864l;
        AbstractC21222f.m68251d(new b());
        AbstractC15131a.m52855d("ApiManager", "prepare internal members %d", Integer.valueOf(hashCode()));
        c14864l.m52139c().sendMessage(AbstractC21235e.m68295a(EnumC21234a.API_INTERNAL_INITIALIZE, null));
    }

    @Override // uf0.InterfaceC22225d
    /* renamed from: a */
    public final void mo52131a(Message message) {
        this.f43946e.m52139c().sendMessage(message);
    }

    @Override // uf0.InterfaceC22225d
    /* renamed from: b */
    public final void mo52132b() {
        AbstractC15131a.m52853b("ApiManager", "stop started");
        this.f43945d.mo53461a(AbstractC21235e.m68295a(EnumC21234a.API_STOP, null));
        this.f43946e.m52140d();
        ((InterfaceC14247g) this.f43944c.get()).mo50314a();
        AbstractC15131a.m52853b("ApiManager", "stop completed");
    }

    @Override // uf0.InterfaceC22225d
    /* renamed from: c */
    public final void mo52134c(C21094q c21094q) {
        this.f43946e.m52139c().sendMessage(AbstractC21235e.m68295a(EnumC21234a.API_INITIALIZE_API_GROUP, c21094q));
    }

    @Override // ug0.InterfaceC22243d
    public final boolean handleMessage(Message message) {
        switch (a.f43947a[AbstractC21235e.m68299e(message, "ApiManager", this.f43943b.m52127c() ? AbstractC21235e.b.EXTENDED : AbstractC21235e.b.NONE).ordinal()]) {
            case 1:
                return false;
            case 2:
                this.f43945d.mo53462b(Collections.EMPTY_LIST, this);
                return true;
            case 3:
                InterfaceC22224c interfaceC22224c = (InterfaceC22224c) AbstractC21235e.m68297c(message);
                interfaceC22224c.mo67694a();
                Iterator it = interfaceC22224c.mo67697b().iterator();
                while (it.hasNext()) {
                    InterfaceC22226e interfaceC22226e = (InterfaceC22226e) ((InterfaceC14459a) it.next()).get();
                    if (this.f43942a.add(interfaceC22226e)) {
                        interfaceC22226e.mo711a();
                    }
                }
                return true;
            case 4:
                this.f43945d.mo53461a(message);
                return true;
            case 5:
            case 6:
            case 7:
            case 8:
                this.f43945d.mo53461a(message);
                return true;
            case 9:
                this.f43945d.mo53461a(message);
                return true;
            default:
                this.f43945d.mo53461a(message);
                return true;
        }
    }

    @Override // uf0.InterfaceC22225d
    public final void reset() {
        AbstractC15131a.m52853b("ApiManager", "reset started");
        this.f43945d.mo53461a(AbstractC21235e.m68295a(EnumC21234a.API_RESET, null));
        ((InterfaceC14247g) this.f43944c.get()).mo50314a();
        AbstractC15131a.m52853b("ApiManager", "reset completed");
    }

    @Override // uf0.InterfaceC22225d
    /* renamed from: a */
    public final HandlerC22240a mo52130a() {
        return this.f43946e.m52139c();
    }

    @Override // uf0.InterfaceC22225d
    /* renamed from: d */
    public final ThreadPoolExecutor mo52135d() {
        return this.f43946e.m52138b();
    }

    @Override // uf0.InterfaceC22225d
    /* renamed from: b */
    public final void mo52133b(Message message) {
        this.f43946e.m52139c().m70881b(message);
    }
}
