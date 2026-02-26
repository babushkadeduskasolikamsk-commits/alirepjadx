package com.aliexpress.aer.core.utils.summer;

import android.os.Bundle;
import android.util.Log;
import ck.AbstractC3706a;
import com.aliexpress.aer.core.localization.LocaleActivity;
import com.p125uc.webview.export.media.MessageID;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import summer.C21609c;
import summer.InterfaceC21610d;

@Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0015¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0015¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\u0006H\u0015¢\u0006\u0004\b\r\u0010\u0003R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, m57991d2 = {"Lcom/aliexpress/aer/core/utils/summer/BaseSummerActivity;", "Lcom/aliexpress/aer/core/localization/LocaleActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onStart", MessageID.onStop, "outState", "onSaveInstanceState", "onDestroy", "", "F", "Z", "isViewCreating", "G", "isViewCreated", "Lck/a;", "o2", "()Lck/a;", "viewModel", "H", "a", "core-utils_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public abstract class BaseSummerActivity extends LocaleActivity {

    /* renamed from: H, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: F, reason: from kotlin metadata */
    public boolean isViewCreating;

    /* renamed from: G, reason: from kotlin metadata */
    public boolean isViewCreated;

    /* renamed from: com.aliexpress.aer.core.utils.summer.BaseSummerActivity$a, reason: from kotlin metadata */
    public static final class Companion implements InterfaceC21610d {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public C21609c m21579a(Function1 function1) {
            return InterfaceC21610d.a.m69333a(this, function1);
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.core.utils.summer.BaseSummerActivity$b */
    public static final class C5301b implements Function0 {

        /* renamed from: a */
        public static final C5301b f18358a = new C5301b();

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    public BaseSummerActivity() {
        super(0, 1, null);
    }

    /* renamed from: p2 */
    public static final Object m21577p2(BaseSummerActivity baseSummerActivity) {
        return baseSummerActivity;
    }

    /* renamed from: o2 */
    public abstract AbstractC3706a mo21578o2();

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.isViewCreating = true;
    }

    @Override // com.aliexpress.aer.core.localization.LocaleActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        AbstractC3706a abstractC3706aMo21578o2;
        super.onDestroy();
        if (!this.isViewCreating && (abstractC3706aMo21578o2 = mo21578o2()) != null) {
            abstractC3706aMo21578o2.mo69304g(C5301b.f18358a);
        }
        this.isViewCreating = false;
        this.isViewCreated = false;
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        AbstractC3706a abstractC3706aMo21578o2 = mo21578o2();
        if (abstractC3706aMo21578o2 != null) {
            abstractC3706aMo21578o2.mo69311v();
        }
    }

    @Override // com.aliexpress.aer.core.localization.LocaleActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        AbstractC3706a abstractC3706aMo21578o2;
        super.onStart();
        try {
            if (this.isViewCreating) {
                AbstractC3706a abstractC3706aMo21578o22 = mo21578o2();
                if (abstractC3706aMo21578o22 != null) {
                    abstractC3706aMo21578o22.m69328Z(new Function0() { // from class: com.aliexpress.aer.core.utils.summer.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BaseSummerActivity.m21577p2(this.f18364a);
                        }
                    });
                }
                AbstractC3706a abstractC3706aMo21578o23 = mo21578o2();
                if (abstractC3706aMo21578o23 != null) {
                    abstractC3706aMo21578o23.mo19573w();
                }
                this.isViewCreating = false;
                this.isViewCreated = true;
            }
            if (!this.isViewCreated || (abstractC3706aMo21578o2 = mo21578o2()) == null) {
                return;
            }
            abstractC3706aMo21578o2.mo69297H();
        } catch (Throwable th2) {
            Log.e("Summer", "Cannot initialize viewmodel", th2);
            throw th2;
        }
    }

    @Override // com.aliexpress.aer.core.localization.LocaleActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        AbstractC3706a abstractC3706aMo21578o2 = mo21578o2();
        if (abstractC3706aMo21578o2 != null) {
            abstractC3706aMo21578o2.mo69311v();
        }
    }
}
