package com.bumptech.glide.request;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.AbstractC8354h;
import com.bumptech.glide.load.resource.bitmap.C8408k;
import com.bumptech.glide.load.resource.bitmap.C8409l;
import com.bumptech.glide.load.resource.bitmap.C8410m;
import com.bumptech.glide.load.resource.bitmap.C8414q;
import com.bumptech.glide.load.resource.bitmap.C8416s;
import com.bumptech.glide.load.resource.bitmap.C8418u;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.p125uc.webview.export.extension.UCCore;
import java.util.Map;
import mv.AbstractC19250i;
import mv.C19244c;
import mv.C19247f;
import p197ev.C14300d;
import p197ev.C14301e;
import p197ev.InterfaceC14298b;
import p197ev.InterfaceC14304h;
import p375kv.C18789h;
import sv.C21641c;
import tv.AbstractC21945k;
import tv.AbstractC21946l;
import tv.C21936b;

/* renamed from: com.bumptech.glide.request.a */
/* loaded from: classes.dex */
public abstract class AbstractC8442a implements Cloneable {

    /* renamed from: a */
    public int f26074a;

    /* renamed from: e */
    public Drawable f26078e;

    /* renamed from: f */
    public int f26079f;

    /* renamed from: g */
    public Drawable f26080g;

    /* renamed from: h */
    public int f26081h;

    /* renamed from: m */
    public boolean f26086m;

    /* renamed from: o */
    public Drawable f26088o;

    /* renamed from: p */
    public int f26089p;

    /* renamed from: t */
    public boolean f26093t;

    /* renamed from: u */
    public Resources.Theme f26094u;

    /* renamed from: v */
    public boolean f26095v;

    /* renamed from: w */
    public boolean f26096w;

    /* renamed from: x */
    public boolean f26097x;

    /* renamed from: z */
    public boolean f26099z;

    /* renamed from: b */
    public float f26075b = 1.0f;

    /* renamed from: c */
    public AbstractC8354h f26076c = AbstractC8354h.f25774e;

    /* renamed from: d */
    public Priority f26077d = Priority.NORMAL;

    /* renamed from: i */
    public boolean f26082i = true;

    /* renamed from: j */
    public int f26083j = -1;

    /* renamed from: k */
    public int f26084k = -1;

    /* renamed from: l */
    public InterfaceC14298b f26085l = C21641c.m69374b();

    /* renamed from: n */
    public boolean f26087n = true;

    /* renamed from: q */
    public C14301e f26090q = new C14301e();

    /* renamed from: r */
    public Map f26091r = new C21936b();

    /* renamed from: s */
    public Class f26092s = Object.class;

    /* renamed from: y */
    public boolean f26098y = true;

    /* renamed from: S */
    public static boolean m31836S(int i11, int i12) {
        return (i11 & i12) != 0;
    }

    /* renamed from: A */
    public final int m31837A() {
        return this.f26084k;
    }

    /* renamed from: B */
    public final Drawable m31838B() {
        return this.f26080g;
    }

    /* renamed from: C */
    public final int m31839C() {
        return this.f26081h;
    }

    /* renamed from: D */
    public final Priority m31840D() {
        return this.f26077d;
    }

    /* renamed from: E */
    public final Class m31841E() {
        return this.f26092s;
    }

    /* renamed from: F */
    public final InterfaceC14298b m31842F() {
        return this.f26085l;
    }

    /* renamed from: G */
    public final float m31843G() {
        return this.f26075b;
    }

    /* renamed from: H */
    public final Resources.Theme m31844H() {
        return this.f26094u;
    }

    /* renamed from: I */
    public final Map m31845I() {
        return this.f26091r;
    }

    /* renamed from: J */
    public final boolean m31846J() {
        return this.f26099z;
    }

    /* renamed from: K */
    public final boolean m31847K() {
        return this.f26096w;
    }

