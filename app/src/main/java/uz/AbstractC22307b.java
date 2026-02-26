package uz;

import android.content.Context;
import com.google.android.gms.common.api.AbstractC8909c;
import com.google.android.gms.common.api.C8907a;
import com.google.android.gms.tasks.Task;

/* renamed from: uz.b */
/* loaded from: classes5.dex */
public abstract class AbstractC22307b extends AbstractC8909c {

    /* renamed from: l */
    public static final C8907a.g f66348l;

    /* renamed from: m */
    public static final C8907a.a f66349m;

    /* renamed from: n */
    public static final C8907a f66350n;

    static {
        C8907a.g gVar = new C8907a.g();
        f66348l = gVar;
        C22308c c22308c = new C22308c();
        f66349m = c22308c;
        f66350n = new C8907a("SmsRetriever.API", c22308c, gVar);
    }

    public AbstractC22307b(Context context) {
        super(context, f66350n, C8907a.d.f28147T, AbstractC8909c.a.f28159c);
    }

    /* renamed from: A */
    public abstract Task mo71192A();
}
