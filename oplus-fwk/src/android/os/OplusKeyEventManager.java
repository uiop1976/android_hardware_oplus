package android.os;
import android.util.ArrayMap;
import android.content.Context;

import android.view.KeyEvent;

public class OplusKeyEventManager {

    public interface OnKeyEventObserver {
        void onKeyEvent(KeyEvent event); 
    }

    private static volatile OplusKeyEventManager sInstance;

    public static OplusKeyEventManager getInstance() {
        if (sInstance == null) {
            synchronized (OplusKeyEventManager.class) {
                if (sInstance == null) {
                    sInstance = new OplusKeyEventManager();
                }
            }
        }
        return sInstance;
    }

    public boolean registerKeyEventInterceptor(Context context, String tag,
            OnKeyEventObserver observer, ArrayMap<Integer, Integer> configs) {
        return false;
    }

    public boolean unregisterKeyEventInterceptor(Context context, String tag,
            OnKeyEventObserver observer) {
        return false;
    }

    public boolean registerKeyEventObserver(Context context,
            OnKeyEventObserver observer, int listenFlag) {
        return false;
    }

    public boolean unregisterKeyEventObserver(Context context,
            OnKeyEventObserver observer) {
        return false;
    }
}
