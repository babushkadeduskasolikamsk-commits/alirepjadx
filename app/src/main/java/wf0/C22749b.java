package wf0;

import android.content.Context;
import dagger.internal.C13995a;
import dagger.internal.InterfaceC13997c;
import gh0.C14865m;
import ru.mail.libverify.notifications.C21208i;
import ru.mail.libverify.p588t.InterfaceC21267y;

/* renamed from: wf0.b */
/* loaded from: classes6.dex */
public final class C22749b implements InterfaceC13997c {

    /* renamed from: a */
    public final C14865m f67602a;

    /* renamed from: b */
    public final C13995a f67603b;

    public C22749b(C14865m c14865m, C13995a c13995a) {
        this.f67602a = c14865m;
        this.f67603b = c13995a;
    }

    @Override // ia0.InterfaceC15348a
    public final Object get() {
        return new C21208i((Context) this.f67602a.get(), (InterfaceC21267y) this.f67603b.get());
    }
}
