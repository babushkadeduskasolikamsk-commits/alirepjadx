package ru.mail.libverify.p582o0;

import f90.InterfaceC14459a;
import hh0.AbstractC15131a;
import java.util.Locale;
import p315j$.util.Objects;
import ru.mail.libverify.p580n.InterfaceC21178d;
import ru.mail.verify.core.utils.SmartException;

/* renamed from: ru.mail.libverify.o0.f */
/* loaded from: classes6.dex */
public abstract class AbstractC21222f {

    /* renamed from: a */
    public static volatile a f63027a;

    /* renamed from: b */
    public static InterfaceC14459a f63028b;

    /* renamed from: ru.mail.libverify.o0.f$a */
    public interface a {
        /* renamed from: a */
        void mo52136a(String str, SmartException smartException);
    }

    /* renamed from: a */
    public static SmartException m68248a(String str, Throwable th2, String str2, Object... objArr) {
        AbstractC15131a.m52860i(str, th2, str2, objArr);
        a aVar = f63027a;
        String str3 = String.format(Locale.US, str2, objArr);
        SmartException smartException = new SmartException(str3, th2);
        InterfaceC14459a interfaceC14459a = f63028b;
        if (interfaceC14459a != null) {
            ((InterfaceC21178d) interfaceC14459a.get()).mo57886a(th2, true);
        }
        if (aVar != null) {
            aVar.mo52136a(str3, smartException);
        }
        return smartException;
    }

    /* renamed from: b */
    public static void m68249b(InterfaceC14459a interfaceC14459a) {
        f63028b = interfaceC14459a;
    }

    /* renamed from: c */
    public static void m68250c(String str, String str2, Throwable th2) {
        m68248a(str, th2, (String) Objects.requireNonNullElse(str2, ""), new Object[0]);
    }

    /* renamed from: d */
    public static void m68251d(a aVar) {
        f63027a = aVar;
    }
}
