package com.campalans.a06


import android.content.Context
import android.content.res.ColorStateList
import android.text.Editable
import android.text.TextWatcher
import android.util.AttributeSet
import android.view.View
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import java.util.regex.Pattern

// Heretem de LinearLayout (mateix contenidor arrel que dni_validator.xml) i implementem TextWatcher
class DniValidatorView(context: Context, attrs: AttributeSet) : LinearLayout(context, attrs), TextWatcher {

    private var successColor: Int
    private var errorColor: Int

    private val etDni: EditText
    private val tvDniError: TextView

    init {
        // 1. Inflem (carreguem) el disseny XML dins d'aquest component
        inflate(context, R.layout.dni_validator, this)

        // 2. Recuperem les referències als elements visuals del layout
        etDni = findViewById(R.id.etDni)
        tvDniError = findViewById(R.id.tvDniError)

        // 3. Llegim els atributs personalitzats definits a attrs.xml
        val attributes = context.obtainStyledAttributes(attrs, R.styleable.DniValidator)

        val customErrorText = attributes.getString(R.styleable.DniValidator_dniTextError)
        if (!customErrorText.isNullOrEmpty()) {
            tvDniError.text = customErrorText
        }

        val customHint = attributes.getString(R.styleable.DniValidator_dniHint)
        if (!customHint.isNullOrEmpty()) {
            etDni.hint = customHint
        }

        errorColor = attributes.getColor(
            R.styleable.DniValidator_dniErrorColor,
            ContextCompat.getColor(context, android.R.color.holo_red_dark)
        )
        successColor = attributes.getColor(
            R.styleable.DniValidator_dniSuccessColor,
            ContextCompat.getColor(context, android.R.color.holo_green_dark)
        )

        // Alliberem la memòria dels atributs (sempre obligatori)
        attributes.recycle()

        etDni.addTextChangedListener(this)
    }

    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
        // No cal acció prèvia al canvi
    }

    override fun afterTextChanged(s: Editable?) {
        // No cal modificar el text després del canvi
    }

    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
        val input = s.toString()

        val pattern = Pattern.compile("^[0-9]{8}[A-Za-z]$")
        val isValid = pattern.matcher(input).matches()

        if (input.isEmpty()) {
            // Si està buit amaguem l'error perquè no molesti abans d'escriure
            tvDniError.visibility = View.INVISIBLE
        } else if (isValid) {
            // Format vàlid: amaguem l'avís i marquem la línia inferior amb el color d'èxit
            tvDniError.visibility = View.INVISIBLE
            ViewCompat.setBackgroundTintList(etDni, ColorStateList.valueOf(successColor))
        } else {
            // Format no vàlid: mostrem l'avís i marquem la línia inferior amb el color d'error
            tvDniError.visibility = View.VISIBLE
            ViewCompat.setBackgroundTintList(etDni, ColorStateList.valueOf(errorColor))
        }
    }
}