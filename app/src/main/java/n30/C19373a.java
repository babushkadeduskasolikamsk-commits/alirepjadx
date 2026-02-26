package n30;

import android.content.Context;
import com.google.firebase.abt.FirebaseABTesting;
import java.util.HashMap;
import java.util.Map;
import k40.InterfaceC17676b;

/* renamed from: n30.a */
/* loaded from: classes.dex */
public class C19373a {

    /* renamed from: a */
    public final Map f56778a = new HashMap();

    /* renamed from: b */
    public final Context f56779b;

    /* renamed from: c */
    public final InterfaceC17676b f56780c;

    public C19373a(Context context, InterfaceC17676b interfaceC17676b) {
        this.f56779b = context;
        this.f56780c = interfaceC17676b;
    }

    /* renamed from: a */
    public FirebaseABTesting m62102a(String str) {
        return new FirebaseABTesting(this.f56779b, this.f56780c, str);
    }

    /* renamed from: b */
    public synchronized FirebaseABTesting m62103b(String str) {
        try {
            if (!this.f56778a.containsKey(str)) {
                this.f56778a.put(str, m62102a(str));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (FirebaseABTesting) this.f56778a.get(str);
    }
}
