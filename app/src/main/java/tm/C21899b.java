package tm;

import android.content.Context;
import android.view.View;
import com.aliexpress.aer.core.utils.C5295g;
import com.aliexpress.aer.notifications.settings.platform.presentation.model.DisableSettingsAlert;
import kotlin.jvm.internal.Intrinsics;
import p434nm.C19485c;

/* renamed from: tm.b */
/* loaded from: classes4.dex */
public final class C21899b extends AbstractC21901d {

    /* renamed from: u */
    public final C19485c f65223u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21899b(C19485c binding) {
        super(binding, null);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.f65223u = binding;
        binding.f57143c.setOnClickListener(new View.OnClickListener() { // from class: tm.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C21899b.m69946P(this.f65222a, view);
            }
        });
    }

    /* renamed from: P */
    public static void m69946P(C21899b c21899b, View view) {
        C5295g c5295g = C5295g.f18346a;
        Context context = c21899b.f9228a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c5295g.m21562a(context);
    }

    /* renamed from: Q */
    public final void m69947Q(DisableSettingsAlert data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C19485c c19485c = this.f65223u;
        c19485c.f57144d.setText(data.getTitle());
        c19485c.f57142b.setText(data.getDescription());
        c19485c.f57143c.setText(data.getActionTitle());
    }
}
