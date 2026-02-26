package p795yw;

import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: yw.a */
/* loaded from: classes.dex */
public abstract class AbstractC23264a extends Drawable {

    /* renamed from: c */
    public static final a f69272c = new a(null);

    /* renamed from: a */
    public final Drawable f69273a;

    /* renamed from: b */
    public final Drawable f69274b;

    /* renamed from: yw.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public AbstractC23264a(Drawable fromDrawable, Drawable toDrawable) {
        Intrinsics.checkNotNullParameter(fromDrawable, "fromDrawable");
        Intrinsics.checkNotNullParameter(toDrawable, "toDrawable");
        this.f69273a = fromDrawable;
        this.f69274b = toDrawable;
    }

    @NotNull
    public final Drawable getFromDrawable() {
        return this.f69273a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f69274b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f69274b.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f69274b.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f69274b.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @NotNull
    public final Drawable getToDrawable() {
        return this.f69274b;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f69273a.isStateful() || this.f69274b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f69273a.jumpToCurrentState();
        this.f69274b.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        this.f69273a.setBounds(bounds);
        this.f69274b.setBounds(bounds);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f69273a.setColorFilter(colorFilter);
        this.f69274b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] stateSet) {
        Intrinsics.checkNotNullParameter(stateSet, "stateSet");
        return this.f69273a.setState(stateSet) || this.f69274b.setState(stateSet);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
    }
}
