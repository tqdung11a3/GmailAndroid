package com.example.gmailui

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

// Model 1 email trong inbox
data class EmailItem(
    val sender: String,
    val avatarChar: Char,
    val subject: String,
    val snippet: String,
    val time: String,
    val starred: Boolean = false
)

class MainActivity : AppCompatActivity() {

    private lateinit var lvEmails: ListView
    private lateinit var adapter: EmailAdapter
    private val emails = mutableListOf<EmailItem>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Toolbar "Inbox"
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Inbox"

        lvEmails = findViewById(R.id.lvEmails)

        initSampleData()

        adapter = EmailAdapter(this, emails)
        lvEmails.adapter = adapter
    }

    private fun initSampleData() {
        emails.clear()

        emails.add(
            EmailItem(
                sender = "Edurila.com",
                avatarChar = 'E',
                subject = "19$ Only (First 10 spots)",
                snippet = "Are you looking to learn Web Designing...",
                time = "12:34 PM",
                starred = true
            )
        )
        emails.add(
            EmailItem(
                sender = "Chris Abad",
                avatarChar = 'C',
                subject = "Help make Campaign Monitor better",
                snippet = "Let us know your thoughts! No images...",
                time = "11:22 AM"
            )
        )
        emails.add(
            EmailItem(
                sender = "Tuto.com",
                avatarChar = 'T',
                subject = "8h de formation gratuite",
                snippet = "Photoshop, SEO, Blender, CSS, WordPress...",
                time = "11:04 AM"
            )
        )
        emails.add(
            EmailItem(
                sender = "support",
                avatarChar = 'S',
                subject = "Suivi de vos services",
                snippet = "Société Ovh : suivi de vos services...",
                time = "10:26 AM"
            )
        )
        emails.add(
            EmailItem(
                sender = "Matt from Ionic",
                avatarChar = 'M',
                subject = "The New Ionic Creator Is Here!",
                snippet = "Announcing the all-new Creator, build apps...",
                time = "09:50 AM",
                starred = true
            )
        )
    }
}

/**
 * Adapter cho ListView hiển thị danh sách email
 * (viết tách hẳn ra thành 1 class top-level để tránh lỗi 'Class is prohibited here')
 */
class EmailAdapter(
    private val context: Context,
    private val emails: List<EmailItem>
) : BaseAdapter() {

    override fun getCount(): Int = emails.size

    override fun getItem(position: Int): Any = emails[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_email, parent, false)

        val tvAvatar = view.findViewById<TextView>(R.id.tvAvatar)
        val tvSender = view.findViewById<TextView>(R.id.tvSender)
        val tvSubject = view.findViewById<TextView>(R.id.tvSubject)
        val tvSnippet = view.findViewById<TextView>(R.id.tvSnippet)
        val tvTime = view.findViewById<TextView>(R.id.tvTime)
        val imgStar = view.findViewById<ImageView>(R.id.imgStar)

        val item = emails[position]

        tvAvatar.text = item.avatarChar.toString()
        tvSender.text = item.sender
        tvSubject.text = item.subject
        tvSnippet.text = item.snippet
        tvTime.text = item.time
        imgStar.alpha = if (item.starred) 1f else 0.3f

        return view
    }
}
