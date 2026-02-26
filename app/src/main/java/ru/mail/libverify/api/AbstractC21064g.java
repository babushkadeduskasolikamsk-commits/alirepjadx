package ru.mail.libverify.api;

import android.content.Context;
import android.text.TextUtils;
import eg0.AbstractC14243c;
import hh0.AbstractC15131a;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import lf0.AbstractC18921a;
import ru.mail.libverify.api.AbstractC21110x;
import ru.mail.libverify.p568c.InterfaceC21118c;
import ru.mail.libverify.platform.core.PlatformCoreService;
import ru.mail.verify.core.gcm.GcmProcessService;
import uf0.InterfaceC22223b;

/* renamed from: ru.mail.libverify.api.g */
/* loaded from: classes3.dex */
public abstract class AbstractC21064g {

    /* renamed from: a */
    public static volatile InterfaceC21118c f62483a;

    /* renamed from: b */
    public static final AtomicBoolean f62484b = new AtomicBoolean(false);

    /* renamed from: ru.mail.libverify.api.g$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f62485a;

        public a(Context context) {
            this.f62485a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ((AbstractC21110x.b) AbstractC21064g.m67477b(this.f62485a)).m67753a();
        }
    }

    /* renamed from: b */
    public static InterfaceC21118c m67477b(Context context) {
        if (f62483a == null) {
            synchronized (AbstractC18921a.class) {
                try {
                    if (f62483a == null) {
                        InterfaceC22223b interfaceC22223bM60823f = AbstractC18921a.m60823f(context);
                        f62483a = AbstractC21110x.m67749a().m67751b(interfaceC22223bM60823f).m67750a(AbstractC18921a.m60818a()).m67752c();
                    }
                } finally {
                }
            }
        }
        return f62483a;
    }

    /* renamed from: c */
    public static void m67478c(Context context, String str, Map map) {
        if (!f62484b.get()) {
            m67483h(context);
            AbstractC15131a.m52857f("VerificationFactory", "Libverify must be initialized with initialize() method before this call");
        }
        if (TextUtils.equals(str, AbstractC18921a.m60824g(context)) && AbstractC18921a.m60825h(context)) {
            GcmProcessService.m68365g(context, str, map);
        }
    }

    /* renamed from: d */
    public static VerificationApi m67479d(Context context) {
        if (!f62484b.get()) {
            m67483h(context);
            AbstractC15131a.m52857f("VerificationFactory", "Libverify must be initialized with initialize() method before this call");
        }
        return ((AbstractC21110x.b) m67477b(context)).m67753a();
    }

    /* renamed from: e */
    public static VerificationApi m67480e(Context context) {
        return m67479d(context);
    }

    /* renamed from: f */
    public static PlatformCoreService m67481f(Context context) {
        return AbstractC18921a.m60818a().m52108f(context);
    }

    /* renamed from: g */
    public static boolean m67482g(Context context) {
        return AbstractC14243c.m50313a(context);
    }

    /* renamed from: h */
    public static void m67483h(Context context) {
        if (f62484b.compareAndSet(false, true)) {
            PlatformCoreService platformCoreServiceM52108f = AbstractC18921a.m60818a().m52108f(context);
            if (platformCoreServiceM52108f != null) {
                AbstractC15131a.m52863l("VerificationFactory", "platform type: %s", platformCoreServiceM52108f.getClass().getName());
            } else {
                AbstractC15131a.m52861j("VerificationFactory", "platform service not found");
            }
            AbstractC15131a.m52861j("VerificationFactory", "Initialize Verify");
            AbstractC18921a.m60821d(new a(context));
        }
    }

    /* renamed from: i */
    public static void m67484i(Context context) {
        if (!f62484b.get()) {
            m67483h(context);
            AbstractC15131a.m52857f("VerificationFactory", "Libverify must be initialized with initialize() method before this call");
        }
        if (AbstractC18921a.m60825h(context)) {
            GcmProcessService.m68364f(context);
        }
    }

    /* renamed from: j */
    public static void m67485j(Context context) {
        if (m67482g(context)) {
            m67479d(context).mo67400s();
        }
    }
}
