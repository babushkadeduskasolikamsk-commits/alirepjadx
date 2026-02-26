package androidx.work;

import android.content.Context;
import androidx.work.C2922a;
import java.util.Collections;
import java.util.List;
import p177e4.InterfaceC14142b;

/* loaded from: classes3.dex */
public final class WorkManagerInitializer implements InterfaceC14142b {

    /* renamed from: a */
    public static final String f10545a = AbstractC2995m.m14049i("WrkMgrInitializer");

    @Override // p177e4.InterfaceC14142b
    /* renamed from: b */
    public List mo9204b() {
        return Collections.EMPTY_LIST;
    }

    @Override // p177e4.InterfaceC14142b
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public WorkManager mo9203a(Context context) {
        AbstractC2995m.m14047e().mo14050a(f10545a, "Initializing WorkManager with default configuration.");
        WorkManager.m13717i(context, new C2922a.b().m13751a());
        return WorkManager.m13716h(context);
    }
}
