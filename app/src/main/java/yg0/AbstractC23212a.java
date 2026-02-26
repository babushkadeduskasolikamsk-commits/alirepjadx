package yg0;

import android.content.Context;
import java.util.HashSet;
import jg0.InterfaceC17504c;
import ru.mail.libverify.api.AbstractC21064g;
import ru.mail.libverify.platform.core.PlatformCoreService;
import ru.mail.libverify.sms.IncomingCallReceiver;
import ru.mail.libverify.sms.IncomingSmsReceiver;
import ru.mail.libverify.utils.BatteryLevelReceiver;
import ru.mail.libverify.utils.SystemRestartReceiver;
import ru.mail.verify.core.utils.network.NetworkStateReceiver;

/* renamed from: yg0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC23212a {

    /* renamed from: a */
    public static final HashSet f69160a = new HashSet();

    /* renamed from: b */
    public static final HashSet f69161b = new HashSet();

    /* renamed from: c */
    public static final HashSet f69162c = new HashSet();

    /* renamed from: d */
    public static final HashSet f69163d = new HashSet();

    /* renamed from: e */
    public static final HashSet f69164e = new HashSet();

    /* renamed from: a */
    public static void m73544a(Context context, Object obj) {
        synchronized (AbstractC23212a.class) {
            try {
                PlatformCoreService platformCoreServiceM67481f = AbstractC21064g.m67481f(context);
                if (platformCoreServiceM67481f == null) {
                    return;
                }
                InterfaceC17504c utils = platformCoreServiceM67481f.getUtils();
                if (utils == null) {
                    return;
                }
                HashSet hashSet = f69161b;
                if (hashSet.remove(obj) && hashSet.isEmpty()) {
                    utils.mo57210b(context, IncomingCallReceiver.class);
                }
                HashSet hashSet2 = f69162c;
                if (hashSet2.remove(obj) && hashSet2.isEmpty()) {
                    utils.mo57210b(context, IncomingSmsReceiver.class);
                }
                HashSet hashSet3 = f69163d;
                if (hashSet3.remove(obj) && hashSet3.isEmpty()) {
                    utils.mo57210b(context, BatteryLevelReceiver.class);
                }
                HashSet hashSet4 = f69160a;
                if (hashSet4.remove(obj) && hashSet4.isEmpty()) {
                    NetworkStateReceiver.m68401e(context);
                }
                HashSet hashSet5 = f69164e;
                if (hashSet5.remove(obj) && hashSet5.isEmpty()) {
                    utils.mo57210b(context, SystemRestartReceiver.class);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public static void m73545b(Context context, Object obj, int i11) {
        InterfaceC17504c utils;
        PlatformCoreService platformCoreServiceM67481f = AbstractC21064g.m67481f(context);
        if (platformCoreServiceM67481f == null || (utils = platformCoreServiceM67481f.getUtils()) == null || i11 == 0) {
            return;
        }
        synchronized (AbstractC23212a.class) {
            if ((i11 & 1) == 1) {
                try {
                    HashSet hashSet = f69161b;
                    if (hashSet.add(obj) && hashSet.size() == 1) {
                        utils.mo57211c(context, IncomingCallReceiver.class);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if ((i11 & 4) == 4) {
                HashSet hashSet2 = f69162c;
                if (hashSet2.add(obj) && hashSet2.size() == 1) {
                    utils.mo57211c(context, IncomingSmsReceiver.class);
                }
            }
            if ((i11 & 8) == 8) {
                HashSet hashSet3 = f69160a;
                if (hashSet3.add(obj) && hashSet3.size() == 1) {
                    NetworkStateReceiver.m68402f(context);
                }
            }
            if ((i11 & 16) == 16) {
                HashSet hashSet4 = f69163d;
                if (hashSet4.add(obj) && hashSet4.size() == 1) {
                    utils.mo57211c(context, BatteryLevelReceiver.class);
                }
            }
            if ((i11 & 32) == 32) {
                HashSet hashSet5 = f69164e;
                if (hashSet5.add(obj) && hashSet5.size() == 1) {
                    utils.mo57211c(context, SystemRestartReceiver.class);
                }
            }
        }
    }
}
