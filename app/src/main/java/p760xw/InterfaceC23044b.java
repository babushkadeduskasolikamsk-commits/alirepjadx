package p760xw;

import android.content.res.ColorStateList;
import android.widget.ImageView;
import com.fusion.nodes.standard.ImageNode;
import kotlin.jvm.internal.Intrinsics;
import p279hw.InterfaceC15213c;
import p760xw.InterfaceC23045c;

/* renamed from: xw.b */
/* loaded from: classes.dex */
public interface InterfaceC23044b {

    /* renamed from: a */
    public static final a f68408a = a.f68409b;

    /* renamed from: xw.b$a */
    public static final class a implements InterfaceC23044b {

        /* renamed from: b */
        public static final /* synthetic */ a f68409b = new a();

        /* renamed from: c */
        public static InterfaceC23044b f68410c = C23043a.f68405b;

        @Override // p760xw.InterfaceC23044b
        /* renamed from: a */
        public boolean mo72965a(ImageView imageView) {
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            return f68410c.mo72965a(imageView);
        }

        @Override // p760xw.InterfaceC23044b
        /* renamed from: b */
        public boolean mo72966b(String str, ImageView into, ColorStateList colorStateList, ImageNode.AbstractC8825b abstractC8825b, ColorStateList colorStateList2, ImageNode.AbstractC8825b abstractC8825b2, ColorStateList colorStateList3, ImageNode.AbstractC8824a animation, InterfaceC23045c imageWidth, InterfaceC23045c imageHeight, InterfaceC15213c interfaceC15213c, String moleculeName) {
            Intrinsics.checkNotNullParameter(into, "into");
            Intrinsics.checkNotNullParameter(animation, "animation");
            Intrinsics.checkNotNullParameter(imageWidth, "imageWidth");
            Intrinsics.checkNotNullParameter(imageHeight, "imageHeight");
            Intrinsics.checkNotNullParameter(moleculeName, "moleculeName");
            return f68410c.mo72966b(str, into, colorStateList, abstractC8825b, colorStateList2, abstractC8825b2, colorStateList3, animation, imageWidth, imageHeight, interfaceC15213c, moleculeName);
        }

        /* renamed from: c */
        public boolean m72975c(String str, ImageView imageView, Long l11, ImageNode.AbstractC8825b abstractC8825b, Long l12, ImageNode.AbstractC8825b abstractC8825b2, Long l13, ImageNode.AbstractC8824a abstractC8824a, InterfaceC23045c interfaceC23045c, InterfaceC23045c interfaceC23045c2, InterfaceC15213c interfaceC15213c, String str2) {
            return b.m72976a(this, str, imageView, l11, abstractC8825b, l12, abstractC8825b2, l13, abstractC8824a, interfaceC23045c, interfaceC23045c2, interfaceC15213c, str2);
        }
    }

    /* renamed from: xw.b$b */
    public static final class b {
        /* renamed from: a */
        public static boolean m72976a(InterfaceC23044b interfaceC23044b, String str, ImageView into, Long l11, ImageNode.AbstractC8825b abstractC8825b, Long l12, ImageNode.AbstractC8825b abstractC8825b2, Long l13, ImageNode.AbstractC8824a animation, InterfaceC23045c imageWidth, InterfaceC23045c imageHeight, InterfaceC15213c interfaceC15213c, String moleculeName) {
            Intrinsics.checkNotNullParameter(into, "into");
            Intrinsics.checkNotNullParameter(animation, "animation");
            Intrinsics.checkNotNullParameter(imageWidth, "imageWidth");
            Intrinsics.checkNotNullParameter(imageHeight, "imageHeight");
            Intrinsics.checkNotNullParameter(moleculeName, "moleculeName");
            return interfaceC23044b.mo72966b(str, into, l11 != null ? ColorStateList.valueOf((int) l11.longValue()) : null, abstractC8825b, l12 != null ? ColorStateList.valueOf((int) l12.longValue()) : null, abstractC8825b2, l13 != null ? ColorStateList.valueOf((int) l13.longValue()) : null, animation, imageWidth, imageHeight, interfaceC15213c, moleculeName);
        }

        /* renamed from: b */
        public static /* synthetic */ boolean m72977b(InterfaceC23044b interfaceC23044b, String str, ImageView imageView, ColorStateList colorStateList, ImageNode.AbstractC8825b abstractC8825b, ColorStateList colorStateList2, ImageNode.AbstractC8825b abstractC8825b2, ColorStateList colorStateList3, ImageNode.AbstractC8824a abstractC8824a, InterfaceC23045c interfaceC23045c, InterfaceC23045c interfaceC23045c2, InterfaceC15213c interfaceC15213c, String str2, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadFrom");
            }
            if ((i11 & 4) != 0) {
                colorStateList = null;
            }
            if ((i11 & 8) != 0) {
                abstractC8825b = null;
            }
            if ((i11 & 16) != 0) {
                colorStateList2 = null;
            }
            if ((i11 & 32) != 0) {
                abstractC8825b2 = null;
            }
            if ((i11 & 64) != 0) {
                colorStateList3 = null;
            }
            if ((i11 & 128) != 0) {
                abstractC8824a = ImageNode.AbstractC8824a.c.f27384b;
            }
            if ((i11 & 256) != 0) {
                interfaceC23045c = InterfaceC23045c.a.f68411a;
            }
            if ((i11 & 512) != 0) {
                interfaceC23045c2 = InterfaceC23045c.a.f68411a;
            }
            return interfaceC23044b.mo72966b(str, imageView, colorStateList, abstractC8825b, colorStateList2, abstractC8825b2, colorStateList3, abstractC8824a, interfaceC23045c, interfaceC23045c2, interfaceC15213c, str2);
        }
    }

    /* renamed from: a */
    boolean mo72965a(ImageView imageView);

    /* renamed from: b */
    boolean mo72966b(String str, ImageView imageView, ColorStateList colorStateList, ImageNode.AbstractC8825b abstractC8825b, ColorStateList colorStateList2, ImageNode.AbstractC8825b abstractC8825b2, ColorStateList colorStateList3, ImageNode.AbstractC8824a abstractC8824a, InterfaceC23045c interfaceC23045c, InterfaceC23045c interfaceC23045c2, InterfaceC15213c interfaceC15213c, String str2);
}
