package com.bignerdranch.android.politovmv_02_01

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment

class SecondFragment : Fragment() {

    private var shape = "Круг"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_second, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val spinner = view.findViewById<Spinner>(R.id.spinner)
        val image = view.findViewById<ImageView>(R.id.imageShape)
        val etValue = view.findViewById<EditText>(R.id.etValue)
        val btn = view.findViewById<Button>(R.id.btnCalc)

        val shapes = arrayOf("Круг", "Треугольник")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, shapes)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        image.setImageResource(R.drawable.image3)

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, v: View?, pos: Int, id: Long) {
                if (pos == 0) {
                    image.setImageResource(R.drawable.image2)
                    etValue.hint = "Введите периметр P"
                    shape = "Круг"
                } else {
                    image.setImageResource(R.drawable.image3)
                    etValue.hint = "Введите сторону a"
                    shape = "Треугольник"
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        btn.setOnClickListener {
            val text = etValue.text.toString()

            if (text == "") {
                Toast.makeText(requireContext(), "Введите значение!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            var value = 0.0
            try {
                value = text.toDouble()
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Введите корректное число!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val res = if (spinner.selectedItemPosition == 0) {
                value / (2 * 3.14159)
            } else {
                3 * value
            }

            val rounded = Math.round(res * 100.0) / 100.0

            (activity as? MainActivity)?.showFragment(
                FierdFragment.newInstance(shape, rounded.toString())
            )
        }
    }
}