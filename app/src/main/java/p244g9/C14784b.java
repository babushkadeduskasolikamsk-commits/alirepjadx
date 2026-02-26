package p244g9;

import java.lang.Thread;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: g9.b */
/* loaded from: classes4.dex */
public class C14784b implements Thread.UncaughtExceptionHandler {

    /* renamed from: c */
    public static C14784b f43701c = new C14784b();

    /* renamed from: a */
    public Thread.UncaughtExceptionHandler f43702a;

    /* renamed from: b */
    public List f43703b = Collections.synchronizedList(new ArrayList());

    /* renamed from: b */
    public static C14784b m51949b() {
        return f43701c;
    }

    /* renamed from: a */
    public void m51950a(InterfaceC14785c interfaceC14785c) {
        this.f43703b.add(interfaceC14785c);
    }

    /* renamed from: c */
    public void m51951c() {
        this.f43702a = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) {
        for (int i11 = 0; i11 < this.f43703b.size(); i11++) {
            try {
                ((InterfaceC14785c) this.f43703b.get(i11)).mo51952b(thread, th2);
            } catch (Throwable unused) {
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f43702a;
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, th2);
                    return;
                }
                return;
            }
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f43702a;
        if (uncaughtExceptionHandler2 != null) {
            uncaughtExceptionHandler2.uncaughtException(thread, th2);
        }
    }
}
