package coil.fetch;

import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import coil.ImageLoader;
import coil.decode.AbstractC3752p;
import coil.decode.C3737a;
import coil.decode.DataSource;
import coil.fetch.InterfaceC3773h;
import coil.request.C3799k;
import coil.util.AbstractC3826j;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import okio.AbstractC19818x;
import okio.InterfaceC19785g;

/* renamed from: coil.fetch.a */
/* loaded from: classes3.dex */
public final class C3766a implements InterfaceC3773h {

    /* renamed from: a */
    public final Uri f12855a;

    /* renamed from: b */
    public final C3799k f12856b;

    /* renamed from: coil.fetch.a$a */
    public static final class a implements InterfaceC3773h.a {
        @Override // coil.fetch.InterfaceC3773h.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC3773h mo16264a(Uri uri, C3799k c3799k, ImageLoader imageLoader) {
            if (AbstractC3826j.m16545p(uri)) {
                return new C3766a(uri, c3799k);
            }
            return null;
        }
    }

    public C3766a(Uri uri, C3799k c3799k) {
        this.f12855a = uri;
        this.f12856b = c3799k;
    }

    @Override // coil.fetch.InterfaceC3773h
    /* renamed from: a */
    public Object mo16249a(Continuation continuation) {
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.drop(this.f12855a.getPathSegments(), 1), "/", null, null, 0, null, null, 62, null);
        InterfaceC19785g interfaceC19785gM64009d = AbstractC19818x.m64009d(AbstractC19818x.m64016k(this.f12856b.m16449g().getAssets().open(strJoinToString$default)));
        Context contextM16449g = this.f12856b.m16449g();
        String lastPathSegment = this.f12855a.getLastPathSegment();
        Intrinsics.checkNotNull(lastPathSegment);
        return new C3776k(AbstractC3752p.m16170b(interfaceC19785gM64009d, contextM16449g, new C3737a(lastPathSegment)), AbstractC3826j.m16538i(MimeTypeMap.getSingleton(), strJoinToString$default), DataSource.DISK);
    }
}
