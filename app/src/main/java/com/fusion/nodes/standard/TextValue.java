package com.fusion.nodes.standard;

import com.fusion.nodes.standard.TextNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public interface TextValue {

    /* renamed from: a */
    public static final C8836a f27446a = C8836a.f27448a;

    public static final class Segments implements TextValue {

        /* renamed from: b */
        public final List f27447b;

        public Segments(List segments) {
            Intrinsics.checkNotNullParameter(segments, "segments");
            this.f27447b = segments;
        }

        /* renamed from: a */
        public final List m33274a() {
            return this.f27447b;
        }

        @Override // com.fusion.nodes.standard.TextValue
        public boolean isEmpty() {
            return this.f27447b.isEmpty();
        }

        public String toString() {
            return CollectionsKt.joinToString$default(this.f27447b, null, null, null, 0, null, new Function1<TextNode.C8835b, CharSequence>() { // from class: com.fusion.nodes.standard.TextValue$Segments$toString$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final CharSequence invoke(@NotNull TextNode.C8835b it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return it.m33272b();
                }
            }, 31, null);
        }
    }

    /* renamed from: com.fusion.nodes.standard.TextValue$a */
    public static final class C8836a {

        /* renamed from: a */
        public static final /* synthetic */ C8836a f27448a = new C8836a();

        /* renamed from: a */
        public final TextValue m33275a(Object obj) {
            if (!(obj instanceof List)) {
                if (obj != null) {
                    return new C8837b(obj.toString());
                }
                return null;
            }
            TextNode.C8835b.a aVar = TextNode.C8835b.f27443c;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                TextNode.C8835b c8835bM33273a = aVar.m33273a(it.next());
                if (c8835bM33273a != null) {
                    arrayList.add(c8835bM33273a);
                }
            }
            return new Segments(arrayList);
        }
    }

    /* renamed from: com.fusion.nodes.standard.TextValue$b */
    public static final class C8837b implements TextValue {

        /* renamed from: b */
        public final String f27449b;

        public C8837b(String line) {
            Intrinsics.checkNotNullParameter(line, "line");
            this.f27449b = line;
        }

        /* renamed from: a */
        public final String m33276a() {
            return this.f27449b;
        }

        @Override // com.fusion.nodes.standard.TextValue
        public boolean isEmpty() {
            return this.f27449b.length() == 0;
        }

        public String toString() {
            return this.f27449b;
        }
    }

    boolean isEmpty();
}
