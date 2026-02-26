package p20;

import android.os.RemoteException;
import com.google.android.play.core.integrity.IntegrityServiceException;
import com.google.android.play.integrity.internal.C11218w;
import i10.C15270j;
import v20.AbstractRunnableC22349o;

/* renamed from: p20.v */
/* loaded from: classes5.dex */
public final class C20037v extends AbstractRunnableC22349o {

    /* renamed from: b */
    public final /* synthetic */ byte[] f58762b;

    /* renamed from: c */
    public final /* synthetic */ Long f58763c;

    /* renamed from: d */
    public final /* synthetic */ C15270j f58764d;

    /* renamed from: e */
    public final /* synthetic */ AbstractC20018c f58765e;

    /* renamed from: f */
    public final /* synthetic */ C20039x f58766f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20037v(C20039x c20039x, C15270j c15270j, byte[] bArr, Long l11, C15270j c15270j2, AbstractC20018c abstractC20018c) {
        super(c15270j);
        this.f58766f = c20039x;
        this.f58762b = bArr;
        this.f58763c = l11;
        this.f58764d = c15270j2;
        this.f58765e = abstractC20018c;
    }

    @Override // v20.AbstractRunnableC22349o
    /* renamed from: a */
    public final void mo64320a(Exception exc) {
        if (exc instanceof C11218w) {
            super.mo64320a(new IntegrityServiceException(-9, exc));
        } else {
            super.mo64320a(exc);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.IInterface, v20.k] */
    @Override // v20.AbstractRunnableC22349o
    /* renamed from: b */
    public final void mo64321b() {
        try {
            this.f58766f.f58772c.m71272e().mo71249J(C20039x.m64323a(this.f58766f, this.f58762b, this.f58763c), new BinderC20038w(this.f58766f, this.f58764d));
        } catch (RemoteException e11) {
            this.f58766f.f58770a.m71254c(e11, "requestIntegrityToken(%s)", this.f58765e);
            this.f58764d.m53170d(new IntegrityServiceException(-100, e11));
        }
    }
}