    /* renamed from: L */
    public final boolean m31848L() {
        return this.f26095v;
    }

    /* renamed from: M */
    public final boolean m31849M() {
        return m31854R(4);
    }

    /* renamed from: N */
    public final boolean m31850N(AbstractC8442a abstractC8442a) {
        return Float.compare(abstractC8442a.f26075b, this.f26075b) == 0 && this.f26079f == abstractC8442a.f26079f && AbstractC21946l.m70059e(this.f26078e, abstractC8442a.f26078e) && this.f26081h == abstractC8442a.f26081h && AbstractC21946l.m70059e(this.f26080g, abstractC8442a.f26080g) && this.f26089p == abstractC8442a.f26089p && AbstractC21946l.m70059e(this.f26088o, abstractC8442a.f26088o) && this.f26082i == abstractC8442a.f26082i && this.f26083j == abstractC8442a.f26083j && this.f26084k == abstractC8442a.f26084k && this.f26086m == abstractC8442a.f26086m && this.f26087n == abstractC8442a.f26087n && this.f26096w == abstractC8442a.f26096w && this.f26097x == abstractC8442a.f26097x && this.f26076c.equals(abstractC8442a.f26076c) && this.f26077d == abstractC8442a.f26077d && this.f26090q.equals(abstractC8442a.f26090q) && this.f26091r.equals(abstractC8442a.f26091r) && this.f26092s.equals(abstractC8442a.f26092s) && AbstractC21946l.m70059e(this.f26085l, abstractC8442a.f26085l) && AbstractC21946l.m70059e(this.f26094u, abstractC8442a.f26094u);
    }

    /* renamed from: O */
    public final boolean m31851O() {
        return this.f26082i;
    }

    /* renamed from: P */
    public final boolean m31852P() {
        return m31854R(8);
    }

    /* renamed from: Q */
    public boolean m31853Q() {
        return this.f26098y;
    }

    /* renamed from: R */
    public final boolean m31854R(int i11) {
        return m31836S(this.f26074a, i11);
    }

    /* renamed from: T */
    public final boolean m31855T() {
        return m31854R(256);
    }

    /* renamed from: U */
    public final boolean m31856U() {
        return this.f26087n;
    }

    /* renamed from: V */
    public final boolean m31857V() {
        return this.f26086m;
    }

    /* renamed from: W */
    public final boolean m31858W() {
        return m31854R(2048);
    }

    /* renamed from: X */
    public final boolean m31859X() {
        return AbstractC21946l.m70076v(this.f26084k, this.f26083j);
    }

    /* renamed from: Y */
    public AbstractC8442a mo31860Y() {
        this.f26093t = true;
        return m31880m0();
    }

    /* renamed from: Z */
    public AbstractC8442a mo31861Z() {
        return m31868e0(DownsampleStrategy.f25900e, new C8408k());
    }

