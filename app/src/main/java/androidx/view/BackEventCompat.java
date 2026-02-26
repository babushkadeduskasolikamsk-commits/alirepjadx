package androidx.view;

import android.window.BackEvent;
import androidx.annotation.RestrictTo;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class BackEventCompat {

    /* renamed from: e */
    public static final C0404a f1115e = new C0404a(null);

    /* renamed from: a */
    public final float f1116a;

    /* renamed from: b */
    public final float f1117b;

    /* renamed from: c */
    public final float f1118c;

    /* renamed from: d */
    public final int f1119d;

    @Target({ElementType.TYPE_USE})
    @Metadata(m57990d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, m57991d2 = {"Landroidx/activity/BackEventCompat$SwipeEdge;", "", "activity_release"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
    @kotlin.annotation.Target(allowedTargets = {AnnotationTarget.TYPE})
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    @RestrictTo
    public @interface SwipeEdge {
    }

    /* renamed from: androidx.activity.BackEventCompat$a */
    public static final class C0404a {
        public /* synthetic */ C0404a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0404a() {
        }
    }

    public BackEventCompat(float f11, float f12, float f13, int i11) {
        this.f1116a = f11;
        this.f1117b = f12;
        this.f1118c = f13;
        this.f1119d = i11;
    }

    /* renamed from: a */
    public final float m1120a() {
        return this.f1118c;
    }

    /* renamed from: b */
    public final int m1121b() {
        return this.f1119d;
    }

    /* renamed from: c */
    public final float m1122c() {
        return this.f1117b;
    }

    public String toString() {
        return "BackEventCompat{touchX=" + this.f1116a + ", touchY=" + this.f1117b + ", progress=" + this.f1118c + ", swipeEdge=" + this.f1119d + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BackEventCompat(BackEvent backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        C0432b c0432b = C0432b.f1194a;
        this(c0432b.m1199c(backEvent), c0432b.m1200d(backEvent), c0432b.m1197a(backEvent), c0432b.m1198b(backEvent));
    }
}
