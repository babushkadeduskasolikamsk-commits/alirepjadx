package p239g4;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* renamed from: g4.m */
/* loaded from: classes3.dex */
public class C14729m implements InterfaceC14730n {

    /* renamed from: a */
    public final ViewGroupOverlay f43599a;

    public C14729m(ViewGroup viewGroup) {
        this.f43599a = viewGroup.getOverlay();
    }

    @Override // p239g4.InterfaceC14733q
    /* renamed from: a */
    public void mo51843a(Drawable drawable) {
        this.f43599a.add(drawable);
    }

    @Override // p239g4.InterfaceC14733q
    /* renamed from: b */
    public void mo51844b(Drawable drawable) {
        this.f43599a.remove(drawable);
    }

    @Override // p239g4.InterfaceC14730n
    /* renamed from: c */
    public void mo51845c(View view) {
        this.f43599a.add(view);
    }

    @Override // p239g4.InterfaceC14730n
    /* renamed from: d */
    public void mo51846d(View view) {
        this.f43599a.remove(view);
    }
}
