package ru.mail.libverify.notifications;

import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;
import ru.mail.libverify.api.InterfaceC21073j;

/* renamed from: ru.mail.libverify.notifications.f */
/* loaded from: classes6.dex */
public final class C21205f implements InterfaceC21073j.c {

    /* renamed from: b */
    public static Handler f62993b = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public final WeakReference f62994a;

    /* renamed from: ru.mail.libverify.notifications.f$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC21206g f62995a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC21073j.b f62996b;

        public a(InterfaceC21206g interfaceC21206g, InterfaceC21073j.b bVar) {
            this.f62995a = interfaceC21206g;
            this.f62996b = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f62995a.mo68195b(this.f62996b);
        }
    }

    public C21205f(InterfaceC21206g interfaceC21206g) {
        this.f62994a = new WeakReference(interfaceC21206g);
    }

    @Override // ru.mail.libverify.api.InterfaceC21073j.c
    /* renamed from: b */
    public final void mo67498b(InterfaceC21073j.b bVar) {
        InterfaceC21206g interfaceC21206g = (InterfaceC21206g) this.f62994a.get();
        if (interfaceC21206g == null) {
            return;
        }
        f62993b.post(new a(interfaceC21206g, bVar));
    }
}
