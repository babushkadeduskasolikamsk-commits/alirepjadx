package p239g4;

import android.view.View;
import android.view.WindowId;

/* renamed from: g4.y */
/* loaded from: classes3.dex */
public class C14741y implements InterfaceC14742z {

    /* renamed from: a */
    public final WindowId f43614a;

    public C14741y(View view) {
        this.f43614a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof C14741y) && ((C14741y) obj).f43614a.equals(this.f43614a);
    }

    public int hashCode() {
        return this.f43614a.hashCode();
    }
}
