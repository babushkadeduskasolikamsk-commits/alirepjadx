package ag0;

import ag0.C0227k;
import android.os.Message;
import android.text.TextUtils;
import bg0.C3383d;
import eg0.InterfaceC14247g;
import f90.InterfaceC14459a;
import hh0.AbstractC15131a;
import ih0.InterfaceC15398a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import rg0.InterfaceC20816a;
import ru.mail.libverify.p575j0.C21144a;
import ru.mail.libverify.p576k.AbstractC21146a;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;
import ru.mail.verify.core.utils.ServerException;
import ru.mail.verify.core.utils.json.JsonParseException;
import uf0.InterfaceC22225d;
import uf0.InterfaceC22236o;
import ug0.InterfaceC22243d;
import vg0.AbstractC22499a;
import xf0.InterfaceC22983a;

/* renamed from: ag0.c */
/* loaded from: classes6.dex */
public final class C0219c implements InterfaceC0217a, InterfaceC22243d {

    /* renamed from: a */
    public HashMap f526a;

    /* renamed from: b */
    public long f527b = 0;

    /* renamed from: c */
    public final InterfaceC22225d f528c;

    /* renamed from: d */
    public final InterfaceC22236o f529d;

    /* renamed from: e */
    public final InterfaceC20816a f530e;

    /* renamed from: f */
    public final InterfaceC15398a f531f;

    /* renamed from: g */
    public final InterfaceC14247g f532g;

    /* renamed from: h */
    public final InterfaceC14459a f533h;

    /* renamed from: i */
    public InterfaceC22983a f534i;

    /* renamed from: ag0.c$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ e f535a;

        public a(e eVar) {
            this.f535a = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (C0219c.this.m714l(this.f535a, false)) {
                C0219c.this.m710p();
            }
        }
    }

    /* renamed from: ag0.c$b */
    public class b implements C0227k.c {

        /* renamed from: a */
        public final /* synthetic */ e f537a;

        public b(e eVar) {
            this.f537a = eVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x00ba  */
        @Override // ag0.C0227k.c
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void mo716a(java.util.concurrent.Future r11) {
            /*
                Method dump skipped, instructions count: 318
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: ag0.C0219c.b.mo716a(java.util.concurrent.Future):void");
        }
    }

    /* renamed from: ag0.c$c */
    public class c implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            long j11 = ((C21144a) obj).createdTimestamp;
            long j12 = ((C21144a) obj2).createdTimestamp;
            if (j11 < j12) {
                return -1;
            }
            return j11 == j12 ? 0 : 1;
        }
    }

    /* renamed from: ag0.c$d */
    public static /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f539a;

