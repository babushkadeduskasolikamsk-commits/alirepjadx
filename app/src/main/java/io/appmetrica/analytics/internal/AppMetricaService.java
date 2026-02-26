package io.appmetrica.analytics.internal;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.IBinder;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.impl.AbstractC15817Nb;
import io.appmetrica.analytics.impl.BinderC16544r1;
import io.appmetrica.analytics.impl.C15486A1;
import io.appmetrica.analytics.impl.C15586E1;
import io.appmetrica.analytics.impl.C15661H1;
import io.appmetrica.analytics.impl.C15735K1;
import io.appmetrica.analytics.impl.C15776Li;
import io.appmetrica.analytics.impl.C15800Mi;
import io.appmetrica.analytics.impl.C16278ga;
import io.appmetrica.analytics.impl.C16498p5;
import io.appmetrica.analytics.impl.C16519q1;
import io.appmetrica.analytics.impl.C16619u1;
import io.appmetrica.analytics.impl.C16669w1;
import io.appmetrica.analytics.impl.C16687wj;
import io.appmetrica.analytics.impl.C16694x1;
import io.appmetrica.analytics.impl.C16719y1;
import io.appmetrica.analytics.impl.C16744z1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes6.dex */
public class AppMetricaService extends Service {

    /* renamed from: c */
    private static C15586E1 f48943c;

    /* renamed from: a */
    private final C16519q1 f48944a = new C16519q1(this);

    /* renamed from: b */
    private final BinderC16767a f48945b = new BinderC16767a();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        String action = intent.getAction();
        IBinder binderC16544r1 = (action == null || !action.startsWith("io.appmetrica.analytics.ACTION_SERVICE_WAKELOCK")) ? this.f48945b : new BinderC16544r1();
        C15586E1 c15586e1 = f48943c;
        c15586e1.f46040a.execute(new C16719y1(c15586e1, intent));
        return binderC16544r1;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C15586E1 c15586e1 = f48943c;
        c15586e1.f46040a.execute(new C16619u1(c15586e1, configuration));
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C16278ga.m54854a(getApplicationContext());
        AbstractC15817Nb.m54078a(getApplicationContext());
        C15586E1 c15586e1 = f48943c;
        if (c15586e1 == null) {
            Context applicationContext = getApplicationContext();
            C15661H1 c15661h1 = new C15661H1(applicationContext, this.f48944a, new C16498p5(applicationContext));
            C16687wj c16687wj = C16278ga.f47728C.f47752v;
            C15735K1 c15735k1 = new C15735K1(c15661h1);
            LinkedHashMap linkedHashMap = c16687wj.f48830a;
            Object arrayList = linkedHashMap.get(1);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(1, arrayList);
            }
            ((List) arrayList).add(c15735k1);
            f48943c = new C15586E1(C16278ga.f47728C.f47734d.m53642b(), c15661h1);
        } else {
            c15586e1.f46041b.mo53764a(this.f48944a);
        }
        C16278ga c16278ga = C16278ga.f47728C;
        C15800Mi c15800Mi = new C15800Mi(f48943c);
        synchronized (c16278ga) {
            c16278ga.f47736f = new C15776Li(c16278ga.f47731a, c15800Mi);
        }
        f48943c.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        f48943c.onDestroy();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        super.onRebind(intent);
        C15586E1 c15586e1 = f48943c;
        c15586e1.f46040a.execute(new C16744z1(c15586e1, intent));
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i11) {
        C15586E1 c15586e1 = f48943c;
        c15586e1.f46040a.execute(new C16669w1(c15586e1, intent, i11));
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        C15586E1 c15586e1 = f48943c;
        c15586e1.f46040a.execute(new C16694x1(c15586e1, intent, i11, i12));
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        C15586E1 c15586e1 = f48943c;
        c15586e1.f46040a.execute(new C15486A1(c15586e1, intent));
        String action = intent.getAction();
        return (action == null || !action.startsWith("io.appmetrica.analytics.ACTION_SERVICE_WAKELOCK")) && intent.getData() != null;
    }
}
