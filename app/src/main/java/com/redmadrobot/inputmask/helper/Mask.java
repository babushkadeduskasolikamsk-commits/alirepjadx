package com.redmadrobot.inputmask.helper;

import com.adjust.sdk.Constants;
import com.redmadrobot.inputmask.helper.Compiler;
import com.redmadrobot.inputmask.model.CaretString;
import com.redmadrobot.inputmask.model.Next;
import com.redmadrobot.inputmask.model.State;
import com.redmadrobot.inputmask.model.state.EOLState;
import com.redmadrobot.inputmask.model.state.FixedState;
import com.redmadrobot.inputmask.model.state.FreeState;
import com.redmadrobot.inputmask.model.state.OptionalValueState;
import com.redmadrobot.inputmask.model.state.ValueState;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes5.dex */
public class Mask {

    /* renamed from: c */
    public static final C12758a f38482c = new C12758a(null);

    /* renamed from: d */
    public static final Map f38483d = new HashMap();

    /* renamed from: a */
    public final List f38484a;

    /* renamed from: b */
    public final State f38485b;

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, m57991d2 = {"Lcom/redmadrobot/inputmask/helper/Mask$AutocompletionStack;", "Ljava/util/Stack;", "Lcom/redmadrobot/inputmask/model/Next;", "()V", Constants.PUSH, "item", "input-mask-android_release"}, m57992k = 1, m57993mv = {1, 5, 1}, m57995xi = 48)
    public static final class AutocompletionStack extends Stack<Next> {
        public /* bridge */ boolean contains(Next next) {
            return super.contains((Object) next);
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ int indexOf(Next next) {
            return super.indexOf((Object) next);
        }

        public /* bridge */ int lastIndexOf(Next next) {
            return super.lastIndexOf((Object) next);
        }

        @Override // java.util.Vector, java.util.AbstractList, java.util.List
        public final /* bridge */ Next remove(int i11) {
            return removeAt(i11);
        }

        public /* bridge */ Next removeAt(int i11) {
            return (Next) super.remove(i11);
        }

        @Override // java.util.Vector, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.Vector, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof Next) {
                return contains((Next) obj);
            }
            return false;
        }

        @Override // java.util.Vector, java.util.AbstractList, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj == null ? true : obj instanceof Next) {
                return indexOf((Next) obj);
            }
            return -1;
        }

        @Override // java.util.Vector, java.util.AbstractList, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj == null ? true : obj instanceof Next) {
                return lastIndexOf((Next) obj);
            }
            return -1;
        }

        @Override // java.util.Stack
        @Nullable
        public Next push(@Nullable Next item) {
            if (item != null) {
                return (Next) super.push((AutocompletionStack) item);
            }
            removeAllElements();
            return null;
        }

        public /* bridge */ boolean remove(Next next) {
            return super.remove((Object) next);
        }

        @Override // java.util.Vector, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean remove(Object obj) {
            if (obj == null ? true : obj instanceof Next) {
                return remove((Next) obj);
            }
            return false;
        }
    }

    /* renamed from: com.redmadrobot.inputmask.helper.Mask$a */
    public static final class C12758a {
        public /* synthetic */ C12758a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Mask m46541a(String format, List customNotations) {
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(customNotations, "customNotations");
            Mask mask = (Mask) Mask.f38483d.get(format);
            if (mask != null) {
                return mask;
            }
            Mask mask2 = new Mask(format, customNotations);
            Mask.f38483d.put(format, mask2);
            return mask2;
        }

        /* renamed from: b */
        public final boolean m46542b(String format, List customNotations) {
            Intrinsics.checkNotNullParameter(format, "format");
            Intrinsics.checkNotNullParameter(customNotations, "customNotations");
            try {
                new Mask(format, customNotations);
                return true;
            } catch (Compiler.FormatError unused) {
                return false;
            }
        }

        public C12758a() {
        }
    }

    /* renamed from: com.redmadrobot.inputmask.helper.Mask$b */
    public static final class C12759b {

        /* renamed from: a */
        public final CaretString f38486a;

        /* renamed from: b */
        public final String f38487b;

        /* renamed from: c */
        public final int f38488c;

        /* renamed from: d */
        public final boolean f38489d;

        public C12759b(CaretString formattedText, String extractedValue, int i11, boolean z11) {
            Intrinsics.checkNotNullParameter(formattedText, "formattedText");
            Intrinsics.checkNotNullParameter(extractedValue, "extractedValue");
            this.f38486a = formattedText;
            this.f38487b = extractedValue;
            this.f38488c = i11;
            this.f38489d = z11;
        }

        /* renamed from: a */
        public final int m46543a() {
            return this.f38488c;
        }

        /* renamed from: b */
        public final boolean m46544b() {
            return this.f38489d;
        }

        /* renamed from: c */
        public final String m46545c() {
            return this.f38487b;
        }

        /* renamed from: d */
        public final CaretString m46546d() {
            return this.f38486a;
        }

        /* renamed from: e */
        public final C12759b m46547e() {
            CaretString caretStringReversed = this.f38486a.reversed();
            String str = this.f38487b;
            if (str != null) {
                return new C12759b(caretStringReversed, StringsKt.reversed((CharSequence) str).toString(), this.f38488c, this.f38489d);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C12759b)) {
                return false;
            }
            C12759b c12759b = (C12759b) obj;
            return Intrinsics.areEqual(this.f38486a, c12759b.f38486a) && Intrinsics.areEqual(this.f38487b, c12759b.f38487b) && this.f38488c == c12759b.f38488c && this.f38489d == c12759b.f38489d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int iHashCode = ((((this.f38486a.hashCode() * 31) + this.f38487b.hashCode()) * 31) + this.f38488c) * 31;
            boolean z11 = this.f38489d;
            int i11 = z11;
            if (z11 != 0) {
                i11 = 1;
            }
            return iHashCode + i11;
        }

        public String toString() {
            return "Result(formattedText=" + this.f38486a + ", extractedValue=" + this.f38487b + ", affinity=" + this.f38488c + ", complete=" + this.f38489d + ')';
        }
    }

    public Mask(String format, List customNotations) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(customNotations, "customNotations");
        this.f38484a = customNotations;
        this.f38485b = new Compiler(customNotations).m46530a(format);
    }

    /* renamed from: b */
    public C12759b mo46536b(CaretString text) {
        Next nextAutocomplete;
        Intrinsics.checkNotNullParameter(text, "text");
        C12760a c12760aMo46537c = mo46537c(text);
        int caretPosition = text.getCaretPosition();
        State state = this.f38485b;
        AutocompletionStack autocompletionStack = new AutocompletionStack();
        boolean zMo46551d = c12760aMo46537c.mo46551d();
        boolean zM46548a = c12760aMo46537c.m46548a();
        Character chM46552e = c12760aMo46537c.m46552e();
        int i11 = 0;
        String strDropLast = "";
        String strDropLast2 = strDropLast;
        while (chM46552e != null) {
            Next nextAccept = state.accept(chM46552e.charValue());
            if (nextAccept != null) {
                if (zM46548a) {
                    autocompletionStack.push(state.autocomplete());
                }
                state = nextAccept.getState();
                Object insert = nextAccept.getInsert();
                if (insert == null) {
                    insert = "";
                }
                strDropLast = Intrinsics.stringPlus(strDropLast, insert);
                Object value = nextAccept.getValue();
                if (value == null) {
                    value = "";
                }
                strDropLast2 = Intrinsics.stringPlus(strDropLast2, value);
                if (nextAccept.getPass()) {
                    zMo46551d = c12760aMo46537c.mo46551d();
                    zM46548a = c12760aMo46537c.m46548a();
                    chM46552e = c12760aMo46537c.m46552e();
                    i11++;
                } else if (zMo46551d && nextAccept.getInsert() != null) {
                    caretPosition++;
                }
            } else {
                if (zM46548a) {
                    caretPosition--;
                }
                zMo46551d = c12760aMo46537c.mo46551d();
                zM46548a = c12760aMo46537c.m46548a();
                chM46552e = c12760aMo46537c.m46552e();
            }
            i11--;
        }
        while (text.getCaretGravity().getAutocomplete() && zMo46551d && (nextAutocomplete = state.autocomplete()) != null) {
            state = nextAutocomplete.getState();
            Object insert2 = nextAutocomplete.getInsert();
            if (insert2 == null) {
                insert2 = "";
            }
            strDropLast = Intrinsics.stringPlus(strDropLast, insert2);
            Object value2 = nextAutocomplete.getValue();
            if (value2 == null) {
                value2 = "";
            }
            strDropLast2 = Intrinsics.stringPlus(strDropLast2, value2);
            if (nextAutocomplete.getInsert() != null) {
                caretPosition++;
            }
        }
        while (text.getCaretGravity().getAutoskip() && !autocompletionStack.empty()) {
            Next nextPop = autocompletionStack.pop();
            Intrinsics.checkNotNullExpressionValue(nextPop, "autocompletionStack.pop()");
            Next next = nextPop;
            if (strDropLast.length() == caretPosition) {
                if (next.getInsert() != null) {
                    Character insert3 = next.getInsert();
                    char cLast = StringsKt.last(strDropLast);
                    if (insert3 != null && insert3.charValue() == cLast) {
                        caretPosition--;
                        strDropLast = StringsKt.dropLast(strDropLast, 1);
                    }
                }
                if (next.getValue() != null) {
                    Character value3 = next.getValue();
                    char cLast2 = StringsKt.last(strDropLast2);
                    if (value3 != null && value3.charValue() == cLast2) {
                        strDropLast2 = StringsKt.dropLast(strDropLast2, 1);
                    }
                }
            } else if (next.getInsert() != null) {
                caretPosition--;
            }
        }
        return new C12759b(new CaretString(strDropLast, caretPosition, text.getCaretGravity()), strDropLast2, i11, m46538d(state));
    }

    /* renamed from: c */
    public C12760a mo46537c(CaretString text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new C12760a(text, 0, 2, null);
    }

    /* renamed from: d */
    public final boolean m46538d(State state) {
        if (state instanceof EOLState) {
            return true;
        }
        if (state instanceof ValueState) {
            return ((ValueState) state).isElliptical();
        }
        if (state instanceof FixedState) {
            return false;
        }
        return m46538d(state.nextState());
    }

    /* renamed from: e */
    public final int m46539e() {
        int i11 = 0;
        for (State child = this.f38485b; child != null && !(child instanceof EOLState); child = child.getChild()) {
            if ((child instanceof FixedState) || (child instanceof FreeState) || (child instanceof ValueState) || (child instanceof OptionalValueState)) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: f */
    public final int m46540f() {
        int i11 = 0;
        for (State child = this.f38485b; child != null && !(child instanceof EOLState); child = child.getChild()) {
            if ((child instanceof FixedState) || (child instanceof ValueState) || (child instanceof OptionalValueState)) {
                i11++;
            }
        }
        return i11;
    }
}
