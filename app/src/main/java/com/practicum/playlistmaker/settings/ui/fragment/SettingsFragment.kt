package com.practicum.playlistmaker.settings.ui.fragment

import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import com.google.android.material.switchmaterial.SwitchMaterial
import com.practicum.playlistmaker.App
import com.practicum.playlistmaker.R
import com.practicum.playlistmaker.settings.ui.view_model.SettingsViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel

class SettingsFragment : Fragment(R.layout.fragment_settings) {

    private val viewModel by viewModel<SettingsViewModel>()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val themeSwitch = view.findViewById<SwitchMaterial>(R.id.theme_switch)
        val shareButton = view.findViewById<LinearLayout>(R.id.share_button)
        val supportButton = view.findViewById<LinearLayout>(R.id.support_button)
        val agreementButton = view.findViewById<LinearLayout>(R.id.agreement_button)

        viewModel.themeState.observe(viewLifecycleOwner) { themeSettings ->
            if (themeSwitch.isChecked != themeSettings.isDarkTheme) {
                themeSwitch.isChecked = themeSettings.isDarkTheme
            }
            (requireContext().applicationContext as App).switchTheme(themeSettings.isDarkTheme)
        }

        themeSwitch.setOnCheckedChangeListener { _, checked ->
            viewModel.onThemeSwitched(checked)
        }

        shareButton.setOnClickListener {
            viewModel.onShareAppClicked()
        }

        supportButton.setOnClickListener {
            viewModel.onOpenSupportClicked()
        }

        agreementButton.setOnClickListener {
            viewModel.onOpenTermsClicked()
        }
    }
}
