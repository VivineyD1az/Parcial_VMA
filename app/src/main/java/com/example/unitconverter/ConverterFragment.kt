package com.example.unitconverter

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.unitconverter.databinding.FragmentConverterBinding

class ConverterFragment : Fragment() {

    private var _binding: FragmentConverterBinding? = null
    private val binding get() = _binding!!

    private lateinit var converterType: ConverterType
    private lateinit var units: List<UnitItem>

    companion object {
        private const val ARG_TYPE = "converter_type"

        fun newInstance(type: ConverterType): ConverterFragment {
            val fragment = ConverterFragment()
            val args = Bundle()
            args.putString(ARG_TYPE, type.name)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val typeName = arguments?.getString(ARG_TYPE) ?: ConverterType.LENGTH.name
        converterType = ConverterType.valueOf(typeName)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentConverterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupTabContent()
        setupSpinners()
        setupButtons()
    }

    private fun setupTabContent() {
        when (converterType) {
            ConverterType.LENGTH -> {
                units = ConversionData.lengthUnits
                binding.tvTabIcon.text = "📏"
                binding.tvTabTitle.text = "Longitud"
                binding.tvTabDescription.text = "Convierte entre unidades de longitud"
                binding.tvQuickRef.text = ConversionData.lengthQuickRef
            }
            ConverterType.MASS -> {
                units = ConversionData.massUnits
                binding.tvTabIcon.text = "⚖️"
                binding.tvTabTitle.text = "Masa"
                binding.tvTabDescription.text = "Convierte entre unidades de masa"
                binding.tvQuickRef.text = ConversionData.massQuickRef
            }
            ConverterType.WEIGHT -> {
                units = ConversionData.weightUnits
                binding.tvTabIcon.text = "🏋️"
                binding.tvTabTitle.text = "Fuerza"
                binding.tvTabDescription.text = "Convierte entre unidades de fuerza"
                binding.tvQuickRef.text = ConversionData.weightQuickRef
            }
        }
    }

    private fun setupSpinners() {
        val unitNames = units.map { "${it.name} (${it.symbol})" }
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            unitNames
        )

        binding.spinnerFrom.setAdapter(adapter)
        binding.spinnerTo.setAdapter(adapter)

        // Set defaults
        binding.spinnerFrom.setText(unitNames[0], false)
        binding.spinnerTo.setText(unitNames[1], false)
    }

    private fun setupButtons() {
        binding.btnConvert.setOnClickListener {
            performConversion()
        }

        binding.btnSwap.setOnClickListener {
            val fromText = binding.spinnerFrom.text.toString()
            val toText = binding.spinnerTo.text.toString()
            binding.spinnerFrom.setText(toText, false)
            binding.spinnerTo.setText(fromText, false)

            // If there's already a result, re-convert
            if (binding.etInput.text?.isNotEmpty() == true) {
                performConversion()
            }
        }
    }

    private fun performConversion() {
        val inputText = binding.etInput.text.toString().trim()

        if (inputText.isEmpty()) {
            binding.tilInput.error = "Ingresa un valor"
            return
        }

        binding.tilInput.error = null

        val inputValue = inputText.toDoubleOrNull()
        if (inputValue == null) {
            binding.tilInput.error = "Ingresa un número válido"
            return
        }

        val fromIndex = getSelectedIndex(binding.spinnerFrom.text.toString())
        val toIndex = getSelectedIndex(binding.spinnerTo.text.toString())

        if (fromIndex == -1 || toIndex == -1) {
            Toast.makeText(context, "Selecciona las unidades", Toast.LENGTH_SHORT).show()
            return
        }

        val fromUnit = units[fromIndex]
        val toUnit = units[toIndex]

        val result = ConversionData.convert(inputValue, fromUnit, toUnit)
        val formattedInput = ConversionData.formatResult(inputValue)
        val formattedResult = ConversionData.formatResult(result)

        // Show result card
        binding.cardResult.visibility = View.VISIBLE
        binding.tvResultValue.text = formattedResult
        binding.tvResultUnit.text = "${toUnit.name} (${toUnit.symbol})"
        binding.tvResultFormula.text = "$formattedInput ${fromUnit.symbol} = $formattedResult ${toUnit.symbol}"
    }

    private fun getSelectedIndex(text: String): Int {
        val unitNames = units.map { "${it.name} (${it.symbol})" }
        return unitNames.indexOf(text)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
