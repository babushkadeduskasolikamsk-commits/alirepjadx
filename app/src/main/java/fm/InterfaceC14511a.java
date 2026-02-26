package fm;

import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a;
import com.aliexpress.aer.notifications.onboarding.data.repository.NotificationsOnboardingRepositoryImpl;
import kotlin.coroutines.Continuation;
import p364kf.C17759a;

/* renamed from: fm.a */
/* loaded from: classes4.dex */
public interface InterfaceC14511a {

    /* renamed from: a */
    public static final a f42893a = a.f42894a;

    /* renamed from: fm.a$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f42894a = new a();

        /* renamed from: a */
        public final InterfaceC14511a m51065a() {
            return new NotificationsOnboardingRepositoryImpl(C17759a.m57820P() ? AbstractC4595a.m19235a(C4603d.f16735t.m19289l()) : AbstractC4595a.m19235a(C4603d.f16735t.m19291n()));
        }
    }

    /* renamed from: a */
    Object mo27204a(boolean z11, Continuation continuation);

    /* renamed from: b */
    Object mo27205b(Continuation continuation);
}
