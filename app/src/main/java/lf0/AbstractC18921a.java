package lf0;

import android.app.Service;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import eg0.AbstractC14243c;
import gf0.AbstractC14834h;
import gh0.AbstractC14871s;
import gh0.C14855c;
import hh0.AbstractC15131a;
import java.util.Iterator;
import java.util.LinkedList;
import ru.mail.libverify.p578l0.AbstractC21152a;
import ru.mail.libverify.p582o0.AbstractC21229m;
import uf0.InterfaceC22223b;
import uf0.InterfaceC22225d;

/* renamed from: lf0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC18921a {

    /* renamed from: a */
    public static volatile C14855c f55253a = null;

    /* renamed from: b */
    public static volatile InterfaceC22223b f55254b = null;

    /* renamed from: c */
    public static volatile boolean f55255c = false;

    /* renamed from: d */
    public static volatile String f55256d;

    /* renamed from: e */
    public static final LinkedList f55257e = new LinkedList();

    /* renamed from: a */
    public static C14855c m60818a() {
        if (f55253a == null) {
            synchronized (AbstractC18921a.class) {
                try {
                    if (f55253a == null) {
                        f55253a = new C14855c();
                    }
                } finally {
                }
            }
        }
        return f55253a;
    }

    /* renamed from: b */
    public static void m60819b(Service service, Message message) {
        m60822e(service).mo52133b(message);
    }

    /* renamed from: c */
    public static void m60820c(Context context, Message message) {
        m60822e(context).mo52131a(message);
    }

    /* renamed from: d */
    public static void m60821d(Runnable runnable) {
        f55257e.add(runnable);
    }

    /* renamed from: e */
    public static InterfaceC22225d m60822e(Context context) {
        if (!f55255c) {
            synchronized (AbstractC18921a.class) {
                try {
                    if (!f55255c) {
                        Iterator it = f55257e.iterator();
                        while (it.hasNext()) {
                            ((Runnable) it.next()).run();
                        }
                        f55255c = true;
                    }
                } finally {
                }
            }
        }
        return m60823f(context).get();
    }

    /* renamed from: f */
    public static InterfaceC22223b m60823f(Context context) {
        if (f55254b == null) {
            synchronized (AbstractC18921a.class) {
                try {
                    if (f55254b == null) {
                        C14855c c14855cM60818a = m60818a();
                        c14855cM60818a.m52111k(context);
                        f55254b = AbstractC14871s.m52141a().m52147a(c14855cM60818a).m52148b();
                    }
                } finally {
                }
            }
        }
        return f55254b;
    }

    /* renamed from: g */
    public static String m60824g(Context context) {
        if (f55256d == null) {
            synchronized (AbstractC18921a.class) {
                try {
                    if (f55256d == null) {
                        String string = context.getResources().getString(AbstractC14834h.f43853n);
                        if (TextUtils.isEmpty(string)) {
                            String strM68272b = AbstractC21229m.m68272b(context, "ru.mail.libverify.server_id");
                            boolean zM52127c = m60818a().m52114n().m52127c();
                            if (TextUtils.isEmpty(strM68272b)) {
                                String pushSenderId = m60818a().m52108f(context).getPushSenderId();
                                if (TextUtils.isEmpty(pushSenderId)) {
                                    f55256d = "empty";
                                    if (zM52127c) {
                                        AbstractC15131a.m52857f("InternalFactory", "Libverify server id must be provided ether in an application Manifest or in libverify.xml (see VerificationFactory class javadoc)");
                                    } else {
                                        AbstractC15131a.m52853b("InternalFactory", "Libverify server id must be provided ether in an application Manifest or in libverify.xml (see VerificationFactory class javadoc)");
                                    }
                                } else {
                                    f55256d = pushSenderId;
                                }
                            } else if (strM68272b.startsWith("server_id:")) {
                                String strSubstring = strM68272b.substring(10);
                                if (TextUtils.isEmpty(strSubstring)) {
                                    f55256d = "empty";
                                    if (zM52127c) {
                                        AbstractC15131a.m52857f("InternalFactory", "Libverify server id provided in Manifest is illegal");
                                    } else {
                                        AbstractC15131a.m52853b("InternalFactory", "Libverify server id provided in Manifest is illegal");
                                    }
                                } else {
                                    f55256d = strSubstring;
                                }
                            } else {
                                f55256d = strM68272b;
                            }
                        } else {
                            f55256d = string;
                        }
                    }
                } finally {
                }
            }
        }
        return f55256d;
    }

    /* renamed from: h */
    public static boolean m60825h(Context context) {
        return AbstractC21152a.m68030a(context) || AbstractC14243c.m50313a(context);
    }
}
