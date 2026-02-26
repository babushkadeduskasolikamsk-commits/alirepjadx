package b00;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* renamed from: b00.y2 */
/* loaded from: classes5.dex */
public final class FragmentC3229y2 extends Fragment implements InterfaceC3166j {

    /* renamed from: b */
    public static final WeakHashMap f11620b = new WeakHashMap();

    /* renamed from: a */
    public final C3132a3 f11621a = new C3132a3();

    /* renamed from: a */
    public static FragmentC3229y2 m14889a(Activity activity) {
        FragmentC3229y2 fragmentC3229y2;
        WeakHashMap weakHashMap = f11620b;
        WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
        if (weakReference != null && (fragmentC3229y2 = (FragmentC3229y2) weakReference.get()) != null) {
            return fragmentC3229y2;
        }
        try {
            FragmentC3229y2 fragmentC3229y22 = (FragmentC3229y2) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (fragmentC3229y22 == null || fragmentC3229y22.isRemoving()) {
                fragmentC3229y22 = new FragmentC3229y2();
                activity.getFragmentManager().beginTransaction().add(fragmentC3229y22, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap.put(activity, new WeakReference(fragmentC3229y22));
            return fragmentC3229y22;
        } catch (ClassCastException e11) {
            throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e11);
        }
    }

    @Override // b00.InterfaceC3166j
    /* renamed from: X */
    public final AbstractC3162i mo14601X(String str, Class cls) {
        return this.f11621a.m14586a(str, cls);
    }

    @Override // b00.InterfaceC3166j
    /* renamed from: a1 */
    public final void mo14602a1(String str, AbstractC3162i abstractC3162i) {
        this.f11621a.m14587b(str, abstractC3162i);
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        this.f11621a.m14595j(str, fileDescriptor, printWriter, strArr);
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        this.f11621a.m14591f(i11, i12, intent);
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f11621a.m14588c(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f11621a.m14594i();
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f11621a.m14590e();
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f11621a.m14592g(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f11621a.m14589d();
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f11621a.m14593h();
    }

    @Override // b00.InterfaceC3166j
    /* renamed from: s1 */
    public final Activity mo14603s1() {
        return getActivity();
    }
}
