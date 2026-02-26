package tm;

import com.aliexpress.aer.notifications.settings.platform.presentation.model.Heading;
import kotlin.jvm.internal.Intrinsics;
import p434nm.C19487e;

/* renamed from: tm.c */
/* loaded from: classes4.dex */
public final class C21900c extends AbstractC21901d {

    /* renamed from: u */
    public final C19487e f65224u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21900c(C19487e binding) {
        super(binding, null);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f65224u = binding;
    }

    /* renamed from: P */
    public final void m69948P(Heading data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f65224u.f57150b.setText(data.getTitle());
    }
}
