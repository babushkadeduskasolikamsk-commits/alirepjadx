package coil.fetch;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import coil.ImageLoader;
import coil.decode.AbstractC3752p;
import coil.decode.C3742f;
import coil.decode.DataSource;
import coil.fetch.InterfaceC3773h;
import coil.request.C3799k;
import coil.size.AbstractC3809c;
import com.aliexpress.module.productdesc.service.pojo.Block;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import okio.AbstractC19818x;

/* renamed from: coil.fetch.d */
/* loaded from: classes3.dex */
public final class C3769d implements InterfaceC3773h {

    /* renamed from: a */
    public final Uri f12861a;

    /* renamed from: b */
    public final C3799k f12862b;

    /* renamed from: coil.fetch.d$a */
    public static final class a implements InterfaceC3773h.a {
        @Override // coil.fetch.InterfaceC3773h.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC3773h mo16264a(Uri uri, C3799k c3799k, ImageLoader imageLoader) {
            if (m16273c(uri)) {
                return new C3769d(uri, c3799k);
            }
            return null;
        }

        /* renamed from: c */
        public final boolean m16273c(Uri uri) {
            return Intrinsics.areEqual(uri.getScheme(), "content");
        }
    }

    public C3769d(Uri uri, C3799k c3799k) {
        this.f12861a = uri;
        this.f12862b = c3799k;
    }

    @Override // coil.fetch.InterfaceC3773h
    /* renamed from: a */
    public Object mo16249a(Continuation continuation) throws FileNotFoundException {
        InputStream inputStreamOpenInputStream;
        ContentResolver contentResolver = this.f12862b.m16449g().getContentResolver();
        if (m16269b(this.f12861a)) {
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(this.f12861a, "r");
            inputStreamOpenInputStream = assetFileDescriptorOpenAssetFileDescriptor != null ? assetFileDescriptorOpenAssetFileDescriptor.createInputStream() : null;
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException(("Unable to find a contact photo associated with '" + this.f12861a + "'.").toString());
            }
        } else if (Build.VERSION.SDK_INT < 29 || !m16270c(this.f12861a)) {
            inputStreamOpenInputStream = contentResolver.openInputStream(this.f12861a);
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException(("Unable to open '" + this.f12861a + "'.").toString());
            }
        } else {
            AssetFileDescriptor assetFileDescriptorOpenTypedAssetFile = contentResolver.openTypedAssetFile(this.f12861a, "image/*", m16271d(), null);
            inputStreamOpenInputStream = assetFileDescriptorOpenTypedAssetFile != null ? assetFileDescriptorOpenTypedAssetFile.createInputStream() : null;
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException(("Unable to find a music thumbnail associated with '" + this.f12861a + "'.").toString());
            }
        }
        return new C3776k(AbstractC3752p.m16170b(AbstractC19818x.m64009d(AbstractC19818x.m64016k(inputStreamOpenInputStream)), this.f12862b.m16449g(), new C3742f(this.f12861a)), contentResolver.getType(this.f12861a), DataSource.DISK);
    }

    /* renamed from: b */
    public final boolean m16269b(Uri uri) {
        return Intrinsics.areEqual(uri.getAuthority(), "com.android.contacts") && Intrinsics.areEqual(uri.getLastPathSegment(), "display_photo");
    }

    /* renamed from: c */
    public final boolean m16270c(Uri uri) {
        List<String> pathSegments;
        int size;
        return Intrinsics.areEqual(uri.getAuthority(), Block.BLOCK_TYPE_MEDIA) && (size = (pathSegments = uri.getPathSegments()).size()) >= 3 && Intrinsics.areEqual(pathSegments.get(size + (-3)), "audio") && Intrinsics.areEqual(pathSegments.get(size + (-2)), "albums");
    }

    /* renamed from: d */
    public final Bundle m16271d() {
        AbstractC3809c abstractC3809cM16491d = this.f12862b.m16457o().m16491d();
        AbstractC3809c.a aVar = abstractC3809cM16491d instanceof AbstractC3809c.a ? (AbstractC3809c.a) abstractC3809cM16491d : null;
        if (aVar == null) {
            return null;
        }
        int i11 = aVar.f13091a;
        AbstractC3809c abstractC3809cM16490c = this.f12862b.m16457o().m16490c();
        AbstractC3809c.a aVar2 = abstractC3809cM16490c instanceof AbstractC3809c.a ? (AbstractC3809c.a) abstractC3809cM16490c : null;
        if (aVar2 == null) {
            return null;
        }
        int i12 = aVar2.f13091a;
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("android.content.extra.SIZE", new Point(i11, i12));
        return bundle;
    }
}
