package p521qj;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.Shape;
import kotlin.jvm.internal.Intrinsics;
import p365kj.AbstractC17780d;

/* renamed from: qj.a */
/* loaded from: classes4.dex */
public final class C20488a extends ShapeDrawable {

    /* renamed from: a */
    public final a f60242a;

    /* renamed from: qj.a$a */
    public static final class a extends Shape {

        /* renamed from: a */
        public final RectF f60243a = new RectF();

        /* renamed from: b */
        public Path f60244b;

        /* renamed from: c */
        public float f60245c;

        /* renamed from: d */
        public float f60246d;

        /* renamed from: e */
        public float f60247e;

        /* renamed from: f */
        public float f60248f;

        /* renamed from: a */
        public final Path m65490a() {
            float[] fArr = new float[8];
            for (int i11 = 0; i11 < 8; i11++) {
                fArr[i11] = this.f60245c;
            }
            Path path = new Path();
            path.setFillType(Path.FillType.EVEN_ODD);
            path.addRoundRect(this.f60243a, fArr, Path.Direction.CW);
            float f11 = 0.0f;
            while (true) {
                float f12 = this.f60243a.bottom;
                float f13 = this.f60246d;
                if (f11 > f12 + f13) {
                    return path;
                }
                path.addCircle(this.f60247e, f11, f13, Path.Direction.CW);
                float f14 = this.f60246d;
                f11 += this.f60248f + f14 + f14;
            }
        }

        /* renamed from: c */
        public final void m65491c(float f11) {
            this.f60247e = f11;
        }

        /* renamed from: d */
        public final void m65492d(float f11) {
            this.f60246d = f11;
        }

        @Override // android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            Intrinsics.checkNotNullParameter(paint, "paint");
            Path pathM65490a = this.f60244b;
            if (pathM65490a == null) {
                pathM65490a = m65490a();
                this.f60244b = pathM65490a;
            }
            canvas.drawPath(pathM65490a, paint);
        }

        /* renamed from: e */
        public final void m65493e(float f11) {
            this.f60248f = f11;
        }

        /* renamed from: f */
        public final void m65494f(float f11) {
            this.f60245c = f11;
        }

        @Override // android.graphics.drawable.shapes.Shape
        public void onResize(float f11, float f12) {
            this.f60243a.set(0.0f, 0.0f, f11, f12);
        }
    }

    public C20488a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        a aVar = new a();
        this.f60242a = aVar;
        aVar.m65494f(context.getResources().getDimension(AbstractC17780d.f52808i));
        aVar.m65492d(context.getResources().getDimension(AbstractC17780d.f52809j));
        aVar.m65491c(context.getResources().getDimension(AbstractC17780d.f52808i));
        aVar.m65493e(context.getResources().getDimension(AbstractC17780d.f52809j));
        setShape(aVar);
    }

    public final int getColor() {
        return getPaint().getColor();
    }

    public final void setColor(int i11) {
        getPaint().setColor(i11);
        invalidateSelf();
    }
}
