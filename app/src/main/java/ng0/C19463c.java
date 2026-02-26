package ng0;

import android.content.Context;
import com.google.android.gms.common.api.AbstractC8908b;
import com.google.android.gms.tasks.Task;
import i10.InterfaceC15260e;
import i10.InterfaceC15262f;
import jg0.InterfaceC17503b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import qg0.InterfaceC20477b;
import ru.mail.libverify.platform.firebase.FirebaseCoreService;
import uz.AbstractC22306a;
import uz.AbstractC22307b;

/* renamed from: ng0.c */
/* loaded from: classes6.dex */
public final class C19463c implements InterfaceC20477b {

    /* renamed from: a */
    public Task f57073a;

    /* renamed from: c */
    public static final void m62396c(Runnable success, Task it) {
        Intrinsics.checkNotNullParameter(success, "$success");
        Intrinsics.checkNotNullParameter(it, "it");
        success.run();
    }

    /* renamed from: d */
    public static final void m62397d(C19463c this$0, Function1 failure, Exception it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(failure, "$failure");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.f57073a = null;
        failure.invoke(it);
    }

    @Override // qg0.InterfaceC20477b
    /* renamed from: a */
    public final void mo62398a(int i11, String smsText, Runnable success, Runnable timeout) {
        Intrinsics.checkNotNullParameter(smsText, "smsText");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        FirebaseCoreService.INSTANCE.getClass();
        FirebaseCoreService.Companion.m68293a().mo52119a("FirebaseSmsRetrieverPlatformManager", "received status: " + AbstractC8908b.m34039a(i11) + " with sms text: " + smsText);
        this.f57073a = null;
        if (i11 == 0) {
            success.run();
        } else {
            if (i11 != 15) {
                return;
            }
            timeout.run();
        }
    }

    @Override // qg0.InterfaceC20477b
    /* renamed from: b */
    public final void mo62399b(Context context, final Runnable success, final Function1 failure) {
        Task taskMo37719c;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(failure, "failure");
        FirebaseCoreService.INSTANCE.getClass();
        InterfaceC17503b interfaceC17503bM68293a = FirebaseCoreService.Companion.m68293a();
        if (this.f57073a != null) {
            interfaceC17503bM68293a.mo52120d("FirebaseSmsRetrieverPlatformManager", "SmsRetrieverClient has been already subscribed");
            return;
        }
        try {
            AbstractC22307b abstractC22307bM71191a = AbstractC22306a.m71191a(context);
            Intrinsics.checkNotNullExpressionValue(abstractC22307bM71191a, "getClient(...)");
            interfaceC17503bM68293a.mo52120d("FirebaseSmsRetrieverPlatformManager", "SmsRetrieverClient started");
            Task taskMo71192A = abstractC22307bM71191a.mo71192A();
            this.f57073a = taskMo71192A;
            if (taskMo71192A == null || (taskMo37719c = taskMo71192A.mo37719c(new InterfaceC15260e() { // from class: ng0.a
                @Override // i10.InterfaceC15260e
                public final void onComplete(Task task) {
                    C19463c.m62396c(success, task);
                }
            })) == null) {
                return;
            }
            taskMo37719c.mo37721e(new InterfaceC15262f() { // from class: ng0.b
                @Override // i10.InterfaceC15262f
                public final void onFailure(Exception exc) {
                    C19463c.m62397d(this.f57071a, failure, exc);
                }
            });
        } catch (Throwable th2) {
            interfaceC17503bM68293a.mo52122e("FirebaseSmsRetrieverPlatformManager", "SmsRetrieverClient init error", th2);
        }
    }
}
