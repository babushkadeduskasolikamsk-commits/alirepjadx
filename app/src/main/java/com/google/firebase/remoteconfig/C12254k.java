package com.google.firebase.remoteconfig;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.firebase.C12096f;
import com.google.firebase.abt.AbtException;
import com.google.firebase.abt.FirebaseABTesting;
import com.google.firebase.concurrent.FirebaseExecutors;
import com.google.firebase.remoteconfig.internal.C12249b;
import com.google.firebase.remoteconfig.internal.C12251d;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import f50.C14432e;
import f50.C14439l;
import f50.C14440m;
import g50.C14756e;
import i10.AbstractC15274l;
import i10.InterfaceC15256c;
import i10.InterfaceC15268i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import l40.InterfaceC18858g;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.firebase.remoteconfig.k */
/* loaded from: classes.dex */
public class C12254k {

    /* renamed from: n */
    public static final byte[] f36838n = new byte[0];

    /* renamed from: a */
    public final Context f36839a;

    /* renamed from: b */
    public final C12096f f36840b;

    /* renamed from: c */
    public final FirebaseABTesting f36841c;

    /* renamed from: d */
    public final Executor f36842d;

    /* renamed from: e */
    public final C14432e f36843e;

    /* renamed from: f */
    public final C14432e f36844f;

    /* renamed from: g */
    public final C14432e f36845g;

    /* renamed from: h */
    public final ConfigFetchHandler f36846h;

    /* renamed from: i */
    public final C14439l f36847i;

    /* renamed from: j */
    public final C12251d f36848j;

    /* renamed from: k */
    public final InterfaceC18858g f36849k;

    /* renamed from: l */
    public final C14440m f36850l;

    /* renamed from: m */
    public final C14756e f36851m;

    public C12254k(Context context, C12096f c12096f, InterfaceC18858g interfaceC18858g, FirebaseABTesting firebaseABTesting, Executor executor, C14432e c14432e, C14432e c14432e2, C14432e c14432e3, ConfigFetchHandler configFetchHandler, C14439l c14439l, C12251d c12251d, C14440m c14440m, C14756e c14756e) {
        this.f36839a = context;
        this.f36840b = c12096f;
        this.f36849k = interfaceC18858g;
        this.f36841c = firebaseABTesting;
        this.f36842d = executor;
        this.f36843e = c14432e;
        this.f36844f = c14432e2;
        this.f36845g = c14432e3;
        this.f36846h = configFetchHandler;
        this.f36847i = c14439l;
        this.f36848j = c12251d;
        this.f36850l = c14440m;
        this.f36851m = c14756e;
    }

    /* renamed from: e */
    public static /* synthetic */ Task m44279e(final C12254k c12254k, Task task, Task task2, Task task3) {
        c12254k.getClass();
        if (!task.mo37733q() || task.mo37729m() == null) {
            return AbstractC15274l.m53186e(Boolean.FALSE);
        }
        C12249b c12249b = (C12249b) task.mo37729m();
        return (!task2.mo37733q() || m44283s(c12249b, (C12249b) task2.mo37729m())) ? c12254k.f36844f.m50837i(c12249b).mo37725i(c12254k.f36842d, new InterfaceC15256c() { // from class: com.google.firebase.remoteconfig.h
            @Override // i10.InterfaceC15256c
            /* renamed from: a */
            public final Object mo34356a(Task task4) {
                return Boolean.valueOf(this.f36749a.m44295t(task4));
            }
        }) : AbstractC15274l.m53186e(Boolean.FALSE);
    }

    /* renamed from: f */
    public static /* synthetic */ Void m44280f(C12254k c12254k) {
        c12254k.f36844f.m50833d();
        c12254k.f36843e.m50833d();
        c12254k.f36845g.m50833d();
        c12254k.f36848j.m44246a();
        return null;
    }

    /* renamed from: n */
    public static C12254k m44281n() {
        return m44282o(C12096f.m43488m());
    }

    /* renamed from: o */
    public static C12254k m44282o(C12096f c12096f) {
        return ((C12264r) c12096f.m43497j(C12264r.class)).m44323g();
    }

    /* renamed from: s */
    public static boolean m44283s(C12249b c12249b, C12249b c12249b2) {
        return c12249b2 == null || !c12249b.m44205h().equals(c12249b2.m44205h());
    }

