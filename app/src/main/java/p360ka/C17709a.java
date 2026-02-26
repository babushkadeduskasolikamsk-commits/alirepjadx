package p360ka;

import android.graphics.Point;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.SeekBar;
import com.alibaba.felin.core.seekbar.FelinProgressHintDelegate;

/* renamed from: ka.a */
/* loaded from: classes4.dex */
public class C17709a extends FelinProgressHintDelegate {
    public C17709a(SeekBar seekBar, AttributeSet attributeSet, int i11) {
        super(seekBar, attributeSet, i11);
    }

    @Override // com.alibaba.felin.core.seekbar.FelinProgressHintDelegate
    /* renamed from: g */
    public Point mo18295g() {
        return new Point(m57667s(this.f15053a.getMax() / 2), m57668t());
    }

    @Override // com.alibaba.felin.core.seekbar.FelinProgressHintDelegate
    /* renamed from: h */
    public Point mo18296h() {
        return new Point(m57667s(this.f15053a.getProgress()), m57668t());
    }

    @Override // com.alibaba.felin.core.seekbar.FelinProgressHintDelegate
    /* renamed from: j */
    public PointF mo18298j(MotionEvent motionEvent) {
        return new PointF(motionEvent.getRawX() - this.f15053a.getX(), this.f15053a.getY());
    }

    /* renamed from: s */
    public final int m57667s(int i11) {
        return (m18297i(i11) - (this.f15055c.getMeasuredWidth() / 2)) + (this.f15053a.getHeight() / 2) + 15;
    }

    /* renamed from: t */
    public final int m57668t() {
        return -(this.f15053a.getHeight() + this.f15055c.getMeasuredHeight() + this.f15058f);
    }
}
