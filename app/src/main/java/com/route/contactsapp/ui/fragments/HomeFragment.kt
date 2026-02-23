package com.route.contactsapp.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.route.contactsapp.ContactAdapter
import com.route.contactsapp.ContactDM
import com.route.contactsapp.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    lateinit var binding: FragmentHomeBinding

    lateinit var adapter: ContactAdapter

    val contactList = mutableListOf<ContactDM>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding = FragmentHomeBinding.inflate(inflater, container, false)

        setupRecyclerView()

        initListeners()

        return binding.root
    }

    private fun setupRecyclerView() {

        adapter = ContactAdapter(contactList)

        binding.contactsRecyclerView.layoutManager =
            GridLayoutManager(requireContext(), 2)

        binding.contactsRecyclerView.adapter = adapter
    }

    private fun initListeners() {

        binding.addContactIcon.setOnClickListener {

            val addContactSheet = AddContactFragment()

            addContactSheet.listener = object : OnContactAddedListener {

                override fun onContactAdded(contact: ContactDM) {

                    contactList.add(contact)

                    adapter.notifyItemInserted(contactList.size - 1)

                    showRecyclerHideEmpty()

                }
            }

            addContactSheet.show(parentFragmentManager, "AddContactSheet")
        }
    }

    private fun showRecyclerHideEmpty() {

        binding.contactsRecyclerView.visibility = View.VISIBLE

        binding.emptyText.visibility = View.GONE

        binding.animation.visibility = View.GONE
    }
}