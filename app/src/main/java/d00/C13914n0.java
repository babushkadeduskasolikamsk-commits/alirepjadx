package d00;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.view.View;
import com.google.android.gms.common.internal.zax;
import com.google.android.gms.dynamic.RemoteCreator;
import q00.BinderC20341b;

/* renamed from: d00.n0 */
/* loaded from: classes5.dex */
public final class C13914n0 extends RemoteCreator {

    /* renamed from: c */
    public static final C13914n0 f41342c = new C13914n0();

    public C13914n0() {
        super("com.google.android.gms.common.ui.SignInButtonCreatorImpl");
    }

    /* renamed from: c */
    public static View m49348c(Context context, int i11, int i12) throws RemoteCreator.RemoteCreatorException {
        C13914n0 c13914n0 = f41342c;
        try {
            zax zaxVar = new zax(1, i11, i12, null);
            return (View) BinderC20341b.m65072C2(((C13887e0) c13914n0.m34206b(context)).m49274E2(BinderC20341b.m65073D2(context), zaxVar));
        } catch (Exception e11) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 42 + String.valueOf(i12).length());
            sb2.append("Could not get button with size ");
            sb2.append(i11);
            sb2.append(" and color ");
            sb2.append(i12);
            throw new RemoteCreator.RemoteCreatorException(sb2.toString(), e11);
        }
    }

    @Override // com.google.android.gms.dynamic.RemoteCreator
    /* renamed from: a */
    public final /* synthetic */ Object mo34205a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ISignInButtonCreator");
        return iInterfaceQueryLocalInterface instanceof C13887e0 ? (C13887e0) iInterfaceQueryLocalInterface : new C13887e0(iBinder);
    }
}
