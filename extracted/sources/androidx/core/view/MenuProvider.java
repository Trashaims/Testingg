package androidx.core.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
/* loaded from: classes.jar:androidx/core/view/MenuProvider.class */
public interface MenuProvider {

    /* loaded from: classes.jar:androidx/core/view/MenuProvider$_CC.class */
    public final /* synthetic */ class _CC {
        public static void $default$onMenuClosed(MenuProvider menuProvider, Menu menu) {
        }

        public static void $default$onPrepareMenu(MenuProvider menuProvider, Menu menu) {
        }
    }

    void onCreateMenu(Menu menu, MenuInflater menuInflater);

    void onMenuClosed(Menu menu);

    boolean onMenuItemSelected(MenuItem menuItem);

    void onPrepareMenu(Menu menu);
}
