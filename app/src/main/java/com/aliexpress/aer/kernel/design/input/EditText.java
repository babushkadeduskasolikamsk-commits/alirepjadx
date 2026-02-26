package com.aliexpress.aer.kernel.design.input;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.autofill.AutofillValue;
import androidx.appcompat.widget.AppCompatEditText;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ)\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012JE\u0010\u001a\u001a\u00020\u000b26\u0010\u0019\u001a2\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00100\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010!\u001a\u00020\u00102\u0018\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00100\u0013¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u00020\u00102\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&R,\u0010*\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00100\u00130'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R*\u0010-\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R(\u00105\u001a\b\u0012\u0004\u0012\u00020\u00100.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00066"}, m57991d2 = {"Lcom/aliexpress/aer/kernel/design/input/EditText;", "Landroidx/appcompat/widget/AppCompatEditText;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "focused", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "Lkotlin/Function2;", "Landroid/view/View;", "Lkotlin/ParameterName;", "name", "view", "hasFocus", "l", "f", "(Lkotlin/jvm/functions/Function2;)Z", "selStart", "selEnd", "onSelectionChanged", "(II)V", "onSelectionChangedListener", "setOnSelectionChangedListener", "(Lkotlin/jvm/functions/Function2;)V", "Landroid/view/autofill/AutofillValue;", "value", "autofill", "(Landroid/view/autofill/AutofillValue;)V", "Ljava/util/LinkedList;", "g", "Ljava/util/LinkedList;", "onFocusChangeListeners", "h", "Lkotlin/jvm/functions/Function2;", "onSelectionChangeListener", "Lkotlin/Function0;", "i", "Lkotlin/jvm/functions/Function0;", "getOnAutoFill", "()Lkotlin/jvm/functions/Function0;", "setOnAutoFill", "(Lkotlin/jvm/functions/Function0;)V", "onAutoFill", "core-design_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nEditText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditText.kt\ncom/aliexpress/aer/kernel/design/input/EditText\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,54:1\n1869#2,2:55\n*S KotlinDebug\n*F\n+ 1 EditText.kt\ncom/aliexpress/aer/kernel/design/input/EditText\n*L\n27#1:55,2\n*E\n"})
/* loaded from: classes4.dex */
public final class EditText extends AppCompatEditText {

    /* renamed from: g, reason: from kotlin metadata */
    public final LinkedList onFocusChangeListeners;

    /* renamed from: h, reason: from kotlin metadata */
    public Function2 onSelectionChangeListener;

    /* renamed from: i, reason: from kotlin metadata */
    public Function0 onAutoFill;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditText(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.onFocusChangeListeners = new LinkedList();
        this.onAutoFill = new Function0() { // from class: com.aliexpress.aer.kernel.design.input.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EditText.m22569g();
            }
        };
    }

    /* renamed from: g */
    public static final Unit m22569g() {
        return Unit.INSTANCE;
    }

    @Override // android.widget.TextView, android.view.View
    public void autofill(AutofillValue value) {
        super.autofill(value);
        this.onAutoFill.invoke();
    }

    /* renamed from: f */
    public final boolean m22570f(Function2 l11) {
        Intrinsics.checkNotNullParameter(l11, "l");
        return this.onFocusChangeListeners.add(l11);
    }

    @NotNull
    public final Function0<Unit> getOnAutoFill() {
        return this.onAutoFill;
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean focused, int direction, Rect previouslyFocusedRect) {
        super.onFocusChanged(focused, direction, previouslyFocusedRect);
        Iterator it = this.onFocusChangeListeners.iterator();
        while (it.hasNext()) {
            ((Function2) it.next()).invoke(this, Boolean.valueOf(focused));
        }
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int selStart, int selEnd) {
        Function2 function2 = this.onSelectionChangeListener;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(selStart), Integer.valueOf(selEnd));
        }
        super.onSelectionChanged(selStart, selEnd);
    }

    public final void setOnAutoFill(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onAutoFill = function0;
    }

    public final void setOnSelectionChangedListener(@NotNull Function2<? super Integer, ? super Integer, Unit> onSelectionChangedListener) {
        Intrinsics.checkNotNullParameter(onSelectionChangedListener, "onSelectionChangedListener");
        this.onSelectionChangeListener = onSelectionChangedListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditText(@NotNull Context context, @NotNull AttributeSet attrs, int i11) {
        super(context, attrs, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.onFocusChangeListeners = new LinkedList();
        this.onAutoFill = new Function0() { // from class: com.aliexpress.aer.kernel.design.input.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EditText.m22569g();
            }
        };
    }
}
