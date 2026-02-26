package p239g4;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* renamed from: g4.p */
/* loaded from: classes3.dex */
public class C14732p implements InterfaceC14733q {

    /* renamed from: a */
    public final ViewOverlay f43601a;

    public C14732p(View view) {
        this.f43601a = view.getOverlay();
    }

    @Override // p239g4.InterfaceC14733q
    /* renamed from: a */
    public void mo51843a(Drawable drawable) {
        this.f43601a.add(drawable);
    }

    @Override // p239g4.InterfaceC14733q
    /* renamed from: b */
    public void mo51844b(Drawable drawable) {
        this.f43601a.remove(drawable);
    }
}
