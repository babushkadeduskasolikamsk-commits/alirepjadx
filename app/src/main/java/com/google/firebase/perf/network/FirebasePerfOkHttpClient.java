package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import c50.C3613k;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import okhttp3.AbstractC19689b0;
import okhttp3.C19687a0;
import okhttp3.C19730t;
import okhttp3.C19767v;
import okhttp3.C19770y;
import okhttp3.InterfaceC19693e;
import okhttp3.InterfaceC19694f;
import x40.C22913g;
import z40.AbstractC23333h;
import z40.C23332g;

/* loaded from: classes.dex */
public class FirebasePerfOkHttpClient {
    /* renamed from: a */
    public static void m43836a(C19687a0 c19687a0, C22913g c22913g, long j11, long j12) {
        C19770y c19770yM62857S = c19687a0.m62857S();
        if (c19770yM62857S == null) {
            return;
        }
        c22913g.m72589w(c19770yM62857S.m63666l().m63312x().toString());
        c22913g.m72579j(c19770yM62857S.m63662h());
        if (c19770yM62857S.m63655a() != null) {
            long jContentLength = c19770yM62857S.m63655a().contentLength();
            if (jContentLength != -1) {
                c22913g.m72582m(jContentLength);
            }
        }
        AbstractC19689b0 abstractC19689b0M62859a = c19687a0.m62859a();
        if (abstractC19689b0M62859a != null) {
            long jMo29879g = abstractC19689b0M62859a.mo29879g();
            if (jMo29879g != -1) {
                c22913g.m72585p(jMo29879g);
            }
            C19767v c19767vMo29880h = abstractC19689b0M62859a.mo29880h();
            if (c19767vMo29880h != null) {
                c22913g.m72584o(c19767vMo29880h.toString());
            }
        }
        c22913g.m72580k(c19687a0.m62863g());
        c22913g.m72583n(j11);
        c22913g.m72587u(j12);
        c22913g.m72575b();
    }

    @Keep
    public static void enqueue(InterfaceC19693e interfaceC19693e, InterfaceC19694f interfaceC19694f) {
        Timer timer = new Timer();
        interfaceC19693e.mo62952Y0(new C23332g(interfaceC19694f, C3613k.m15724k(), timer, timer.m43863e()));
    }

    @Keep
    public static C19687a0 execute(InterfaceC19693e interfaceC19693e) throws IOException {
        C22913g c22913gM72571c = C22913g.m72571c(C3613k.m15724k());
        Timer timer = new Timer();
        long jM43863e = timer.m43863e();
        try {
            C19687a0 c19687a0Execute = interfaceC19693e.execute();
            m43836a(c19687a0Execute, c22913gM72571c, jM43863e, timer.m43861c());
            return c19687a0Execute;
        } catch (IOException e11) {
            C19770y c19770yMo62953b = interfaceC19693e.mo62953b();
            if (c19770yMo62953b != null) {
                C19730t c19730tM63666l = c19770yMo62953b.m63666l();
                if (c19730tM63666l != null) {
                    c22913gM72571c.m72589w(c19730tM63666l.m63312x().toString());
                }
                if (c19770yMo62953b.m63662h() != null) {
                    c22913gM72571c.m72579j(c19770yMo62953b.m63662h());
                }
            }
            c22913gM72571c.m72583n(jM43863e);
            c22913gM72571c.m72587u(timer.m43861c());
            AbstractC23333h.m73855d(c22913gM72571c);
            throw e11;
        }
    }
}
