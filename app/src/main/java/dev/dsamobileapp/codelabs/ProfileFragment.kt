package dev.dsamobileapp.codelabs

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import dev.dsamobileapp.codelabs.databinding.FragmentProfileBinding
import dev.dsamobileapp.codelabs.utils.applySafeContentInsets

class ProfileFragment : Fragment(R.layout.fragment_profile) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val binding = FragmentProfileBinding.bind(view)
        binding.apply {
            applySafeContentInsets(
                guideLineTop = glTop,
                guideLineBottom = glBottom,
                includeIme = false
            )
        }
    }
}