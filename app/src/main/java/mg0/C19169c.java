package mg0;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.google.firebase.C12096f;
import com.google.firebase.C12116m;
import com.google.firebase.messaging.FirebaseMessaging;
import i10.InterfaceC15260e;
import jg0.InterfaceC17503b;
import kotlin.jvm.internal.Intrinsics;
import pg0.InterfaceC20186b;
import ru.mail.libverify.platform.firebase.FirebaseCoreService;
import sg0.C21544a;

/* renamed from: mg0.c */
/* loaded from: classes3.dex */
public final class C19169c implements InterfaceC20186b {

    /* renamed from: a */
    public final InterfaceC17503b f55895a;

    public C19169c(InterfaceC17503b log) {
        Intrinsics.checkNotNullParameter(log, "log");
        this.f55895a = log;
    }

    /* renamed from: c */
    public static final void m61460c(InterfaceC20186b.a callback, Task task) {
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.mo37733q()) {
            Object objMo37729m = task.mo37729m();
            Intrinsics.checkNotNullExpressionValue(objMo37729m, "getResult(...)");
            callback.mo62779a((String) objMo37729m);
        } else {
            Exception excMo37728l = task.mo37728l();
            if (excMo37728l == null) {
                excMo37728l = new Exception();
            }
            callback.mo62780b(excMo37728l);
        }
    }

    @Override // pg0.InterfaceC20186b
    /* renamed from: a */
    public final void mo61461a(Context context, String scope, final InterfaceC20186b.a callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            ((FirebaseMessaging) m61462b(context).m43497j(FirebaseMessaging.class)).getToken().mo37719c(new InterfaceC15260e() { // from class: mg0.b
                @Override // i10.InterfaceC15260e
                public final void onComplete(Task task) {
                    C19169c.m61460c(callback, task);
                }
            });
        } catch (Throwable th2) {
            callback.mo62780b(th2);
        }
    }

    /* renamed from: b */
    public final C12096f m61462b(Context context) {
        try {
            C12096f c12096fM43489n = C12096f.m43489n("libverify");
            Intrinsics.checkNotNullExpressionValue(c12096fM43489n, "getInstance(...)");
            return c12096fM43489n;
        } catch (IllegalStateException e11) {
            this.f55895a.mo52119a("id provider", "get firebase app instance " + e11.getMessage());
            C12116m.b bVar = new C12116m.b();
            C21544a c21544a = C21544a.f63837a;
            C12096f c12096fM43492u = C12096f.m43492u(context, bVar.m43634d(c21544a.m69152a(FirebaseCoreService.SENDER_ID)).m43633c(c21544a.m69152a("MToyOTcxMDkwMzYzNDk6YW5kcm9pZDpiNzJlNGVkMGZmY2RkYTM5")).m43632b(c21544a.m69152a("QUl6YVN5QTUwclhhU0xZSWV3MWtidHlHX09MUnBVRlNpN2xWZEE0")).m43635e(c21544a.m69152a("Z2VuaWFsLXVuaW9uLTkxODA5")).m43631a(), "libverify");
            Intrinsics.checkNotNullExpressionValue(c12096fM43492u, "initializeApp(...)");
            return c12096fM43492u;
        }
    }
}
