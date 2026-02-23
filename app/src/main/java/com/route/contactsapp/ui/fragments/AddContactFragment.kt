package com.route.contactsapp.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import androidx.activity.result.contract.ActivityResultContracts
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.route.contactsapp.ContactDM
import com.route.contactsapp.databinding.FragmentAddContactBinding

interface OnContactAddedListener {
    fun onContactAdded(contact: ContactDM)
}
class AddContactFragment : BottomSheetDialogFragment() {

    var listener: OnContactAddedListener? = null

    lateinit var binding: FragmentAddContactBinding
    private var selectedImageUri: String? = null
    private val pickImageLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->

            if (uri != null) {
                binding.contactImage.setImageURI(uri)
                selectedImageUri = uri.toString()
            }
        }
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentAddContactBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.usernameEdit.setOnEditorActionListener { _, actionId, _ ->

            if (actionId == EditorInfo.IME_ACTION_DONE) {

                val name = binding.usernameEdit.text.toString()
                if (name.isNotEmpty()) {
                    binding.usernameText.text = name
                }

                true
            }
            else
            {
                false
            }
        }
        binding.enterUserBtn.setOnClickListener {

            val name = binding.usernameEdit.text.toString()
            val email = binding.emailEdit.text.toString()
            val phone = binding.phoneEdit.text.toString()

            val contact = ContactDM(
                name,
                email,
                phone,
                selectedImageUri
            )

            listener?.onContactAdded(contact)

            dismiss()
        }

        binding.emailEdit.setOnEditorActionListener { _, actionId, _ ->

            if (actionId == EditorInfo.IME_ACTION_DONE) {

                val email = binding.emailEdit.text.toString()

                if (email.isNotEmpty()) {
                    binding.emailText.text = email
                }

                true
            }
            else
            {
                false
            }
        }

        binding.phoneEdit.setOnEditorActionListener { _, actionId, _ ->

            if (actionId == EditorInfo.IME_ACTION_DONE) {

                val phone = binding.phoneEdit.text.toString()

                if (phone.isNotEmpty()) {
                    binding.phoneText.text = phone
                }

                true
            }
            else
            {
                false
            }
        }
        binding.contactImage.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }
    }

}