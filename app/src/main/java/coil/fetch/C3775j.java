package coil.fetch;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import coil.ImageLoader;
import coil.decode.AbstractC3752p;
import coil.decode.C3753q;
import coil.decode.DataSource;
import coil.fetch.InterfaceC3773h;
import coil.request.C3799k;
import coil.util.AbstractC3820d;
import coil.util.AbstractC3826j;
import coil.util.C3828l;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.AbstractC19818x;

/* renamed from: coil.fetch.j */
/* loaded from: classes3.dex */
public final class C3775j implements InterfaceC3773h {

    /* renamed from: c */
    public static final a f12869c = new a(null);

    /* renamed from: a */
    public final Uri f12870a;

    /* renamed from: b */
    public final C3799k f12871b;

    /* renamed from: coil.fetch.j$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: coil.fetch.j$b */
    public static final class b implements InterfaceC3773h.a {
        /* renamed from: c */
        private final boolean m16280c(Uri uri) {
            return Intrinsics.areEqual(uri.getScheme(), "android.resource");
        }

        @Override // coil.fetch.InterfaceC3773h.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC3773h mo16264a(Uri uri, C3799k c3799k, ImageLoader imageLoader) {
            if (m16280c(uri)) {
                return new C3775j(uri, c3799k);
            }
            return null;
        }
    }

    public C3775j(Uri uri, C3799k c3799k) {
        this.f12870a = uri;
        this.f12871b = c3799k;
    }

    @Override // coil.fetch.InterfaceC3773h
    /* renamed from: a */
    public Object mo16249a(Continuation continuation) throws Resources.NotFoundException {
        Integer intOrNull;
        String authority = this.f12870a.getAuthority();
        if (authority != null) {
            if (StringsKt.isBlank(authority)) {
                authority = null;
            }
            if (authority != null) {
                String str = (String) CollectionsKt.lastOrNull((List) this.f12870a.getPathSegments());
                if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
                    m16279b(this.f12870a);
                    throw new KotlinNothingValueException();
                }
                int iIntValue = intOrNull.intValue();
                Context contextM16449g = this.f12871b.m16449g();
                Resources resources = Intrinsics.areEqual(authority, contextM16449g.getPackageName()) ? contextM16449g.getResources() : contextM16449g.getPackageManager().getResourcesForApplication(authority);
                TypedValue typedValue = new TypedValue();
                resources.getValue(iIntValue, typedValue, true);
                CharSequence charSequence = typedValue.string;
                String strM16538i = AbstractC3826j.m16538i(MimeTypeMap.getSingleton(), charSequence.subSequence(StringsKt.lastIndexOf$default(charSequence, '/', 0, false, 6, (Object) null), charSequence.length()).toString());
                if (!Intrinsics.areEqual(strM16538i, "text/xml")) {
                    TypedValue typedValue2 = new TypedValue();
                    return new C3776k(AbstractC3752p.m16170b(AbstractC19818x.m64009d(AbstractC19818x.m64016k(resources.openRawResource(iIntValue, typedValue2))), contextM16449g, new C3753q(authority, iIntValue, typedValue2.density)), strM16538i, DataSource.DISK);
                }
                Drawable drawableM16514a = Intrinsics.areEqual(authority, contextM16449g.getPackageName()) ? AbstractC3820d.m16514a(contextM16449g, iIntValue) : AbstractC3820d.m16517d(contextM16449g, resources, iIntValue);
                boolean zM16549t = AbstractC3826j.m16549t(drawableM16514a);
                if (zM16549t) {
                    drawableM16514a = new BitmapDrawable(contextM16449g.getResources(), C3828l.f13118a.m16556a(drawableM16514a, this.f12871b.m16448f(), this.f12871b.m16457o(), this.f12871b.m16456n(), this.f12871b.m16445c()));
                }
                return new C3771f(drawableM16514a, zM16549t, DataSource.DISK);
            }
        }
        m16279b(this.f12870a);
        throw new KotlinNothingValueException();
    }

    /* renamed from: b */
    public final Void m16279b(Uri uri) {
        throw new IllegalStateException("Invalid android.resource URI: " + uri);
    }
}
