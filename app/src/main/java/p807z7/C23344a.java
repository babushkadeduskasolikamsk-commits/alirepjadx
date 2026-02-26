package p807z7;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.InterfaceC8447f;
import java.util.List;
import p181e8.AbstractC14182c;
import p181e8.C14181b;
import p211f8.C14453b;
import p211f8.InterfaceC14452a;
import p533qv.AbstractC20531f;
import p533qv.InterfaceC20534i;
import p735x7.AbstractC22927g;

/* renamed from: z7.a */
/* loaded from: classes4.dex */
public class C23344a implements InterfaceC8447f {

    /* renamed from: a */
    public InterfaceC14452a f69488a;

    /* renamed from: b */
    public boolean f69489b;

    /* renamed from: a */
    public final Point m73864a(Object obj) {
        if (!(obj instanceof BitmapDrawable)) {
            return null;
        }
        Bitmap bitmap = ((BitmapDrawable) obj).getBitmap();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width == 0 || height == 0) {
            return null;
        }
        return new Point(width, height);
    }

    /* renamed from: b */
    public final Object m73865b(InterfaceC20534i interfaceC20534i) {
        if (interfaceC20534i == null) {
            return interfaceC20534i;
        }
        if (interfaceC20534i instanceof AbstractC20531f) {
            return ((AbstractC20531f) interfaceC20534i).getView();
        }
        if (!(interfaceC20534i instanceof AbstractC22927g)) {
            return interfaceC20534i;
        }
        ((AbstractC22927g) interfaceC20534i).m72729j();
        return null;
    }

    @Override // com.bumptech.glide.request.InterfaceC8447f
    /* renamed from: c */
    public boolean mo17583c(GlideException glideException, Object obj, InterfaceC20534i interfaceC20534i, boolean z11) {
        InterfaceC14452a interfaceC14452a;
        List<Throwable> rootCauses = glideException.getRootCauses();
        Throwable th2 = (rootCauses == null || rootCauses.size() <= 0) ? null : rootCauses.get(0);
        if (obj != null && (obj instanceof C23347d)) {
            C14453b c14453b = ((C23347d) obj).f69506a;
            if (c14453b != null && (interfaceC14452a = this.f69488a) != null) {
                interfaceC14452a.mo50880a(c14453b, th2, m73865b(interfaceC20534i));
            }
        } else if (obj != null && this.f69488a != null) {
            C14453b c14453b2 = new C14453b();
            c14453b2.f42768h = obj.toString();
            c14453b2.f42769i = th2;
            this.f69488a.mo50880a(c14453b2, th2, m73865b(interfaceC20534i));
        }
        if (interfaceC20534i instanceof AbstractC14182c) {
            AbstractC14182c abstractC14182c = (AbstractC14182c) interfaceC20534i;
            if (abstractC14182c.m50157s() != null) {
                return abstractC14182c.m50157s().mo22430b((ImageView) abstractC14182c.getView());
            }
        }
        return false;
    }

    /* renamed from: d */
    public final String m73866d(Object obj) {
        ImageView.ScaleType scaleType;
        if (!(obj instanceof C14181b) || (scaleType = ((ImageView) ((C14181b) obj).getView()).getScaleType()) == null) {
            return null;
        }
        String string = scaleType.toString();
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return string;
    }

    /* renamed from: e */
    public final Point m73867e(Object obj) {
        if (!(obj instanceof C14181b)) {
            return null;
        }
        ImageView imageView = (ImageView) ((C14181b) obj).getView();
        int width = imageView.getWidth();
        int height = imageView.getHeight();
        if (width == 0 || height == 0) {
            return null;
        }
        return new Point(width, height);
    }

    /* renamed from: f */
    public void m73868f(boolean z11) {
        this.f69489b = z11;
    }

    /* renamed from: g */
    public void m73869g(InterfaceC14452a interfaceC14452a) {
        this.f69488a = interfaceC14452a;
    }

    @Override // com.bumptech.glide.request.InterfaceC8447f
    /* renamed from: j */
    public boolean mo17584j(Object obj, Object obj2, InterfaceC20534i interfaceC20534i, DataSource dataSource, boolean z11) {
        C23347d c23347d;
        C14453b c14453b;
        if (obj2 != null && (obj2 instanceof C23347d) && (c14453b = (c23347d = (C23347d) obj2).f69506a) != null && this.f69488a != null) {
            c14453b.f42764d = System.currentTimeMillis();
            if (dataSource == DataSource.REMOTE) {
                c23347d.f69506a.f42776p = 0;
            } else if (dataSource == DataSource.MEMORY_CACHE) {
                c23347d.f69506a.f42776p = 2;
            } else {
                c23347d.f69506a.f42776p = 1;
            }
            c23347d.f69506a.f42779s = m73867e(interfaceC20534i);
            c23347d.f69506a.f42778r = m73866d(interfaceC20534i);
            c23347d.f69506a.f42780t = m73864a(obj);
            this.f69488a.mo50881b(c23347d.f69506a, m73865b(interfaceC20534i));
            if (Log.isLoggable("Painter", 3)) {
                c23347d.f69506a.toString();
                dataSource.name();
            }
        }
        if (interfaceC20534i instanceof AbstractC14182c) {
            AbstractC14182c abstractC14182c = (AbstractC14182c) interfaceC20534i;
            if (abstractC14182c.m50157s() != null) {
                return abstractC14182c.m50157s().mo22429a((ImageView) abstractC14182c.getView(), obj);
            }
        }
        return false;
    }
}