    /* renamed from: y */
    public static List m44284y(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            HashMap map = new HashMap();
            JSONObject jSONObject = jSONArray.getJSONObject(i11);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            arrayList.add(map);
        }
        return arrayList;
    }

    /* renamed from: g */
    public Task m44285g() {
        final Task taskM50834e = this.f36843e.m50834e();
        final Task taskM50834e2 = this.f36844f.m50834e();
        return AbstractC15274l.m53191j(taskM50834e, taskM50834e2).mo37727k(this.f36842d, new InterfaceC15256c() { // from class: com.google.firebase.remoteconfig.e
            @Override // i10.InterfaceC15256c
            /* renamed from: a */
            public final Object mo34356a(Task task) {
                return C12254k.m44279e(this.f36744a, taskM50834e, taskM50834e2, task);
            }
        });
    }

    /* renamed from: h */
    public InterfaceC12242d m44286h(InterfaceC12241c interfaceC12241c) {
        return this.f36850l.m50854b(interfaceC12241c);
    }

    /* renamed from: i */
    public Task m44287i() {
        return this.f36846h.m44151i().mo37735s(FirebaseExecutors.m43086a(), new InterfaceC15268i() { // from class: com.google.firebase.remoteconfig.j
            @Override // i10.InterfaceC15268i
            public final Task then(Object obj) {
                return AbstractC15274l.m53186e(null);
            }
        });
    }

    /* renamed from: j */
    public Task m44288j(long j11) {
        return this.f36846h.m44152j(j11).mo37735s(FirebaseExecutors.m43086a(), new InterfaceC15268i() { // from class: com.google.firebase.remoteconfig.i
            @Override // i10.InterfaceC15268i
            public final Task then(Object obj) {
                return AbstractC15274l.m53186e(null);
            }
        });
    }

    /* renamed from: k */
    public Task m44289k() {
        return m44287i().mo37735s(this.f36842d, new InterfaceC15268i() { // from class: com.google.firebase.remoteconfig.g
            @Override // i10.InterfaceC15268i
            public final Task then(Object obj) {
                return this.f36748a.m44285g();
            }
        });
    }

    /* renamed from: l */
    public Map m44290l() {
        return this.f36847i.m50849d();
    }

    /* renamed from: m */
    public InterfaceC12258l m44291m() {
        return this.f36848j.m44250e();
    }

    /* renamed from: p */
    public Set m44292p(String str) {
        return this.f36847i.m50850g(str);
    }

    /* renamed from: q */
    public C14756e m44293q() {
        return this.f36851m;
    }

    /* renamed from: r */
    public String m44294r(String str) {
        return this.f36847i.m50851i(str);
    }

    /* renamed from: t */
    public final boolean m44295t(Task task) {
        if (!task.mo37733q()) {
            return false;
        }
        this.f36843e.m50833d();
        C12249b c12249b = (C12249b) task.mo37729m();
        if (c12249b == null) {
            Log.e("FirebaseRemoteConfig", "Activated configs written to disk are null.");
            return true;
        }
        m44300z(c12249b.m44202e());
        this.f36851m.m51916d(c12249b);
        return true;
    }

    /* renamed from: u */
    public Task m44296u() {
        return AbstractC15274l.m53184c(this.f36842d, new Callable() { // from class: com.google.firebase.remoteconfig.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C12254k.m44280f(this.f36747a);
            }
        });
    }

    /* renamed from: v */
    public void m44297v(Runnable runnable) {
        this.f36842d.execute(runnable);
    }

    /* renamed from: w */
    public void m44298w(boolean z11) {
        this.f36850l.m50857e(z11);
    }

    /* renamed from: x */
    public void m44299x() {
        this.f36844f.m50834e();
        this.f36845g.m50834e();
        this.f36843e.m50834e();
    }

    /* renamed from: z */
    public void m44300z(JSONArray jSONArray) {
        if (this.f36841c == null) {
            return;
        }
        try {
            this.f36841c.m42945m(m44284y(jSONArray));
        } catch (AbtException unused) {
        } catch (JSONException e11) {
            Log.e("FirebaseRemoteConfig", "Could not parse ABT experiments from the JSON response.", e11);
        }
    }
}
