package com.campalans.a06
import android.content.Context
import android.content.res.ColorStateList
import android.text.Editable
import android.text.InputType
import android.text.TextWatcher
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatEditText
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat

//Heretem d'AppCompatEditText fent servir ':'
class NoZeroEndEditText : AppCompatEditText {

    // 2. Implementem els 3 constructors obligatoris perquè Android pugui dibuixar-lo des d'XML o codi
    constructor(context: Context) : super(context)
    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs)
    constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(context, attrs, defStyleAttr)

    init {
        // Fem que el teclat que s'obri sigui només numèric
        inputType = InputType.TYPE_CLASS_NUMBER

        // Afegim l'oient (listener) que escolta cada tecla que es prem
        addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
                // No cal fer res abans que canvii el text
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                // No cal fer res mentre el text canvia
            }

            override fun afterTextChanged(s: Editable?) {
                val text = s.toString()

                // Si el text no està buit i acaba en '0'
                if (text.isNotEmpty() && text.endsWith("0")) {
                    // Esborrem l'últim caràcter (el '0') per impedir que es quedi escrit
                    s?.delete(text.length - 1, text.length)


                    error = "No es permeten números acabats en 0"

                    // Pintem la línia inferior de vermell amb l'alternativa actualitzada
                    ViewCompat.setBackgroundTintList(
                        this@NoZeroEndEditText,
                        ColorStateList.valueOf(ContextCompat.getColor(context, android.R.color.holo_red_dark))
                    )
                } else if (text.isNotEmpty()) {
                    // Si és vàlid pintem la línia inferior de verd
                    ViewCompat.setBackgroundTintList(
                        this@NoZeroEndEditText,
                        ColorStateList.valueOf(ContextCompat.getColor(context, android.R.color.holo_green_dark))
                    )
                }
            }
        })
    }
}