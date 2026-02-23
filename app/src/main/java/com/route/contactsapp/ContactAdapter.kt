package com.route.contactsapp

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class ContactAdapter(
    private val contactList: MutableList<ContactDM>
) : RecyclerView.Adapter<ContactAdapter.ContactViewHolder>() {

    inner class ContactViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val name = itemView.findViewById<TextView>(R.id.nameTag)
        val email = itemView.findViewById<TextView>(R.id.emailText)
        val phone = itemView.findViewById<TextView>(R.id.phoneText)
        val image = itemView.findViewById<ImageView>(R.id.headerImage)
        val deleteBtn = itemView.findViewById<MaterialButton>(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_contact, parent, false)

        return ContactViewHolder(view)
    }

    override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {

        val contact = contactList[position]

        holder.name.text = contact.name
        holder.email.text = contact.email
        holder.phone.text = contact.phone
        if (contact.imageUri != null) {
            holder.image.setImageURI(Uri.parse(contact.imageUri))
        }

        holder.deleteBtn.setOnClickListener {

            contactList.removeAt(position)
            notifyItemRemoved(position)

        }
    }

    override fun getItemCount(): Int = contactList.size
}