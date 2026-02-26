package com.aliexpress.aer.reviews.fileUpload.mixer;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22109g2;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Keep
@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0001\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017¨\u0006\u001b"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/fileUpload/mixer/MixerFileUploadRequestBody;", "", "", "filename", "image", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lua0/q2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "write$Self$module_reviews_release", "(Lcom/aliexpress/aer/reviews/fileUpload/mixer/MixerFileUploadRequestBody;Lta0/d;Lsa0/f;)V", "write$Self", "Ljava/lang/String;", "getFilename", "()Ljava/lang/String;", "getImage", "Companion", "a", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final class MixerFileUploadRequestBody {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String filename;

    @NotNull
    private final String image;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/reviews/fileUpload/mixer/MixerFileUploadRequestBody$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/aliexpress/aer/reviews/fileUpload/mixer/MixerFileUploadRequestBody;", "serializer", "()Lqa0/b;", "module-reviews_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C7252a.f22711a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadRequestBody$a */
    public /* synthetic */ class C7252a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C7252a f22711a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C7252a c7252a = new C7252a();
            f22711a = c7252a;
            C22109g2 c22109g2 = new C22109g2("com.aliexpress.aer.reviews.fileUpload.mixer.MixerFileUploadRequestBody", c7252a, 2);
            c22109g2.m70506o("filename", false);
            c22109g2.m70506o("image", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MixerFileUploadRequestBody deserialize(InterfaceC21831e decoder) {
            String strMo60357D;
            String strMo60357D2;
            int i11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            AbstractC22159q2 abstractC22159q2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                i11 = 3;
            } else {
                strMo60357D = null;
                String strMo60357D3 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                        i12 |= 1;
                    } else {
                        if (iMo60093w != 1) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        strMo60357D3 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                        i12 |= 2;
                    }
                }
                strMo60357D2 = strMo60357D3;
                i11 = i12;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new MixerFileUploadRequestBody(i11, strMo60357D, strMo60357D2, abstractC22159q2);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, MixerFileUploadRequestBody value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            MixerFileUploadRequestBody.write$Self$module_reviews_release(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{c22180v2, c22180v2};
        }

        @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
        public final InterfaceC21492f getDescriptor() {
            return descriptor;
        }

        @Override // ua0.InterfaceC22137m0
        public InterfaceC20417b[] typeParametersSerializers() {
            return InterfaceC22137m0.a.m70582a(this);
        }
    }

    public /* synthetic */ MixerFileUploadRequestBody(int i11, String str, String str2, AbstractC22159q2 abstractC22159q2) {
        if (3 != (i11 & 3)) {
            AbstractC22084b2.m70440a(i11, 3, C7252a.f22711a.getDescriptor());
        }
        this.filename = str;
        this.image = str2;
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$module_reviews_release(MixerFileUploadRequestBody self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69759s(serialDesc, 0, self.filename);
        output.mo69759s(serialDesc, 1, self.image);
    }

    @NotNull
    public final String getFilename() {
        return this.filename;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    public MixerFileUploadRequestBody(@NotNull String filename, @NotNull String image) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(image, "image");
        this.filename = filename;
        this.image = image;
    }
}
