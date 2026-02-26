package androidx.view.result;

import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.C1529c;
import androidx.view.InterfaceC2172s;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.random.Random;
import p315j$.util.Objects;
import p350k0.AbstractC17618a;

/* loaded from: classes.dex */
public abstract class ActivityResultRegistry {

    /* renamed from: a */
    public final Map f1220a = new HashMap();

    /* renamed from: b */
    public final Map f1221b = new HashMap();

    /* renamed from: c */
    public final Map f1222c = new HashMap();

    /* renamed from: d */
    public ArrayList f1223d = new ArrayList();

    /* renamed from: e */
    public final transient Map f1224e = new HashMap();

    /* renamed from: f */
    public final Map f1225f = new HashMap();

    /* renamed from: g */
    public final Bundle f1226g = new Bundle();

    /* renamed from: androidx.activity.result.ActivityResultRegistry$a */
    public class C0458a extends AbstractC0467d {

        /* renamed from: a */
        public final /* synthetic */ String f1231a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC17618a f1232b;

        public C0458a(String str, AbstractC17618a abstractC17618a) {
            this.f1231a = str;
            this.f1232b = abstractC17618a;
        }

        @Override // androidx.view.result.AbstractC0467d
        /* renamed from: b */
        public void mo1242b(Object obj, C1529c c1529c) throws Exception {
            Integer num = (Integer) ActivityResultRegistry.this.f1221b.get(this.f1231a);
            if (num != null) {
                ActivityResultRegistry.this.f1223d.add(this.f1231a);
                try {
                    ActivityResultRegistry.this.mo1156f(num.intValue(), this.f1232b, obj, c1529c);
                    return;
                } catch (Exception e11) {
                    ActivityResultRegistry.this.f1223d.remove(this.f1231a);
                    throw e11;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.f1232b + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // androidx.view.result.AbstractC0467d
        /* renamed from: c */
        public void mo1243c() {
            ActivityResultRegistry.this.m1241l(this.f1231a);
        }
    }

    /* renamed from: androidx.activity.result.ActivityResultRegistry$b */
    public class C0459b extends AbstractC0467d {

        /* renamed from: a */
        public final /* synthetic */ String f1234a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC17618a f1235b;

        public C0459b(String str, AbstractC17618a abstractC17618a) {
            this.f1234a = str;
            this.f1235b = abstractC17618a;
        }

        @Override // androidx.view.result.AbstractC0467d
        /* renamed from: b */
        public void mo1242b(Object obj, C1529c c1529c) throws Exception {
            Integer num = (Integer) ActivityResultRegistry.this.f1221b.get(this.f1234a);
            if (num != null) {
                ActivityResultRegistry.this.f1223d.add(this.f1234a);
                try {
                    ActivityResultRegistry.this.mo1156f(num.intValue(), this.f1235b, obj, c1529c);
                    return;
                } catch (Exception e11) {
                    ActivityResultRegistry.this.f1223d.remove(this.f1234a);
                    throw e11;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.f1235b + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // androidx.view.result.AbstractC0467d
        /* renamed from: c */
        public void mo1243c() {
            ActivityResultRegistry.this.m1241l(this.f1234a);
        }
    }

    /* renamed from: androidx.activity.result.ActivityResultRegistry$c */
    public static class C0460c {

        /* renamed from: a */
        public final InterfaceC0464a f1237a;

        /* renamed from: b */
        public final AbstractC17618a f1238b;

        public C0460c(InterfaceC0464a interfaceC0464a, AbstractC17618a abstractC17618a) {
            this.f1237a = interfaceC0464a;
            this.f1238b = abstractC17618a;
        }
    }

    /* renamed from: androidx.activity.result.ActivityResultRegistry$d */
    public static class C0461d {

        /* renamed from: a */
        public final Lifecycle f1239a;

        /* renamed from: b */
        public final ArrayList f1240b = new ArrayList();

        public C0461d(Lifecycle lifecycle) {
            this.f1239a = lifecycle;
        }

        /* renamed from: a */
        public void m1244a(InterfaceC2172s interfaceC2172s) {
            this.f1239a.mo10257a(interfaceC2172s);
            this.f1240b.add(interfaceC2172s);
        }

        /* renamed from: b */
        public void m1245b() {
            Iterator it = this.f1240b.iterator();
            while (it.hasNext()) {
                this.f1239a.mo10260d((InterfaceC2172s) it.next());
            }
            this.f1240b.clear();
        }
    }

    /* renamed from: a */
    public final void m1231a(int i11, String str) {
        this.f1220a.put(Integer.valueOf(i11), str);
        this.f1221b.put(str, Integer.valueOf(i11));
    }

    /* renamed from: b */
    public final boolean m1232b(int i11, int i12, Intent intent) {
        String str = (String) this.f1220a.get(Integer.valueOf(i11));
        if (str == null) {
            return false;
        }
        m1234d(str, i12, intent, (C0460c) this.f1224e.get(str));
        return true;
    }

    /* renamed from: c */
    public final boolean m1233c(int i11, Object obj) {
        InterfaceC0464a interfaceC0464a;
        String str = (String) this.f1220a.get(Integer.valueOf(i11));
        if (str == null) {
            return false;
        }
        C0460c c0460c = (C0460c) this.f1224e.get(str);
        if (c0460c == null || (interfaceC0464a = c0460c.f1237a) == null) {
            this.f1226g.remove(str);
            this.f1225f.put(str, obj);
            return true;
        }
        if (!this.f1223d.remove(str)) {
            return true;
        }
        interfaceC0464a.mo1255a(obj);
        return true;
    }

    /* renamed from: d */
    public final void m1234d(String str, int i11, Intent intent, C0460c c0460c) {
        if (c0460c == null || c0460c.f1237a == null || !this.f1223d.contains(str)) {
            this.f1225f.remove(str);
            this.f1226g.putParcelable(str, new ActivityResult(i11, intent));
        } else {
            c0460c.f1237a.mo1255a(c0460c.f1238b.mo1229c(i11, intent));
            this.f1223d.remove(str);
        }
    }

    /* renamed from: e */
    public final int m1235e() {
        int iNextInt = Random.INSTANCE.nextInt(2147418112);
        while (true) {
            int i11 = iNextInt + 65536;
            if (!this.f1220a.containsKey(Integer.valueOf(i11))) {
                return i11;
            }
            iNextInt = Random.INSTANCE.nextInt(2147418112);
        }
    }

    /* renamed from: f */
    public abstract void mo1156f(int i11, AbstractC17618a abstractC17618a, Object obj, C1529c c1529c);

    /* renamed from: g */
    public final void m1236g(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        this.f1223d = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        this.f1226g.putAll(bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
        for (int i11 = 0; i11 < stringArrayList.size(); i11++) {
            String str = stringArrayList.get(i11);
            if (this.f1221b.containsKey(str)) {
                Integer num = (Integer) this.f1221b.remove(str);
                if (!this.f1226g.containsKey(str)) {
                    this.f1220a.remove(num);
                }
            }
            m1231a(integerArrayList.get(i11).intValue(), stringArrayList.get(i11));
        }
    }

    /* renamed from: h */
    public final void m1237h(Bundle bundle) {
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f1221b.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f1221b.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f1223d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) this.f1226g.clone());
    }

    /* renamed from: i */
    public final AbstractC0467d m1238i(final String str, InterfaceC2178v interfaceC2178v, final AbstractC17618a abstractC17618a, final InterfaceC0464a interfaceC0464a) {
        Lifecycle lifecycleMo1133U1 = interfaceC2178v.mo1133U1();
        if (lifecycleMo1133U1.mo10258b().isAtLeast(Lifecycle.State.STARTED)) {
            throw new IllegalStateException("LifecycleOwner " + interfaceC2178v + " is attempting to register while current state is " + lifecycleMo1133U1.mo10258b() + ". LifecycleOwners must call register before they are STARTED.");
        }
        m1240k(str);
        C0461d c0461d = (C0461d) this.f1222c.get(str);
        if (c0461d == null) {
            c0461d = new C0461d(lifecycleMo1133U1);
        }
        c0461d.m1244a(new InterfaceC2172s() { // from class: androidx.activity.result.ActivityResultRegistry.1
            @Override // androidx.view.InterfaceC2172s
            /* renamed from: g */
            public void mo1155g(InterfaceC2178v interfaceC2178v2, Lifecycle.Event event) {
                if (!Lifecycle.Event.ON_START.equals(event)) {
                    if (Lifecycle.Event.ON_STOP.equals(event)) {
                        ActivityResultRegistry.this.f1224e.remove(str);
                        return;
                    } else {
                        if (Lifecycle.Event.ON_DESTROY.equals(event)) {
                            ActivityResultRegistry.this.m1241l(str);
                            return;
                        }
                        return;
                    }
                }
                ActivityResultRegistry.this.f1224e.put(str, new C0460c(interfaceC0464a, abstractC17618a));
                if (ActivityResultRegistry.this.f1225f.containsKey(str)) {
                    Object obj = ActivityResultRegistry.this.f1225f.get(str);
                    ActivityResultRegistry.this.f1225f.remove(str);
                    interfaceC0464a.mo1255a(obj);
                }
                ActivityResult activityResult = (ActivityResult) ActivityResultRegistry.this.f1226g.getParcelable(str);
                if (activityResult != null) {
                    ActivityResultRegistry.this.f1226g.remove(str);
                    interfaceC0464a.mo1255a(abstractC17618a.mo1229c(activityResult.m1225b(), activityResult.m1224a()));
                }
            }
        });
        this.f1222c.put(str, c0461d);
        return new C0458a(str, abstractC17618a);
    }

    /* renamed from: j */
    public final AbstractC0467d m1239j(String str, AbstractC17618a abstractC17618a, InterfaceC0464a interfaceC0464a) {
        m1240k(str);
        this.f1224e.put(str, new C0460c(interfaceC0464a, abstractC17618a));
        if (this.f1225f.containsKey(str)) {
            Object obj = this.f1225f.get(str);
            this.f1225f.remove(str);
            interfaceC0464a.mo1255a(obj);
        }
        ActivityResult activityResult = (ActivityResult) this.f1226g.getParcelable(str);
        if (activityResult != null) {
            this.f1226g.remove(str);
            interfaceC0464a.mo1255a(abstractC17618a.mo1229c(activityResult.m1225b(), activityResult.m1224a()));
        }
        return new C0459b(str, abstractC17618a);
    }

    /* renamed from: k */
    public final void m1240k(String str) {
        if (((Integer) this.f1221b.get(str)) != null) {
            return;
        }
        m1231a(m1235e(), str);
    }

    /* renamed from: l */
    public final void m1241l(String str) {
        Integer num;
        if (!this.f1223d.contains(str) && (num = (Integer) this.f1221b.remove(str)) != null) {
            this.f1220a.remove(num);
        }
        this.f1224e.remove(str);
        if (this.f1225f.containsKey(str)) {
            Objects.toString(this.f1225f.get(str));
            this.f1225f.remove(str);
        }
        if (this.f1226g.containsKey(str)) {
            Objects.toString(this.f1226g.getParcelable(str));
            this.f1226g.remove(str);
        }
        C0461d c0461d = (C0461d) this.f1222c.get(str);
        if (c0461d != null) {
            c0461d.m1245b();
            this.f1222c.remove(str);
        }
    }
}
