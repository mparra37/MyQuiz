package com.example.mytests

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var tvQuestionNumber: TextView
    private lateinit var tvQuestion: TextView
    private lateinit var btnBack: Button
    private lateinit var btnNext: Button
    private lateinit var optionButtons: List<Button>

    private var currentIndex = 0
    private val selectedAnswers = mutableMapOf<Int, Int>() // pregunta -> opción elegida

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        tvQuestionNumber = findViewById(R.id.tvQuestionNumber)
        tvQuestion = findViewById(R.id.tvQuestion)
        btnBack = findViewById(R.id.btnBack)
        btnNext = findViewById(R.id.btnNext)

        val btnOption1 = findViewById<Button>(R.id.btnOption1)
        val btnOption2 = findViewById<Button>(R.id.btnOption2)
        val btnOption3 = findViewById<Button>(R.id.btnOption3)
        val btnOption4 = findViewById<Button>(R.id.btnOption4)

        optionButtons = listOf(btnOption1, btnOption2, btnOption3, btnOption4)

        // Click en opciones
        optionButtons.forEachIndexed { index, button ->
            button.setOnClickListener {
                selectedAnswers[currentIndex] = index
                checkAnswer(index)
                updateOptionButtonsVisualState()
            }
        }

        // Botón atrás
        btnBack.setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                showQuestion()
            }
        }

        // Botón siguiente
        btnNext.setOnClickListener {
            if (currentIndex < questions.lastIndex) {
                currentIndex++
                showQuestion()
            } else {
                showFinalScore()
            }
        }

        showQuestion()


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun showQuestion() {
        val q = questions[currentIndex]
        tvQuestionNumber.text = "Pregunta ${currentIndex + 1} de ${questions.size}"
        tvQuestion.text = q.text

        q.options.forEachIndexed { index, option ->
            optionButtons[index].text = option
            optionButtons[index].isEnabled = true
        }

        updateOptionButtonsVisualState()
        updateNavButtonsState()
    }

    private fun checkAnswer(selectedIndex: Int) {
        val correctIndex = questions[currentIndex].correctAnswerIndex
        if (selectedIndex == correctIndex) {
            Toast.makeText(this, "¡Correcto!", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Incorrecto", Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateOptionButtonsVisualState() {
        val selected = selectedAnswers[currentIndex]


        val alreadyAnswered = selected != null
        optionButtons.forEach { it.isEnabled = !alreadyAnswered }


    }

    private fun updateNavButtonsState() {
        btnBack.isEnabled = currentIndex > 0
        btnNext.text = if (currentIndex == questions.lastIndex) "Finalizar" else "Next"
    }

    private fun showFinalScore() {
        var score = 0
        questions.forEachIndexed { index, question ->
            if (selectedAnswers[index] == question.correctAnswerIndex) {
                score++
            }
        }

        Toast.makeText(
            this,
            "Resultado: $score / ${questions.size}",
            Toast.LENGTH_LONG
        ).show()
    }


}


data class Question(
    val text: String,
    val options: List<String>,
    val correctAnswerIndex: Int // 0=A, 1=B, 2=C, 3=D
)

/** Preguntas del quiz */
private val questions = listOf(
    Question(
        "1. Proceso de ejecución de un programa con la intención de encontrar errores",
        listOf(
            "a) Calidad de software",
            "b) Validación de software",
            "c) Pruebas de software",
            "d) Evaluación de software"
        ),
        2 // c
    ),
    Question(
        "2. NO es un principio de las Pruebas de Software",
        listOf(
            "a) Empieza a probar lo más pronto posible",
            "b) Prueba el software intentando que falle",
            "c) Asegúrate que el software esté 100% libre de errores",
            "d) Las pruebas son dependiente del contexto"
        ),
        2 // c
    ),
    Question(
        "3. Son ejecutadas por el cliente y se encarga de verificar si el sistema cumple con los requerimientos establecidos",
        listOf(
            "a) Pruebas de Sistema",
            "b) Pruebas de Aceptación",
            "c) Pruebas de Usabilidad",
            "d) Pruebas de Interfaz de Usuario"
        ),
        1 // b
    ),
    Question(
        "4. Son validaciones rápidas a los cambios efectuados por los desarrolladores al software",
        listOf(
            "a) Pruebas de Humo",
            "b) Pruebas de Sanidad",
            "c) Pruebas de Regresión",
            "d) Pruebas de Estrés"
        ),
        0 // a
    ),
    Question(
        "5. Verifica la funcionalidad del sistema bajo una carga alta de usuarios, generando transacciones de manera concurrente al sistema",
        listOf(
            "a) Pruebas de Estrés",
            "b) Pruebas de Carga",
            "c) Pruebas de Sistema",
            "d) Pruebas de Sanidad"
        ),
        1 // b
    ),
    Question(
        "6. Prueban qué tan fácil se puede adaptar un usuario nuevo a la aplicación. Se verifica la navegación del sistema con los usuarios",
        listOf(
            "a) Pruebas de Interfaz de Usuario",
            "b) Pruebas de Recuperación",
            "c) Pruebas de Aceptación",
            "d) Pruebas de Usabilidad"
        ),
        3 // d
    ),
    Question(
        "7. Se encargan de verificar los componentes individuales del sistema",
        listOf(
            "a) Pruebas Unitarias",
            "b) Pruebas de Integración",
            "c) Pruebas de Seguridad",
            "d) Pruebas de Instalación"
        ),
        0 // a
    ),
    Question(
        "8. Verifica los límites bajo cargas de usuarios y transacciones extremas",
        listOf(
            "a) Pruebas de Carga",
            "b) Pruebas de Estrés",
            "c) Pruebas de Rendimiento",
            "d) Pruebas de Aceptación"
        ),
        1 // b
    ),
    Question(
        "9. Se realizan para determinar si un software nuevo funciona lo suficientemente bien para pasar a pruebas de mayor alcance",
        listOf(
            "a) Pruebas de Sanidad",
            "b) Pruebas de Humo",
            "c) Pruebas de Seguridad",
            "d) Pruebas de Regresión"
        ),
        0// a
    ),
    Question(
        "10. Se encargan de validar qué tan bien se recupera el sistema de las posibles fallas externas que puedan ocurrir",
        listOf(
            "a) Pruebas de Integración",
            "b) Pruebas de Instalación",
            "c) Pruebas de Recuperación",
            "d) Pruebas de Seguridad"
        ),
        2 // c
    ),
    Question(
        "11. Prueba todos los módulos integrados para verificar que poseen la funcionalidad correcta al unirlos",
        listOf(
            "a) Pruebas de Integración",
            "b) Pruebas de Sistema",
            "c) Pruebas de Regresión",
            "d) Pruebas de Rendimiento"
        ),
        0 // a
    ),
    Question(
        "12. Verifican el comportamiento general del sistema. Se examina si la aplicación es estable, escalable, confiable, rápida, responsiva, entre otras",
        listOf(
            "a) Pruebas de Integración",
            "b) Pruebas de Rendimiento",
            "c) Pruebas de Sistema",
            "d) Pruebas de Recuperación"
        ),
        1 // b
    ),
    Question(
        "13. Prueba la instalación correcta del software en el ambiente del cliente o usuario final",
        listOf(
            "a) Pruebas de Seguridad",
            "b) Pruebas de Recuperación",
            "c) Pruebas de Sistema",
            "d) Pruebas de Instalación"
        ),
        3 // d
    ),
    Question(
        "14. Prueba el sistema como un todo, incluyendo todas sus funcionalidades, con todos los cambios efectuados",
        listOf(
            "a) Pruebas de Sistema",
            "b) Pruebas de Integración",
            "c) Pruebas de Regresión",
            "d) Pruebas de Recuperación"
        ),
        2 // c
    ),
    Question(
        "15. Se encargan de validar la interfaz de usuario con el cliente final",
        listOf(
            "a) Pruebas de Interfaz de Usuario",
            "b) Pruebas de Usabilidad",
            "c) Pruebas de Aceptación",
            "d) Pruebas de Sanidad"
        ),
        0 // a
    ),
    Question(
        "16. Verifica que la aplicación se encuentre protegida de amenazas internas y externas",
        listOf(
            "a) Pruebas de Seguridad",
            "b) Pruebas de Rendimiento",
            "c) Pruebas de Recuperación",
            "d) Pruebas de Estrés"
        ),
        0 // a
    )
)