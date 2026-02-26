package u20;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.play.core.splitinstall.internal.C11185j0;
import com.google.android.play.core.splitinstall.internal.C11217z0;
import com.google.android.play.core.splitinstall.internal.InterfaceC11193n0;
import com.google.android.play.core.splitinstall.zzo;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import s20.AbstractC21389e;
import t20.AbstractC21682c;
import t20.C21701l0;
import t20.InterfaceC21678a;
import t20.InterfaceC21679a0;
import t20.InterfaceC21684d;

/* renamed from: u20.a */
/* loaded from: classes5.dex */
public class C21974a implements InterfaceC21678a {

    /* renamed from: p */
    public static final long f65390p = TimeUnit.SECONDS.toMillis(1);

    /* renamed from: a */
    public final Handler f65391a;

    /* renamed from: b */
    public final Context f65392b;

    /* renamed from: c */
    public final C21701l0 f65393c;

    /* renamed from: d */
    public final InterfaceC11193n0 f65394d;

    /* renamed from: e */
    public final C11185j0 f65395e;

    /* renamed from: f */
    public final C11217z0 f65396f;

    /* renamed from: g */
    public final C11217z0 f65397g;

    /* renamed from: h */
    public final Executor f65398h;

    /* renamed from: i */
    public final InterfaceC21679a0 f65399i;

    /* renamed from: j */
    public final File f65400j;

    /* renamed from: k */
    public final AtomicReference f65401k;

    /* renamed from: l */
    public final Set f65402l;

    /* renamed from: m */
    public final Set f65403m;

    /* renamed from: n */
    public final AtomicBoolean f65404n;

    /* renamed from: o */
    public final C21979f f65405o;

    public C21974a(Context context, File file, C21701l0 c21701l0, InterfaceC11193n0 interfaceC11193n0) {
        Executor executorM68683a = AbstractC21389e.m68683a();
        C11185j0 c11185j0 = new C11185j0(context);
        C21979f c21979f = new Object() { // from class: u20.f
        };
        this.f65391a = new Handler(Looper.getMainLooper());
        this.f65401k = new AtomicReference();
        this.f65402l = Collections.synchronizedSet(new HashSet());
        this.f65403m = Collections.synchronizedSet(new HashSet());
        this.f65404n = new AtomicBoolean(false);
        this.f65392b = context;
        this.f65400j = file;
        this.f65393c = c21701l0;
        this.f65394d = interfaceC11193n0;
        this.f65398h = executorM68683a;
        this.f65395e = c11185j0;
        this.f65405o = c21979f;
        this.f65397g = new C11217z0();
        this.f65396f = new C11217z0();
        this.f65399i = zzo.INSTANCE;
    }

    @Override // t20.InterfaceC21678a
    /* renamed from: a */
    public final void mo69472a(InterfaceC21684d interfaceC21684d) {
        this.f65397g.m40529a(interfaceC21684d);
    }

    @Override // t20.InterfaceC21678a
    /* renamed from: b */
    public final Set mo69473b() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.f65393c.m69504c());
        hashSet.addAll(this.f65402l);
        return hashSet;
    }

    @Override // t20.InterfaceC21678a
    /* renamed from: c */
    public final boolean mo69474c(AbstractC21682c abstractC21682c, Activity activity, int i11) {
        return false;
    }

    @Override // t20.InterfaceC21678a
    /* renamed from: d */
    public final Set mo69475d() {
        HashSet hashSet = new HashSet();
        if (this.f65393c.m69505d() != null) {
            hashSet.addAll(this.f65393c.m69505d());
        }
        hashSet.addAll(this.f65403m);
        return hashSet;
    }
}
