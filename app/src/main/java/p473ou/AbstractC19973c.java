package p473ou;

import android.os.Handler;
import android.os.Looper;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.Pack;
import java.lang.ref.WeakReference;
import lu.AbstractC18984a;
import p473ou.AbstractC19974d;
import p532qu.InterfaceC20519a;

/* renamed from: ou.c */
/* loaded from: classes.dex */
public abstract class AbstractC19973c extends AbstractC19974d {

    /* renamed from: r */
    public static final AbstractC19974d.d f58659r = new AbstractC19974d.d(20, false);

    /* renamed from: s */
    public static final AbstractC19974d.d f58660s = new AbstractC19974d.d(0, true);

    /* renamed from: t */
    public static final AbstractC19974d.d f58661t = new AbstractC19974d.d(-10, true);

    /* renamed from: u */
    public static final AbstractC19974d.d f58662u = new AbstractC19974d.d(-20, true);

    /* renamed from: v */
    public static Handler f58663v = new Handler(Looper.getMainLooper());

    /* renamed from: l */
    public WeakReference f58664l;

    /* renamed from: m */
    public InterfaceC19972b f58665m;

    /* renamed from: n */
    public final BusinessResult f58666n;

    /* renamed from: o */
    public final Pack f58667o;

    /* renamed from: p */
    public boolean f58668p;

    /* renamed from: q */
    public boolean f58669q;

    /* renamed from: ou.c$a */
    /* loaded from: classes4.dex */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC19972b f58670a;

        public a(InterfaceC19972b interfaceC19972b) {
            this.f58670a = interfaceC19972b;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f58670a.mo29843Z(AbstractC19973c.this.f58666n);
            } catch (Throwable th2) {
                if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                    throw th2;
                }
                th2.printStackTrace();
            }
        }
    }

    public AbstractC19973c(int i11, InterfaceC19972b interfaceC19972b, boolean z11) {
        super(i11);
        this.f58667o = new Pack();
        this.f58668p = false;
        this.f58669q = true;
        m64236q(f58660s);
        m64221y(interfaceC19972b, z11);
        this.f58666n = new BusinessResult(i11);
    }

    @Override // p532qu.InterfaceC20520b
    /* renamed from: b */
    public void mo29985b(InterfaceC20519a interfaceC20519a) {
        if (interfaceC20519a.isCancelled()) {
            this.f58666n.mResultCode = 2;
            m64220x();
        }
    }

    /* renamed from: t */
    public InterfaceC19972b m64216t() {
        InterfaceC19972b interfaceC19972b = this.f58665m;
        if (interfaceC19972b != null) {
            return interfaceC19972b;
        }
        WeakReference weakReference = this.f58664l;
        if (weakReference != null) {
            return (InterfaceC19972b) weakReference.get();
        }
        return null;
    }

    /* renamed from: u */
    public final Pack m64217u() {
        return this.f58667o;
    }

    /* renamed from: v */
    public final BusinessResult m64218v() {
        return this.f58666n;
    }

    /* renamed from: w */
    public boolean m64219w() {
        return this.f58668p;
    }

    /* renamed from: x */
    public final void m64220x() {
        InterfaceC19972b interfaceC19972bM64216t = m64216t();
        if (interfaceC19972bM64216t != null) {
            this.f58668p = true;
            if (this.f58669q) {
                f58663v.post(new a(interfaceC19972bM64216t));
                return;
            }
            try {
                interfaceC19972bM64216t.mo29843Z(this.f58666n);
            } catch (Throwable th2) {
                if (AbstractC18984a.m60892a() != AbstractC18984a.f55331a) {
                    throw th2;
                }
                th2.printStackTrace();
            }
        }
    }

    /* renamed from: y */
    public final void m64221y(InterfaceC19972b interfaceC19972b, boolean z11) {
        if (z11) {
            this.f58664l = null;
            this.f58665m = interfaceC19972b;
        } else {
            this.f58664l = new WeakReference(interfaceC19972b);
            this.f58665m = null;
        }
    }

    /* renamed from: z */
    public void m64222z(boolean z11) {
        this.f58669q = z11;
    }
}
