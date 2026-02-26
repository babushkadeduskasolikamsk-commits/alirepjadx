package androidx.core.app;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.os.Build;
import androidx.core.util.AbstractC1614i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: androidx.core.app.n */
/* loaded from: classes3.dex */
public class C1540n {

    /* renamed from: a */
    public final String f6110a;

    /* renamed from: b */
    public CharSequence f6111b;

    /* renamed from: c */
    public String f6112c;

    /* renamed from: d */
    public boolean f6113d;

    /* renamed from: e */
    public List f6114e;

    /* renamed from: androidx.core.app.n$a */
    public static class a {
        /* renamed from: a */
        public static List m6802a(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getChannels();
        }

        /* renamed from: b */
        public static String m6803b(NotificationChannel notificationChannel) {
            return notificationChannel.getGroup();
        }

        /* renamed from: c */
        public static String m6804c(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getId();
        }

        /* renamed from: d */
        public static CharSequence m6805d(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getName();
        }
    }

    /* renamed from: androidx.core.app.n$b */
    public static class b {
        /* renamed from: a */
        public static String m6806a(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getDescription();
        }

        /* renamed from: b */
        public static boolean m6807b(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.isBlocked();
        }
    }

    public C1540n(String str) {
        this.f6114e = Collections.EMPTY_LIST;
        this.f6110a = (String) AbstractC1614i.m7168g(str);
    }

    /* renamed from: a */
    public final List m6800a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            NotificationChannel notificationChannelM6799a = C1539m.m6799a(it.next());
            if (this.f6110a.equals(a.m6803b(notificationChannelM6799a))) {
                arrayList.add(new C1538l(notificationChannelM6799a));
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public boolean m6801b() {
        return this.f6113d;
    }

    public C1540n(NotificationChannelGroup notificationChannelGroup) {
        this(notificationChannelGroup, Collections.EMPTY_LIST);
    }

    public C1540n(NotificationChannelGroup notificationChannelGroup, List list) {
        this(a.m6804c(notificationChannelGroup));
        this.f6111b = a.m6805d(notificationChannelGroup);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 28) {
            this.f6112c = b.m6806a(notificationChannelGroup);
        }
        if (i11 >= 28) {
            this.f6113d = b.m6807b(notificationChannelGroup);
            this.f6114e = m6800a(a.m6802a(notificationChannelGroup));
        } else {
            this.f6114e = m6800a(list);
        }
    }
}
