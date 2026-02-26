package ru.mail.libverify.p579m;

import android.database.Cursor;
import android.net.Uri;
import androidx.collection.C1399m;
import hh0.AbstractC15131a;
import java.util.ArrayList;
import java.util.Collections;
import ru.mail.libverify.p579m.C21166m;

/* renamed from: ru.mail.libverify.m.t */
/* loaded from: classes6.dex */
public final class RunnableC21173t implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Uri f62928a;

    /* renamed from: b */
    public final /* synthetic */ C21166m f62929b;

    public RunnableC21173t(C21166m c21166m, Uri uri) {
        this.f62929b = c21166m;
        this.f62928a = uri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.List] */
    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        ArrayList<C21155b> arrayList;
        Cursor cursorQuery;
        C21166m c21166m = this.f62929b;
        long jM5565l = c21166m.f62909d;
        c21166m.m68078q();
        AbstractC15131a.m52863l("SmsManager", "last id: %s -> %s", Long.valueOf(jM5565l), Long.valueOf(this.f62929b.f62909d));
        C21166m c21166m2 = this.f62929b;
        if (c21166m2.f62909d < jM5565l) {
            AbstractC15131a.m52861j("SmsManager", "last message ID was decreased (SMS deleted)");
            C21166m c21166m3 = this.f62929b;
            long j11 = c21166m3.f62909d;
            while (c21166m3.f62912g.m5569p() > 0) {
                C1399m c1399m = c21166m3.f62912g;
                if (c1399m.m5565l(c1399m.m5569p() - 1) <= j11) {
                    return;
                }
                C1399m c1399m2 = c21166m3.f62912g;
                c1399m2.m5568o(c1399m2.m5569p() - 1);
            }
            return;
        }
        if (c21166m2.f62906a.isEmpty()) {
            return;
        }
        Uri uri = this.f62928a;
        C21155b c21155b = null;
        Cursor cursorQuery2 = null;
        c21155b = null;
        c21155b = null;
        if (uri == null) {
            C21166m c21166m4 = this.f62929b;
            if (c21166m4.f62912g.m5569p() > 0) {
                jM5565l = c21166m4.f62912g.m5565l(0) - 1;
            }
            try {
                cursorQuery2 = c21166m4.f62907b.query(AbstractC21154a.f62873a, c21166m4.f62910e, "_id > " + jM5565l, null, c21166m4.f62911f);
            } catch (Exception e11) {
                AbstractC15131a.m52858g("SmsManager", "getLastMessages error", e11);
            }
            if (cursorQuery2 == null) {
                arrayList = Collections.EMPTY_LIST;
            } else {
                try {
                    ArrayList arrayList2 = new ArrayList();
                    C21159f c21159f = new C21159f(cursorQuery2);
                    while (c21159f.m68041c()) {
                        C21155b c21155bM68039a = c21159f.m68039a();
                        if (((C21166m.c) c21166m4.f62912g.m5562f(c21155bM68039a.m68033a())) != c21155bM68039a.m68036d()) {
                            arrayList2.add(c21155bM68039a);
                            c21166m4.f62912g.mo5566m(c21155bM68039a.m68033a(), c21155bM68039a.m68036d());
                        }
                    }
                } finally {
                }
            }
            AbstractC15131a.m52863l("SmsManager", "Got %s message(s), have some listeners.", Integer.valueOf(arrayList.size()));
            for (C21155b c21155b2 : arrayList) {
                c21155b2.m68036d().mo68081a(this.f62929b, c21155b2);
            }
            return;
        }
        if (!C21166m.f62905i.matcher(uri.toString()).matches()) {
            AbstractC15131a.m52861j("SmsManager", "Skip unwanted URI: " + this.f62928a.toString());
            return;
        }
        C21166m c21166m5 = this.f62929b;
        Uri uri2 = this.f62928a;
        c21166m5.getClass();
        try {
            cursorQuery = c21166m5.f62907b.query(uri2, c21166m5.f62910e, null, null, c21166m5.f62911f);
        } catch (Exception e12) {
            AbstractC15131a.m52858g("SmsManager", "getLastMessages error", e12);
            cursorQuery = null;
        }
        try {
            if (cursorQuery == null) {
                c21166m5.m68077p(uri2);
            } else {
                C21159f c21159f2 = new C21159f(cursorQuery);
                if (c21159f2.m68040b()) {
                    C21155b c21155bM68039a2 = c21159f2.m68039a();
                    if (((C21166m.c) c21166m5.f62912g.m5562f(c21155bM68039a2.m68033a())) != c21155bM68039a2.m68036d()) {
                        c21166m5.f62912g.mo5566m(c21155bM68039a2.m68033a(), c21155bM68039a2.m68036d());
                        cursorQuery.close();
                        c21155b = c21155bM68039a2;
                    }
                } else {
                    c21166m5.m68077p(uri2);
                }
            }
        } catch (Exception e13) {
            AbstractC15131a.m52858g("SmsManager", "getMessage error", e13);
        } finally {
        }
        if (c21155b == null) {
            AbstractC15131a.m52863l("SmsManager", "There is no message for %s (deleted?)", this.f62928a);
        } else {
            AbstractC15131a.m52861j("SmsManager", "Got message, have some listeners.");
            c21155b.m68036d().mo68081a(this.f62929b, c21155b);
        }
    }
}
