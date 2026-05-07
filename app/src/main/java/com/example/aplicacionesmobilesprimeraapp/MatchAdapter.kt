package com.example.aplicacionesmobilesprimeraapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MatchAdapter(private val items: List<Any>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        const val TYPE_HEADER = 0
        const val TYPE_MATCH = 1

        fun buildItems(groupedMatches: Map<String, List<Match>>): List<Any> {
            val items = mutableListOf<Any>()
            groupedMatches.toSortedMap().forEach { (date, matches) ->
                items.add(date)   // header de fecha
                items.addAll(matches)  // partidos de ese día
            }
            return items
        }
    }

    override fun getItemViewType(position: Int): Int {
        return if (items[position] is String) TYPE_HEADER else TYPE_MATCH
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return if (viewType == TYPE_HEADER) {
            val view = inflater.inflate(R.layout.item_date_header, parent, false)
            DateHeaderViewHolder(view)
        } else {
            val view = inflater.inflate(R.layout.item_match, parent, false)
            MatchViewHolder(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder) {
            is DateHeaderViewHolder -> holder.bind(items[position] as String)
            is MatchViewHolder -> holder.bind(items[position] as Match)
        }
    }

    override fun getItemCount(): Int = items.size
}

class DateHeaderViewHolder(view: View) : RecyclerView.ViewHolder(view) {
    private val tvDate: TextView = view.findViewById(R.id.tvDate)

    fun bind(date: String) {
        val months = listOf("ENE","FEB","MAR","ABR","MAY","JUN",
            "JUL","AGO","SEP","OCT","NOV","DIC")
        val parts = date.split("-")
        val day = parts[2]
        val month = months[parts[1].toInt() - 1]
        val year = parts[0]
        tvDate.text = "$day $month $year"
    }
}

class MatchViewHolder(view: View) : RecyclerView.ViewHolder(view) {
    private val tvHome: TextView  = view.findViewById(R.id.tvHomeTeam)
    private val tvAway: TextView  = view.findViewById(R.id.tvAwayTeam)
    private val tvScore: TextView = view.findViewById(R.id.tvScore)
    private val tvTime: TextView  = view.findViewById(R.id.tvTime)
    private val tvVenue: TextView = view.findViewById(R.id.tvVenue)
    private val tvGroup: TextView = view.findViewById(R.id.tvGroup)

    fun bind(match: Match) {
        tvHome.text  = match.homeTeam
        tvAway.text  = match.awayTeam
        tvGroup.text = match.group
        tvVenue.text = "${match.venue}, ${match.city}"

        when (match.status) {
            MatchStatus.SCHEDULED -> {
                tvScore.text = "VS"
                tvTime.text  = convertToEcuador(match.time)
            }
            MatchStatus.LIVE -> {
                tvScore.text = "${match.homeScore} - ${match.awayScore}"
                tvTime.text  = "🔴 EN VIVO"
            }
            MatchStatus.FINISHED -> {
                tvScore.text = "${match.homeScore} - ${match.awayScore}"
                tvTime.text  = "FIN"
            }
        }
    }

    // Convierte hora UTC a Ecuador (UTC-5)
    private fun convertToEcuador(utcTime: String): String {
        val parts = utcTime.split(":")
        var hour = parts[0].toInt() - 5  // Ecuador = UTC-5
        if (hour < 0) hour += 24
        return String.format("%02d:%02d", hour, parts[1].toInt())
    }
}