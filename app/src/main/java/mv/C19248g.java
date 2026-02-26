package mv;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bumptech.glide.C8307i;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import com.bumptech.glide.ComponentCallbacks2C8308j;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.engine.AbstractC8354h;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import com.bumptech.glide.request.C8448g;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p197ev.InterfaceC14298b;
import p197ev.InterfaceC14304h;
import p533qv.AbstractC20528c;
import p591rv.InterfaceC21305d;
import sv.C21642d;
import tv.AbstractC21945k;
import tv.AbstractC21946l;

/* renamed from: mv.g */
/* loaded from: classes4.dex */
public class C19248g {

    /* renamed from: a */
    public final GifDecoder f56342a;

    /* renamed from: b */
    public final Handler f56343b;

    /* renamed from: c */
    public final List f56344c;

    /* renamed from: d */
    public final ComponentCallbacks2C8308j f56345d;

    /* renamed from: e */
    public final InterfaceC8339d f56346e;

    /* renamed from: f */
    public boolean f56347f;

    /* renamed from: g */
    public boolean f56348g;

    /* renamed from: h */
    public boolean f56349h;

    /* renamed from: i */
    public C8307i f56350i;

    /* renamed from: j */
    public a f56351j;

    /* renamed from: k */
    public boolean f56352k;

    /* renamed from: l */
    public a f56353l;

    /* renamed from: m */
    public Bitmap f56354m;

    /* renamed from: n */
    public InterfaceC14304h f56355n;

    /* renamed from: o */
    public a f56356o;

    /* renamed from: p */
    public int f56357p;

    /* renamed from: q */
    public int f56358q;

    /* renamed from: r */
    public int f56359r;

    /* renamed from: mv.g$a */
    public static class a extends AbstractC20528c {

        /* renamed from: d */
        public final Handler f56360d;

        /* renamed from: e */
        public final int f56361e;

        /* renamed from: f */
        public final long f56362f;

        /* renamed from: g */
        public Bitmap f56363g;

        public a(Handler handler, int i11, long j11) {
            this.f56360d = handler;
            this.f56361e = i11;
            this.f56362f = j11;
        }

        /* renamed from: b */
        public Bitmap m61775b() {
            return this.f56363g;
        }

        @Override // p533qv.InterfaceC20534i
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo28297f(Bitmap bitmap, InterfaceC21305d interfaceC21305d) {
            this.f56363g = bitmap;
            this.f56360d.sendMessageAtTime(this.f56360d.obtainMessage(1, this), this.f56362f);
        }

        @Override // p533qv.InterfaceC20534i
        /* renamed from: e */
        public void mo28296e(Drawable drawable) {
            this.f56363g = null;
        }
    }

    /* renamed from: mv.g$b */
    /* loaded from: classes.dex */
    public interface b {
        /* renamed from: a */
        void mo61745a();
    }

