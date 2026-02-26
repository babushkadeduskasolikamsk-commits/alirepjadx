package b00;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* renamed from: b00.b3 */
/* loaded from: classes5.dex */
public final class C3137b3 extends Fragment implements InterfaceC3166j {

    /* renamed from: u0 */
    public static final WeakHashMap f11372u0 = new WeakHashMap();

    /* renamed from: t0 */
    public final C3132a3 f11373t0 = new C3132a3();

    /* renamed from: M4 */
    public static C3137b3 m14600M4(FragmentActivity fragmentActivity) {
        C3137b3 c3137b3;
        FragmentManager fragmentManagerM9661l1 = fragmentActivity.m9661l1();
        WeakHashMap weakHashMap = f11372u0;
        WeakReference weakReference = (WeakReference) weakHashMap.get(fragmentActivity);
        if (weakReference != null && (c3137b3 = (C3137b3) weakReference.get()) != null) {
            return c3137b3;
        }
        try {
            C3137b3 c3137b32 = (C3137b3) fragmentManagerM9661l1.m9792q0("SLifecycleFragmentImpl");
            if (c3137b32 == null || c3137b32.m9580e3()) {
                c3137b32 = new C3137b3();
                fragmentManagerM9661l1.m9794r().m10020e(c3137b32, "SLifecycleFragmentImpl").mo9920i();
            }
            weakHashMap.put(fragmentActivity, new WeakReference(c3137b32));
            return c3137b32;
        } catch (ClassCastException e11) {
            throw new IllegalStateException("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e11);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: I3 */
    public final void mo9527I3() {
        super.mo9527I3();
        this.f11373t0.m14590e();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: J3 */
    public final void mo9530J3(Bundle bundle) {
        super.mo9530J3(bundle);
        this.f11373t0.m14592g(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: K3 */
    public final void mo788K3() {
        super.mo788K3();
        this.f11373t0.m14589d();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: L3 */
    public final void mo9535L3() {
        super.mo9535L3();
        this.f11373t0.m14593h();
    }

    @Override // b00.InterfaceC3166j
    /* renamed from: X */
    public final AbstractC3162i mo14601X(String str, Class cls) {
        return this.f11373t0.m14586a(str, cls);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: Z1 */
    public final void mo9564Z1(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.mo9564Z1(str, fileDescriptor, printWriter, strArr);
        this.f11373t0.m14595j(str, fileDescriptor, printWriter, strArr);
    }

    @Override // b00.InterfaceC3166j
    /* renamed from: a1 */
    public final void mo14602a1(String str, AbstractC3162i abstractC3162i) {
        this.f11373t0.m14587b(str, abstractC3162i);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: j3 */
    public final void mo9595j3(int i11, int i12, Intent intent) {
        super.mo9595j3(i11, i12, intent);
        this.f11373t0.m14591f(i11, i12, intent);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public final void mo791o3(Bundle bundle) {
        super.mo791o3(bundle);
        this.f11373t0.m14588c(bundle);
    }

    @Override // b00.InterfaceC3166j
    /* renamed from: s1 */
    public final Activity mo14603s1() {
        return m9576d2();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: t3 */
    public final void mo9624t3() {
        super.mo9624t3();
        this.f11373t0.m14594i();
    }
}
