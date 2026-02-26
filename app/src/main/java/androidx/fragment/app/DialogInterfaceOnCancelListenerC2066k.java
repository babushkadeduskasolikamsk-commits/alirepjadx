package androidx.fragment.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.view.AbstractC2181w0;
import androidx.view.AbstractC2771f;
import androidx.view.DialogC0446j;
import androidx.view.InterfaceC2143d0;
import androidx.view.InterfaceC2178v;
import androidx.view.ViewTreeViewModelStoreOwner;
import p315j$.util.Objects;

/* renamed from: androidx.fragment.app.k */
/* loaded from: classes.dex */
public class DialogInterfaceOnCancelListenerC2066k extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* renamed from: A0 */
    public boolean f7489A0;

    /* renamed from: B0 */
    public int f7490B0;

    /* renamed from: C0 */
    public boolean f7491C0;

    /* renamed from: D0 */
    public InterfaceC2143d0 f7492D0;

    /* renamed from: E0 */
    public Dialog f7493E0;

    /* renamed from: F0 */
    public boolean f7494F0;

    /* renamed from: G0 */
    public boolean f7495G0;

    /* renamed from: H0 */
    public boolean f7496H0;

    /* renamed from: I0 */
    public boolean f7497I0;

    /* renamed from: t0 */
    public Handler f7498t0;

    /* renamed from: u0 */
    public Runnable f7499u0;

    /* renamed from: v0 */
    public DialogInterface.OnCancelListener f7500v0;

    /* renamed from: w0 */
    public DialogInterface.OnDismissListener f7501w0;

    /* renamed from: x0 */
    public int f7502x0;

    /* renamed from: y0 */
    public int f7503y0;

    /* renamed from: z0 */
    public boolean f7504z0;

    /* renamed from: androidx.fragment.app.k$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DialogInterfaceOnCancelListenerC2066k.this.f7501w0.onDismiss(DialogInterfaceOnCancelListenerC2066k.this.f7493E0);
        }
    }

    /* renamed from: androidx.fragment.app.k$b */
    public class b implements DialogInterface.OnCancelListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (DialogInterfaceOnCancelListenerC2066k.this.f7493E0 != null) {
                DialogInterfaceOnCancelListenerC2066k dialogInterfaceOnCancelListenerC2066k = DialogInterfaceOnCancelListenerC2066k.this;
                dialogInterfaceOnCancelListenerC2066k.onCancel(dialogInterfaceOnCancelListenerC2066k.f7493E0);
            }
        }
    }

    /* renamed from: androidx.fragment.app.k$c */
    public class c implements DialogInterface.OnDismissListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (DialogInterfaceOnCancelListenerC2066k.this.f7493E0 != null) {
                DialogInterfaceOnCancelListenerC2066k dialogInterfaceOnCancelListenerC2066k = DialogInterfaceOnCancelListenerC2066k.this;
                dialogInterfaceOnCancelListenerC2066k.onDismiss(dialogInterfaceOnCancelListenerC2066k.f7493E0);
            }
        }
    }

    /* renamed from: androidx.fragment.app.k$d */
    public class d implements InterfaceC2143d0 {
        public d() {
        }

        @Override // androidx.view.InterfaceC2143d0
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo3238a(InterfaceC2178v interfaceC2178v) {
            if (interfaceC2178v == null || !DialogInterfaceOnCancelListenerC2066k.this.f7489A0) {
                return;
            }
            View viewM9628u4 = DialogInterfaceOnCancelListenerC2066k.this.m9628u4();
            if (viewM9628u4.getParent() != null) {
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
            if (DialogInterfaceOnCancelListenerC2066k.this.f7493E0 != null) {
                if (FragmentManager.m9674T0(3)) {
                    toString();
                    Objects.toString(DialogInterfaceOnCancelListenerC2066k.this.f7493E0);
                }
                DialogInterfaceOnCancelListenerC2066k.this.f7493E0.setContentView(viewM9628u4);
            }
        }
    }

    /* renamed from: androidx.fragment.app.k$e */
    public class e extends AbstractC2080r {

        /* renamed from: a */
        public final /* synthetic */ AbstractC2080r f7509a;

        public e(AbstractC2080r abstractC2080r) {
            this.f7509a = abstractC2080r;
        }

        @Override // androidx.fragment.app.AbstractC2080r
        /* renamed from: c */
        public View mo9647c(int i11) {
            return this.f7509a.mo9648d() ? this.f7509a.mo9647c(i11) : DialogInterfaceOnCancelListenerC2066k.this.m9961W4(i11);
        }

        @Override // androidx.fragment.app.AbstractC2080r
        /* renamed from: d */
        public boolean mo9648d() {
            return this.f7509a.mo9648d() || DialogInterfaceOnCancelListenerC2066k.this.m9962X4();
        }
    }

    public DialogInterfaceOnCancelListenerC2066k() {
        this.f7499u0 = new a();
        this.f7500v0 = new b();
        this.f7501w0 = new c();
        this.f7502x0 = 0;
        this.f7503y0 = 0;
        this.f7504z0 = true;
        this.f7489A0 = true;
        this.f7490B0 = -1;
        this.f7492D0 = new d();
        this.f7497I0 = false;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: J3 */
    public void mo9530J3(Bundle bundle) {
        super.mo9530J3(bundle);
        Dialog dialog = this.f7493E0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i11 = this.f7502x0;
        if (i11 != 0) {
            bundle.putInt("android:style", i11);
        }
        int i12 = this.f7503y0;
        if (i12 != 0) {
            bundle.putInt("android:theme", i12);
        }
        boolean z11 = this.f7504z0;
        if (!z11) {
            bundle.putBoolean("android:cancelable", z11);
        }
        boolean z12 = this.f7489A0;
        if (!z12) {
            bundle.putBoolean("android:showsDialog", z12);
        }
        int i13 = this.f7490B0;
        if (i13 != -1) {
            bundle.putInt("android:backStackId", i13);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: K3 */
    public void mo788K3() {
        super.mo788K3();
        Dialog dialog = this.f7493E0;
        if (dialog != null) {
            this.f7494F0 = false;
            dialog.show();
            View decorView = this.f7493E0.getWindow().getDecorView();
            AbstractC2181w0.m10426a(decorView, this);
            ViewTreeViewModelStoreOwner.m10312b(decorView, this);
            AbstractC2771f.m13087a(decorView, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: L3 */
    public void mo9535L3() {
        super.mo9535L3();
        Dialog dialog = this.f7493E0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: N3 */
    public void mo9540N3(Bundle bundle) {
        Bundle bundle2;
        super.mo9540N3(bundle);
        if (this.f7493E0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f7493E0.onRestoreInstanceState(bundle2);
    }

    /* renamed from: P4 */
    public void mo9955P4() {
        m9957R4(false, false, false);
    }

    /* renamed from: Q4 */
    public void mo9956Q4() {
        m9957R4(true, false, false);
    }

    /* renamed from: R4 */
    public final void m9957R4(boolean z11, boolean z12, boolean z13) {
        if (this.f7495G0) {
            return;
        }
        this.f7495G0 = true;
        this.f7496H0 = false;
        Dialog dialog = this.f7493E0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f7493E0.dismiss();
            if (!z12) {
                if (Looper.myLooper() == this.f7498t0.getLooper()) {
                    onDismiss(this.f7493E0);
                } else {
                    this.f7498t0.post(this.f7499u0);
                }
            }
        }
        this.f7494F0 = true;
        if (this.f7490B0 >= 0) {
            if (z13) {
                m9502A2().m9782m1(this.f7490B0, 1);
            } else {
                m9502A2().m9773j1(this.f7490B0, 1, z11);
            }
            this.f7490B0 = -1;
            return;
        }
        AbstractC2075o0 abstractC2075o0M9794r = m9502A2().m9794r();
        abstractC2075o0M9794r.m10028u(true);
        abstractC2075o0M9794r.mo9925o(this);
        if (z13) {
            abstractC2075o0M9794r.mo9921j();
        } else if (z11) {
            abstractC2075o0M9794r.mo9920i();
        } else {
            abstractC2075o0M9794r.mo9919h();
        }
    }

    /* renamed from: S4 */
    public Dialog m9958S4() {
        return this.f7493E0;
    }

    /* renamed from: T4 */
    public boolean m9959T4() {
        return this.f7489A0;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: U3 */
    public void mo9554U3(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.mo9554U3(layoutInflater, viewGroup, bundle);
        if (this.f7235J != null || this.f7493E0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f7493E0.onRestoreInstanceState(bundle2);
    }

    /* renamed from: U4 */
    public int mo9960U4() {
        return this.f7503y0;
    }

    /* renamed from: V4 */
    public Dialog mo74V4(Bundle bundle) {
        if (FragmentManager.m9674T0(3)) {
            toString();
        }
        return new DialogC0446j(m9619r4(), mo9960U4());
    }

    /* renamed from: W4 */
    public View m9961W4(int i11) {
        Dialog dialog = this.f7493E0;
        if (dialog != null) {
            return dialog.findViewById(i11);
        }
        return null;
    }

    /* renamed from: X4 */
    public boolean m9962X4() {
        return this.f7497I0;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: Y1 */
    public AbstractC2080r mo9561Y1() {
        return new e(super.mo9561Y1());
    }

    /* renamed from: Y4 */
    public final void m9963Y4(Bundle bundle) {
        if (this.f7489A0 && !this.f7497I0) {
            try {
                this.f7491C0 = true;
                Dialog dialogMo74V4 = mo74V4(bundle);
                this.f7493E0 = dialogMo74V4;
                if (this.f7489A0) {
                    mo1547c5(dialogMo74V4, this.f7502x0);
                    Context contextM9594j2 = m9594j2();
                    if (contextM9594j2 instanceof Activity) {
                        this.f7493E0.setOwnerActivity((Activity) contextM9594j2);
                    }
                    this.f7493E0.setCancelable(this.f7504z0);
                    this.f7493E0.setOnCancelListener(this.f7500v0);
                    this.f7493E0.setOnDismissListener(this.f7501w0);
                    this.f7497I0 = true;
                } else {
                    this.f7493E0 = null;
                }
                this.f7491C0 = false;
            } catch (Throwable th2) {
                this.f7491C0 = false;
                throw th2;
            }
        }
    }

    /* renamed from: Z4 */
    public final Dialog m9964Z4() {
        Dialog dialogM9958S4 = m9958S4();
        if (dialogM9958S4 != null) {
            return dialogM9958S4;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    /* renamed from: a5 */
    public void m9965a5(boolean z11) {
        this.f7489A0 = z11;
    }

    /* renamed from: b5 */
    public void m9966b5(int i11, int i12) {
        if (FragmentManager.m9674T0(2)) {
            toString();
        }
        this.f7502x0 = i11;
        if (i11 == 2 || i11 == 3) {
            this.f7503y0 = R.style.Theme.Panel;
        }
        if (i12 != 0) {
            this.f7503y0 = i12;
        }
    }

    /* renamed from: c5 */
    public void mo1547c5(Dialog dialog, int i11) {
        if (i11 != 1 && i11 != 2) {
            if (i11 != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    /* renamed from: d5 */
    public void mo75d5(FragmentManager fragmentManager, String str) {
        this.f7495G0 = false;
        this.f7496H0 = true;
        AbstractC2075o0 abstractC2075o0M9794r = fragmentManager.m9794r();
        abstractC2075o0M9794r.m10028u(true);
        abstractC2075o0M9794r.m10020e(this, str);
        abstractC2075o0M9794r.mo9919h();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle bundle) {
        super.mo9592i3(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: l3 */
    public void mo9601l3(Context context) {
        super.mo9601l3(context);
        m9553U2().m10278j(this.f7492D0);
        if (this.f7496H0) {
            return;
        }
        this.f7495G0 = false;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle bundle) {
        super.mo791o3(bundle);
        this.f7498t0 = new Handler();
        this.f7489A0 = this.f7280z == 0;
        if (bundle != null) {
            this.f7502x0 = bundle.getInt("android:style", 0);
            this.f7503y0 = bundle.getInt("android:theme", 0);
            this.f7504z0 = bundle.getBoolean("android:cancelable", true);
            this.f7489A0 = bundle.getBoolean("android:showsDialog", this.f7489A0);
            this.f7490B0 = bundle.getInt("android:backStackId", -1);
        }
    }

    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f7494F0) {
            return;
        }
        if (FragmentManager.m9674T0(3)) {
            toString();
        }
        m9957R4(true, true, false);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        Dialog dialog = this.f7493E0;
        if (dialog != null) {
            this.f7494F0 = true;
            dialog.setOnDismissListener(null);
            this.f7493E0.dismiss();
            if (!this.f7495G0) {
                onDismiss(this.f7493E0);
            }
            this.f7493E0 = null;
            this.f7497I0 = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: w3 */
    public void mo9632w3() {
        super.mo9632w3();
        if (!this.f7496H0 && !this.f7495G0) {
            this.f7495G0 = true;
        }
        m9553U2().mo10282n(this.f7492D0);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: x3 */
    public LayoutInflater mo9635x3(Bundle bundle) {
        LayoutInflater layoutInflaterMo9635x3 = super.mo9635x3(bundle);
        if (this.f7489A0 && !this.f7491C0) {
            m9963Y4(bundle);
            if (FragmentManager.m9674T0(2)) {
                toString();
            }
            Dialog dialog = this.f7493E0;
            if (dialog != null) {
                return layoutInflaterMo9635x3.cloneInContext(dialog.getContext());
            }
        } else if (FragmentManager.m9674T0(2)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("getting layout inflater for DialogFragment ");
            sb2.append(this);
        }
        return layoutInflaterMo9635x3;
    }

    public DialogInterfaceOnCancelListenerC2066k(int i11) {
        super(i11);
        this.f7499u0 = new a();
        this.f7500v0 = new b();
        this.f7501w0 = new c();
        this.f7502x0 = 0;
        this.f7503y0 = 0;
        this.f7504z0 = true;
        this.f7489A0 = true;
        this.f7490B0 = -1;
        this.f7492D0 = new d();
        this.f7497I0 = false;
    }
}
