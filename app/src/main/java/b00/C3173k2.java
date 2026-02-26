package b00;

import a00.C0013d;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC8910d;
import d00.AbstractC13910m;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: b00.k2 */
/* loaded from: classes5.dex */
public final class C3173k2 extends AbstractDialogInterfaceOnCancelListenerC3189o2 {

    /* renamed from: f */
    public final SparseArray f11464f;

    public C3173k2(InterfaceC3166j interfaceC3166j) {
        super(interfaceC3166j, C0013d.m8p());
        this.f11464f = new SparseArray();
        this.f11446a.mo14602a1("AutoManageHelper", this);
    }

    /* renamed from: t */
    public static C3173k2 m14743t(C3158h c3158h) {
        InterfaceC3166j interfaceC3166jM14721d = AbstractC3162i.m14721d(c3158h);
        C3173k2 c3173k2 = (C3173k2) interfaceC3166jM14721d.mo14601X("AutoManageHelper", C3173k2.class);
        return c3173k2 != null ? c3173k2 : new C3173k2(interfaceC3166jM14721d);
    }

    @Override // b00.AbstractC3162i
    /* renamed from: a */
    public final void mo14722a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        for (int i11 = 0; i11 < this.f11464f.size(); i11++) {
            C3169j2 c3169j2M14748w = m14748w(i11);
            if (c3169j2M14748w != null) {
                printWriter.append((CharSequence) str).append("GoogleApiClient #").print(c3169j2M14748w.f11454a);
                printWriter.println(StringUtils.PROCESS_POSTFIX_DELIMITER);
                c3169j2M14748w.f11455g.mo14821f(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
            }
        }
    }

    @Override // b00.AbstractDialogInterfaceOnCancelListenerC3189o2, b00.AbstractC3162i
    /* renamed from: j */
    public final void mo14729j() {
        super.mo14729j();
        SparseArray sparseArray = this.f11464f;
        boolean z11 = this.f11517b;
        String strValueOf = String.valueOf(sparseArray);
        new StringBuilder(String.valueOf(z11).length() + 9 + strValueOf.length());
        if (this.f11518c.get() == null) {
            for (int i11 = 0; i11 < sparseArray.size(); i11++) {
                C3169j2 c3169j2M14748w = m14748w(i11);
                if (c3169j2M14748w != null) {
                    c3169j2M14748w.f11455g.mo14819d();
                }
            }
        }
    }

    @Override // b00.AbstractDialogInterfaceOnCancelListenerC3189o2, b00.AbstractC3162i
    /* renamed from: k */
    public final void mo14730k() {
        super.mo14730k();
        for (int i11 = 0; i11 < this.f11464f.size(); i11++) {
            C3169j2 c3169j2M14748w = m14748w(i11);
            if (c3169j2M14748w != null) {
                c3169j2M14748w.f11455g.mo14820e();
            }
        }
    }

    @Override // b00.AbstractDialogInterfaceOnCancelListenerC3189o2
    /* renamed from: o */
    public final void mo14744o(ConnectionResult connectionResult, int i11) {
        if (i11 < 0) {
            Log.wtf("AutoManageHelper", "AutoManageLifecycleHelper received onErrorResolutionFailed callback but no failing client ID is set", new Exception());
            return;
        }
        C3169j2 c3169j2 = (C3169j2) this.f11464f.get(i11);
        if (c3169j2 != null) {
            m14747v(i11);
            AbstractC8910d.c cVar = c3169j2.f11456h;
            if (cVar != null) {
                cVar.onConnectionFailed(connectionResult);
            }
        }
    }

    @Override // b00.AbstractDialogInterfaceOnCancelListenerC3189o2
    /* renamed from: p */
    public final void mo14745p() {
        for (int i11 = 0; i11 < this.f11464f.size(); i11++) {
            C3169j2 c3169j2M14748w = m14748w(i11);
            if (c3169j2M14748w != null) {
                c3169j2M14748w.f11455g.mo14819d();
            }
        }
    }

    /* renamed from: u */
    public final void m14746u(int i11, AbstractC8910d abstractC8910d, AbstractC8910d.c cVar) {
        AbstractC13910m.m49336m(abstractC8910d, "GoogleApiClient instance cannot be null");
        SparseArray sparseArray = this.f11464f;
        int iIndexOfKey = sparseArray.indexOfKey(i11);
        StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 43);
        sb2.append("Already managing a GoogleApiClient with id ");
        sb2.append(i11);
        AbstractC13910m.m49340q(iIndexOfKey < 0, sb2.toString());
        C3177l2 c3177l2 = (C3177l2) this.f11518c.get();
        boolean z11 = this.f11517b;
        String strValueOf = String.valueOf(c3177l2);
        new StringBuilder(String.valueOf(i11).length() + 32 + String.valueOf(z11).length() + 1 + strValueOf.length());
        C3169j2 c3169j2 = new C3169j2(this, i11, abstractC8910d, cVar);
        abstractC8910d.mo14824l(c3169j2);
        sparseArray.put(i11, c3169j2);
        if (this.f11517b && c3177l2 == null) {
            "connecting ".concat(abstractC8910d.toString());
            abstractC8910d.mo14819d();
        }
    }

    /* renamed from: v */
    public final void m14747v(int i11) {
        SparseArray sparseArray = this.f11464f;
        C3169j2 c3169j2 = (C3169j2) sparseArray.get(i11);
        sparseArray.remove(i11);
        if (c3169j2 != null) {
            AbstractC8910d abstractC8910d = c3169j2.f11455g;
            abstractC8910d.mo14825m(c3169j2);
            abstractC8910d.mo14820e();
        }
    }

    /* renamed from: w */
    public final C3169j2 m14748w(int i11) {
        SparseArray sparseArray = this.f11464f;
        if (sparseArray.size() <= i11) {
            return null;
        }
        return (C3169j2) sparseArray.get(sparseArray.keyAt(i11));
    }
}