    /* renamed from: mv.g$c */
    public class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i11 = message.what;
            if (i11 == 1) {
                C19248g.this.m61768o((a) message.obj);
                return true;
            }
            if (i11 != 2) {
                return false;
            }
            C19248g.this.f56345d.m31319n((a) message.obj);
            return false;
        }
    }

    public C19248g(ComponentCallbacks2C8299c componentCallbacks2C8299c, GifDecoder gifDecoder, int i11, int i12, InterfaceC14304h interfaceC14304h, Bitmap bitmap) {
        this(componentCallbacks2C8299c.m31217f(), ComponentCallbacks2C8299c.m31211w(componentCallbacks2C8299c.m31219h()), gifDecoder, null, m61755k(ComponentCallbacks2C8299c.m31211w(componentCallbacks2C8299c.m31219h()), i11, i12), interfaceC14304h, bitmap);
    }

    /* renamed from: g */
    public static InterfaceC14298b m61754g() {
        return new C21642d(Double.valueOf(Math.random()));
    }

    /* renamed from: k */
    public static C8307i m61755k(ComponentCallbacks2C8308j componentCallbacks2C8308j, int i11, int i12) {
        return componentCallbacks2C8308j.mo31316j().mo31301a(((C8448g) ((C8448g) C8448g.m31918B0(AbstractC8354h.f25771b).mo31902y0(true)).mo31890r0(true)).mo31869f0(i11, i12));
    }

    /* renamed from: a */
    public void m61756a() {
        this.f56344c.clear();
        m61769p();
        m61772s();
        a aVar = this.f56351j;
        if (aVar != null) {
            this.f56345d.m31319n(aVar);
            this.f56351j = null;
        }
        a aVar2 = this.f56353l;
        if (aVar2 != null) {
            this.f56345d.m31319n(aVar2);
            this.f56353l = null;
        }
        a aVar3 = this.f56356o;
        if (aVar3 != null) {
            this.f56345d.m31319n(aVar3);
            this.f56356o = null;
        }
        this.f56342a.clear();
        this.f56352k = true;
    }

    /* renamed from: b */
    public ByteBuffer m61757b() {
        return this.f56342a.getData().asReadOnlyBuffer();
    }

    /* renamed from: c */
    public Bitmap m61758c() {
        a aVar = this.f56351j;
        return aVar != null ? aVar.m61775b() : this.f56354m;
    }

    /* renamed from: d */
    public int m61759d() {
        a aVar = this.f56351j;
        if (aVar != null) {
            return aVar.f56361e;
        }
        return -1;
    }

    /* renamed from: e */
    public Bitmap m61760e() {
        return this.f56354m;
    }

    /* renamed from: f */
    public int m61761f() {
        return this.f56342a.mo31249c();
    }

    /* renamed from: h */
    public InterfaceC14304h m61762h() {
        return this.f56355n;
    }

    /* renamed from: i */
    public int m61763i() {
        return this.f56359r;
    }

    /* renamed from: j */
    public int m61764j() {
        return this.f56342a.mo31251e();
    }

    /* renamed from: l */
    public int m61765l() {
        return this.f56342a.mo31255i() + this.f56357p;
    }

    /* renamed from: m */
    public int m61766m() {
        return this.f56358q;
    }

    /* renamed from: n */
    public final void m61767n() {
        if (!this.f56347f || this.f56348g) {
            return;
        }
        if (this.f56349h) {
            AbstractC21945k.m70050a(this.f56356o == null, "Pending target must be null when starting from the first frame");
            this.f56342a.mo31253g();
            this.f56349h = false;
        }
        a aVar = this.f56356o;
        if (aVar != null) {
            this.f56356o = null;
            m61768o(aVar);
            return;
        }
        this.f56348g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + this.f56342a.mo31252f();
        this.f56342a.mo31248b();
        this.f56353l = new a(this.f56343b, this.f56342a.mo31254h(), jUptimeMillis);
        this.f56350i.mo31301a(C8448g.m31919C0(m61754g())).mo31297V0(this.f56342a).m31287K0(this.f56353l);
    }

    /* renamed from: o */
    public void m61768o(a aVar) {
        this.f56348g = false;
        if (this.f56352k) {
            this.f56343b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f56347f) {
            if (this.f56349h) {
                this.f56343b.obtainMessage(2, aVar).sendToTarget();
                return;
            } else {
                this.f56356o = aVar;
                return;
            }
        }
        if (aVar.m61775b() != null) {
            m61769p();
            a aVar2 = this.f56351j;
            this.f56351j = aVar;
            for (int size = this.f56344c.size() - 1; size >= 0; size--) {
                ((b) this.f56344c.get(size)).mo61745a();
            }
            if (aVar2 != null) {
                this.f56343b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        m61767n();
    }

    /* renamed from: p */
    public final void m61769p() {
        Bitmap bitmap = this.f56354m;
        if (bitmap != null) {
            this.f56346e.mo31455b(bitmap);
            this.f56354m = null;
        }
    }

    /* renamed from: q */
    public void m61770q(InterfaceC14304h interfaceC14304h, Bitmap bitmap) {
        this.f56355n = (InterfaceC14304h) AbstractC21945k.m70053d(interfaceC14304h);
        this.f56354m = (Bitmap) AbstractC21945k.m70053d(bitmap);
        this.f56350i = this.f56350i.mo31301a(new C8448g().mo31895u0(interfaceC14304h));
        this.f56357p = AbstractC21946l.m70063i(bitmap);
        this.f56358q = bitmap.getWidth();
        this.f56359r = bitmap.getHeight();
    }

    /* renamed from: r */
    public final void m61771r() {
        if (this.f56347f) {
            return;
        }
        this.f56347f = true;
        this.f56352k = false;
        m61767n();
    }

    /* renamed from: s */
    public final void m61772s() {
        this.f56347f = false;
    }

    /* renamed from: t */
    public void m61773t(b bVar) {
        if (this.f56352k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f56344c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.f56344c.isEmpty();
        this.f56344c.add(bVar);
        if (zIsEmpty) {
            m61771r();
        }
    }

    /* renamed from: u */
    public void m61774u(b bVar) {
        this.f56344c.remove(bVar);
        if (this.f56344c.isEmpty()) {
            m61772s();
        }
    }

    public C19248g(InterfaceC8339d interfaceC8339d, ComponentCallbacks2C8308j componentCallbacks2C8308j, GifDecoder gifDecoder, Handler handler, C8307i c8307i, InterfaceC14304h interfaceC14304h, Bitmap bitmap) {
        this.f56344c = new ArrayList();
        this.f56345d = componentCallbacks2C8308j;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f56346e = interfaceC8339d;
        this.f56343b = handler;
        this.f56350i = c8307i;
        this.f56342a = gifDecoder;
        m61770q(interfaceC14304h, bitmap);
    }
}
