package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.firebase.components.C11932c;
import com.google.firebase.components.C11947r;
import com.google.firebase.components.InterfaceC11934e;
import com.google.firebase.components.InterfaceC11937h;
import com.google.mlkit.common.model.RemoteModel;
import d00.AbstractC13910m;
import java.util.UUID;
import org.android.agoo.common.Config;

/* renamed from: com.google.mlkit.common.sdkinternal.j */
/* loaded from: classes.dex */
public class C12465j {

    /* renamed from: b */
    public static final C11932c f37445b = C11932c.m42972e(C12465j.class).m42987b(C11947r.m43045l(C12462g.class)).m42987b(C11947r.m43045l(Context.class)).m42991f(new InterfaceC11937h() { // from class: com.google.mlkit.common.sdkinternal.s
        @Override // com.google.firebase.components.InterfaceC11937h
        /* renamed from: a */
        public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
            return new C12465j((Context) interfaceC11934e.mo42959a(Context.class));
        }
    }).m42989d();

    /* renamed from: a */
    public final Context f37446a;

    public C12465j(Context context) {
        this.f37446a = context;
    }

    /* renamed from: e */
    public static C12465j m44898e(C12462g c12462g) {
        return (C12465j) c12462g.m44893a(C12465j.class);
    }

    /* renamed from: a */
    public synchronized void m44899a(RemoteModel remoteModel) {
        m44912o().edit().remove(String.format("downloading_model_id_%s", remoteModel.getUniqueModelNameForPersist())).remove(String.format("downloading_model_hash_%s", remoteModel.getUniqueModelNameForPersist())).remove(String.format("downloading_model_type_%s", m44901c(remoteModel))).remove(String.format("downloading_begin_time_%s", remoteModel.getUniqueModelNameForPersist())).remove(String.format("model_first_use_time_%s", remoteModel.getUniqueModelNameForPersist())).apply();
    }

    /* renamed from: b */
    public synchronized void m44900b(RemoteModel remoteModel) {
        m44912o().edit().remove(String.format("current_model_hash_%s", remoteModel.getUniqueModelNameForPersist())).commit();
    }

    /* renamed from: c */
    public synchronized String m44901c(RemoteModel remoteModel) {
        return m44912o().getString(String.format("downloading_model_hash_%s", remoteModel.getUniqueModelNameForPersist()), null);
    }

    /* renamed from: d */
    public synchronized Long m44902d(RemoteModel remoteModel) {
        long j11 = m44912o().getLong(String.format("downloading_model_id_%s", remoteModel.getUniqueModelNameForPersist()), -1L);
        if (j11 < 0) {
            return null;
        }
        return Long.valueOf(j11);
    }

    /* renamed from: f */
    public synchronized String m44903f() {
        String string = m44912o().getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        m44912o().edit().putString("ml_sdk_instance_id", string2).apply();
        return string2;
    }

    /* renamed from: g */
    public synchronized long m44904g(RemoteModel remoteModel) {
        return m44912o().getLong(String.format("downloading_begin_time_%s", remoteModel.getUniqueModelNameForPersist()), 0L);
    }

    /* renamed from: h */
    public synchronized long m44905h(RemoteModel remoteModel) {
        return m44912o().getLong(String.format("model_first_use_time_%s", remoteModel.getUniqueModelNameForPersist()), 0L);
    }

    /* renamed from: i */
    public synchronized void m44906i(long j11, AbstractC12464i abstractC12464i) {
        throw null;
    }

    /* renamed from: j */
    public synchronized void m44907j(RemoteModel remoteModel, String str, String str2) {
        m44912o().edit().putString(String.format("bad_hash_%s", remoteModel.getUniqueModelNameForPersist()), str).putString(Config.PROPERTY_APP_VERSION, str2).apply();
    }

    /* renamed from: k */
    public synchronized void m44908k(RemoteModel remoteModel, String str) {
        m44912o().edit().putString(String.format("current_model_hash_%s", remoteModel.getUniqueModelNameForPersist()), str).apply();
    }

    /* renamed from: l */
    public synchronized void m44909l(RemoteModel remoteModel, long j11) {
        m44912o().edit().putLong(String.format("model_first_use_time_%s", remoteModel.getUniqueModelNameForPersist()), j11).apply();
    }

    /* renamed from: m */
    public final synchronized String m44910m(String str, long j11) {
        return m44912o().getString(String.format("cached_local_model_hash_%1s_%2s", AbstractC13910m.m49335l(str), Long.valueOf(j11)), null);
    }

    /* renamed from: n */
    public final synchronized void m44911n(String str, long j11, String str2) {
        m44912o().edit().putString(String.format("cached_local_model_hash_%1s_%2s", AbstractC13910m.m49335l(str), Long.valueOf(j11)), str2).apply();
    }

    /* renamed from: o */
    public final SharedPreferences m44912o() {
        return this.f37446a.getSharedPreferences("com.google.mlkit.internal", 0);
    }
}
