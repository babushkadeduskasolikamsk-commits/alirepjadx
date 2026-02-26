package ii0;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p039bk.C3411a;
import summer.C21609c;
import summer.InterfaceC21610d;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003R\u001a\u0010\u0013\u001a\u00020\u000e8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, m57991d2 = {"Lii0/a;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "o3", "(Landroid/os/Bundle;)V", "K3", "outState", "J3", "L3", "t3", "Lbk/a;", "t0", "Lbk/a;", "M4", "()Lbk/a;", "provider", "u0", "a", "core-summer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* renamed from: ii0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC15401a extends Fragment {

    /* renamed from: u0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: t0, reason: from kotlin metadata */
    public final C3411a provider = new C3411a();

    /* renamed from: ii0.a$a, reason: from kotlin metadata */
    public static final class Companion implements InterfaceC21610d {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public C21609c m53468a(Function1 function1) {
            return InterfaceC21610d.a.m69333a(this, function1);
        }

        public Companion() {
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: J3 */
    public void mo9530J3(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        this.provider.m15257d();
        super.mo9530J3(outState);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: K3 */
    public void mo788K3() {
        super.mo788K3();
        this.provider.m15258e();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: L3 */
    public void mo9535L3() {
        super.mo9535L3();
        this.provider.m15259f();
    }

    /* renamed from: M4, reason: from getter */
    public final C3411a getProvider() {
        return this.provider;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) {
        super.mo791o3(savedInstanceState);
        this.provider.m15255b();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: t3 */
    public void mo9624t3() {
        super.mo9624t3();
        this.provider.m15256c();
    }
}
