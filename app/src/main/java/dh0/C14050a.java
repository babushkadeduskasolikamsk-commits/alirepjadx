package dh0;

import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import hh0.AbstractC15131a;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import ru.mail.libverify.p580n.EnumC21175a;
import ru.mail.libverify.p580n.InterfaceC21180f;
import xf0.InterfaceC22983a;

/* renamed from: dh0.a */
/* loaded from: classes6.dex */
public final class C14050a {

    /* renamed from: a */
    public final InterfaceC22983a f41583a;

    /* renamed from: b */
    public final InterfaceC21180f f41584b;

    public C14050a(InterfaceC22983a interfaceC22983a, InterfaceC21180f interfaceC21180f) {
        this.f41583a = interfaceC22983a;
        this.f41584b = interfaceC21180f;
    }

    /* renamed from: a */
    public final void m49696a() {
        if (Build.VERSION.SDK_INT >= 24) {
            long jMo72843b = this.f41583a.mo72843b();
            long jUptimeMillis = SystemClock.uptimeMillis();
            long j11 = jMo72843b - jUptimeMillis;
            long startUptimeMillis = Process.getStartUptimeMillis();
            AbstractC15131a.m52853b(C14050a.class.getName(), "uptime: " + jUptimeMillis + "ms");
            String name = C14050a.class.getName();
            StringBuilder sb2 = new StringBuilder("bootTime: ");
            Locale locale = Locale.US;
            sb2.append(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", locale).format(Long.valueOf(j11)));
            AbstractC15131a.m52853b(name, sb2.toString());
            AbstractC15131a.m52853b(C14050a.class.getName(), "appStartTime: " + startUptimeMillis + "ms");
            long j12 = j11 + startUptimeMillis;
            long j13 = jMo72843b - j12;
            AbstractC15131a.m52853b(C14050a.class.getName(), "appRealStartTime: " + new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", locale).format(Long.valueOf(j12)));
            AbstractC15131a.m52853b(C14050a.class.getName(), "currentTime: " + new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", locale).format(Long.valueOf(jMo72843b)));
            AbstractC15131a.m52853b(C14050a.class.getName(), "startTime: " + j13 + "ms");
            InterfaceC21180f interfaceC21180f = this.f41584b;
            EnumC21175a enumC21175a = EnumC21175a.INIT_TIME;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            interfaceC21180f.mo68155a(enumC21175a, j13, new Pair[0]);
        }
    }
}
