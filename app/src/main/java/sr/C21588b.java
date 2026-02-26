package sr;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.view.ViewGroup;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;

/* renamed from: sr.b */
/* loaded from: classes4.dex */
public class C21588b extends RemoteImageView {

    /* renamed from: L */
    public int f63948L;

    /* renamed from: M */
    public int f63949M;

    /* renamed from: N */
    public int f63950N;

    /* renamed from: O */
    public int f63951O;

    public C21588b(Context context) {
        super(context);
        this.f63948L = 0;
        this.f63949M = 0;
        this.f63950N = 0;
        this.f63951O = 0;
        m17341p(true);
        m17343r(false);
    }

    public int getFixHeight() {
        return this.f63948L;
    }

    public int getFixWidth() {
        return this.f63949M;
    }

    public void setFixHeight(int i11) {
        this.f63948L = i11;
    }

    public void setFixWidth(int i11) {
        this.f63949M = i11;
    }

    @Override // com.alibaba.aliexpress.painter.widget.RemoteImageView, androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        int i11;
        super.setImageDrawable(drawable);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null || drawable == null) {
            return;
        }
        if (this.f63948L == 0 && this.f63949M == 0) {
            return;
        }
        if (!(drawable instanceof NinePatchDrawable)) {
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (intrinsicHeight > 0 && intrinsicWidth > 0) {
                int i12 = this.f63948L;
                if (i12 <= 0) {
                    int i13 = this.f63949M;
                    if (i13 > 0 && intrinsicWidth != 0) {
                        this.f63950N = i13;
                        this.f63951O = (intrinsicHeight * i13) / intrinsicWidth;
                    }
                } else if (intrinsicHeight != 0) {
                    this.f63950N = (intrinsicWidth * i12) / intrinsicHeight;
                    this.f63951O = i12;
                }
            }
        }
        int i14 = this.f63950N;
        if (i14 == 0 || (i11 = this.f63951O) == 0) {
            return;
        }
        if (layoutParams.width == i14 && layoutParams.height == i11) {
            return;
        }
        layoutParams.width = i14;
        layoutParams.height = i11;
        setLayoutParams(layoutParams);
    }
}
