package ru.mail.libverify.p581n0;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import androidx.core.content.p021pm.ShortcutManagerCompat;
import hh0.AbstractC15131a;
import ih0.InterfaceC15398a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.mail.libverify.notifications.C21213n;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;
import ru.mail.libverify.p589v.InterfaceC21275f;
import uf0.InterfaceC22225d;
import wf0.InterfaceC22748a;

/* renamed from: ru.mail.libverify.n0.b */
/* loaded from: classes6.dex */
public final class C21187b implements InterfaceC21186a {

    /* renamed from: a */
    public final Context f62951a;

    /* renamed from: b */
    public final InterfaceC15398a f62952b;

    /* renamed from: c */
    public final InterfaceC22225d f62953c;

    /* renamed from: d */
    public final AbstractC21193h f62954d;

    /* renamed from: e */
    public final InterfaceC22748a f62955e;

    /* renamed from: f */
    public final InterfaceC21275f f62956f;

    /* renamed from: g */
    public final Lazy f62957g = LazyKt.lazy(new b());

    /* renamed from: h */
    public final HashMap f62958h = new HashMap();

    /* renamed from: ru.mail.libverify.n0.b$a */
    public static final class a {
        /* renamed from: a */
        public static Notification m68171a(Context context, String str) {
            for (StatusBarNotification statusBarNotification : ((NotificationManager) context.getSystemService("notification")).getActiveNotifications()) {
                if (Intrinsics.areEqual(statusBarNotification.getTag(), str)) {
                    return statusBarNotification.getNotification();
                }
            }
            return null;
        }
    }