        static {
            int[] iArr = new int[EnumC21234a.values().length];
            f539a = iArr;
            try {
                iArr[EnumC21234a.NETWORK_STATE_CHANGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f539a[EnumC21234a.API_RESET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C0219c(InterfaceC22225d interfaceC22225d, InterfaceC22236o interfaceC22236o, InterfaceC20816a interfaceC20816a, InterfaceC15398a interfaceC15398a, InterfaceC14247g interfaceC14247g, InterfaceC14459a interfaceC14459a, InterfaceC22983a interfaceC22983a) {
        this.f528c = interfaceC22225d;
        this.f529d = interfaceC22236o;
        this.f530e = interfaceC20816a;
        this.f531f = interfaceC15398a;
        this.f532g = interfaceC14247g;
        this.f533h = interfaceC14459a;
        this.f534i = interfaceC22983a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m707k(boolean z11) {
        m709o();
        Iterator it = new ArrayList(this.f526a.values()).iterator();
        boolean zM714l = false;
        while (it.hasNext()) {
            zM714l |= m714l((e) it.next(), z11);
        }
        if (zM714l) {
            m710p();
        }
    }

    /* renamed from: n */
    private void m708n() {
        HashMap map = this.f526a;
        if (map == null) {
            return;
        }
        for (e eVar : map.values()) {
            Future future = eVar.f543d;
            if (future != null) {
                future.cancel(true);
                eVar.f543d = null;
                this.f532g.mo50315a(eVar);
                this.f531f.mo53461a(AbstractC21235e.m68295a(EnumC21234a.SERVER_ACTION_REMOVED, eVar.f541b));
            }
        }
        this.f526a.clear();
        m710p();
    }

    /* renamed from: o */
    private void m709o() {
        if (this.f526a != null) {
            return;
        }
        this.f526a = new HashMap();
        String value = this.f530e.getValue("serializable_actions_data");
        if (TextUtils.isEmpty(value)) {
            return;
        }
        try {
            List listM71805l = AbstractC22499a.m71805l(value, C21144a.class);
            Collections.sort(listM71805l, new c());
            Iterator it = listM71805l.iterator();
            while (it.hasNext()) {
                e eVar = new e((InterfaceC0221e) this.f533h.get(), (C21144a) it.next());
                this.f526a.put(eVar.f542c, eVar);
                this.f532g.mo50316a(eVar, false, 1);
                this.f531f.mo53461a(AbstractC21235e.m68295a(EnumC21234a.SERVER_ACTION_ADDED, eVar.f541b));
            }
        } catch (Throwable th2) {
            AbstractC21222f.m68250c("ActionExecutor", "Failed to read saved items", th2);
            m708n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void m710p() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f526a.values().iterator();
        while (it.hasNext()) {
            C21144a c21144a = ((e) it.next()).f540a;
            if (c21144a.attemptCount <= 10) {
                arrayList.add(c21144a);
            }
        }
        try {
            if (arrayList.isEmpty()) {
                this.f530e.removeValue("serializable_actions_data").commit();
            } else {
                this.f530e.mo50320d("serializable_actions_data", AbstractC22499a.m71810q(arrayList)).commit();
            }
        } catch (JsonParseException e11) {
            AbstractC21222f.m68250c("ActionExecutor", "failed to save actions", e11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
    @Override // ag0.InterfaceC0217a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String mo700a(ru.mail.libverify.p576k.AbstractC21146a r5) {
        /*
            r4 = this;
            r4.m709o()
            ag0.c$e r0 = new ag0.c$e
            f90.a r1 = r4.f533h
            java.lang.Object r1 = r1.get()
            ag0.e r1 = (ag0.InterfaceC0221e) r1
            r0.<init>(r1, r5)
            ru.mail.libverify.j0.a r5 = r0.f540a
            r1 = 0
            r5.actionTimeout = r1
            java.util.HashMap r5 = r4.f526a
            java.lang.String r2 = r0.f542c
            java.lang.Object r5 = r5.get(r2)
            ag0.c$e r5 = (ag0.C0219c.e) r5
            r2 = 1
            if (r5 != 0) goto L23
            goto L36
        L23:
            boolean r5 = r4.m714l(r5, r1)
            if (r5 == 0) goto L2c
            r4.m710p()
        L2c:
            java.util.HashMap r5 = r4.f526a
            java.lang.String r3 = r0.f542c
            boolean r5 = r5.containsKey(r3)
            if (r5 != 0) goto L70
        L36:
            java.util.HashMap r5 = r4.f526a
            java.lang.String r1 = r0.f542c
            r5.put(r1, r0)
            eg0.g r5 = r4.f532g
            ag0.m r1 = r0.f541b
            r1.getClass()
            boolean r1 = r1 instanceof ru.mail.libverify.p576k.C21148k
            r5.mo50316a(r0, r1, r2)
            ih0.a r5 = r4.f531f
            ru.mail.libverify.q0.a r1 = ru.mail.libverify.p584q0.EnumC21234a.SERVER_ACTION_ADDED
            ag0.m r2 = r0.f541b
            android.os.Message r1 = ru.mail.libverify.p584q0.AbstractC21235e.m68295a(r1, r2)
            r5.mo53461a(r1)
            r4.m710p()
            boolean r5 = r4.m715m(r0)
            if (r5 != 0) goto L85
            uf0.d r5 = r4.f528c
            ug0.a r5 = r5.mo52130a()
            ag0.b r1 = new ag0.b
            r1.<init>(r4)
            r2 = 5000(0x1388, double:2.4703E-320)
            r5.postDelayed(r1, r2)
            goto L85
        L70:
            java.lang.String r5 = r0.f542c
            int r5 = r5.hashCode()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r2[r1] = r5
            java.lang.String r5 = "ActionExecutor"
            java.lang.String r1 = "request %s dropped as a duplicate"
            hh0.AbstractC15131a.m52863l(r5, r1, r2)
        L85:
            java.lang.String r5 = r0.f542c
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ag0.C0219c.mo700a(ru.mail.libverify.k.a):java.lang.String");
    }

    @Override // ug0.InterfaceC22243d
    public final boolean handleMessage(Message message) {
        int i11 = d.f539a[AbstractC21235e.m68299e(message, "ActionExecutor", AbstractC21235e.b.NORMAL).ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                return false;
            }
            m708n();
            return true;
        }
        if (((Boolean) AbstractC21235e.m68297c(message)).booleanValue()) {
            long jNanoTime = System.nanoTime();
            long j11 = this.f527b;
            long j12 = (jNanoTime - j11) / 1000000;
            if (j11 == 0 || j12 > 10000 || j12 < 0) {
                m707k(true);
            } else {
                AbstractC15131a.m52863l("ActionExecutor", "Skip connection change by timeout (diff: %d)", Long.valueOf(j12));
            }
            this.f527b = jNanoTime;
        }
        return true;
    }

    /* renamed from: i */
    public final void m712i(e eVar) {
        this.f526a.remove(eVar.f542c);
        this.f532g.mo50315a(eVar);
        this.f531f.mo53461a(AbstractC21235e.m68295a(EnumC21234a.SERVER_ACTION_REMOVED, eVar.f541b));
        m710p();
    }

    /* renamed from: j */
    public final void m713j(e eVar, Throwable th2) {
        this.f531f.mo53461a(AbstractC21235e.m68296b(EnumC21234a.SERVER_ACTION_FAILURE, eVar.f541b, th2, Boolean.FALSE));
        AbstractC15131a.m52859h("ActionExecutor", "Action %s failed", Integer.valueOf(eVar.f542c.hashCode()));
        AbstractC21222f.m68248a("ActionExecutor", th2, "Action failed", new Object[0]);
    }

    /* renamed from: l */
    public final boolean m714l(e eVar, boolean z11) {
        if (eVar.f540a.attemptCount > 10) {
            AbstractC15131a.m52855d("ActionExecutor", "Action %s dropped by max attempt count", Integer.valueOf(eVar.f542c.hashCode()));
            m712i(eVar);
            return false;
        }
        long jMo72843b = this.f534i.mo72843b() - eVar.f540a.lastAttemptTimestamp;
        if (jMo72843b < 0) {
            AbstractC15131a.m52855d("ActionExecutor", "Action %s dropped by wrong timestamp", Integer.valueOf(eVar.f542c.hashCode()));
            m712i(eVar);
            return false;
        }
        long jMo72843b2 = this.f534i.mo72843b();
        C21144a c21144a = eVar.f540a;
        long j11 = jMo72843b2 - c21144a.createdTimestamp;
        int i11 = c21144a.actionTimeout;
        if (i11 > 0 && i11 < j11) {
            AbstractC15131a.m52855d("ActionExecutor", "Action %s dropped by total action timeout", Integer.valueOf(eVar.f542c.hashCode()));
            m712i(eVar);
            return false;
        }
        if (eVar.f543d != null) {
            if (!z11) {
                return false;
            }
            AbstractC15131a.m52863l("ActionExecutor", "Action %s cancelled", Integer.valueOf(eVar.f542c.hashCode()));
            eVar.f543d.cancel(true);
            eVar.f543d = null;
            eVar.f540a.attemptCount = 0;
        }
        Throwable th2 = eVar.f544e;
        long j12 = (th2 == null || !(th2 instanceof ServerException)) ? 5000L : 10000L;
        long j13 = eVar.f540a.attemptCount;
        long j14 = j12 * j13 * j13;
        if (jMo72843b > j14) {
            AbstractC15131a.m52863l("ActionExecutor", "Action %s will be started now as timeout %d ms passed", Integer.valueOf(eVar.f542c.hashCode()), Long.valueOf(j14));
            return m715m(eVar);
        }
        long jMin = j14 - jMo72843b;
        if (i11 > 0) {
            jMin = Math.min(i11 - j11, jMin);
        }
        long j15 = jMin >= 0 ? jMin : 0L;
        AbstractC15131a.m52863l("ActionExecutor", "Action %s will be started after %d ms", Integer.valueOf(eVar.f542c.hashCode()), Long.valueOf(j15));
        this.f528c.mo52130a().postDelayed(new a(eVar), j15);
        return false;
    }

    /* renamed from: m */
    public final boolean m715m(e eVar) {
        AbstractC0229m abstractC0229m = eVar.f541b;
        abstractC0229m.getClass();
        boolean z11 = (abstractC0229m instanceof C3383d) && eVar.f540a.attemptCount == 0;
        if (!this.f529d.mo52150c() && !z11) {
            AbstractC15131a.m52863l("ActionExecutor", "Action %s initialize delayed", Integer.valueOf(eVar.f542c.hashCode()));
            return false;
        }
        AbstractC15131a.m52863l("ActionExecutor", "Start action %s (last start diff: %d, attempt: %d, last error: %s)", Integer.valueOf(eVar.f542c.hashCode()), Long.valueOf(eVar.f540a.lastAttemptTimestamp != 0 ? this.f534i.mo72843b() - eVar.f540a.lastAttemptTimestamp : 0L), Integer.valueOf(eVar.f540a.attemptCount), eVar.f544e);
        C21144a c21144a = eVar.f540a;
        c21144a.attemptCount++;
        c21144a.lastAttemptTimestamp = this.f534i.mo72843b();
        eVar.f543d = eVar.f541b.mo747f(this.f528c.mo52135d(), this.f528c.mo52130a(), new b(eVar));
        AbstractC15131a.m52863l("ActionExecutor", "Action id %s url %s started (attemptCount %d)", Integer.valueOf(eVar.f542c.hashCode()), eVar.f542c, Integer.valueOf(eVar.f540a.attemptCount));
        return true;
    }

    /* renamed from: ag0.c$e */
    public static class e {

        /* renamed from: a */
        public final C21144a f540a;

        /* renamed from: b */
        public final AbstractC0229m f541b;

        /* renamed from: c */
        public final String f542c;

        /* renamed from: d */
        public Future f543d;

        /* renamed from: e */
        public Throwable f544e;

        public e(InterfaceC0221e interfaceC0221e, C21144a c21144a) {
            this.f540a = c21144a;
            AbstractC21146a abstractC21146aMo718b = interfaceC0221e.mo718b(c21144a);
            this.f541b = abstractC21146aMo718b;
            this.f542c = abstractC21146aMo718b.mo758s();
        }

        public e(InterfaceC0221e interfaceC0221e, AbstractC21146a abstractC21146a) {
            this.f540a = interfaceC0221e.mo717a(abstractC21146a);
            this.f541b = abstractC21146a;
            this.f542c = abstractC21146a.mo758s();
        }
    }

    @Override // uf0.InterfaceC22226e
    /* renamed from: a */
    public final void mo711a() {
        this.f531f.mo53462b(Arrays.asList(EnumC21234a.NETWORK_STATE_CHANGED, EnumC21234a.API_RESET), this);
        m707k(false);
    }
}
