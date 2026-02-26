package ru.mail.libverify.ipc;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import hh0.AbstractC15131a;
import lf0.AbstractC18921a;
import ru.mail.libverify.api.AbstractC21064g;
import ru.mail.libverify.api.InterfaceC21073j;
import yf0.HandlerC23209b;

/* loaded from: classes6.dex */
public class IpcNotificationService extends Service {

    /* renamed from: a */
    public HandlerC23209b f62841a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        AbstractC15131a.m52863l("IpcNotifyService", "onBind from initiator %s", intent.getStringExtra("bind_initiator"));
        if (!AbstractC21064g.m67482g(this)) {
            Log.e("IpcNotifyService", "libverify isn't initialized for this application");
            return null;
        }
        if (this.f62841a == null) {
            this.f62841a = new HandlerC23209b(AbstractC18921a.m60823f(this).get(), (InterfaceC21073j) AbstractC21064g.m67479d(this));
        }
        return this.f62841a.m73540a().getBinder();
    }
}
