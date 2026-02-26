package androidx.emoji2.text.flatbuffer;

/* loaded from: classes.dex */
public abstract class Utf8 {

    /* renamed from: a */
    public static Utf8 f7020a;

    /* loaded from: classes3.dex */
    public static class UnpairedSurrogateException extends IllegalArgumentException {
        public UnpairedSurrogateException(int i11, int i12) {
            super("Unpaired surrogate at index " + i11 + " of " + i12);
        }
    }

    /* renamed from: a */
    public static Utf8 m9244a() {
        if (f7020a == null) {
            f7020a = new Utf8Safe();
        }
        return f7020a;
    }
}
