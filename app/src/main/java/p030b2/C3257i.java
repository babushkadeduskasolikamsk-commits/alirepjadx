package p030b2;

import androidx.view.AbstractC2137a0;
import androidx.view.InterfaceC2143d0;
import androidx.view.LiveData;

/* renamed from: b2.i */
/* loaded from: classes3.dex */
public final class C3257i extends AbstractC2137a0 {

    /* renamed from: m */
    public LiveData f11655m;

    @Override // androidx.view.LiveData
    /* renamed from: f */
    public Object mo3271f() {
        LiveData liveData = this.f11655m;
        if (liveData == null) {
            return null;
        }
        return liveData.mo3271f();
    }

    /* renamed from: r */
    public void m14902r(LiveData liveData) {
        LiveData liveData2 = this.f11655m;
        if (liveData2 != null) {
            super.m10317q(liveData2);
        }
        this.f11655m = liveData;
        super.mo3272p(liveData, new InterfaceC2143d0() { // from class: b2.h
            @Override // androidx.view.InterfaceC2143d0
            /* renamed from: a */
            public final void mo3238a(Object obj) {
                this.f11652a.mo10283o(obj);
            }
        });
    }
}
