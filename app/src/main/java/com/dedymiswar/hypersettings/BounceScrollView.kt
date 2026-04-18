package com.dedymiswar.hypersettings

import android.animation.ObjectAnimator
import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import android.view.animation.OvershootInterpolator
import android.widget.ScrollView
import kotlin.math.abs
import kotlin.math.pow
import kotlin.math.sign

class BounceScrollView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : ScrollView(context, attrs, defStyleAttr) {

    private var innerView: View? = null
    private var startY = 0f
    private var isOverScrolling = false

    override fun onFinishInflate() {
        super.onFinishInflate()
        if (childCount > 0) innerView = getChildAt(0)
        overScrollMode = OVER_SCROLL_NEVER
    }

    override fun onTouchEvent(ev: MotionEvent): Boolean {
        if (innerView == null) return super.onTouchEvent(ev)

        when (ev.action) {
            MotionEvent.ACTION_DOWN -> {
                startY = ev.y
            }
            MotionEvent.ACTION_MOVE -> {
                val nowY = ev.y
                val rawDeltaY = nowY - startY

                if (isNeedMove(rawDeltaY) || isOverScrolling) {
                    if (!isOverScrolling) {
                        isOverScrolling = true
                        startY = nowY
                    }

                    val pullDistance = nowY - startY

                    // Kalkulasi Elastisitas Eksponensial:
                    // Memberikan efek "karet" yang semakin berat saat ditarik jauh
                    val resistance = 0.65f
                    val limitedPull = sign(pullDistance) * abs(pullDistance).pow(0.85f) * resistance

                    innerView!!.translationY = limitedPull
                    return true
                }
            }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                if (isOverScrolling) {
                    bounceBack()
                    isOverScrolling = false
                }
            }
        }
        return super.onTouchEvent(ev)
    }

    private fun bounceBack() {
        // Menggunakan OvershootInterpolator agar ada efek pegas (spring) saat kembali
        val anim = ObjectAnimator.ofFloat(innerView, "translationY", innerView!!.translationY, 0f)
        anim.duration = 400
        anim.interpolator = OvershootInterpolator(0.7f)
        anim.start()
    }

    private fun isNeedMove(deltaY: Float): Boolean {
        val offset = innerView!!.measuredHeight - height
        val scrollY = scrollY
        // Mentok atas ditarik ke bawah, atau mentok bawah ditarik ke atas
        return (scrollY <= 0 && deltaY > 0) || (scrollY >= offset && deltaY < 0)
    }
}