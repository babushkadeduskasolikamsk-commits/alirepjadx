package yf0;

import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import ru.mail.libverify.api.InterfaceC21073j;
import uf0.InterfaceC22225d;

/* renamed from: yf0.a */
/* loaded from: classes6.dex */
public abstract class AbstractHandlerC23208a extends Handler {

    /* renamed from: a */
    public final InterfaceC22225d f69157a;

    /* renamed from: b */
    public final InterfaceC21073j f69158b;

    /* renamed from: c */
    public Messenger f69159c;

    public AbstractHandlerC23208a(InterfaceC22225d interfaceC22225d, InterfaceC21073j interfaceC21073j) {
        this.f69157a = interfaceC22225d;
        this.f69158b = interfaceC21073j;
    }

    /* renamed from: a */
    public final Messenger m73540a() {
        if (this.f69159c == null) {
            this.f69159c = new Messenger(this);
        }
        return this.f69159c;
    }

    /* renamed from: b */
    public abstract void mo73541b(Message message);

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        super.handleMessage(message);
        if (message == null) {
            return;
        }
        mo73541b(message);
    }
}