    /* renamed from: a */
    public AbstractC8442a mo31301a(AbstractC8442a abstractC8442a) {
        if (this.f26095v) {
            return clone().mo31301a(abstractC8442a);
        }
        if (m31836S(abstractC8442a.f26074a, 2)) {
            this.f26075b = abstractC8442a.f26075b;
        }
        if (m31836S(abstractC8442a.f26074a, 262144)) {
            this.f26096w = abstractC8442a.f26096w;
        }
        if (m31836S(abstractC8442a.f26074a, UCCore.VERIFY_POLICY_WITH_MD5)) {
            this.f26099z = abstractC8442a.f26099z;
        }
        if (m31836S(abstractC8442a.f26074a, 4)) {
            this.f26076c = abstractC8442a.f26076c;
        }
        if (m31836S(abstractC8442a.f26074a, 8)) {
            this.f26077d = abstractC8442a.f26077d;
        }
        if (m31836S(abstractC8442a.f26074a, 16)) {
            this.f26078e = abstractC8442a.f26078e;
            this.f26079f = 0;
            this.f26074a &= -33;
        }
        if (m31836S(abstractC8442a.f26074a, 32)) {
            this.f26079f = abstractC8442a.f26079f;
            this.f26078e = null;
            this.f26074a &= -17;
        }
        if (m31836S(abstractC8442a.f26074a, 64)) {
            this.f26080g = abstractC8442a.f26080g;
            this.f26081h = 0;
            this.f26074a &= -129;
        }
        if (m31836S(abstractC8442a.f26074a, 128)) {
            this.f26081h = abstractC8442a.f26081h;
            this.f26080g = null;
            this.f26074a &= -65;
        }
        if (m31836S(abstractC8442a.f26074a, 256)) {
            this.f26082i = abstractC8442a.f26082i;
        }
        if (m31836S(abstractC8442a.f26074a, 512)) {
            this.f26084k = abstractC8442a.f26084k;
            this.f26083j = abstractC8442a.f26083j;
        }
        if (m31836S(abstractC8442a.f26074a, 1024)) {
            this.f26085l = abstractC8442a.f26085l;
        }
        if (m31836S(abstractC8442a.f26074a, 4096)) {
            this.f26092s = abstractC8442a.f26092s;
        }
        if (m31836S(abstractC8442a.f26074a, 8192)) {
            this.f26088o = abstractC8442a.f26088o;
            this.f26089p = 0;
            this.f26074a &= -16385;
        }
        if (m31836S(abstractC8442a.f26074a, 16384)) {
            this.f26089p = abstractC8442a.f26089p;
            this.f26088o = null;
            this.f26074a &= -8193;
        }
        if (m31836S(abstractC8442a.f26074a, 32768)) {
            this.f26094u = abstractC8442a.f26094u;
        }
        if (m31836S(abstractC8442a.f26074a, 65536)) {
            this.f26087n = abstractC8442a.f26087n;
        }
        if (m31836S(abstractC8442a.f26074a, 131072)) {
            this.f26086m = abstractC8442a.f26086m;
        }
        if (m31836S(abstractC8442a.f26074a, 2048)) {
            this.f26091r.putAll(abstractC8442a.f26091r);
            this.f26098y = abstractC8442a.f26098y;
        }
        if (m31836S(abstractC8442a.f26074a, 524288)) {
            this.f26097x = abstractC8442a.f26097x;
        }
        if (!this.f26087n) {
            this.f26091r.clear();
            int i11 = this.f26074a;
            this.f26086m = false;
            this.f26074a = i11 & (-133121);
            this.f26098y = true;
        }
        this.f26074a |= abstractC8442a.f26074a;
        this.f26090q.m50449c(abstractC8442a.f26090q);
        return m31882n0();
    }

    /* renamed from: a0 */
    public AbstractC8442a mo31862a0() {
        return m31865c0(DownsampleStrategy.f25899d, new C8409l());
    }

    /* renamed from: b0 */
    public AbstractC8442a mo31863b0() {
        return m31865c0(DownsampleStrategy.f25898c, new C8418u());
    }

    /* renamed from: c */
    public AbstractC8442a mo31864c() {
        if (this.f26093t && !this.f26095v) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.f26095v = true;
        return mo31860Y();
    }

    /* renamed from: c0 */
    public final AbstractC8442a m31865c0(DownsampleStrategy downsampleStrategy, InterfaceC14304h interfaceC14304h) {
        return m31878l0(downsampleStrategy, interfaceC14304h, false);
    }

    /* renamed from: d */
    public AbstractC8442a mo31866d() {
        return m31893t0(DownsampleStrategy.f25900e, new C8408k());
    }

    /* renamed from: e */
    public AbstractC8442a mo31867e() {
        return m31893t0(DownsampleStrategy.f25899d, new C8410m());
    }

