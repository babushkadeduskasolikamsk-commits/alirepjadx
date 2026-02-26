package ru.mail.libverify.ipc;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import hh0.AbstractC15131a;
import lf0.AbstractC18921a;
import ru.mail.libverify.api.AbstractC21064g;
import ru.mail.libverify.api.InterfaceC21073j;
import yf0.HandlerC23210c;

/* loaded from: classes6.dex */
public class IpcMessageService extends Service {

    /* renamed from: a */
    public HandlerC23210c f62840a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        AbstractC15131a.m52863l("IpcMessageService", "onBind from initiator %s", intent.getStringExtra("bind_initiator"));
        if (!AbstractC21064g.m67482g(this)) {
            Log.e("IpcMessageService", "libverify isn't initialized for this application");
            return null;
        }
        if (this.f62840a == null) {
            this.f62840a = new HandlerC23210c(AbstractC18921a.m60823f(this).get(), (InterfaceC21073j) AbstractC21064g.m67479d(this));
        }
        return this.f62840a.m73540a().getBinder();
    }
}
