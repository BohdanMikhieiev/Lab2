package com.example.lab2

import android.os.Bundle
import android.text.InputType
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .add(R.id.fragment_container, InputFragment(), "INPUT_FRAGMENT")
                .commit()
        }
    }

    fun onPasswordSubmit(password: String) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, ResultFragment.newInstance(password))
            .addToBackStack(null)
            .commit()
    }

    fun onCancel() {
        supportFragmentManager.popBackStack()
        val f = supportFragmentManager.findFragmentByTag("INPUT_FRAGMENT") as? InputFragment
        f?.clearInput()
    }
}

class InputFragment : Fragment() {

    private lateinit var etPassword: EditText
    private lateinit var rgMode: RadioGroup

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.fragment_input, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        etPassword = view.findViewById(R.id.etPassword)
        rgMode = view.findViewById(R.id.rgMode)

        rgMode.setOnCheckedChangeListener { _, checkedId ->
            if (checkedId == R.id.rbShow) {
                etPassword.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            } else {
                etPassword.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            }
            etPassword.setSelection(etPassword.text.length)
        }

        view.findViewById<Button>(R.id.btnOk).setOnClickListener {
            (activity as? MainActivity)?.onPasswordSubmit(etPassword.text.toString())
        }
    }

    fun clearInput() {
        etPassword.text.clear()
        rgMode.check(R.id.rbHide)
    }
}

class ResultFragment : Fragment() {

    companion object {
        fun newInstance(password: String) = ResultFragment().apply {
            arguments = Bundle().apply { putString("password", password) }
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.fragment_result, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<TextView>(R.id.tvResult).text =
            "Введений пароль: ${arguments?.getString("password") ?: ""}"

        view.findViewById<Button>(R.id.btnCancel).setOnClickListener {
            (activity as? MainActivity)?.onCancel()
        }
    }
}