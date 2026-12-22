package com.donordekat.app.ui.admin

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.donordekat.app.R
import com.donordekat.app.databinding.ActivityListBinding
import com.donordekat.app.model.DonorRequest
import com.donordekat.app.ui.adapter.RequestAdapter
import com.donordekat.app.ui.detail.RequestDetailActivity
import com.donordekat.app.util.Constants
import com.donordekat.app.util.SessionHelper
import com.donordekat.app.data.LocalDb

/** Beranda admin: daftar permintaan donor yang perlu diverifikasi. */
class AdminActivity : AppCompatActivity() {

    private lateinit var binding: ActivityListBinding
    private lateinit var adapter: RequestAdapter
    private var pendengar: LocalDb.Pendaftaran? = null
    private var semuaPermintaan: List<DonorRequest> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = RequestAdapter { p ->
            startActivity(
                Intent(this, RequestDetailActivity::class.java)
                    .putExtra(Constants.EXTRA_REQUEST_ID, p.id)
            )
        }
        binding.rvDaftar.layoutManager = LinearLayoutManager(this)
        binding.rvDaftar.adapter = adapter

        binding.tvRingkasan.visibility = View.VISIBLE
        binding.chipGroupFilter.visibility = View.VISIBLE
        binding.chipGroupFilter.setOnCheckedStateChangeListener { _, _ -> terapkanFilter() }
    }

    override fun onStart() {
        super.onStart()
        pendengar = LocalDb.amati {
            semuaPermintaan = LocalDb.semuaPermintaan().sortedByDescending { it.createdAt }
            val menunggu = semuaPermintaan.count { it.status == Constants.STATUS_MENUNGGU }
            binding.tvRingkasan.text =
                "$menunggu permintaan menunggu verifikasi · total ${semuaPermintaan.size} permintaan"
            terapkanFilter()
        }
    }

    override fun onStop() {
        super.onStop()
        pendengar?.remove()
    }

    private fun terapkanFilter() {
        val hasil = when (binding.chipGroupFilter.checkedChipId) {
            R.id.chipMenunggu -> semuaPermintaan.filter { it.status == Constants.STATUS_MENUNGGU }
            R.id.chipAktif -> semuaPermintaan.filter { it.status == Constants.STATUS_DISETUJUI }
            R.id.chipSelesai -> semuaPermintaan.filter {
                it.status in listOf(Constants.STATUS_TERPENUHI, Constants.STATUS_DITUTUP, Constants.STATUS_DITOLAK)
            }
            else -> semuaPermintaan
        }
        adapter.submit(hasil)
        binding.tvKosong.text = "Tidak ada permintaan pada kategori ini."
        binding.tvKosong.visibility = if (hasil.isEmpty()) View.VISIBLE else View.GONE
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_admin, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.menu_keluar) {
            SessionHelper.logout(this)
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