    /* renamed from: e0 */
    public final AbstractC8442a m31868e0(DownsampleStrategy downsampleStrategy, InterfaceC14304h interfaceC14304h) {
        if (this.f26095v) {
            return clone().m31868e0(downsampleStrategy, interfaceC14304h);
        }
        mo31879m(downsampleStrategy);
        return m31897v0(interfaceC14304h, false);
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC8442a) {
            return m31850N((AbstractC8442a) obj);
        }
        return false;
    }

    @Override // 
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public AbstractC8442a clone() {
        try {
            AbstractC8442a abstractC8442a = (AbstractC8442a) super.clone();
            C14301e c14301e = new C14301e();
            abstractC8442a.f26090q = c14301e;
            c14301e.m50449c(this.f26090q);
            C21936b c21936b = new C21936b();
            abstractC8442a.f26091r = c21936b;
            c21936b.putAll(this.f26091r);
            abstractC8442a.f26093t = false;
            abstractC8442a.f26095v = false;
            return abstractC8442a;
        } catch (CloneNotSupportedException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: f0 */
    public AbstractC8442a mo31869f0(int i11, int i12) {
        if (this.f26095v) {
            return clone().mo31869f0(i11, i12);
        }
        this.f26084k = i11;
        this.f26083j = i12;
        this.f26074a |= 512;
        return m31882n0();
    }

    /* renamed from: g0 */
    public AbstractC8442a mo31870g0(int i11) {
        if (this.f26095v) {
            return clone().mo31870g0(i11);
        }
        this.f26081h = i11;
        int i12 = this.f26074a | 128;
        this.f26080g = null;
        this.f26074a = i12 & (-65);
        return m31882n0();
    }

    /* renamed from: h */
    public AbstractC8442a mo31871h(Class cls) {
        if (this.f26095v) {
            return clone().mo31871h(cls);
        }
        this.f26092s = (Class) AbstractC21945k.m70053d(cls);
        this.f26074a |= 4096;
        return m31882n0();
    }

    /* renamed from: h0 */
    public AbstractC8442a mo31872h0(Drawable drawable) {
        if (this.f26095v) {
            return clone().mo31872h0(drawable);
        }
        this.f26080g = drawable;
        int i11 = this.f26074a | 64;
        this.f26081h = 0;
        this.f26074a = i11 & (-129);
        return m31882n0();
    }

    public int hashCode() {
        return AbstractC21946l.m70071q(this.f26094u, AbstractC21946l.m70071q(this.f26085l, AbstractC21946l.m70071q(this.f26092s, AbstractC21946l.m70071q(this.f26091r, AbstractC21946l.m70071q(this.f26090q, AbstractC21946l.m70071q(this.f26077d, AbstractC21946l.m70071q(this.f26076c, AbstractC21946l.m70072r(this.f26097x, AbstractC21946l.m70072r(this.f26096w, AbstractC21946l.m70072r(this.f26087n, AbstractC21946l.m70072r(this.f26086m, AbstractC21946l.m70070p(this.f26084k, AbstractC21946l.m70070p(this.f26083j, AbstractC21946l.m70072r(this.f26082i, AbstractC21946l.m70071q(this.f26088o, AbstractC21946l.m70070p(this.f26089p, AbstractC21946l.m70071q(this.f26080g, AbstractC21946l.m70070p(this.f26081h, AbstractC21946l.m70071q(this.f26078e, AbstractC21946l.m70070p(this.f26079f, AbstractC21946l.m70067m(this.f26075b)))))))))))))))))))));
    }

    /* renamed from: i0 */
    public AbstractC8442a mo31873i0(Priority priority) {
        if (this.f26095v) {
            return clone().mo31873i0(priority);
        }
        this.f26077d = (Priority) AbstractC21945k.m70053d(priority);
        this.f26074a |= 8;
        return m31882n0();
    }

    /* renamed from: j */
    public AbstractC8442a mo31874j(AbstractC8354h abstractC8354h) {
        if (this.f26095v) {
            return clone().mo31874j(abstractC8354h);
        }
        this.f26076c = (AbstractC8354h) AbstractC21945k.m70053d(abstractC8354h);
        this.f26074a |= 4;
        return m31882n0();
    }

    /* renamed from: j0 */
    public AbstractC8442a m31875j0(C14300d c14300d) {
        if (this.f26095v) {
            return clone().m31875j0(c14300d);
        }
        this.f26090q.m50450d(c14300d);
        return m31882n0();
    }

    /* renamed from: k0 */
    public final AbstractC8442a m31876k0(DownsampleStrategy downsampleStrategy, InterfaceC14304h interfaceC14304h) {
        return m31878l0(downsampleStrategy, interfaceC14304h, true);
    }

    /* renamed from: l */
    public AbstractC8442a mo31877l() {
        return mo31884o0(AbstractC19250i.f56367b, Boolean.TRUE);
    }

    /* renamed from: l0 */
    public final AbstractC8442a m31878l0(DownsampleStrategy downsampleStrategy, InterfaceC14304h interfaceC14304h, boolean z11) {
        AbstractC8442a abstractC8442aM31893t0 = z11 ? m31893t0(downsampleStrategy, interfaceC14304h) : m31868e0(downsampleStrategy, interfaceC14304h);
        abstractC8442aM31893t0.f26098y = true;
        return abstractC8442aM31893t0;
    }

    /* renamed from: m */
    public AbstractC8442a mo31879m(DownsampleStrategy downsampleStrategy) {
        return mo31884o0(DownsampleStrategy.f25903h, AbstractC21945k.m70053d(downsampleStrategy));
    }

    /* renamed from: m0 */
    public final AbstractC8442a m31880m0() {
        return this;
    }

    /* renamed from: n */
    public AbstractC8442a mo31881n(int i11) {
        if (this.f26095v) {
            return clone().mo31881n(i11);
        }
        this.f26079f = i11;
        int i12 = this.f26074a | 32;
        this.f26078e = null;
        this.f26074a = i12 & (-17);
        return m31882n0();
    }

    /* renamed from: n0 */
    public final AbstractC8442a m31882n0() {
        if (this.f26093t) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return m31880m0();
    }

    /* renamed from: o */
    public AbstractC8442a mo31883o(Drawable drawable) {
        if (this.f26095v) {
            return clone().mo31883o(drawable);
        }
        this.f26078e = drawable;
        int i11 = this.f26074a | 16;
        this.f26079f = 0;
        this.f26074a = i11 & (-33);
        return m31882n0();
    }

    /* renamed from: o0 */
    public AbstractC8442a mo31884o0(C14300d c14300d, Object obj) {
        if (this.f26095v) {
            return clone().mo31884o0(c14300d, obj);
        }
        AbstractC21945k.m70053d(c14300d);
        AbstractC21945k.m70053d(obj);
        this.f26090q.m50451e(c14300d, obj);
        return m31882n0();
    }

    /* renamed from: p */
    public AbstractC8442a mo31885p() {
        return m31876k0(DownsampleStrategy.f25898c, new C8418u());
    }

    /* renamed from: p0 */
    public AbstractC8442a mo31886p0(InterfaceC14298b interfaceC14298b) {
        if (this.f26095v) {
            return clone().mo31886p0(interfaceC14298b);
        }
        this.f26085l = (InterfaceC14298b) AbstractC21945k.m70053d(interfaceC14298b);
        this.f26074a |= 1024;
        return m31882n0();
    }

    /* renamed from: q */
    public AbstractC8442a mo31887q(DecodeFormat decodeFormat) {
        AbstractC21945k.m70053d(decodeFormat);
        return mo31884o0(C8414q.f25952f, decodeFormat).mo31884o0(AbstractC19250i.f56366a, decodeFormat);
    }

    /* renamed from: q0 */
    public AbstractC8442a mo31888q0(float f11) {
        if (this.f26095v) {
            return clone().mo31888q0(f11);
        }
        if (f11 < 0.0f || f11 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f26075b = f11;
        this.f26074a |= 2;
        return m31882n0();
    }

    /* renamed from: r */
    public final AbstractC8354h m31889r() {
        return this.f26076c;
    }

    /* renamed from: r0 */
    public AbstractC8442a mo31890r0(boolean z11) {
        if (this.f26095v) {
            return clone().mo31890r0(true);
        }
        this.f26082i = !z11;
        this.f26074a |= 256;
        return m31882n0();
    }

    /* renamed from: s */
    public final int m31891s() {
        return this.f26079f;
    }

    /* renamed from: s0 */
    public AbstractC8442a mo31892s0(Resources.Theme theme) {
        if (this.f26095v) {
            return clone().mo31892s0(theme);
        }
        this.f26094u = theme;
        if (theme != null) {
            this.f26074a |= 32768;
            return mo31884o0(C18789h.f54419b, theme);
        }
        this.f26074a &= -32769;
        return m31875j0(C18789h.f54419b);
    }

    /* renamed from: t0 */
    public final AbstractC8442a m31893t0(DownsampleStrategy downsampleStrategy, InterfaceC14304h interfaceC14304h) {
        if (this.f26095v) {
            return clone().m31893t0(downsampleStrategy, interfaceC14304h);
        }
        mo31879m(downsampleStrategy);
        return mo31895u0(interfaceC14304h);
    }

    /* renamed from: u */
    public final Drawable m31894u() {
        return this.f26078e;
    }

    /* renamed from: u0 */
    public AbstractC8442a mo31895u0(InterfaceC14304h interfaceC14304h) {
        return m31897v0(interfaceC14304h, true);
    }

    /* renamed from: v */
    public final Drawable m31896v() {
        return this.f26088o;
    }

    /* renamed from: v0 */
    public AbstractC8442a m31897v0(InterfaceC14304h interfaceC14304h, boolean z11) {
        if (this.f26095v) {
            return clone().m31897v0(interfaceC14304h, z11);
        }
        C8416s c8416s = new C8416s(interfaceC14304h, z11);
        m31899w0(Bitmap.class, interfaceC14304h, z11);
        m31899w0(Drawable.class, c8416s, z11);
        m31899w0(BitmapDrawable.class, c8416s.m31736b(), z11);
        m31899w0(C19244c.class, new C19247f(interfaceC14304h), z11);
        return m31882n0();
    }

    /* renamed from: w */
    public final int m31898w() {
        return this.f26089p;
    }

    /* renamed from: w0 */
    public AbstractC8442a m31899w0(Class cls, InterfaceC14304h interfaceC14304h, boolean z11) {
        if (this.f26095v) {
            return clone().m31899w0(cls, interfaceC14304h, z11);
        }
        AbstractC21945k.m70053d(cls);
        AbstractC21945k.m70053d(interfaceC14304h);
        this.f26091r.put(cls, interfaceC14304h);
        int i11 = this.f26074a;
        this.f26087n = true;
        this.f26074a = 67584 | i11;
        this.f26098y = false;
        if (z11) {
            this.f26074a = i11 | 198656;
            this.f26086m = true;
        }
        return m31882n0();
    }

    /* renamed from: x */
    public final boolean m31900x() {
        return this.f26097x;
    }

    /* renamed from: y */
    public final C14301e m31901y() {
        return this.f26090q;
    }

    /* renamed from: y0 */
    public AbstractC8442a mo31902y0(boolean z11) {
        if (this.f26095v) {
            return clone().mo31902y0(z11);
        }
        this.f26099z = z11;
        this.f26074a |= UCCore.VERIFY_POLICY_WITH_MD5;
        return m31882n0();
    }

    /* renamed from: z */
    public final int m31903z() {
        return this.f26083j;
    }
}
