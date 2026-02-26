package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.content.LocusId;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.collection.C1379b;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p482p2.C20011c;

/* renamed from: androidx.core.app.o */
/* loaded from: classes3.dex */
public class C1541o implements InterfaceC1537k {

    /* renamed from: a */
    public final Context f6115a;

    /* renamed from: b */
    public final Notification.Builder f6116b;

    /* renamed from: c */
    public final NotificationCompat.C1519d f6117c;

    /* renamed from: d */
    public RemoteViews f6118d;

    /* renamed from: e */
    public RemoteViews f6119e;

    /* renamed from: f */
    public final List f6120f = new ArrayList();

    /* renamed from: g */
    public final Bundle f6121g = new Bundle();

    /* renamed from: h */
    public int f6122h;

    /* renamed from: i */
    public RemoteViews f6123i;

    /* renamed from: androidx.core.app.o$a */
    public static class a {
        /* renamed from: a */
        public static Notification m6815a(Notification.Builder builder) {
            return builder.build();
        }

        /* renamed from: b */
        public static Notification.Builder m6816b(Notification.Builder builder, int i11) {
            return builder.setPriority(i11);
        }

        /* renamed from: c */
        public static Notification.Builder m6817c(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSubText(charSequence);
        }

        /* renamed from: d */
        public static Notification.Builder m6818d(Notification.Builder builder, boolean z11) {
            return builder.setUsesChronometer(z11);
        }
    }

    /* renamed from: androidx.core.app.o$b */
    public static class b {
        /* renamed from: a */
        public static Notification.Builder m6819a(Notification.Builder builder, boolean z11) {
            return builder.setShowWhen(z11);
        }
    }

    /* renamed from: androidx.core.app.o$c */
    public static class c {
        /* renamed from: a */
        public static Notification.Builder m6820a(Notification.Builder builder, Bundle bundle) {
            return builder.setExtras(bundle);
        }
    }

