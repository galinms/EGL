package com.yellog.EGL.menus.animation;

import com.yellog.EGL.menus.IAnimated;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AnimationManager extends Animation {

    private final List<Animation> animations = new ArrayList<>();

    private int nextAnimation = -1;

    private Animation currentAnimation = null;

    public AnimationManager() {}

    public AnimationManager(Animation animation) {
        this.animations.add(animation);
        currentAnimation = animation;
    }

    public AnimationManager(Animation... animations) {
        this.animations.addAll(Arrays.asList(animations));
        if (!this.animations.isEmpty()) currentAnimation = this.animations.get(0);
    }

    public AnimationManager(List<Animation> animations) {
        this.animations.addAll(animations);
        if (!this.animations.isEmpty()) currentAnimation = this.animations.get(0);
    }

    public void addAnimation(Animation animation) {
        this.animations.add(animation);
    }

    public void removeAnimation(Animation animation) {
        this.animations.remove(animation);
    }

    public void setCurrentAnimation(int animationID) {
        nextAnimation = animationID;
    }

    private void updateNextAnimation(IAnimated animated) {
        if (currentAnimation != null) currentAnimation.finalApply(animated);
        currentAnimation = new Animation(animations.get(nextAnimation));
    }

    private void checkNextAnimation(IAnimated animated) {
        if (nextAnimation != -1) {
            updateNextAnimation(animated);
            nextAnimation = -1;
        }
    }

    @Override
    public void apply(IAnimated animated) {
        checkNextAnimation(animated);
        if (currentAnimation == null) return;
        if (currentAnimation.isReady()) currentAnimation.apply(animated);
    }

    @Override
    public void finalApply(IAnimated animated) {
        if (currentAnimation == null) return;
        currentAnimation.finalApply(animated);
    }

    @Override
    public boolean isReady() {
        if (currentAnimation == null) return false;
        return currentAnimation.isReady();
    }
}
