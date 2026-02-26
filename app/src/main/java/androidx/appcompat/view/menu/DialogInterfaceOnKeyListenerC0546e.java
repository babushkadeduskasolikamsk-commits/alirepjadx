package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.DialogInterfaceC0516c;
import androidx.appcompat.view.menu.InterfaceC0549h;
import p378l0.AbstractC18821g;

/* renamed from: androidx.appcompat.view.menu.e */
/* loaded from: classes3.dex */
public class DialogInterfaceOnKeyListenerC0546e implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, InterfaceC0549h.a {

    /* renamed from: a */
    public C0545d f1731a;

    /* renamed from: b */
    public DialogInterfaceC0516c f1732b;

    /* renamed from: c */
    public C0543b f1733c;

    /* renamed from: d */
    public InterfaceC0549h.a f1734d;

    public DialogInterfaceOnKeyListenerC0546e(C0545d c0545d) {
        this.f1731a = c0545d;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h.a
    /* renamed from: a */
    public void mo1477a(C0545d c0545d, boolean z11) {
        if (z11 || c0545d == this.f1731a) {
            m1759c();
        }
        InterfaceC0549h.a aVar = this.f1734d;
        if (aVar != null) {
            aVar.mo1477a(c0545d, z11);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h.a
    /* renamed from: b */
    public boolean mo1478b(C0545d c0545d) {
        InterfaceC0549h.a aVar = this.f1734d;
        if (aVar != null) {
            return aVar.mo1478b(c0545d);
        }
        return false;
    }

    /* renamed from: c */
    public void m1759c() {
        DialogInterfaceC0516c dialogInterfaceC0516c = this.f1732b;
        if (dialogInterfaceC0516c != null) {
            dialogInterfaceC0516c.dismiss();
        }
    }

    /* renamed from: d */
    public void m1760d(IBinder iBinder) {
        C0545d c0545d = this.f1731a;
        DialogInterfaceC0516c.a aVar = new DialogInterfaceC0516c.a(c0545d.m1755w());
        C0543b c0543b = new C0543b(aVar.m1516b(), AbstractC18821g.f54612l);
        this.f1733c = c0543b;
        c0543b.mo1650e(this);
        this.f1731a.m1727b(this.f1733c);
        aVar.m1517c(this.f1733c.m1688b(), this);
        View viewM1700A = c0545d.m1700A();
        if (viewM1700A != null) {
            aVar.m1519e(viewM1700A);
        } else {
            aVar.m1521g(c0545d.m1757y()).m1534t(c0545d.m1758z());
        }
        aVar.m1529o(this);
        DialogInterfaceC0516c dialogInterfaceC0516cM1515a = aVar.m1515a();
        this.f1732b = dialogInterfaceC0516cM1515a;
        dialogInterfaceC0516cM1515a.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f1732b.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f1732b.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i11) {
        this.f1731a.m1713O((C0547f) this.f1733c.m1688b().getItem(i11), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f1733c.mo1647a(this.f1731a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i11 == 82 || i11 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f1732b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f1732b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f1731a.m1733e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f1731a.performShortcut(i11, keyEvent, 0);
    }
}
