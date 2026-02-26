package gg0;

import android.content.Context;
import gg0.C14845h;
import gg0.C14845h.c;
import hg0.C15122a;
import hg0.C15124c;
import java.io.File;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.p585r.C21236a;
import tg0.C21860c;
import wg0.C22755a;

/* renamed from: gg0.d */
/* loaded from: classes6.dex */
public final class C14841d {

    /* renamed from: b */
    public static final C14841d f43872b = new C14841d();

    /* renamed from: a */
    public C14845h.c f43873a;

    /* renamed from: a */
    public static C14841d m52046a() {
        return f43872b;
    }

    /* renamed from: b */
    public final synchronized void m52047b(Context context, C14842e c14842e) {
        if (this.f43873a != null) {
            return;
        }
        File file = new File(context.getFilesDir(), "libverify_omicron");
        AbstractC14840c abstractC14840c = c14842e.f43878d;
        C21236a c21236a = new C21236a(file, abstractC14840c);
        C21860c c21860c = new C21860c(c14842e.f43875a, abstractC14840c);
        C22755a c22755a = new C22755a(context.getSharedPreferences("ru_mail_libverify_omicron_".concat("timetable"), 0), c14842e.f43882h);
        C14847j c14847j = new C14847j(context.getSharedPreferences("ru_mail_libverify_omicron_".concat("session_counter"), 0), AbstractC21229m.m68271a(context));
        c14847j.m52084c();
        c14842e.f43877c.add(new C15122a(context));
        c14842e.f43877c.add(new C15124c(c14847j));
        C14845h.c cVar = new C14845h(c21236a, c21860c, c22755a, c14842e.f43882h, c14842e.f43883i).new c(c14842e);
        this.f43873a = cVar;
        cVar.m52077c();
    }

    /* renamed from: c */
    public final boolean m52048c() {
        C14838a c14838aM52076b;
        synchronized (this) {
            C14845h.c cVar = this.f43873a;
            if (cVar == null) {
                throw new IllegalStateException("Trying to access latest data before method 'init' called");
            }
            c14838aM52076b = cVar.m52076b();
        }
        return c14838aM52076b.m52033b();
    }

    /* renamed from: d */
    public final synchronized void m52049d() {
        C14845h.c cVar = this.f43873a;
        if (cVar == null) {
            throw new IllegalStateException("Should be called after 'init' method");
        }
        cVar.m52079e();
        this.f43873a.m52077c();
    }
}
