package com.google.firebase.heartbeatinfo;

import android.content.Context;
import android.util.Base64OutputStream;
import androidx.core.os.AbstractC1598p;
import com.adjust.sdk.Constants;
import com.google.android.gms.tasks.Task;
import com.google.firebase.C12096f;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.components.C11932c;
import com.google.firebase.components.C11947r;
import com.google.firebase.components.InterfaceC11934e;
import com.google.firebase.components.InterfaceC11937h;
import com.google.firebase.components.Qualified;
import com.google.firebase.heartbeatinfo.C12099a;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import e50.InterfaceC14163i;
import i10.AbstractC15274l;
import i40.AbstractC15315j;
import i40.C15314i;
import i40.InterfaceC15311f;
import i40.InterfaceC15313h;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import k40.InterfaceC17676b;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.google.firebase.heartbeatinfo.a */
/* loaded from: classes.dex */
public class C12099a implements InterfaceC15313h, HeartBeatInfo {

    /* renamed from: a */
    public final InterfaceC17676b f36466a;

    /* renamed from: b */
    public final Context f36467b;

    /* renamed from: c */
    public final InterfaceC17676b f36468c;

    /* renamed from: d */
    public final Set f36469d;

    /* renamed from: e */
    public final Executor f36470e;

    public C12099a(final Context context, final String str, Set set, InterfaceC17676b interfaceC17676b, Executor executor) {
        this(new InterfaceC17676b() { // from class: i40.c
            @Override // k40.InterfaceC17676b
            public final Object get() {
                return C12099a.m43514d(context, str);
            }
        }, set, executor, interfaceC17676b, context);
    }

    /* renamed from: c */
    public static /* synthetic */ String m43513c(C12099a c12099a) {
        String string;
        synchronized (c12099a) {
            try {
                C15314i c15314i = (C15314i) c12099a.f36466a.get();
                List listM53279c = c15314i.m53279c();
                c15314i.m53278b();
                JSONArray jSONArray = new JSONArray();
                for (int i11 = 0; i11 < listM53279c.size(); i11++) {
                    AbstractC15315j abstractC15315j = (AbstractC15315j) listM53279c.get(i11);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", abstractC15315j.mo53275c());
                    jSONObject.put("dates", new JSONArray((Collection) abstractC15315j.mo53274b()));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes(Constants.ENCODING));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        string = byteArrayOutputStream.toString(Constants.ENCODING);
                    } finally {
                    }
                } finally {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return string;
    }

    /* renamed from: d */
    public static /* synthetic */ C15314i m43514d(Context context, String str) {
        return new C15314i(context, str);
    }

    /* renamed from: e */
    public static /* synthetic */ C12099a m43515e(Qualified qualified, InterfaceC11934e interfaceC11934e) {
        return new C12099a((Context) interfaceC11934e.mo42959a(Context.class), ((C12096f) interfaceC11934e.mo42959a(C12096f.class)).m43501q(), interfaceC11934e.mo42964f(InterfaceC15311f.class), interfaceC11934e.mo42965g(InterfaceC14163i.class), (Executor) interfaceC11934e.mo42963e(qualified));
    }

    /* renamed from: f */
    public static /* synthetic */ Void m43516f(C12099a c12099a) {
        synchronized (c12099a) {
            ((C15314i) c12099a.f36466a.get()).m53287k(System.currentTimeMillis(), ((InterfaceC14163i) c12099a.f36468c.get()).getUserAgent());
        }
        return null;
    }

    /* renamed from: g */
    public static C11932c m43517g() {
        final Qualified qualifiedM42953a = Qualified.m42953a(Background.class, Executor.class);
        return C11932c.m42973f(C12099a.class, InterfaceC15313h.class, HeartBeatInfo.class).m42987b(C11947r.m43045l(Context.class)).m42987b(C11947r.m43045l(C12096f.class)).m42987b(C11947r.m43048o(InterfaceC15311f.class)).m42987b(C11947r.m43047n(InterfaceC14163i.class)).m42987b(C11947r.m43044k(qualifiedM42953a)).m42991f(new InterfaceC11937h() { // from class: i40.b
            @Override // com.google.firebase.components.InterfaceC11937h
            /* renamed from: a */
            public final Object mo15696a(InterfaceC11934e interfaceC11934e) {
                return C12099a.m43515e(qualifiedM42953a, interfaceC11934e);
            }
        }).m42989d();
    }

    @Override // i40.InterfaceC15313h
    /* renamed from: a */
    public Task mo43518a() {
        return !AbstractC1598p.m7102a(this.f36467b) ? AbstractC15274l.m53186e("") : AbstractC15274l.m53184c(this.f36470e, new Callable() { // from class: i40.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C12099a.m43513c(this.f45306a);
            }
        });
    }

    @Override // com.google.firebase.heartbeatinfo.HeartBeatInfo
    /* renamed from: b */
    public synchronized HeartBeatInfo.HeartBeat mo43512b(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C15314i c15314i = (C15314i) this.f36466a.get();
        if (!c15314i.m53285i(jCurrentTimeMillis)) {
            return HeartBeatInfo.HeartBeat.NONE;
        }
        c15314i.m53283g();
        return HeartBeatInfo.HeartBeat.GLOBAL;
    }

    /* renamed from: h */
    public Task m43519h() {
        return this.f36469d.size() <= 0 ? AbstractC15274l.m53186e(null) : !AbstractC1598p.m7102a(this.f36467b) ? AbstractC15274l.m53186e(null) : AbstractC15274l.m53184c(this.f36470e, new Callable() { // from class: i40.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C12099a.m43516f(this.f45307a);
            }
        });
    }

    public C12099a(InterfaceC17676b interfaceC17676b, Set set, Executor executor, InterfaceC17676b interfaceC17676b2, Context context) {
        this.f36466a = interfaceC17676b;
        this.f36469d = set;
        this.f36470e = executor;
        this.f36468c = interfaceC17676b2;
        this.f36467b = context;
    }
}
