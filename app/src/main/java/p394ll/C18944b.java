package p394ll;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.C8448g;
import com.bumptech.glide.request.InterfaceC8447f;
import java.util.Locale;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import p533qv.InterfaceC20534i;

/* renamed from: ll.b */
/* loaded from: classes4.dex */
public final class C18944b {

    /* renamed from: a */
    public static final C18944b f55278a = new C18944b();

    /* renamed from: ll.b$a */
    public static final class a implements InterfaceC8447f {

        /* renamed from: a */
        public final /* synthetic */ String f55279a;

        /* renamed from: b */
        public final /* synthetic */ ImageView f55280b;

        public a(String str, ImageView imageView) {
            this.f55279a = str;
            this.f55280b = imageView;
        }

        @Override // com.bumptech.glide.request.InterfaceC8447f
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean mo17584j(Drawable resource, Object model, InterfaceC20534i interfaceC20534i, DataSource dataSource, boolean z11) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            return false;
        }

        @Override // com.bumptech.glide.request.InterfaceC8447f
        /* renamed from: c */
        public boolean mo17583c(GlideException glideException, Object obj, InterfaceC20534i target, boolean z11) {
            Intrinsics.checkNotNullParameter(target, "target");
            this.f55280b.setImageBitmap(C18944b.f55278a.m60845b(this.f55279a));
            return true;
        }
    }

    /* renamed from: b */
    public final Bitmap m60845b(String str) {
        String upperCase;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setColor(f55278a.m60846c());
        paint.setStyle(Paint.Style.FILL);
        canvas.drawCircle(50.0f, 50.0f, 50.0f, paint);
        paint.setColor(-1);
        paint.setTextSize(50.0f);
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        paint.setTextAlign(Paint.Align.CENTER);
        if (str.length() > 0) {
            String strSubstring = str.substring(0, 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            upperCase = strSubstring.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = "A";
        }
        canvas.drawText(upperCase, canvas.getWidth() / 2.0f, (canvas.getHeight() / 2) - ((paint.descent() + paint.ascent()) / 2), paint);
        return m60847d(bitmapCreateBitmap);
    }

    /* renamed from: c */
    public final int m60846c() {
        Random random = new Random();
        return Color.rgb(random.nextInt(256), random.nextInt(256), random.nextInt(256));
    }

    /* renamed from: d */
    public final Bitmap m60847d(Bitmap bitmap) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Path path = new Path();
        path.addCircle(bitmap.getWidth() / 2, bitmap.getHeight() / 2, bitmap.getWidth() / 2, Path.Direction.CW);
        canvas.drawPath(path, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    /* renamed from: e */
    public final void m60848e(ImageView imageView, String str, String name) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(name, "name");
        if (str == null || str.length() == 0) {
            imageView.setImageBitmap(m60845b(name));
        } else {
            Intrinsics.checkNotNull(ComponentCallbacks2C8299c.m31211w(imageView.getContext()).mo31328w(str).mo31301a(C8448g.m31921z0()).mo31292P0(new a(name, imageView)).m31290N0(imageView));
        }
    }
}
