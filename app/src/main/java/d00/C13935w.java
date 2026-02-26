package d00;

import android.app.Activity;
import android.content.Intent;

/* renamed from: d00.w */
/* loaded from: classes5.dex */
public final class C13935w extends AbstractDialogInterfaceOnClickListenerC13939y {

    /* renamed from: a */
    public final /* synthetic */ Intent f41359a;

    /* renamed from: b */
    public final /* synthetic */ Activity f41360b;

    /* renamed from: c */
    public final /* synthetic */ int f41361c;

    public C13935w(Intent intent, Activity activity, int i11) {
        this.f41359a = intent;
        this.f41360b = activity;
        this.f41361c = i11;
    }

    @Override // d00.AbstractDialogInterfaceOnClickListenerC13939y
    /* renamed from: a */
    public final void mo49377a() {
        Intent intent = this.f41359a;
        if (intent != null) {
            this.f41360b.startActivityForResult(intent, this.f41361c);
        }
    }
}
