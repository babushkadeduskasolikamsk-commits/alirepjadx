package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.p305io.FileUtils;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;

/* renamed from: io.appmetrica.analytics.impl.q6 */
/* loaded from: classes6.dex */
public final class C16524q6 {

    /* renamed from: a */
    public final C15982U9 f48377a;

    /* renamed from: b */
    public final C16349j6 f48378b;

    /* renamed from: c */
    public final Context f48379c;

    /* renamed from: d */
    public final C15958T9 f48380d;

    public C16524q6(Context context) {
        this(context, new C15982U9(), new C16349j6(), C15958T9.m54285a(context));
    }

    /* renamed from: a */
    public final void m55249a(C16061Xg c16061Xg) {
        boolean zMkdir;
        C16602t9 c16602t9M54286a;
        PrintWriter printWriter;
        File crashesDirectory = FileUtils.getCrashesDirectory(this.f48379c);
        this.f48378b.getClass();
        if (crashesDirectory == null) {
            return;
        }
        try {
            try {
                if (crashesDirectory.exists()) {
                    if (!crashesDirectory.isDirectory()) {
                        if (!crashesDirectory.delete()) {
                            return;
                        } else {
                            zMkdir = crashesDirectory.mkdir();
                        }
                    }
                    C16035We c16035We = c16061Xg.f47095e.f47798a;
                    String str = c16035We.f47023a.getAsInteger("PROCESS_CFG_PROCESS_ID") + "-" + c16035We.f47023a.getAsString("PROCESS_CFG_PROCESS_SESSION_ID");
                    c16602t9M54286a = this.f48380d.m54286a(str);
                    c16602t9M54286a.f48615a.lock();
                    c16602t9M54286a.f48616b.m54224a();
                    this.f48377a.getClass();
                    printWriter = new PrintWriter(new BufferedOutputStream(new FileOutputStream(new File(crashesDirectory, str))));
                    printWriter.write(new C16128ab(c16061Xg.f47091a, c16061Xg.f47095e, c16061Xg.f47094d).m54576k());
                    AbstractC16391kn.m55071a((Closeable) printWriter);
                    c16602t9M54286a.m55426c();
                    return;
                }
                zMkdir = crashesDirectory.mkdir();
                printWriter.write(new C16128ab(c16061Xg.f47091a, c16061Xg.f47095e, c16061Xg.f47094d).m54576k());
                AbstractC16391kn.m55071a((Closeable) printWriter);
                c16602t9M54286a.m55426c();
                return;
            } catch (Throwable unused) {
                AbstractC16391kn.m55071a((Closeable) printWriter);
                c16602t9M54286a.m55426c();
                return;
            }
            c16602t9M54286a.f48615a.lock();
            c16602t9M54286a.f48616b.m54224a();
            this.f48377a.getClass();
            printWriter = new PrintWriter(new BufferedOutputStream(new FileOutputStream(new File(crashesDirectory, str))));
        } catch (Throwable unused2) {
            printWriter = null;
        }
        if (!zMkdir) {
            return;
        }
        C16035We c16035We2 = c16061Xg.f47095e.f47798a;
        String str2 = c16035We2.f47023a.getAsInteger("PROCESS_CFG_PROCESS_ID") + "-" + c16035We2.f47023a.getAsString("PROCESS_CFG_PROCESS_SESSION_ID");
        c16602t9M54286a = this.f48380d.m54286a(str2);
    }

    public C16524q6(Context context, C15982U9 c15982u9, C16349j6 c16349j6, C15958T9 c15958t9) {
        this.f48379c = context;
        this.f48377a = c15982u9;
        this.f48378b = c16349j6;
        this.f48380d = c15958t9;
    }
}
