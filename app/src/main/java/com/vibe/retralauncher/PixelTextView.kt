package com.vibe.retralauncher

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View

class PixelTextView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = Color.WHITE
    }

    var text: String = ""
        private set

    var scale: Int = 2
        private set

    var spacing: Int = 1
        private set

    var pixelColor: Int
        get() = paint.color
        private set(value) {
            paint.color = value
            invalidate()
        }

    fun setPixelColor(value: Int) {
        pixelColor = value
    }

    init {
        isClickable = false
    }

    fun setText(value: String) {
        text = value.uppercase()
        invalidate()
        requestLayout()
    }

    fun setScale(value: Int) {
        scale = value.coerceAtLeast(1)
        invalidate()
        requestLayout()
    }

    fun setSpacing(value: Int) {
        spacing = value.coerceAtLeast(0)
        invalidate()
        requestLayout()
    }

    private fun textWidth(): Int {
        if (text.isEmpty()) return 0
        val step = (PixelFont.GLYPH_WIDTH + spacing) * scale
        return text.length * step - spacing * scale
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val w = textWidth() + paddingLeft + paddingRight
        val h = PixelFont.GLYPH_HEIGHT * scale + paddingTop + paddingBottom
        setMeasuredDimension(
            resolveSize(w, widthMeasureSpec),
            resolveSize(h, heightMeasureSpec)
        )
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        var x = paddingLeft.toFloat()
        val y = paddingTop.toFloat()
        val step = (PixelFont.GLYPH_WIDTH + spacing) * scale
        for (ch in text) {
            val glyph = PixelFont.glyph(ch)
            for (row in 0 until PixelFont.GLYPH_HEIGHT) {
                val line = glyph[row]
                for (col in 0 until PixelFont.GLYPH_WIDTH) {
                    if (line[col] == '#') {
                        canvas.drawRect(
                            x + col * scale,
                            y + row * scale,
                            x + (col + 1) * scale,
                            y + (row + 1) * scale,
                            paint
                        )
                    }
                }
            }
            x += step
        }
    }
}
