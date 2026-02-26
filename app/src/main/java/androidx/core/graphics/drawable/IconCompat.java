package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.core.util.AbstractC1609d;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.p125uc.webview.export.extension.UCExtension;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* loaded from: classes3.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k */
    public static final PorterDuff.Mode f6201k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a */
    public int f6202a;

    /* renamed from: b */
    public Object f6203b;

    /* renamed from: c */
    public byte[] f6204c;

    /* renamed from: d */
    public Parcelable f6205d;

    /* renamed from: e */
    public int f6206e;

    /* renamed from: f */
    public int f6207f;

    /* renamed from: g */
    public ColorStateList f6208g;

    /* renamed from: h */
    public PorterDuff.Mode f6209h;

    /* renamed from: i */
    public String f6210i;

    /* renamed from: j */
    public String f6211j;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface IconType {
    }

    /* renamed from: androidx.core.graphics.drawable.IconCompat$a */
    public static class C1577a {
        /* renamed from: a */
        public static int m7042a(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return C1579c.m7048a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e11) {
                Log.e("IconCompat", "Unable to get icon resource", e11);
                return 0;
            } catch (NoSuchMethodException e12) {
                Log.e("IconCompat", "Unable to get icon resource", e12);
                return 0;
            } catch (InvocationTargetException e13) {
                Log.e("IconCompat", "Unable to get icon resource", e13);
                return 0;
            }
        }

        /* renamed from: b */
        public static String m7043b(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return C1579c.m7049b(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
            } catch (IllegalAccessException e11) {
                Log.e("IconCompat", "Unable to get icon package", e11);
                return null;
            } catch (NoSuchMethodException e12) {
                Log.e("IconCompat", "Unable to get icon package", e12);
                return null;
            } catch (InvocationTargetException e13) {
                Log.e("IconCompat", "Unable to get icon package", e13);
                return null;
            }
        }

        /* renamed from: c */
        public static int m7044c(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return C1579c.m7050c(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e11) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e11);
                return -1;
            } catch (NoSuchMethodException e12) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e12);
                return -1;
            } catch (InvocationTargetException e13) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e13);
                return -1;
            }
        }

        /* renamed from: d */
        public static Uri m7045d(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return C1579c.m7051d(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
            } catch (IllegalAccessException e11) {
                Log.e("IconCompat", "Unable to get icon uri", e11);
                return null;
            } catch (NoSuchMethodException e12) {
                Log.e("IconCompat", "Unable to get icon uri", e12);
                return null;
            } catch (InvocationTargetException e13) {
                Log.e("IconCompat", "Unable to get icon uri", e13);
                return null;
            }
        }

        /* renamed from: e */
        public static Icon m7046e(IconCompat iconCompat, Context context) {
            Icon iconCreateWithBitmap;
            switch (iconCompat.f6202a) {
                case -1:
                    return (Icon) iconCompat.f6203b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f6203b);
                    break;
                case 2:
                    iconCreateWithBitmap = Icon.createWithResource(iconCompat.m7033g(), iconCompat.f6206e);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f6203b, iconCompat.f6206e, iconCompat.f6207f);
                    break;
                case 4:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f6203b);
                    break;
                case 5:
                    if (Build.VERSION.SDK_INT < 26) {
                        iconCreateWithBitmap = Icon.createWithBitmap(IconCompat.m7026a((Bitmap) iconCompat.f6203b, false));
                        break;
                    } else {
                        iconCreateWithBitmap = C1578b.m7047a((Bitmap) iconCompat.f6203b);
                        break;
                    }
                case 6:
                    int i11 = Build.VERSION.SDK_INT;
                    if (i11 >= 30) {
                        iconCreateWithBitmap = C1580d.m7052a(iconCompat.m7035i());
                        break;
                    } else {
                        if (context == null) {
                            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.m7035i());
                        }
                        InputStream inputStreamM7036j = iconCompat.m7036j(context);
                        if (inputStreamM7036j == null) {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.m7035i());
                        }
                        if (i11 < 26) {
                            iconCreateWithBitmap = Icon.createWithBitmap(IconCompat.m7026a(BitmapFactory.decodeStream(inputStreamM7036j), false));
                            break;
                        } else {
                            iconCreateWithBitmap = C1578b.m7047a(BitmapFactory.decodeStream(inputStreamM7036j));
                            break;
                        }
                    }
            }
            ColorStateList colorStateList = iconCompat.f6208g;
            if (colorStateList != null) {
                iconCreateWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f6209h;
            if (mode != IconCompat.f6201k) {
                iconCreateWithBitmap.setTintMode(mode);
            }
            return iconCreateWithBitmap;
        }
    }

    /* renamed from: androidx.core.graphics.drawable.IconCompat$b */
    public static class C1578b {
        /* renamed from: a */
        public static Icon m7047a(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    /* renamed from: androidx.core.graphics.drawable.IconCompat$c */
    public static class C1579c {
        /* renamed from: a */
        public static int m7048a(Object obj) {
            return ((Icon) obj).getResId();
        }

        /* renamed from: b */
        public static String m7049b(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        /* renamed from: c */
        public static int m7050c(Object obj) {
            return ((Icon) obj).getType();
        }

        /* renamed from: d */
        public static Uri m7051d(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    /* renamed from: androidx.core.graphics.drawable.IconCompat$d */
    public static class C1580d {
        /* renamed from: a */
        public static Icon m7052a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    @RestrictTo
    public IconCompat() {
        this.f6202a = -1;
        this.f6204c = null;
        this.f6205d = null;
        this.f6206e = 0;
        this.f6207f = 0;
        this.f6208g = null;
        this.f6209h = f6201k;
        this.f6210i = null;
    }

    /* renamed from: a */
    public static Bitmap m7026a(Bitmap bitmap, boolean z11) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f11 = iMin;
        float f12 = 0.5f * f11;
        float f13 = 0.9166667f * f12;
        if (z11) {
            float f14 = 0.010416667f * f11;
            paint.setColor(0);
            paint.setShadowLayer(f14, 0.0f, f11 * 0.020833334f, 1023410176);
            canvas.drawCircle(f12, f12, f13, paint);
            paint.setShadowLayer(f14, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f12, f12, f13, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(UCExtension.EXTEND_INPUT_TYPE_MASK);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f12, f12, f13, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    /* renamed from: b */
    public static IconCompat m7027b(Bitmap bitmap) {
        AbstractC1609d.m7153c(bitmap);
        IconCompat iconCompat = new IconCompat(5);
        iconCompat.f6203b = bitmap;
        return iconCompat;
    }

    /* renamed from: c */
    public static IconCompat m7028c(Bitmap bitmap) {
        AbstractC1609d.m7153c(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f6203b = bitmap;
        return iconCompat;
    }

    /* renamed from: d */
    public static IconCompat m7029d(Resources resources, String str, int i11) {
        AbstractC1609d.m7153c(str);
        if (i11 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f6206e = i11;
        if (resources != null) {
            try {
                iconCompat.f6203b = resources.getResourceName(i11);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f6203b = str;
        }
        iconCompat.f6211j = str;
        return iconCompat;
    }

    /* renamed from: p */
    public static String m7030p(int i11) {
        switch (i11) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    /* renamed from: e */
    public Bitmap m7031e() {
        int i11 = this.f6202a;
        if (i11 == -1 && Build.VERSION.SDK_INT >= 23) {
            Object obj = this.f6203b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i11 == 1) {
            return (Bitmap) this.f6203b;
        }
        if (i11 == 5) {
            return m7026a((Bitmap) this.f6203b, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    /* renamed from: f */
    public int m7032f() {
        int i11 = this.f6202a;
        if (i11 == -1 && Build.VERSION.SDK_INT >= 23) {
            return C1577a.m7042a(this.f6203b);
        }
        if (i11 == 2) {
            return this.f6206e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    /* renamed from: g */
    public String m7033g() {
        int i11 = this.f6202a;
        if (i11 == -1 && Build.VERSION.SDK_INT >= 23) {
            return C1577a.m7043b(this.f6203b);
        }
        if (i11 == 2) {
            String str = this.f6211j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f6203b).split(StringUtils.PROCESS_POSTFIX_DELIMITER, -1)[0] : this.f6211j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    /* renamed from: h */
    public int m7034h() {
        int i11 = this.f6202a;
        return (i11 != -1 || Build.VERSION.SDK_INT < 23) ? i11 : C1577a.m7044c(this.f6203b);
    }

    /* renamed from: i */
    public Uri m7035i() {
        int i11 = this.f6202a;
        if (i11 == -1 && Build.VERSION.SDK_INT >= 23) {
            return C1577a.m7045d(this.f6203b);
        }
        if (i11 == 4 || i11 == 6) {
            return Uri.parse((String) this.f6203b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    /* renamed from: j */
    public InputStream m7036j(Context context) {
        Uri uriM7035i = m7035i();
        String scheme = uriM7035i.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uriM7035i);
            } catch (Exception unused) {
                uriM7035i.toString();
                return null;
            }
        }
        try {
            return new FileInputStream(new File((String) this.f6203b));
        } catch (FileNotFoundException unused2) {
            uriM7035i.toString();
            return null;
        }
    }

    /* renamed from: k */
    public void m7037k() {
        this.f6209h = PorterDuff.Mode.valueOf(this.f6210i);
        switch (this.f6202a) {
            case -1:
                Parcelable parcelable = this.f6205d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.f6203b = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f6205d;
                if (parcelable2 != null) {
                    this.f6203b = parcelable2;
                    return;
                }
                byte[] bArr = this.f6204c;
                this.f6203b = bArr;
                this.f6202a = 3;
                this.f6206e = 0;
                this.f6207f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f6204c, Charset.forName("UTF-16"));
                this.f6203b = str;
                if (this.f6202a == 2 && this.f6211j == null) {
                    this.f6211j = str.split(StringUtils.PROCESS_POSTFIX_DELIMITER, -1)[0];
                    return;
                }
                return;
            case 3:
                this.f6203b = this.f6204c;
                return;
        }
    }

    /* renamed from: l */
    public void m7038l(boolean z11) {
        this.f6210i = this.f6209h.name();
        switch (this.f6202a) {
            case -1:
                if (z11) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.f6205d = (Parcelable) this.f6203b;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (!z11) {
                    this.f6205d = (Parcelable) this.f6203b;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.f6203b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f6204c = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.f6204c = ((String) this.f6203b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f6204c = (byte[]) this.f6203b;
                return;
            case 4:
            case 6:
                this.f6204c = this.f6203b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    /* renamed from: m */
    public Bundle m7039m() {
        Bundle bundle = new Bundle();
        switch (this.f6202a) {
            case -1:
                bundle.putParcelable("obj", (Parcelable) this.f6203b);
                break;
            case 0:
            default:
                throw new IllegalArgumentException("Invalid icon");
            case 1:
            case 5:
                bundle.putParcelable("obj", (Bitmap) this.f6203b);
                break;
            case 2:
            case 4:
            case 6:
                bundle.putString("obj", (String) this.f6203b);
                break;
            case 3:
                bundle.putByteArray("obj", (byte[]) this.f6203b);
                break;
        }
        bundle.putInt("type", this.f6202a);
        bundle.putInt("int1", this.f6206e);
        bundle.putInt("int2", this.f6207f);
        bundle.putString("string1", this.f6211j);
        ColorStateList colorStateList = this.f6208g;
        if (colorStateList != null) {
            bundle.putParcelable("tint_list", colorStateList);
        }
        PorterDuff.Mode mode = this.f6209h;
        if (mode != f6201k) {
            bundle.putString("tint_mode", mode.name());
        }
        return bundle;
    }

    /* renamed from: n */
    public Icon m7040n() {
        return m7041o(null);
    }

    /* renamed from: o */
    public Icon m7041o(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return C1577a.m7046e(this, context);
        }
        throw new UnsupportedOperationException("This method is only supported on API level 23+");
    }

    public String toString() {
        if (this.f6202a == -1) {
            return String.valueOf(this.f6203b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        sb2.append(m7030p(this.f6202a));
        switch (this.f6202a) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f6203b).getWidth());
                sb2.append("x");
                sb2.append(((Bitmap) this.f6203b).getHeight());
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.f6211j);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(m7032f())));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f6206e);
                if (this.f6207f != 0) {
                    sb2.append(" off=");
                    sb2.append(this.f6207f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.f6203b);
                break;
        }
        if (this.f6208g != null) {
            sb2.append(" tint=");
            sb2.append(this.f6208g);
        }
        if (this.f6209h != f6201k) {
            sb2.append(" mode=");
            sb2.append(this.f6209h);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public IconCompat(int i11) {
        this.f6204c = null;
        this.f6205d = null;
        this.f6206e = 0;
        this.f6207f = 0;
        this.f6208g = null;
        this.f6209h = f6201k;
        this.f6210i = null;
        this.f6202a = i11;
    }
}
