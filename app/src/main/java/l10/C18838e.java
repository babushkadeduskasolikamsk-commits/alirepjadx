package l10;

import android.graphics.Matrix;
import android.util.Property;
import android.widget.ImageView;

/* renamed from: l10.e */
/* loaded from: classes5.dex */
public class C18838e extends Property {

    /* renamed from: a */
    public final Matrix f54920a;

    public C18838e() {
        super(Matrix.class, "imageMatrixProperty");
        this.f54920a = new Matrix();
    }

    @Override // android.util.Property
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Matrix get(ImageView imageView) {
        this.f54920a.set(imageView.getImageMatrix());
        return this.f54920a;
    }

    @Override // android.util.Property
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void set(ImageView imageView, Matrix matrix) {
        imageView.setImageMatrix(matrix);
    }
}
