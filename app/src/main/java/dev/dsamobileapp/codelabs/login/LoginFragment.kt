package dev.dsamobileapp.codelabs.login

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import dev.dsamobileapp.codelabs.R
import dev.dsamobileapp.codelabs.databinding.FragmentLoginBinding
import dev.dsamobileapp.codelabs.utils.applySafeContentInsets

class LoginFragment : Fragment(R.layout.fragment_login) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val binding = FragmentLoginBinding.bind(view)
        binding.apply {
            applySafeContentInsets(
                guideLineTop = glTop,
                guideLineBottom = glBottom,
                includeIme = true
            )
        }
    }
}