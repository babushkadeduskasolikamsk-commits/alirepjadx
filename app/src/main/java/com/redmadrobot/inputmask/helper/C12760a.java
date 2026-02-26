package com.redmadrobot.inputmask.helper;

import com.redmadrobot.inputmask.model.CaretString;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.redmadrobot.inputmask.helper.a */
/* loaded from: classes5.dex */
public class C12760a {

    /* renamed from: a */
    public final CaretString f38490a;

    /* renamed from: b */
    public int f38491b;

    public C12760a(CaretString caretString, int i11) {
        Intrinsics.checkNotNullParameter(caretString, "caretString");
        this.f38490a = caretString;
        this.f38491b = i11;
    }

    /* renamed from: a */
    public boolean m46548a() {
        return this.f38491b < this.f38490a.getCaretPosition();
    }

    /* renamed from: b */
    public final CaretString m46549b() {
        return this.f38490a;
    }

    /* renamed from: c */
    public final int m46550c() {
        return this.f38491b;
    }

    /* renamed from: d */
    public boolean mo46551d() {
        CaretString.CaretGravity caretGravity = this.f38490a.getCaretGravity();
        if (caretGravity instanceof CaretString.CaretGravity.BACKWARD) {
            return this.f38491b < this.f38490a.getCaretPosition();
        }
        if (caretGravity instanceof CaretString.CaretGravity.FORWARD) {
            return this.f38491b <= this.f38490a.getCaretPosition() || (this.f38491b == 0 && this.f38490a.getCaretPosition() == 0);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: e */
    public Character m46552e() {
        if (this.f38491b >= this.f38490a.getString().length()) {
            return null;
        }
        String string = this.f38490a.getString();
        if (string == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        char[] charArray = string.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "(this as java.lang.String).toCharArray()");
        int i11 = this.f38491b;
        char c11 = charArray[i11];
        this.f38491b = i11 + 1;
        return Character.valueOf(c11);
    }

    public /* synthetic */ C12760a(CaretString caretString, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(caretString, (i12 & 2) != 0 ? 0 : i11);
    }
}
