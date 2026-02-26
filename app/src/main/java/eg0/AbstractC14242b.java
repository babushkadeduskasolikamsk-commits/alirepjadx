package eg0;

import android.content.Context;
import java.util.HashSet;
import ru.mail.verify.core.utils.network.NetworkStateReceiver;

/* renamed from: eg0.b */
/* loaded from: classes6.dex */
public abstract class AbstractC14242b {

    /* renamed from: a */
    public static final HashSet f42070a = new HashSet();

    /* renamed from: a */
    public static void m50311a(Context context, Object obj) {
        synchronized (AbstractC14242b.class) {
            try {
                HashSet hashSet = f42070a;
                if (hashSet.remove(obj) && hashSet.isEmpty()) {
                    NetworkStateReceiver.m68401e(context);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public static void m50312b(Context context, Object obj, int i11) {
        if (i11 == 0) {
            return;
        }
        synchronized (AbstractC14242b.class) {
            if ((i11 & 1) == 1) {
                try {
                    HashSet hashSet = f42070a;
                    if (hashSet.add(obj) && hashSet.size() == 1) {
                        NetworkStateReceiver.m68402f(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