    /* renamed from: ru.mail.libverify.n0.b$b */
    public static final class b extends Lambda implements Function0<NotificationManager> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final NotificationManager invoke() {
            return (NotificationManager) C21187b.this.f62951a.getSystemService("notification");
        }
    }

    public C21187b(Context context, InterfaceC15398a interfaceC15398a, InterfaceC22225d interfaceC22225d, AbstractC21193h abstractC21193h, InterfaceC22748a interfaceC22748a, InterfaceC21275f interfaceC21275f) {
        this.f62951a = context;
        this.f62952b = interfaceC15398a;
        this.f62953c = interfaceC22225d;
        this.f62954d = abstractC21193h;
        this.f62955e = interfaceC22748a;
        this.f62956f = interfaceC21275f;
    }

    /* renamed from: e */
    public static final void m68168e(C21187b c21187b, AbstractC21192g abstractC21192g) {
        c21187b.m68170g(abstractC21192g);
        AbstractC15131a.m52863l("NotificationBarManager", "ongoing timeout for %s expired, silent = %s, ongoing = %s", abstractC21192g.mo68179g(), Boolean.valueOf(abstractC21192g.mo68181i()), Boolean.valueOf(abstractC21192g.mo68180h()));
    }

    @Override // ru.mail.libverify.p581n0.InterfaceC21186a
    /* renamed from: a */
    public final void mo68162a(C21213n c21213n, String str) {
        HashMap map = this.f62958h;
        Object hashSet = map.get(str);
        if (hashSet == null) {
            hashSet = new HashSet();
            map.put(str, hashSet);
        }
        ((HashSet) hashSet).add(c21213n.mo68179g());
        mo68165b(c21213n);
    }

    @Override // ru.mail.libverify.p581n0.InterfaceC21186a
    /* renamed from: b */
    public final void mo68164b(String str) {
        this.f62955e.mo68213b(str);
        m68169f(EnumC21191f.CONTENT, str);
        m68169f(EnumC21191f.SMS_CODE, str);
    }

    /* renamed from: f */
    public final void m68169f(EnumC21191f enumC21191f, String str) {
        try {
            AbstractC15131a.m52855d("NotificationBarManager", "cancel tag %s id %d", str, Integer.valueOf(enumC21191f.ordinal()));
            ((NotificationManager) this.f62957g.getValue()).cancel(str, enumC21191f.ordinal());
            if (Build.VERSION.SDK_INT >= 26) {
                ShortcutManagerCompat.m6969g(this.f62951a);
            }
        } catch (NullPointerException e11) {
            AbstractC15131a.m52858g("NotificationBarManager", "cancel", e11);
        } catch (SecurityException e12) {
            AbstractC15131a.m52858g("NotificationBarManager", "cancel", e12);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007e  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m68170g(ru.mail.libverify.p581n0.AbstractC21192g r15) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mail.libverify.p581n0.C21187b.m68170g(ru.mail.libverify.n0.g):void");
    }

    @Override // ru.mail.libverify.p581n0.InterfaceC21186a
    /* renamed from: b */
    public final void mo68163b() {
        if (Build.VERSION.SDK_INT < 23) {
            this.f62955e.clear();
            return;
        }
        Iterator it = this.f62955e.mo68209a().entrySet().iterator();
        while (it.hasNext()) {
            AbstractC21192g abstractC21192g = (AbstractC21192g) ((Map.Entry) it.next()).getValue();
            if (a.m68171a(this.f62951a, abstractC21192g.mo68179g()) != null) {
                mo68165b(abstractC21192g);
            } else {
                mo68164b(abstractC21192g.mo68179g());
            }
        }
    }

    @Override // ru.mail.libverify.p581n0.InterfaceC21186a
    /* renamed from: a */
    public final void mo68161a(String str) {
        HashSet hashSet = (HashSet) this.f62958h.get(str);
        if (hashSet == null) {
            return;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            mo68164b(str2);
            HashSet hashSet2 = (HashSet) this.f62958h.get(str);
            if (hashSet2 != null) {
                hashSet2.remove(str2);
            }
        }
    }

    @Override // ru.mail.libverify.p581n0.InterfaceC21186a
    /* renamed from: b */
    public final void mo68165b(final AbstractC21192g abstractC21192g) {
        Long lMo68176d;
        AbstractC15131a.m52863l("NotificationBarManager", "show notification %s", abstractC21192g.mo68179g());
        this.f62955e.mo68211a(abstractC21192g.mo68179g(), abstractC21192g);
        m68170g(abstractC21192g);
        if (!abstractC21192g.mo68180h() || (lMo68176d = abstractC21192g.mo68176d()) == null) {
            return;
        }
        long jLongValue = lMo68176d.longValue();
        AbstractC15131a.m52863l("NotificationBarManager", "notification %s ongoing timeout %d", abstractC21192g.mo68179g(), Long.valueOf(jLongValue));
        this.f62952b.mo53461a(AbstractC21235e.m68296b(EnumC21234a.NOTIFICATION_BAR_MANAGER_ONGOING_NOTIFICATION_SHOWN, abstractC21192g.mo68179g(), Long.valueOf(jLongValue)));
        this.f62953c.mo52130a().postDelayed(new Runnable() { // from class: ru.mail.libverify.n0.d
            @Override // java.lang.Runnable
            public final void run() {
                C21187b.m68168e(this.f62960a, abstractC21192g);
            }
        }, jLongValue);
    }

    @Override // ru.mail.libverify.p581n0.InterfaceC21186a
    /* renamed from: a */
    public final void mo68160a() {
        this.f62955e.clear();
        try {
            AbstractC15131a.m52853b("NotificationBarManager", "cancel all");
            ((NotificationManager) this.f62957g.getValue()).cancelAll();
            if (Build.VERSION.SDK_INT >= 26) {
                ShortcutManagerCompat.m6969g(this.f62951a);
            }
        } catch (NullPointerException e11) {
            AbstractC15131a.m52858g("NotificationBarManager", "cancel all", e11);
        } catch (SecurityException e12) {
            AbstractC15131a.m52858g("NotificationBarManager", "cancel all", e12);
        }
    }
}
