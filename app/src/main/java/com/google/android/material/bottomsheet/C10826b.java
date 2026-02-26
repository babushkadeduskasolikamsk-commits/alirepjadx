package com.google.android.material.bottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.C0527n;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* renamed from: com.google.android.material.bottomsheet.b */
/* loaded from: classes.dex */
public class C10826b extends C0527n {

    /* renamed from: J0 */
    public boolean f32984J0;

    /* renamed from: com.google.android.material.bottomsheet.b$b */
    /* loaded from: classes5.dex */
    public class b extends BottomSheetBehavior.AbstractC10821g {
        public b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC10821g
        /* renamed from: b */
        public void mo28294b(View view, float f11) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC10821g
        /* renamed from: c */
        public void mo28196c(View view, int i11) {
            if (i11 == 5) {
                C10826b.this.m38250f5();
            }
        }
    }

    public C10826b() {
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k
    /* renamed from: P4 */
    public void mo9955P4() {
        if (m38252h5(false)) {
            return;
        }
        super.mo9955P4();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k
    /* renamed from: Q4 */
    public void mo9956Q4() {
        if (m38252h5(true)) {
            return;
        }
        super.mo9956Q4();
    }

    @Override // androidx.appcompat.app.C0527n, androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k
    /* renamed from: V4 */
    public Dialog mo74V4(Bundle bundle) {
        return new DialogC10825a(m9594j2(), mo9960U4());
    }

    /* renamed from: f5 */
    public final void m38250f5() {
        if (this.f32984J0) {
            super.mo9956Q4();
        } else {
            super.mo9955P4();
        }
    }

    /* renamed from: g5 */
    public final void m38251g5(BottomSheetBehavior bottomSheetBehavior, boolean z11) {
        this.f32984J0 = z11;
        if (bottomSheetBehavior.m38212u0() == 5) {
            m38250f5();
            return;
        }
        if (m9958S4() instanceof DialogC10825a) {
            ((DialogC10825a) m9958S4()).m38243r();
        }
        bottomSheetBehavior.m38184c0(new b());
        bottomSheetBehavior.m38180Z0(5);
    }

    /* renamed from: h5 */
    public final boolean m38252h5(boolean z11) {
        Dialog dialogM9958S4 = m9958S4();
        if (!(dialogM9958S4 instanceof DialogC10825a)) {
            return false;
        }
        DialogC10825a dialogC10825a = (DialogC10825a) dialogM9958S4;
        BottomSheetBehavior bottomSheetBehaviorM38241p = dialogC10825a.m38241p();
        if (!bottomSheetBehaviorM38241p.m38157B0() || !dialogC10825a.m38242q()) {
            return false;
        }
        m38251g5(bottomSheetBehaviorM38241p, z11);
        return true;
    }

    public C10826b(int i11) {
        super(i11);
    }
}
