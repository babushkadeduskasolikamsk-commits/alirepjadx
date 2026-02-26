package f20;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import com.p125uc.webview.export.extension.UCExtension;
import p598s2.AbstractC21373b;

/* renamed from: f20.a */
/* loaded from: classes.dex */
public class C14405a {

    /* renamed from: i */
    public static final int[] f42633i = new int[3];

    /* renamed from: j */
    public static final float[] f42634j = {0.0f, 0.5f, 1.0f};

    /* renamed from: k */
    public static final int[] f42635k = new int[4];

    /* renamed from: l */
    public static final float[] f42636l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: a */
    public final Paint f42637a;

    /* renamed from: b */
    public final Paint f42638b;

    /* renamed from: c */
    public final Paint f42639c;

    /* renamed from: d */
    public int f42640d;

    /* renamed from: e */
    public int f42641e;

    /* renamed from: f */
    public int f42642f;

    /* renamed from: g */
    public final Path f42643g;

    /* renamed from: h */
    public final Paint f42644h;

    public C14405a() {
        this(UCExtension.EXTEND_INPUT_TYPE_MASK);
    }

    /* renamed from: a */
    public void m50774a(Canvas canvas, Matrix matrix, RectF rectF, int i11, float f11, float f12) {
        float f13;
        boolean z11 = f12 < 0.0f;
        Path path = this.f42643g;
        if (z11) {
            int[] iArr = f42635k;
            iArr[0] = 0;
            iArr[1] = this.f42642f;
            iArr[2] = this.f42641e;
            iArr[3] = this.f42640d;
            f13 = f11;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            f13 = f11;
            path.arcTo(rectF, f13, f12);
            path.close();
            float f14 = -i11;
            rectF.inset(f14, f14);
            int[] iArr2 = f42635k;
            iArr2[0] = 0;
            iArr2[1] = this.f42640d;
            iArr2[2] = this.f42641e;
            iArr2[3] = this.f42642f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f15 = 1.0f - (i11 / fWidth);
        float[] fArr = f42636l;
        fArr[1] = f15;
        fArr[2] = ((1.0f - f15) / 2.0f) + f15;
        this.f42638b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, f42635k, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z11) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f42644h);
        }
        canvas.drawArc(rectF, f13, f12, true, this.f42638b);
        canvas.restore();
    }

    /* renamed from: b */
    public void m50775b(Canvas canvas, Matrix matrix, RectF rectF, int i11) {
        rectF.bottom += i11;
        rectF.offset(0.0f, -i11);
        int[] iArr = f42633i;
        iArr[0] = this.f42642f;
        iArr[1] = this.f42641e;
        iArr[2] = this.f42640d;
        Paint paint = this.f42639c;
        float f11 = rectF.left;
        paint.setShader(new LinearGradient(f11, rectF.top, f11, rectF.bottom, iArr, f42634j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f42639c);
        canvas.restore();
    }

    /* renamed from: c */
    public Paint m50776c() {
        return this.f42637a;
    }

    /* renamed from: d */
    public void m50777d(int i11) {
        this.f42640d = AbstractC21373b.m68586k(i11, 68);
        this.f42641e = AbstractC21373b.m68586k(i11, 20);
        this.f42642f = AbstractC21373b.m68586k(i11, 0);
        this.f42637a.setColor(this.f42640d);
    }

    public C14405a(int i11) {
        this.f42643g = new Path();
        Paint paint = new Paint();
        this.f42644h = paint;
        this.f42637a = new Paint();
        m50777d(i11);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f42638b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f42639c = new Paint(paint2);
    }
}
