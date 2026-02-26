package ru.mail.libverify.notifications;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.RingtoneManager;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.app.C1547u;
import androidx.core.app.NotificationCompat;
import androidx.core.content.p021pm.ShortcutInfoCompat;
import androidx.core.content.p021pm.ShortcutManagerCompat;
import androidx.core.graphics.drawable.IconCompat;
import eh0.C14254a;
import gf0.AbstractC14829c;
import gf0.AbstractC14834h;
import hh0.AbstractC15131a;
import ru.mail.libverify.notifications.AbstractC21207h;
import ru.mail.libverify.p571g.C21128b;
import ru.mail.libverify.p581n0.EnumC21191f;
import ru.mail.libverify.p589v.InterfaceC21275f;

/* renamed from: ru.mail.libverify.notifications.n */
/* loaded from: classes6.dex */
public final class C21213n extends AbstractC21207h {

    /* renamed from: c */
    public final C21128b f63008c;

    /* renamed from: d */
    public final boolean f63009d;

    public C21213n(Context context, C21128b c21128b, boolean z11) {
        super(context);
        this.f63008c = c21128b;
        this.f63009d = z11;
    }

    /* renamed from: k */
    public static Bitmap m68219k(InterfaceC21275f interfaceC21275f, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Bitmap bitmapMo68359a = interfaceC21275f.mo68359a(str);
            if (bitmapMo68359a != null) {
                return bitmapMo68359a;
            }
            AbstractC15131a.m52861j("SmsCodeNotification", "Not found bitmap to show small image notification");
            return null;
        } catch (Exception e11) {
            AbstractC15131a.m52858g("SmsCodeNotification", "Failed to show image small image.", e11);
            return null;
        }
    }

    @Override // ru.mail.libverify.p581n0.AbstractC21192g
    /* renamed from: a */
    public final String mo68173a() {
        return mo68181i() ? this.f62969b.getString(AbstractC14834h.f43849j) : this.f62969b.getString(AbstractC14834h.f43846g);
    }

    @Override // ru.mail.libverify.p581n0.AbstractC21192g
    /* renamed from: b */
    public final void mo68174b(NotificationCompat.C1519d c1519d, InterfaceC21275f interfaceC21275f) {
        super.mo68174b(c1519d, interfaceC21275f);
        C21128b.a aVarM67936g = this.f63008c.m67936g();
        if (!TextUtils.isEmpty(aVarM67936g.m67951l())) {
            NotificationCompat.C1519d c1519d2 = new NotificationCompat.C1519d(this.f62969b, this.f62969b.getString(mo68181i() ? AbstractC14834h.f43849j : AbstractC14834h.f43846g));
            c1519d2.m6651m(aVarM67936g.m67947h());
            c1519d2.m6650l(aVarM67936g.m67951l());
            c1519d2.m6636C(aVarM67936g.m67951l());
            c1519d2.m6639F(this.f63008c.m67935f());
            c1519d2.m6649k(PendingIntent.getActivity(this.f62969b, 0, new Intent(), new C14254a().m50328c().m50326a()));
            int i11 = AbstractC14829c.f43811a;
            String string = this.f62969b.getString(AbstractC14834h.f43851l);
            if (!TextUtils.isEmpty(string)) {
                int identifier = this.f62969b.getResources().getIdentifier(string, null, this.f62969b.getPackageName());
                if (identifier > 0) {
                    i11 = identifier;
                } else {
                    AbstractC15131a.m52859h("SmsCodeNotification", "Resource id not found for icon name %s", string);
                }
            }
            c1519d2.m6664z(i11);
            c1519d2.m6653o(new AbstractC21207h.a(this.f62969b, "action_delete").m68184b(this.f63008c.m67934e()).mo68183a());
            c1519d2.m6649k(new AbstractC21207h.c(this.f62969b).m68184b(this.f63008c.m67934e()).mo68183a());
            m68220l(c1519d2, aVarM67936g.m67961v(), aVarM67936g.m67947h(), aVarM67936g.m67951l(), interfaceC21275f);
            c1519d.m6661w(c1519d2.m6642c());
        }
        c1519d.m6651m(aVarM67936g.m67947h());
        c1519d.m6650l(aVarM67936g.m67956q());
        c1519d.m6636C(aVarM67936g.m67956q());
        c1519d.m6639F(this.f63008c.m67935f());
        c1519d.m6649k(PendingIntent.getActivity(this.f62969b, 0, new Intent(), new C14254a().m50328c().m50326a()));
        int i12 = AbstractC14829c.f43811a;
        String string2 = this.f62969b.getString(AbstractC14834h.f43851l);
        if (!TextUtils.isEmpty(string2)) {
            int identifier2 = this.f62969b.getResources().getIdentifier(string2, null, this.f62969b.getPackageName());
            if (identifier2 > 0) {
                i12 = identifier2;
            } else {
                AbstractC15131a.m52859h("SmsCodeNotification", "Resource id not found for icon name %s", string2);
            }
        }
        c1519d.m6664z(i12);
        c1519d.m6653o(new AbstractC21207h.a(this.f62969b, "action_delete").m68184b(this.f63008c.m67934e()).mo68183a());
        c1519d.m6649k(new AbstractC21207h.c(this.f62969b).m68184b(this.f63008c.m67934e()).mo68183a());
        m68220l(c1519d, aVarM67936g.m67961v(), aVarM67936g.m67947h(), aVarM67936g.m67956q(), interfaceC21275f);
    }

    @Override // ru.mail.libverify.p581n0.AbstractC21192g
    /* renamed from: c */
    public final EnumC21191f mo68175c() {
        return EnumC21191f.SMS_CODE;
    }

    @Override // ru.mail.libverify.p581n0.AbstractC21192g
    /* renamed from: d */
    public final Long mo68176d() {
        if (this.f63008c.m67933d() == null || this.f63008c.m67933d().longValue() == 0) {
            AbstractC15131a.m52855d("SmsCodeNotification", "notification hold timeout %s", this.f63008c.m67933d());
            return null;
        }
        long jAbs = Math.abs(System.currentTimeMillis() - this.f63008c.m67938i());
        if (jAbs > 1800000) {
            AbstractC15131a.m52855d("SmsCodeNotification", "notification %s, outdated by server timeout (%d)", this.f63008c.m67934e(), Long.valueOf(jAbs));
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f63008c.m67935f();
        if (jCurrentTimeMillis < 0) {
            AbstractC15131a.m52855d("SmsCodeNotification", "notification %s, outdated by local timeout (%d)", this.f63008c.m67934e(), Long.valueOf(jCurrentTimeMillis));
            return null;
        }
        long jMin = Math.min(this.f63008c.m67933d().longValue(), 120000L) - jCurrentTimeMillis;
        AbstractC15131a.m52863l("SmsCodeNotification", "notification %s, local diff %d, server diff %d, ongoing timeout %d", this.f63008c.m67934e(), Long.valueOf(jCurrentTimeMillis), Long.valueOf(jAbs), Long.valueOf(jMin));
        if (jMin > 0) {
            return Long.valueOf(jMin);
        }
        return null;
    }

    @Override // ru.mail.libverify.p581n0.AbstractC21192g
    /* renamed from: f */
    public final Uri mo68178f() {
        return RingtoneManager.getDefaultUri(2);
    }

    @Override // ru.mail.libverify.p581n0.AbstractC21192g
    /* renamed from: g */
    public final String mo68179g() {
        return this.f63008c.m67934e();
    }

    @Override // ru.mail.libverify.p581n0.AbstractC21192g
    /* renamed from: h */
    public final boolean mo68180h() {
        boolean z11 = mo68176d() != null;
        AbstractC15131a.m52863l("SmsCodeNotification", "is ongoing result: %s", Boolean.valueOf(z11));
        return z11;
    }

    @Override // ru.mail.libverify.p581n0.AbstractC21192g
    /* renamed from: i */
    public final boolean mo68181i() {
        return this.f63009d || m68177e() >= 1;
    }

    /* renamed from: l */
    public final void m68220l(NotificationCompat.C1519d c1519d, boolean z11, String str, String str2, InterfaceC21275f interfaceC21275f) {
        IconCompat iconCompatM7028c;
        if (TextUtils.isEmpty(this.f63008c.m67939j()) || !z11) {
            c1519d.m6635B(new NotificationCompat.C1517b().m6627h(str2));
            Bitmap bitmapM68219k = m68219k(interfaceC21275f, this.f63008c.m67939j());
            if (bitmapM68219k != null) {
                c1519d.m6655q(bitmapM68219k);
                return;
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1547u.c cVar = new C1547u.c();
        cVar.m6878c(str);
        Bitmap bitmapM68219k2 = m68219k(interfaceC21275f, this.f63008c.m67939j());
        if (bitmapM68219k2 != null) {
            iconCompatM7028c = IconCompat.m7028c(bitmapM68219k2);
            cVar.m6877b(iconCompatM7028c);
        } else {
            iconCompatM7028c = null;
        }
        C1547u c1547uM6876a = cVar.m6876a();
        NotificationCompat.C1520e c1520e = new NotificationCompat.C1520e(c1547uM6876a);
        ShortcutInfoCompat.C1568b c1568bM6962h = new ShortcutInfoCompat.C1568b(this.f62969b, str).m6956b(iconCompatM7028c).m6960f(c1547uM6876a).m6959e(true).m6962h(str);
        Context context = this.f62969b;
        String strM67934e = this.f63008c.m67934e();
        Intent intent = new Intent(context, (Class<?>) SmsCodeNotificationActivity.class);
        intent.setAction("android.intent.action.VIEW");
        intent.setFlags(335544320);
        intent.putExtra("notification_id", strM67934e);
        ShortcutInfoCompat shortcutInfoCompatM6955a = c1568bM6962h.m6957c(intent).m6955a();
        c1520e.m6669h(new NotificationCompat.C1520e.e(str2, jCurrentTimeMillis, c1547uM6876a));
        c1519d.m6641b(c1547uM6876a).m6662x(shortcutInfoCompatM6955a).m6635B(c1520e);
        ShortcutManagerCompat.m6968f(this.f62969b, shortcutInfoCompatM6955a);
    }

    /* renamed from: m */
    public final C21128b m68221m() {
        return this.f63008c;
    }
}
