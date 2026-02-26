package com.bumptech.glide;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.support.v4.media.AbstractC0272a;
import androidx.tracing.AbstractC2819a;
import com.bumptech.glide.C8300d;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.data.C8323k;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import com.bumptech.glide.load.model.AssetUriLoader;
import com.bumptech.glide.load.model.ByteArrayLoader;
import com.bumptech.glide.load.model.ByteBufferEncoder;
import com.bumptech.glide.load.model.ByteBufferFileLoader;
import com.bumptech.glide.load.model.DataUrlLoader;
import com.bumptech.glide.load.model.DirectResourceLoader;
import com.bumptech.glide.load.model.FileLoader;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.MediaStoreFileLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.ResourceLoader;
import com.bumptech.glide.load.model.ResourceUriLoader;
import com.bumptech.glide.load.model.StreamEncoder;
import com.bumptech.glide.load.model.StringLoader;
import com.bumptech.glide.load.model.UnitModelLoader;
import com.bumptech.glide.load.model.UriLoader;
import com.bumptech.glide.load.model.UrlUriLoader;
import com.bumptech.glide.load.model.stream.HttpGlideUrlLoader;
import com.bumptech.glide.load.model.stream.MediaStoreImageThumbLoader;
import com.bumptech.glide.load.model.stream.MediaStoreVideoThumbLoader;
import com.bumptech.glide.load.model.stream.QMediaStoreUriLoader;
import com.bumptech.glide.load.model.stream.UrlLoader;
import com.bumptech.glide.load.resource.bitmap.C8393a;
import com.bumptech.glide.load.resource.bitmap.C8394a0;
import com.bumptech.glide.load.resource.bitmap.C8395b;
import com.bumptech.glide.load.resource.bitmap.C8397c;
import com.bumptech.glide.load.resource.bitmap.C8398c0;
import com.bumptech.glide.load.resource.bitmap.C8402e0;
import com.bumptech.glide.load.resource.bitmap.C8406i;
import com.bumptech.glide.load.resource.bitmap.C8407j;
import com.bumptech.glide.load.resource.bitmap.C8414q;
import com.bumptech.glide.load.resource.bitmap.C8417t;
import com.bumptech.glide.load.resource.bitmap.C8421x;
import com.bumptech.glide.load.resource.bitmap.C8423z;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import lv.C18985a;
import mv.C19242a;
import mv.C19244c;
import mv.C19245d;
import mv.C19249h;
import mv.C19251j;
import p197ev.InterfaceC14302f;
import p344jv.C17549a;
import p375kv.C18784c;
import p375kv.C18789h;
import p375kv.C18790i;
import p439nv.C19515a;
import p439nv.C19516b;
import p439nv.C19517c;
import p439nv.C19518d;
import p474ov.AbstractC19976a;
import tv.AbstractC21940f;

/* renamed from: com.bumptech.glide.h */
/* loaded from: classes.dex */
public abstract class AbstractC8306h {

    /* renamed from: com.bumptech.glide.h$a */
    public class a implements AbstractC21940f.b {

        /* renamed from: a */
        public boolean f25558a;

        /* renamed from: b */
        public final /* synthetic */ ComponentCallbacks2C8299c f25559b;

        /* renamed from: c */
        public final /* synthetic */ List f25560c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC19976a f25561d;

        public a(ComponentCallbacks2C8299c componentCallbacks2C8299c, List list, AbstractC19976a abstractC19976a) {
            this.f25559b = componentCallbacks2C8299c;
            this.f25560c = list;
            this.f25561d = abstractC19976a;
        }

