package d00;

import android.content.Intent;
import b00.InterfaceC3166j;

/* renamed from: d00.x */
/* loaded from: classes5.dex */
public final class C13937x extends AbstractDialogInterfaceOnClickListenerC13939y {

    /* renamed from: a */
    public final /* synthetic */ Intent f41362a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC3166j f41363b;

    public C13937x(Intent intent, InterfaceC3166j interfaceC3166j, int i11) {
        this.f41362a = intent;
        this.f41363b = interfaceC3166j;
    }

    @Override // d00.AbstractDialogInterfaceOnClickListenerC13939y
    /* renamed from: a */
    public final void mo49377a() {
        Intent intent = this.f41362a;
        if (intent != null) {
            this.f41363b.startActivityForResult(intent, 2);
        }
    }
}
