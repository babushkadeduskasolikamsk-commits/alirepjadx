package androidx.core.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import androidx.core.util.AbstractC1614i;

/* renamed from: androidx.core.app.l */
/* loaded from: classes3.dex */
public class C1538l {

    /* renamed from: a */
    public final String f6092a;

    /* renamed from: b */
    public CharSequence f6093b;

    /* renamed from: c */
    public int f6094c;

    /* renamed from: d */
    public String f6095d;

    /* renamed from: e */
    public String f6096e;

    /* renamed from: f */
    public boolean f6097f;

    /* renamed from: g */
    public Uri f6098g;

    /* renamed from: h */
    public AudioAttributes f6099h;

    /* renamed from: i */
    public boolean f6100i;

    /* renamed from: j */
    public int f6101j;

    /* renamed from: k */
    public boolean f6102k;

    /* renamed from: l */
    public long[] f6103l;

    /* renamed from: m */
    public String f6104m;

    /* renamed from: n */
    public String f6105n;

    /* renamed from: o */
    public boolean f6106o;

    /* renamed from: p */
    public int f6107p;

    /* renamed from: q */
    public boolean f6108q;

    /* renamed from: r */
    public boolean f6109r;

    /* renamed from: androidx.core.app.l$a */
    public static class a {
        /* renamed from: a */
        public static boolean m6781a(NotificationChannel notificationChannel) {
            return notificationChannel.canBypassDnd();
        }

        /* renamed from: b */
        public static boolean m6782b(NotificationChannel notificationChannel) {
            return notificationChannel.canShowBadge();
        }

        /* renamed from: c */
        public static AudioAttributes m6783c(NotificationChannel notificationChannel) {
            return notificationChannel.getAudioAttributes();
        }

        /* renamed from: d */
        public static String m6784d(NotificationChannel notificationChannel) {
            return notificationChannel.getDescription();
        }

        /* renamed from: e */
        public static String m6785e(NotificationChannel notificationChannel) {
            return notificationChannel.getGroup();
        }

        /* renamed from: f */
        public static String m6786f(NotificationChannel notificationChannel) {
            return notificationChannel.getId();
        }

        /* renamed from: g */
        public static int m6787g(NotificationChannel notificationChannel) {
            return notificationChannel.getImportance();
        }

        /* renamed from: h */
        public static int m6788h(NotificationChannel notificationChannel) {
            return notificationChannel.getLightColor();
        }

        /* renamed from: i */
        public static int m6789i(NotificationChannel notificationChannel) {
            return notificationChannel.getLockscreenVisibility();
        }

        /* renamed from: j */
        public static CharSequence m6790j(NotificationChannel notificationChannel) {
            return notificationChannel.getName();
        }

        /* renamed from: k */
        public static Uri m6791k(NotificationChannel notificationChannel) {
            return notificationChannel.getSound();
        }

        /* renamed from: l */
        public static long[] m6792l(NotificationChannel notificationChannel) {
            return notificationChannel.getVibrationPattern();
        }

        /* renamed from: m */
        public static boolean m6793m(NotificationChannel notificationChannel) {
            return notificationChannel.shouldShowLights();
        }

        /* renamed from: n */
        public static boolean m6794n(NotificationChannel notificationChannel) {
            return notificationChannel.shouldVibrate();
        }
    }

    /* renamed from: androidx.core.app.l$b */
    public static class b {
        /* renamed from: a */
        public static boolean m6795a(NotificationChannel notificationChannel) {
            return notificationChannel.canBubble();
        }
    }

    /* renamed from: androidx.core.app.l$c */
    public static class c {
        /* renamed from: a */
        public static String m6796a(NotificationChannel notificationChannel) {
            return notificationChannel.getConversationId();
        }

        /* renamed from: b */
        public static String m6797b(NotificationChannel notificationChannel) {
            return notificationChannel.getParentChannelId();
        }

        /* renamed from: c */
        public static boolean m6798c(NotificationChannel notificationChannel) {
            return notificationChannel.isImportantConversation();
        }
    }

    public C1538l(String str, int i11) {
        this.f6097f = true;
        this.f6098g = Settings.System.DEFAULT_NOTIFICATION_URI;
        this.f6101j = 0;
        this.f6092a = (String) AbstractC1614i.m7168g(str);
        this.f6094c = i11;
        this.f6099h = Notification.AUDIO_ATTRIBUTES_DEFAULT;
    }

    /* renamed from: a */
    public String m6779a() {
        return this.f6096e;
    }

    /* renamed from: b */
    public int m6780b() {
        return this.f6094c;
    }

    public C1538l(NotificationChannel notificationChannel) {
        this(a.m6786f(notificationChannel), a.m6787g(notificationChannel));
        this.f6093b = a.m6790j(notificationChannel);
        this.f6095d = a.m6784d(notificationChannel);
        this.f6096e = a.m6785e(notificationChannel);
        this.f6097f = a.m6782b(notificationChannel);
        this.f6098g = a.m6791k(notificationChannel);
        this.f6099h = a.m6783c(notificationChannel);
        this.f6100i = a.m6793m(notificationChannel);
        this.f6101j = a.m6788h(notificationChannel);
        this.f6102k = a.m6794n(notificationChannel);
        this.f6103l = a.m6792l(notificationChannel);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 30) {
            this.f6104m = c.m6797b(notificationChannel);
            this.f6105n = c.m6796a(notificationChannel);
        }
        this.f6106o = a.m6781a(notificationChannel);
        this.f6107p = a.m6789i(notificationChannel);
        if (i11 >= 29) {
            this.f6108q = b.m6795a(notificationChannel);
        }
        if (i11 >= 30) {
            this.f6109r = c.m6798c(notificationChannel);
        }
    }
}
