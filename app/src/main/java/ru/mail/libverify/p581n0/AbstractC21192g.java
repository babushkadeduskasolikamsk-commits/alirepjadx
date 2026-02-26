package ru.mail.libverify.p581n0;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.app.NotificationCompat;
import com.alibaba.wireless.security.SecExceptionCode;
import java.util.Random;
import ru.mail.libverify.p589v.InterfaceC21275f;

/* renamed from: ru.mail.libverify.n0.g */
/* loaded from: classes6.dex */
public abstract class AbstractC21192g {

    /* renamed from: a */
    public int f62968a = 0;

    /* renamed from: b */
    public final Context f62969b;

    /* renamed from: ru.mail.libverify.n0.g$a */
    public static abstract class a {

        /* renamed from: c */
        public static final Random f62970c = new Random();

        /* renamed from: a */
        public final Intent f62971a;

        /* renamed from: b */
        public final Context f62972b;

        public a(Context context, Intent intent, String str) {
            this.f62971a = intent;
            this.f62972b = context;
            intent.setAction(str);
        }

        /* renamed from: a */
        public abstract PendingIntent mo68183a();

        /* renamed from: b */
        public final a m68184b(String str) {
            this.f62971a.putExtra("notification_id", str);
            return this;
        }
    }

    public AbstractC21192g(Context context) {
        this.f62969b = context;
    }

    /* renamed from: a */
    public abstract String mo68173a();

    /* renamed from: b */
    public void mo68174b(NotificationCompat.C1519d c1519d, InterfaceC21275f interfaceC21275f) {
        boolean zMo68180h = mo68180h();
        if (zMo68180h || !mo68181i()) {
            c1519d.m6660v(2);
        } else {
            c1519d.m6660v(0);
        }
        c1519d.m6659u(zMo68180h);
        c1519d.m6652n(0);
        c1519d.m6657s(true);
        c1519d.m6646h("msg");
        if (mo68181i()) {
            c1519d.m6634A(null);
            c1519d.m6656r(-1, 0, 0);
        } else {
            c1519d.m6634A(mo68178f());
            c1519d.m6656r(-1, SecExceptionCode.SEC_ERROR_SIMULATORDETECT, SecExceptionCode.SEC_ERROR_SIMULATORDETECT);
        }
    }

    /* renamed from: c */
    public abstract EnumC21191f mo68175c();

    /* renamed from: d */
    public abstract Long mo68176d();

    /* renamed from: e */
    public final int m68177e() {
        return this.f62968a;
    }

    /* renamed from: f */
    public abstract Uri mo68178f();

    /* renamed from: g */
    public abstract String mo68179g();

    /* renamed from: h */
    public abstract boolean mo68180h();

    /* renamed from: i */
    public abstract boolean mo68181i();

    /* renamed from: j */
    public final void m68182j() {
        this.f62968a++;
    }
}
