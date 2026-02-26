package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.p117my.tracker.obfuscated.C12699o;
import i10.InterfaceC15260e;

/* renamed from: com.my.tracker.obfuscated.o */
/* loaded from: classes5.dex */
public final class C12699o {

    /* renamed from: a */
    boolean f38253a = false;

    /* renamed from: b */
    String f38254b;

    /* renamed from: com.my.tracker.obfuscated.o$a */
    public class a implements c {

        /* renamed from: a */
        final /* synthetic */ C12688l0 f38255a;

        public a(C12688l0 c12688l0) {
            this.f38255a = c12688l0;
        }

        @Override // com.p117my.tracker.obfuscated.C12699o.c
        /* renamed from: a */
        public void mo46343a() {
            C12728v0.m46439a("FirebaseAppInstanceIdProvider: retrieving firebase app instance id finished unsuccessfully");
        }

        @Override // com.p117my.tracker.obfuscated.C12699o.c
        /* renamed from: a */
        public void mo46344a(String str) {
            C12699o.this.f38254b = str;
            this.f38255a.m46124j(str);
            C12728v0.m46439a("FirebaseAppInstanceIdProvider: retrieved firebase app instance id %" + C12699o.this.f38254b);
        }
    }

    /* renamed from: com.my.tracker.obfuscated.o$b */
    public static final class b {

        /* renamed from: a */
        public static final boolean f38257a;

        static {
            boolean zEquals;
            try {
                zEquals = FirebaseAnalytics.class.equals(FirebaseAnalytics.class);
            } catch (Throwable th2) {
                C12728v0.m46440a("FirebaseHelper: error occurred while working with FirebaseAnalytics", th2);
                zEquals = false;
            }
            f38257a = zEquals;
        }

        /* renamed from: a */
        public static void m46345a(Context context, final c cVar) {
            try {
                C12728v0.m46439a("FirebaseHelper: retrieving firebase app instance id");
                FirebaseAnalytics.getInstance(context).m42949a().mo37720d(C12650d.f37948b, new InterfaceC15260e() { // from class: com.my.tracker.obfuscated.u2
                    @Override // i10.InterfaceC15260e
                    public final void onComplete(Task task) {
                        C12699o.b.m46346a(cVar, task);
                    }
                });
            } catch (Throwable th2) {
                C12728v0.m46440a("FirebaseHelper: retrieving firebase app instance id error", th2);
                cVar.mo46343a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ void m46346a(c cVar, Task task) {
            if (task.mo37732p() && task.mo37733q()) {
                cVar.mo46344a((String) task.mo37729m());
            } else {
                cVar.mo46343a();
            }
        }
    }

    /* renamed from: com.my.tracker.obfuscated.o$c */
    public interface c {
        /* renamed from: a */
        void mo46343a();

        /* renamed from: a */
        void mo46344a(String str);
    }

    /* renamed from: a */
    public void m46340a(Context context) {
        if (this.f38253a) {
            return;
        }
        C12688l0 c12688l0M46097a = C12688l0.m46097a(context);
        String strM46117g = c12688l0M46097a.m46117g();
        this.f38254b = strM46117g;
        if (!TextUtils.isEmpty(strM46117g)) {
            C12728v0.m46439a("FirebaseAppInstanceIdProvider: retrieved cached firebase app instance id " + this.f38254b);
        }
        if (!b.f38257a) {
            C12728v0.m46439a("FirebaseAppInstanceIdProvider: firebase analytics is not available");
        } else {
            b.m46345a(context, new a(c12688l0M46097a));
            this.f38253a = true;
        }
    }

    /* renamed from: b */
    public void m46342b(Context context) {
    }

    /* renamed from: a */
    public void m46341a(C12696n0 c12696n0, Context context) {
        if (TextUtils.isEmpty(this.f38254b)) {
            return;
        }
        c12696n0.m46310i(this.f38254b);
    }
}