        @Override // tv.AbstractC21940f.b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Registry get() {
            if (this.f25558a) {
                throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            }
            AbstractC2819a.m13256c("Glide registry");
            this.f25558a = true;
            try {
                return AbstractC8306h.m31272a(this.f25559b, this.f25560c, this.f25561d);
            } finally {
                this.f25558a = false;
                AbstractC2819a.m13259f();
            }
        }
    }

    /* renamed from: a */
    public static Registry m31272a(ComponentCallbacks2C8299c componentCallbacks2C8299c, List list, AbstractC19976a abstractC19976a) {
        InterfaceC8339d interfaceC8339dM31217f = componentCallbacks2C8299c.m31217f();
        InterfaceC8337b interfaceC8337bM31216e = componentCallbacks2C8299c.m31216e();
        Context applicationContext = componentCallbacks2C8299c.m31220i().getApplicationContext();
        C8302f c8302fM31241g = componentCallbacks2C8299c.m31220i().m31241g();
        Registry registry = new Registry();
        m31273b(applicationContext, registry, interfaceC8339dM31217f, interfaceC8337bM31216e, c8302fM31241g);
        m31274c(applicationContext, componentCallbacks2C8299c, registry, list, abstractC19976a);
        return registry;
    }

    /* renamed from: b */
    public static void m31273b(Context context, Registry registry, InterfaceC8339d interfaceC8339d, InterfaceC8337b interfaceC8337b, C8302f c8302f) {
        InterfaceC14302f c8406i;
        InterfaceC14302f c8398c0;
        String str;
        Registry registry2;
        registry.m31196o(new DefaultImageHeaderParser());
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 27) {
            registry.m31196o(new C8417t());
        }
        Resources resources = context.getResources();
        List listM31188g = registry.m31188g();
        C19242a c19242a = new C19242a(context, listM31188g, interfaceC8339d, interfaceC8337b);
        InterfaceC14302f interfaceC14302fM31645m = VideoDecoder.m31645m(interfaceC8339d);
        C8414q c8414q = new C8414q(registry.m31188g(), resources.getDisplayMetrics(), interfaceC8339d, interfaceC8337b);
        if (i11 < 28 || !c8302f.m31244a(C8300d.c.class)) {
            c8406i = new C8406i(c8414q);
            c8398c0 = new C8398c0(c8414q, interfaceC8337b);
        } else {
            c8398c0 = new C8421x();
            c8406i = new C8407j();
        }
        if (i11 >= 28) {
            registry.m31186e("Animation", InputStream.class, Drawable.class, C18784c.m60436f(listM31188g, interfaceC8337b));
            registry.m31186e("Animation", ByteBuffer.class, Drawable.class, C18784c.m60435a(listM31188g, interfaceC8337b));
        }
        C18789h c18789h = new C18789h(context);
        C8397c c8397c = new C8397c(interfaceC8337b);
        C19515a c19515a = new C19515a();
        C19518d c19518d = new C19518d();
        ContentResolver contentResolver = context.getContentResolver();
        registry.m31182a(ByteBuffer.class, new ByteBufferEncoder()).m31182a(InputStream.class, new StreamEncoder(interfaceC8337b)).m31186e("Bitmap", ByteBuffer.class, Bitmap.class, c8406i).m31186e("Bitmap", InputStream.class, Bitmap.class, c8398c0);
        if (ParcelFileDescriptorRewinder.m31355b()) {
            str = "Animation";
            registry.m31186e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new C8423z(c8414q));
        } else {
            str = "Animation";
        }
        registry.m31186e("Bitmap", AssetFileDescriptor.class, Bitmap.class, VideoDecoder.m31637c(interfaceC8339d));
        String str2 = str;
        registry.m31186e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, interfaceC14302fM31645m).m31184c(Bitmap.class, Bitmap.class, UnitModelLoader.Factory.getInstance()).m31186e("Bitmap", Bitmap.class, Bitmap.class, new C8402e0()).m31183b(Bitmap.class, c8397c).m31186e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C8393a(resources, c8406i)).m31186e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C8393a(resources, c8398c0)).m31186e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new C8393a(resources, interfaceC14302fM31645m)).m31183b(BitmapDrawable.class, new C8395b(interfaceC8339d, c8397c)).m31186e(str2, InputStream.class, C19244c.class, new C19251j(listM31188g, c19242a, interfaceC8337b)).m31186e(str2, ByteBuffer.class, C19244c.class, c19242a).m31183b(C19244c.class, new C19245d()).m31184c(GifDecoder.class, GifDecoder.class, UnitModelLoader.Factory.getInstance()).m31186e("Bitmap", GifDecoder.class, Bitmap.class, new C19249h(interfaceC8339d)).m31185d(Uri.class, Drawable.class, c18789h).m31185d(Uri.class, Bitmap.class, new C8394a0(c18789h, interfaceC8339d)).m31197p(new C17549a.a()).m31184c(File.class, ByteBuffer.class, new ByteBufferFileLoader.Factory()).m31184c(File.class, InputStream.class, new FileLoader.StreamFactory()).m31185d(File.class, File.class, new C18985a()).m31184c(File.class, ParcelFileDescriptor.class, new FileLoader.FileDescriptorFactory()).m31184c(File.class, File.class, UnitModelLoader.Factory.getInstance()).m31197p(new C8323k.a(interfaceC8337b));
        if (ParcelFileDescriptorRewinder.m31355b()) {
            registry2 = registry;
            registry2.m31197p(new ParcelFileDescriptorRewinder.C8312a());
        } else {
            registry2 = registry;
        }
        ModelLoaderFactory<Integer, InputStream> modelLoaderFactoryInputStreamFactory = DirectResourceLoader.inputStreamFactory(context);
        ModelLoaderFactory<Integer, AssetFileDescriptor> modelLoaderFactoryAssetFileDescriptorFactory = DirectResourceLoader.assetFileDescriptorFactory(context);
        ModelLoaderFactory<Integer, Drawable> modelLoaderFactoryDrawableFactory = DirectResourceLoader.drawableFactory(context);
        Class cls = Integer.TYPE;
        registry2.m31184c(cls, InputStream.class, modelLoaderFactoryInputStreamFactory).m31184c(Integer.class, InputStream.class, modelLoaderFactoryInputStreamFactory).m31184c(cls, AssetFileDescriptor.class, modelLoaderFactoryAssetFileDescriptorFactory).m31184c(Integer.class, AssetFileDescriptor.class, modelLoaderFactoryAssetFileDescriptorFactory).m31184c(cls, Drawable.class, modelLoaderFactoryDrawableFactory).m31184c(Integer.class, Drawable.class, modelLoaderFactoryDrawableFactory).m31184c(Uri.class, InputStream.class, ResourceUriLoader.newStreamFactory(context)).m31184c(Uri.class, AssetFileDescriptor.class, ResourceUriLoader.newAssetFileDescriptorFactory(context));
        ResourceLoader.UriFactory uriFactory = new ResourceLoader.UriFactory(resources);
        ResourceLoader.AssetFileDescriptorFactory assetFileDescriptorFactory = new ResourceLoader.AssetFileDescriptorFactory(resources);
        ResourceLoader.StreamFactory streamFactory = new ResourceLoader.StreamFactory(resources);
        registry2.m31184c(Integer.class, Uri.class, uriFactory).m31184c(cls, Uri.class, uriFactory).m31184c(Integer.class, AssetFileDescriptor.class, assetFileDescriptorFactory).m31184c(cls, AssetFileDescriptor.class, assetFileDescriptorFactory).m31184c(Integer.class, InputStream.class, streamFactory).m31184c(cls, InputStream.class, streamFactory);
        registry2.m31184c(String.class, InputStream.class, new DataUrlLoader.StreamFactory()).m31184c(Uri.class, InputStream.class, new DataUrlLoader.StreamFactory()).m31184c(String.class, InputStream.class, new StringLoader.StreamFactory()).m31184c(String.class, ParcelFileDescriptor.class, new StringLoader.FileDescriptorFactory()).m31184c(String.class, AssetFileDescriptor.class, new StringLoader.AssetFileDescriptorFactory()).m31184c(Uri.class, InputStream.class, new AssetUriLoader.StreamFactory(context.getAssets())).m31184c(Uri.class, AssetFileDescriptor.class, new AssetUriLoader.FileDescriptorFactory(context.getAssets())).m31184c(Uri.class, InputStream.class, new MediaStoreImageThumbLoader.Factory(context)).m31184c(Uri.class, InputStream.class, new MediaStoreVideoThumbLoader.Factory(context));
        if (i11 >= 29) {
            registry2.m31184c(Uri.class, InputStream.class, new QMediaStoreUriLoader.InputStreamFactory(context));
            registry2.m31184c(Uri.class, ParcelFileDescriptor.class, new QMediaStoreUriLoader.FileDescriptorFactory(context));
        }
        registry2.m31184c(Uri.class, InputStream.class, new UriLoader.StreamFactory(contentResolver)).m31184c(Uri.class, ParcelFileDescriptor.class, new UriLoader.FileDescriptorFactory(contentResolver)).m31184c(Uri.class, AssetFileDescriptor.class, new UriLoader.AssetFileDescriptorFactory(contentResolver)).m31184c(Uri.class, InputStream.class, new UrlUriLoader.StreamFactory()).m31184c(URL.class, InputStream.class, new UrlLoader.StreamFactory()).m31184c(Uri.class, File.class, new MediaStoreFileLoader.Factory(context)).m31184c(GlideUrl.class, InputStream.class, new HttpGlideUrlLoader.Factory()).m31184c(byte[].class, ByteBuffer.class, new ByteArrayLoader.ByteBufferFactory()).m31184c(byte[].class, InputStream.class, new ByteArrayLoader.StreamFactory()).m31184c(Uri.class, Uri.class, UnitModelLoader.Factory.getInstance()).m31184c(Drawable.class, Drawable.class, UnitModelLoader.Factory.getInstance()).m31185d(Drawable.class, Drawable.class, new C18790i()).m31198q(Bitmap.class, BitmapDrawable.class, new C19516b(resources)).m31198q(Bitmap.class, byte[].class, c19515a).m31198q(Drawable.class, byte[].class, new C19517c(interfaceC8339d, c19515a, c19518d)).m31198q(C19244c.class, byte[].class, c19518d);
        if (i11 >= 23) {
            InterfaceC14302f interfaceC14302fM31638d = VideoDecoder.m31638d(interfaceC8339d);
            registry2.m31185d(ByteBuffer.class, Bitmap.class, interfaceC14302fM31638d);
            registry2.m31185d(ByteBuffer.class, BitmapDrawable.class, new C8393a(resources, interfaceC14302fM31638d));
        }
    }

    /* renamed from: c */
    public static void m31274c(Context context, ComponentCallbacks2C8299c componentCallbacks2C8299c, Registry registry, List list, AbstractC19976a abstractC19976a) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            throw null;
        }
        if (abstractC19976a != null) {
            abstractC19976a.mo31179a(context, componentCallbacks2C8299c, registry);
        }
    }

    /* renamed from: d */
    public static AbstractC21940f.b m31275d(ComponentCallbacks2C8299c componentCallbacks2C8299c, List list, AbstractC19976a abstractC19976a) {
        return new a(componentCallbacks2C8299c, list, abstractC19976a);
    }
}
