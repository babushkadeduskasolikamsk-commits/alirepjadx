package ka0;

import android.os.Looper;
import java.util.List;
import kotlinx.coroutines.AbstractC18199c2;
import kotlinx.coroutines.internal.InterfaceC18421q;

/* renamed from: ka0.a */
/* loaded from: classes3.dex */
public final class C17710a implements InterfaceC18421q {
    @Override // kotlinx.coroutines.internal.InterfaceC18421q
    /* renamed from: a */
    public String mo57669a() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // kotlinx.coroutines.internal.InterfaceC18421q
    /* renamed from: b */
    public AbstractC18199c2 mo57670b(List list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new C17715f(AbstractC17717h.m57684a(mainLooper, true), null, 2, null);
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // kotlinx.coroutines.internal.InterfaceC18421q
    /* renamed from: c */
    public int mo57671c() {
        return 1073741823;
    }
}
