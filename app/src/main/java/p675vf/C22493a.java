package p675vf;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p364kf.C17759a;

/* renamed from: vf.a */
/* loaded from: classes.dex */
public final class C22493a implements InterfaceC22495c {

    /* renamed from: c */
    public static final a f66818c = new a(null);

    /* renamed from: a */
    public final Resources f66819a;

    /* renamed from: b */
    public final InterfaceC22495c f66820b;

    /* renamed from: vf.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final InterfaceC22495c m71788a(Resources resources, C22496d c22496d) {
            boolean zM57812H0 = C17759a.m57812H0();
            if (zM57812H0) {
                return new C22493a(resources, c22496d, null);
            }
            if (zM57812H0) {
                throw new NoWhenBranchMatchedException();
            }
            return c22496d;
        }

        /* renamed from: b */
        public final InterfaceC22495c m71789b(Context context, AttributeSet attributeSet, int[] attrs) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(attrs, "attrs");
            Resources resources = context.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, attrs);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            return m71788a(resources, new C22496d(typedArrayObtainStyledAttributes));
        }

        /* renamed from: c */
        public final InterfaceC22495c m71790c(Context context, AttributeSet attributeSet, int[] attrs, int i11, int i12) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(attrs, "attrs");
            Resources resources = context.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, attrs, i11, i12);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            return m71788a(resources, new C22496d(typedArrayObtainStyledAttributes));
        }

        public a() {
        }
    }

    public /* synthetic */ C22493a(Resources resources, InterfaceC22495c interfaceC22495c, DefaultConstructorMarker defaultConstructorMarker) {
        this(resources, interfaceC22495c);
    }

    @Override // p675vf.InterfaceC22495c
    /* renamed from: H0 */
    public int mo71782H0() {
        return this.f66820b.mo71782H0();
    }

    @Override // p675vf.InterfaceC22495c
    /* renamed from: P1 */
    public int mo71783P1(int i11) {
        return this.f66820b.mo71783P1(i11);
    }

    @Override // p675vf.InterfaceC22495c
    /* renamed from: Q */
    public Drawable mo71784Q(int i11) {
        return this.f66820b.mo71784Q(i11);
    }

    /* renamed from: a */
    public Resources m71785a() {
        return this.f66819a;
    }

    @Override // p675vf.InterfaceC22495c, java.lang.AutoCloseable
    public void close() {
        this.f66820b.close();
    }

    @Override // p675vf.InterfaceC22495c
    public String getString(int i11) {
        int iMo71787m1 = mo71787m1(i11, 0);
        return iMo71787m1 == 0 ? this.f66820b.getString(i11) : m71785a().getString(iMo71787m1);
    }

    @Override // p675vf.InterfaceC22495c
    /* renamed from: l */
    public void mo71786l() {
        this.f66820b.mo71786l();
    }

    @Override // p675vf.InterfaceC22495c
    /* renamed from: m1 */
    public int mo71787m1(int i11, int i12) {
        return this.f66820b.mo71787m1(i11, i12);
    }

    public C22493a(Resources resources, InterfaceC22495c interfaceC22495c) {
        this.f66819a = resources;
        this.f66820b = interfaceC22495c;
    }
}
