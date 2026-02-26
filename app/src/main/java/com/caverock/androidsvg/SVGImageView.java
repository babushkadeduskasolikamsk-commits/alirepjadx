package com.caverock.androidsvg;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.drawable.PictureDrawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes4.dex */
public class SVGImageView extends ImageView {

    /* renamed from: c */
    public static Method f26377c;

    /* renamed from: a */
    public SVG f26378a;

    /* renamed from: b */
    public C8541d f26379b;

    /* renamed from: com.caverock.androidsvg.SVGImageView$b */
    public class AsyncTaskC8528b extends AsyncTask {

        /* renamed from: a */
        public Context f26380a;

        /* renamed from: b */
        public int f26381b;

        public AsyncTaskC8528b(Context context, int i11) {
            this.f26380a = context;
            this.f26381b = i11;
        }

        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SVG doInBackground(Integer... numArr) {
            try {
                return SVG.m32005m(this.f26380a, this.f26381b);
            } catch (SVGParseException e11) {
                Log.e("SVGImageView", String.format("Error loading resource 0x%x: %s", Integer.valueOf(this.f26381b), e11.getMessage()));
                return null;
            }
        }

        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(SVG svg) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            SVGImageView.this.f26378a = svg;
            SVGImageView.this.m32075c();
        }
    }

    /* renamed from: com.caverock.androidsvg.SVGImageView$c */
    public class AsyncTaskC8529c extends AsyncTask {
        public AsyncTaskC8529c() {
        }

        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SVG doInBackground(InputStream... inputStreamArr) throws IOException {
            try {
                try {
                    return SVG.m32004l(inputStreamArr[0]);
                } finally {
                    try {
                        inputStreamArr[0].close();
                    } catch (IOException unused) {
                    }
                }
            } catch (SVGParseException e11) {
                Log.e("SVGImageView", "Parse error loading URI: " + e11.getMessage());
                try {
                    inputStreamArr[0].close();
                    return null;
                } catch (IOException unused2) {
                    return null;
                }
            }
        }

        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(SVG svg) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            SVGImageView.this.f26378a = svg;
            SVGImageView.this.m32075c();
        }
    }

    static {
        try {
            f26377c = View.class.getMethod("setLayerType", Integer.TYPE, Paint.class);
        } catch (NoSuchMethodException unused) {
        }
    }

    public SVGImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f26378a = null;
        this.f26379b = new C8541d();
        m32076d(attributeSet, i11);
    }

    private void setFromString(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            this.f26378a = SVG.m32007o(str);
            m32075c();
        } catch (SVGParseException unused) {
            Log.e("SVGImageView", "Could not find SVG at: " + str);
        }
    }

    /* renamed from: c */
    public final void m32075c() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        SVG svg = this.f26378a;
        if (svg == null) {
            return;
        }
        Picture pictureM32023t = svg.m32023t(this.f26379b);
        m32079g();
        setImageDrawable(new PictureDrawable(pictureM32023t));
    }

    /* renamed from: d */
    public final void m32076d(AttributeSet attributeSet, int i11) {
        if (isInEditMode()) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, AbstractC8540c.f26429a, i11, 0);
        try {
            String string = typedArrayObtainStyledAttributes.getString(AbstractC8540c.f26430b);
            if (string != null) {
                this.f26379b.m32236a(string);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC8540c.f26431c, -1);
            if (resourceId != -1) {
                setImageResource(resourceId);
                typedArrayObtainStyledAttributes.recycle();
                return;
            }
            String string2 = typedArrayObtainStyledAttributes.getString(AbstractC8540c.f26431c);
            if (string2 != null) {
                if (m32078f(Uri.parse(string2))) {
                    typedArrayObtainStyledAttributes.recycle();
                    return;
                } else {
                    if (m32077e(string2)) {
                        typedArrayObtainStyledAttributes.recycle();
                        return;
                    }
                    setFromString(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* renamed from: e */
    public final boolean m32077e(String str) throws IOException {
        try {
            new AsyncTaskC8529c().execute(getContext().getAssets().open(str));
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: f */
    public final boolean m32078f(Uri uri) throws FileNotFoundException {
        try {
            new AsyncTaskC8529c().execute(getContext().getContentResolver().openInputStream(uri));
            return true;
        } catch (FileNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: g */
    public final void m32079g() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (f26377c == null) {
            return;
        }
        try {
            f26377c.invoke(this, Integer.valueOf(View.class.getField("LAYER_TYPE_SOFTWARE").getInt(new View(getContext()))), null);
        } catch (Exception unused) {
        }
    }

    public void setCSS(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.f26379b.m32236a(str);
        m32075c();
    }

    public void setImageAsset(String str) {
        if (m32077e(str)) {
            return;
        }
        Log.e("SVGImageView", "File not found: " + str);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i11) {
        new AsyncTaskC8528b(getContext(), i11).execute(new Integer[0]);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        if (m32078f(uri)) {
            return;
        }
        Log.e("SVGImageView", "File not found: " + uri);
    }

    public void setSVG(SVG svg) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (svg == null) {
            throw new IllegalArgumentException("Null value passed to setSVG()");
        }
        this.f26378a = svg;
        m32075c();
    }
}
