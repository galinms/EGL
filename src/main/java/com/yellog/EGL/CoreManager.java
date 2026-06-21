package com.yellog.EGL;

import com.yellog.EGL.keyBind.IKeyBind;
import com.yellog.EGL.keyBind.KeyBind;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public final class CoreManager implements Core, IKeyBind {

    private final List<Core> cores = new ArrayList<>();
    private int currentCoreId = 0;
    private int nextCoreId = -1;

    private Core currentCore = null;
    private boolean isCurrentCoreKeyBind = false;

    public CoreManager(Core core) {
        this.cores.add(core);
        load();
    }

    public CoreManager(Core... cores) {
        this.cores.addAll(Arrays.asList(cores));
        load();
    }

    public CoreManager(List<Core> cores) {
        this.cores.addAll(cores);
        load();
    }

    public Core getCore(int number) {
        isIn(number);
        return cores.get(number);
    }

    public Core getCurrentCore() {
        return currentCore;
    }

    private IKeyBind getKeyBindCore() {
        return (IKeyBind) currentCore;
    }

    public int getCurrentCoreId() {
        return currentCoreId;
    }

    public void setCurrentCore(int number) {
        isIn(number);
        this.nextCoreId = number;
    }

    private void updateCurrentCore() {
        currentCoreId = nextCoreId;
        currentCore = getCore(currentCoreId);

        isCurrentCoreKeyBind = currentCore instanceof IKeyBind;
    }

    public boolean isInSize(int number) {
        return number >= 0 && number <= cores.size();
    }

    private void isIn(int number) {
        if (!isInSize(number)) throw new IllegalArgumentException("num not in [0;" + cores.size() + "): " + number);
    }

    @Override
    public void load() {
        getCurrentCore().load();
    }

    @Override
    public void unload() {
        getCurrentCore().unload();
    }

    @Override
    public boolean update() {
        checkNextCore();
        return getCurrentCore().update();
    }

    @Override
    public void addKeyBind(KeyBind keyBind) {
        if (isCurrentCoreKeyBind) getKeyBindCore().addKeyBind(keyBind);
    }

    @Override
    public void removeKeyBind(KeyBind keyBind) {
        if (isCurrentCoreKeyBind) getKeyBindCore().removeKeyBind(keyBind);
    }

    @Override
    public void updateKeyBind(int key, boolean state, List<KeyboardInfo.Key> keys) {
        if (isCurrentCoreKeyBind) getKeyBindCore().updateKeyBind(key, state, keys);
    }

    public Map<KeyBind.Key, List<KeyBind>> getKeyBinds() {
        if (isCurrentCoreKeyBind) return getKeyBindCore().getKeyBinds();
        return Map.of();
    }

    private void checkNextCore() {
        if (nextCoreId != -1) {
            unload();
            updateCurrentCore();
            nextCoreId = -1;
            load();
        }
    }

    public static class NullCore extends AbstractCore {

        @Override
        public void load() {

        }

        @Override
        public void unload() {

        }

        @Override
        public boolean update() {
            return true;
        }
    }

}
