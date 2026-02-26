package p792ys;

import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ys.a */
/* loaded from: classes4.dex */
public final class ViewOnClickListenerC23259a implements View.OnClickListener {

    /* renamed from: a */
    public final int f69265a;

    /* renamed from: b */
    public final Function0 f69266b;

    /* renamed from: c */
    public int f69267c;

    public ViewOnClickListenerC23259a(int i11, Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.f69265a = i11;
        this.f69266b = action;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i11 = this.f69267c + 1;
        this.f69267c = i11;
        if (i11 == this.f69265a) {
            this.f69266b.invoke();
            this.f69267c = 0;
        }
    }
}
