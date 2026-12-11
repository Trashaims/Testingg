package androidx.core.widget;

import android.widget.ListView;
@Deprecated
/* loaded from: classes.jar:androidx/core/widget/ListViewCompat.class */
public final class ListViewCompat {
    private ListViewCompat() {
    }

    @Deprecated
    public static boolean canScrollList(ListView listView, int i) {
        return listView.canScrollList(i);
    }

    @Deprecated
    public static void scrollListBy(ListView listView, int i) {
        listView.scrollListBy(i);
    }
}
