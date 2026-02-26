package p621ta;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;

/* renamed from: ta.a */
/* loaded from: classes4.dex */
public abstract class AbstractDialogC21823a extends Dialog implements DialogInterface.OnShowListener {

    /* renamed from: a */
    public DialogInterface.OnShowListener f64837a;

    public AbstractDialogC21823a(Context context, int i11) {
        super(context, i11);
    }

    /* renamed from: a */
    public final void m69737a() {
        super.setOnShowListener(this);
    }

    /* renamed from: b */
    public final void m69738b(View view) {
        setContentView(view);
    }

    public void onShow(DialogInterface dialogInterface) {
        DialogInterface.OnShowListener onShowListener = this.f64837a;
        if (onShowListener != null) {
            onShowListener.onShow(dialogInterface);
        }
    }

    @Override // android.app.Dialog
    public final void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        this.f64837a = onShowListener;
    }
}
