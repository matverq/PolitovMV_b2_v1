package com.bignerdranch.android.politovmv_02_01

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment

class FierdFragment : Fragment() {

    companion object {
        private const val KEY_SHAPE = "SHAPE"
        private const val KEY_RESULT = "RESULT"

        fun newInstance(shape: String, result: String) = FierdFragment().apply {
            arguments = Bundle().apply {
                putString(KEY_SHAPE, shape)
                putString(KEY_RESULT, result)
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_fierd, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etName = view.findViewById<EditText>(R.id.etName)
        val etResult = view.findViewById<EditText>(R.id.etResult)
        val btn = view.findViewById<Button>(R.id.btnBack)

        val shape = arguments?.getString(KEY_SHAPE) ?: "Фигура"
        val result = arguments?.getString(KEY_RESULT) ?: "0.0"

        etName.setText(shape)
        etResult.setText(result)
        etName.isEnabled = false
        etResult.isEnabled = false

        btn.setOnClickListener {
            activity?.supportFragmentManager?.popBackStack()
        }
    }
}