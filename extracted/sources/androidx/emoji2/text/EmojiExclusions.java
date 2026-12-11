package androidx.emoji2.text;

import android.os.Build;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
/* loaded from: classes.jar:androidx/emoji2/text/EmojiExclusions.class */
class EmojiExclusions {

    /* loaded from: classes.jar:androidx/emoji2/text/EmojiExclusions$EmojiExclusions_Api34.class */
    private static class EmojiExclusions_Api34 {
        private EmojiExclusions_Api34() {
        }

        static Set<int[]> getExclusions() {
            return EmojiExclusions_Reflections.getExclusions();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.jar:androidx/emoji2/text/EmojiExclusions$EmojiExclusions_Reflections.class */
    public static class EmojiExclusions_Reflections {
        private EmojiExclusions_Reflections() {
        }

        static Set<int[]> getExclusions() {
            Set<int[]> set;
            try {
                Object invoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
                if (invoke == null) {
                    return Collections.emptySet();
                }
                Set<int[]> set2 = (Set) invoke;
                Iterator<int[]> it = set2.iterator();
                while (true) {
                    set = set2;
                    if (!it.hasNext()) {
                        break;
                    } else if (!(it.next() instanceof int[])) {
                        set = Collections.emptySet();
                        break;
                    }
                }
                return set;
            } catch (Throwable th) {
                return Collections.emptySet();
            }
        }
    }

    private EmojiExclusions() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Set<int[]> getEmojiExclusions() {
        return Build.VERSION.SDK_INT >= 34 ? EmojiExclusions_Api34.getExclusions() : EmojiExclusions_Reflections.getExclusions();
    }
}
