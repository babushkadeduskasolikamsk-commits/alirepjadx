package mu;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p599s3.C21406a;

/* renamed from: mu.c */
/* loaded from: classes.dex */
public class C19239c {

    /* renamed from: i */
    public static C19239c f56304i = new C19239c();

    /* renamed from: c */
    public C21406a f56307c;

    /* renamed from: d */
    public BroadcastReceiver f56308d;

    /* renamed from: f */
    public IntentFilter f56310f;

    /* renamed from: a */
    public final String f56305a = "LocalBroadcastManager.Name";

    /* renamed from: b */
    public final String f56306b = "LocalBroadcastManager.Arg";

    /* renamed from: e */
    public Handler f56309e = new Handler(Looper.getMainLooper());

    /* renamed from: g */
    public final Map f56311g = new HashMap();

    /* renamed from: h */
    public final Map f56312h = new HashMap();

    /* renamed from: mu.c$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("LocalBroadcastManager.Name")) {
                C19239c.this.m61724g((EventBean) intent.getSerializableExtra("LocalBroadcastManager.Arg"));
            }
        }
    }

    /* renamed from: mu.c$b */
    public class b extends AsyncTask {
        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(c... cVarArr) {
            for (c cVar : cVarArr) {
                C19241e c19241e = cVar.f56315a;
                if (c19241e != null && c19241e.m61737c() != null) {
                    cVar.f56315a.m61737c().onEventHandler(cVar.f56316b);
                }
            }
            return null;
        }

        public b() {
        }
    }

    /* renamed from: mu.c$c */
    /* loaded from: classes4.dex */
    public static class c {

        /* renamed from: a */
        public C19241e f56315a;

        /* renamed from: b */
        public EventBean f56316b;

        /* renamed from: a */
        public static c m61734a(C19241e c19241e, EventBean eventBean) {
            c cVar = new c();
            cVar.f56315a = c19241e;
            cVar.f56316b = eventBean;
            return cVar;
        }
    }

    /* renamed from: f */
    public static C19239c m61721f() {
        return f56304i;
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void m61726i(InterfaceC8163a interfaceC8163a, EventType... eventTypeArr) {
        String string = interfaceC8163a.toString();
        for (EventType eventType : eventTypeArr) {
            String strAsKey = eventType.asKey();
            List arrayList = (List) this.f56311g.get(strAsKey);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f56311g.put(strAsKey, arrayList);
            }
            Iterator it = arrayList.iterator();
            boolean z11 = false;
            while (it.hasNext()) {
                if (interfaceC8163a == ((C19241e) it.next()).m61737c()) {
                    z11 = true;
                }
            }
            if (!z11) {
                arrayList.add(C19241e.m61735a(interfaceC8163a, eventType));
            }
            List arrayList2 = (List) this.f56312h.get(string);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                this.f56312h.put(string, arrayList2);
            }
            if (!arrayList2.contains(strAsKey)) {
                arrayList2.add(strAsKey);
            }
        }
    }

    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void m61727j(Object obj) {
        String string = obj.toString();
        List list = (List) this.f56312h.get(string);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                List<C19241e> list2 = (List) this.f56311g.get((String) it.next());
                if (list2 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (C19241e c19241e : list2) {
                        if (obj == c19241e.m61737c()) {
                            arrayList.add(c19241e);
                        }
                    }
                    list2.removeAll(arrayList);
                }
            }
            this.f56312h.remove(string);
        }
    }

    /* renamed from: g */
    public final void m61724g(EventBean eventBean) {
        EventType eventType;
        List<C19241e> list;
        if (eventBean == null || (eventType = eventBean.eventType) == null || (list = (List) this.f56311g.get(eventType.asKey())) == null) {
            return;
        }
        for (C19241e c19241e : list) {
            if (c19241e.m61737c() != null && c19241e.m61736b() != null) {
                if (EventType.ThreadMode.MainThread == c19241e.m61736b().type) {
                    c19241e.m61737c().onEventHandler(eventBean);
                } else {
                    new b().execute(c.m61734a(c19241e, eventBean));
                }
            }
        }
    }

    /* renamed from: h */
    public void m61725h(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        this.f56310f = intentFilter;
        intentFilter.addAction("LocalBroadcastManager.Name");
        this.f56308d = new a();
        C21406a c21406aM68717b = C21406a.m68717b(context);
        this.f56307c = c21406aM68717b;
        c21406aM68717b.m68719c(this.f56308d, this.f56310f);
    }

    /* renamed from: k */
    public void m61728k(EventBean eventBean, boolean z11) {
        if (this.f56307c == null || eventBean == null) {
            return;
        }
        Intent intent = new Intent("LocalBroadcastManager.Name");
        intent.putExtra("LocalBroadcastManager.Arg", eventBean);
        if (z11) {
            this.f56307c.m68721e(intent);
        } else {
            this.f56307c.m68720d(intent);
        }
    }

    /* renamed from: l */
    public void m61729l(final InterfaceC8163a interfaceC8163a, final EventType... eventTypeArr) {
        if (interfaceC8163a != null) {
            this.f56309e.post(new Runnable() { // from class: mu.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56301a.m61726i(interfaceC8163a, eventTypeArr);
                }
            });
        }
    }

    /* renamed from: m */
    public void m61730m(InterfaceC8163a interfaceC8163a, EventType... eventTypeArr) {
        if (interfaceC8163a != null) {
            m61726i(interfaceC8163a, eventTypeArr);
        }
    }

    /* renamed from: n */
    public void m61731n(final Object obj) {
        if (obj != null) {
            this.f56309e.post(new Runnable() { // from class: mu.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f56299a.m61727j(obj);
                }
            });
        }
    }

    /* renamed from: o */
    public void m61732o(Object obj) {
        if (obj != null) {
            m61727j(obj);
        }
    }
}
