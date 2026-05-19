package com.yellog.EGL;

import com.yellog.EGL.keyBind.KeyBind;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public final class CoreManager implements Core {

    private final List<Core> cores = new ArrayList<>();
    private int currentCore = 0;
    private int nextCore = -1;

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
        return cores.get(currentCore);
    }

    public void setCurrentCore(int number) {
        isIn(number);
        this.nextCore = number;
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
        getCurrentCore().addKeyBind(keyBind);
    }

    @Override
    public void removeKeyBind(KeyBind keyBind) {
        getCurrentCore().removeKeyBind(keyBind);
    }

    @Override
    public void updateKeyBind(int key, boolean state, List<KeyboardInfo.Key> keys) {
        getCurrentCore().updateKeyBind(key, state, keys);
    }

    public Map<KeyBind.Key, List<KeyBind>> getKeyBinds() {
        return getCurrentCore().getKeyBinds();
    }

    private void checkNextCore() {
        if (nextCore != -1) {
            unload();
            currentCore = nextCore;
            nextCore = -1;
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