    /* renamed from: androidx.core.app.o$d */
    public static class d {
        /* renamed from: a */
        public static Notification.Builder m6821a(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        /* renamed from: b */
        public static Notification.Action.Builder m6822b(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        /* renamed from: c */
        public static Notification.Action.Builder m6823c(Notification.Action.Builder builder, android.app.RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        /* renamed from: d */
        public static Notification.Action m6824d(Notification.Action.Builder builder) {
            return builder.build();
        }

        /* renamed from: e */
        public static Notification.Action.Builder m6825e(int i11, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(i11, charSequence, pendingIntent);
        }

        /* renamed from: f */
        public static String m6826f(Notification notification) {
            return notification.getGroup();
        }

        /* renamed from: g */
        public static Notification.Builder m6827g(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        /* renamed from: h */
        public static Notification.Builder m6828h(Notification.Builder builder, boolean z11) {
            return builder.setGroupSummary(z11);
        }

        /* renamed from: i */
        public static Notification.Builder m6829i(Notification.Builder builder, boolean z11) {
            return builder.setLocalOnly(z11);
        }

        /* renamed from: j */
        public static Notification.Builder m6830j(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }
    }

    /* renamed from: androidx.core.app.o$e */
    public static class e {
        /* renamed from: a */
        public static Notification.Builder m6831a(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        /* renamed from: b */
        public static Notification.Builder m6832b(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        /* renamed from: c */
        public static Notification.Builder m6833c(Notification.Builder builder, int i11) {
            return builder.setColor(i11);
        }

        /* renamed from: d */
        public static Notification.Builder m6834d(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        /* renamed from: e */
        public static Notification.Builder m6835e(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }

        /* renamed from: f */
        public static Notification.Builder m6836f(Notification.Builder builder, int i11) {
            return builder.setVisibility(i11);
        }
    }

    /* renamed from: androidx.core.app.o$f */
    public static class f {
        /* renamed from: a */
        public static Notification.Action.Builder m6837a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        /* renamed from: b */
        public static Notification.Builder m6838b(Notification.Builder builder, Icon icon) {
            return builder.setLargeIcon(icon);
        }

        /* renamed from: c */
        public static Notification.Builder m6839c(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }
    }

    /* renamed from: androidx.core.app.o$g */
    public static class g {
        /* renamed from: a */
        public static Notification.Action.Builder m6840a(Notification.Action.Builder builder, boolean z11) {
            return builder.setAllowGeneratedReplies(z11);
        }

        /* renamed from: b */
        public static Notification.Builder m6841b(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        /* renamed from: c */
        public static Notification.Builder m6842c(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        /* renamed from: d */
        public static Notification.Builder m6843d(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        /* renamed from: e */
        public static Notification.Builder m6844e(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    /* renamed from: androidx.core.app.o$h */
    public static class h {
        /* renamed from: a */
        public static Notification.Builder m6845a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        /* renamed from: b */
        public static Notification.Builder m6846b(Notification.Builder builder, int i11) {
            return builder.setBadgeIconType(i11);
        }

        /* renamed from: c */
        public static Notification.Builder m6847c(Notification.Builder builder, boolean z11) {
            return builder.setColorized(z11);
        }

        /* renamed from: d */
        public static Notification.Builder m6848d(Notification.Builder builder, int i11) {
            return builder.setGroupAlertBehavior(i11);
        }

        /* renamed from: e */
        public static Notification.Builder m6849e(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        /* renamed from: f */
        public static Notification.Builder m6850f(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        /* renamed from: g */
        public static Notification.Builder m6851g(Notification.Builder builder, long j11) {
            return builder.setTimeoutAfter(j11);
        }
    }

    /* renamed from: androidx.core.app.o$i */
    public static class i {
        /* renamed from: a */
        public static Notification.Builder m6852a(Notification.Builder builder, Person person) {
            return builder.addPerson(person);
        }

        /* renamed from: b */
        public static Notification.Action.Builder m6853b(Notification.Action.Builder builder, int i11) {
            return builder.setSemanticAction(i11);
        }
    }

    /* renamed from: androidx.core.app.o$j */
    public static class j {
        /* renamed from: a */
        public static Notification.Builder m6854a(Notification.Builder builder, boolean z11) {
            return builder.setAllowSystemGeneratedContextualActions(z11);
        }

        /* renamed from: b */
        public static Notification.Builder m6855b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        /* renamed from: c */
        public static Notification.Action.Builder m6856c(Notification.Action.Builder builder, boolean z11) {
            return builder.setContextual(z11);
        }

        /* renamed from: d */
        public static Notification.Builder m6857d(Notification.Builder builder, Object obj) {
            return builder.setLocusId((LocusId) obj);
        }
    }

    /* renamed from: androidx.core.app.o$k */
    public static class k {
        /* renamed from: a */
        public static Notification.Action.Builder m6858a(Notification.Action.Builder builder, boolean z11) {
            return builder.setAuthenticationRequired(z11);
        }

        /* renamed from: b */
        public static Notification.Builder m6859b(Notification.Builder builder, int i11) {
            return builder.setForegroundServiceBehavior(i11);
        }
    }

    public C1541o(NotificationCompat.C1519d c1519d) {
        int i11;
        Object obj;
        this.f6117c = c1519d;
        Context context = c1519d.f6011a;
        this.f6115a = context;
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 26) {
            this.f6116b = h.m6845a(context, c1519d.f5999K);
        } else {
            this.f6116b = new Notification.Builder(c1519d.f6011a);
        }
        Notification notification = c1519d.f6007S;
        this.f6116b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, c1519d.f6019i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(c1519d.f6015e).setContentText(c1519d.f6016f).setContentInfo(c1519d.f6021k).setContentIntent(c1519d.f6017g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(c1519d.f6018h, (notification.flags & 128) != 0).setNumber(c1519d.f6022l).setProgress(c1519d.f6030t, c1519d.f6031u, c1519d.f6032v);
        if (i12 < 23) {
            Notification.Builder builder = this.f6116b;
            IconCompat iconCompat = c1519d.f6020j;
            builder.setLargeIcon(iconCompat == null ? null : iconCompat.m7031e());
        } else {
            Notification.Builder builder2 = this.f6116b;
            IconCompat iconCompat2 = c1519d.f6020j;
            f.m6838b(builder2, iconCompat2 == null ? null : iconCompat2.m7041o(context));
        }
        a.m6816b(a.m6818d(a.m6817c(this.f6116b, c1519d.f6027q), c1519d.f6025o), c1519d.f6023m);
        Iterator it = c1519d.f6012b.iterator();
        while (it.hasNext()) {
            m6810b((NotificationCompat.Action) it.next());
        }
        Bundle bundle = c1519d.f5992D;
        if (bundle != null) {
            this.f6121g.putAll(bundle);
        }
        int i13 = Build.VERSION.SDK_INT;
        this.f6118d = c1519d.f5996H;
        this.f6119e = c1519d.f5997I;
        b.m6819a(this.f6116b, c1519d.f6024n);
        d.m6829i(this.f6116b, c1519d.f6036z);
        d.m6827g(this.f6116b, c1519d.f6033w);
        d.m6830j(this.f6116b, c1519d.f6035y);
        d.m6828h(this.f6116b, c1519d.f6034x);
        this.f6122h = c1519d.f6004P;
        e.m6832b(this.f6116b, c1519d.f5991C);
        e.m6833c(this.f6116b, c1519d.f5993E);
        e.m6836f(this.f6116b, c1519d.f5994F);
        e.m6834d(this.f6116b, c1519d.f5995G);
        e.m6835e(this.f6116b, notification.sound, notification.audioAttributes);
        List listM6808e = i13 < 28 ? m6808e(m6809g(c1519d.f6013c), c1519d.f6010V) : c1519d.f6010V;
        if (listM6808e != null && !listM6808e.isEmpty()) {
            Iterator it2 = listM6808e.iterator();
            while (it2.hasNext()) {
                e.m6831a(this.f6116b, (String) it2.next());
            }
        }
        this.f6123i = c1519d.f5998J;
        if (c1519d.f6014d.size() > 0) {
            Bundle bundle2 = c1519d.m6644e().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i14 = 0; i14 < c1519d.f6014d.size(); i14++) {
                bundle4.putBundle(Integer.toString(i14), AbstractC1542p.m6860a((NotificationCompat.Action) c1519d.f6014d.get(i14)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            c1519d.m6644e().putBundle("android.car.EXTENSIONS", bundle2);
            this.f6121g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i15 = Build.VERSION.SDK_INT;
        if (i15 >= 23 && (obj = c1519d.f6009U) != null) {
            f.m6839c(this.f6116b, obj);
        }
        if (i15 >= 24) {
            c.m6820a(this.f6116b, c1519d.f5992D);
            g.m6844e(this.f6116b, c1519d.f6029s);
            RemoteViews remoteViews = c1519d.f5996H;
            if (remoteViews != null) {
                g.m6842c(this.f6116b, remoteViews);
            }
            RemoteViews remoteViews2 = c1519d.f5997I;
            if (remoteViews2 != null) {
                g.m6841b(this.f6116b, remoteViews2);
            }
            RemoteViews remoteViews3 = c1519d.f5998J;
            if (remoteViews3 != null) {
                g.m6843d(this.f6116b, remoteViews3);
            }
        }
        if (i15 >= 26) {
            h.m6846b(this.f6116b, c1519d.f6000L);
            h.m6849e(this.f6116b, c1519d.f6028r);
            h.m6850f(this.f6116b, c1519d.f6001M);
            h.m6851g(this.f6116b, c1519d.f6003O);
            h.m6848d(this.f6116b, c1519d.f6004P);
            if (c1519d.f5990B) {
                h.m6847c(this.f6116b, c1519d.f5989A);
            }
            if (!TextUtils.isEmpty(c1519d.f5999K)) {
                this.f6116b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i15 >= 28) {
            Iterator it3 = c1519d.f6013c.iterator();
            while (it3.hasNext()) {
                i.m6852a(this.f6116b, ((C1547u) it3.next()).m6871h());
            }
        }
        int i16 = Build.VERSION.SDK_INT;
        if (i16 >= 29) {
            j.m6854a(this.f6116b, c1519d.f6006R);
            j.m6855b(this.f6116b, NotificationCompat.C1518c.m6632a(null));
            C20011c c20011c = c1519d.f6002N;
            if (c20011c != null) {
                j.m6857d(this.f6116b, c20011c.m64301c());
            }
        }
        if (i16 >= 31 && (i11 = c1519d.f6005Q) != 0) {
            k.m6859b(this.f6116b, i11);
        }
        if (c1519d.f6008T) {
            if (this.f6117c.f6034x) {
                this.f6122h = 2;
            } else {
                this.f6122h = 1;
            }
            this.f6116b.setVibrate(null);
            this.f6116b.setSound(null);
            int i17 = notification.defaults & (-4);
            notification.defaults = i17;
            this.f6116b.setDefaults(i17);
            if (i16 >= 26) {
                if (TextUtils.isEmpty(this.f6117c.f6033w)) {
                    d.m6827g(this.f6116b, "silent");
                }
                h.m6848d(this.f6116b, this.f6122h);
            }
        }
    }

    /* renamed from: e */
    public static List m6808e(List list, List list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        C1379b c1379b = new C1379b(list.size() + list2.size());
        c1379b.addAll(list);
        c1379b.addAll(list2);
        return new ArrayList(c1379b);
    }

    /* renamed from: g */
    public static List m6809g(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1547u) it.next()).m6870g());
        }
        return arrayList;
    }

    @Override // androidx.core.app.InterfaceC1537k
    /* renamed from: a */
    public Notification.Builder mo6778a() {
        return this.f6116b;
    }

    /* renamed from: b */
    public final void m6810b(NotificationCompat.Action action) {
        int i11 = Build.VERSION.SDK_INT;
        IconCompat iconCompatM6606d = action.m6606d();
        Notification.Action.Builder builderM6837a = i11 >= 23 ? f.m6837a(iconCompatM6606d != null ? iconCompatM6606d.m7040n() : null, action.m6610h(), action.m6603a()) : d.m6825e(iconCompatM6606d != null ? iconCompatM6606d.m7032f() : 0, action.m6610h(), action.m6603a());
        if (action.m6607e() != null) {
            for (android.app.RemoteInput remoteInput : RemoteInput.m6719b(action.m6607e())) {
                d.m6823c(builderM6837a, remoteInput);
            }
        }
        Bundle bundle = action.m6605c() != null ? new Bundle(action.m6605c()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", action.m6604b());
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 24) {
            g.m6840a(builderM6837a, action.m6604b());
        }
        bundle.putInt("android.support.action.semanticAction", action.m6608f());
        if (i12 >= 28) {
            i.m6853b(builderM6837a, action.m6608f());
        }
        if (i12 >= 29) {
            j.m6856c(builderM6837a, action.m6612j());
        }
        if (i12 >= 31) {
            k.m6858a(builderM6837a, action.m6611i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", action.m6609g());
        d.m6822b(builderM6837a, bundle);
        d.m6821a(this.f6116b, d.m6824d(builderM6837a));
    }

    /* renamed from: c */
    public Notification m6811c() {
        Bundle bundleM6601a;
        RemoteViews remoteViewsM6700f;
        RemoteViews remoteViewsM6698d;
        NotificationCompat.AbstractC1521f abstractC1521f = this.f6117c.f6026p;
        if (abstractC1521f != null) {
            abstractC1521f.mo6613b(this);
        }
        RemoteViews remoteViewsM6699e = abstractC1521f != null ? abstractC1521f.m6699e(this) : null;
        Notification notificationM6812d = m6812d();
        if (remoteViewsM6699e != null) {
            notificationM6812d.contentView = remoteViewsM6699e;
        } else {
            RemoteViews remoteViews = this.f6117c.f5996H;
            if (remoteViews != null) {
                notificationM6812d.contentView = remoteViews;
            }
        }
        if (abstractC1521f != null && (remoteViewsM6698d = abstractC1521f.m6698d(this)) != null) {
            notificationM6812d.bigContentView = remoteViewsM6698d;
        }
        if (abstractC1521f != null && (remoteViewsM6700f = this.f6117c.f6026p.m6700f(this)) != null) {
            notificationM6812d.headsUpContentView = remoteViewsM6700f;
        }
        if (abstractC1521f != null && (bundleM6601a = NotificationCompat.m6601a(notificationM6812d)) != null) {
            abstractC1521f.mo6626a(bundleM6601a);
        }
        return notificationM6812d;
    }

    /* renamed from: d */
    public Notification m6812d() {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 26) {
            return a.m6815a(this.f6116b);
        }
        if (i11 >= 24) {
            Notification notificationM6815a = a.m6815a(this.f6116b);
            if (this.f6122h != 0) {
                if (d.m6826f(notificationM6815a) != null && (notificationM6815a.flags & 512) != 0 && this.f6122h == 2) {
                    m6814h(notificationM6815a);
                }
                if (d.m6826f(notificationM6815a) != null && (notificationM6815a.flags & 512) == 0 && this.f6122h == 1) {
                    m6814h(notificationM6815a);
                }
            }
            return notificationM6815a;
        }
        c.m6820a(this.f6116b, this.f6121g);
        Notification notificationM6815a2 = a.m6815a(this.f6116b);
        RemoteViews remoteViews = this.f6118d;
        if (remoteViews != null) {
            notificationM6815a2.contentView = remoteViews;
        }
        RemoteViews remoteViews2 = this.f6119e;
        if (remoteViews2 != null) {
            notificationM6815a2.bigContentView = remoteViews2;
        }
        RemoteViews remoteViews3 = this.f6123i;
        if (remoteViews3 != null) {
            notificationM6815a2.headsUpContentView = remoteViews3;
        }
        if (this.f6122h != 0) {
            if (d.m6826f(notificationM6815a2) != null && (notificationM6815a2.flags & 512) != 0 && this.f6122h == 2) {
                m6814h(notificationM6815a2);
            }
            if (d.m6826f(notificationM6815a2) != null && (notificationM6815a2.flags & 512) == 0 && this.f6122h == 1) {
                m6814h(notificationM6815a2);
            }
        }
        return notificationM6815a2;
    }

    /* renamed from: f */
    public Context m6813f() {
        return this.f6115a;
    }

    /* renamed from: h */
    public final void m6814h(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }
}
