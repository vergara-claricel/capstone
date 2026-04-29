package com.example.eskolartest

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.app.ActivityCompat
import androidx.lifecycle.lifecycleScope
import com.example.eskolartest.databinding.FragmentQrScannerBinding
import com.journeyapps.barcodescanner.BarcodeCallback
import com.journeyapps.barcodescanner.BarcodeResult
import com.journeyapps.barcodescanner.DecoratedBarcodeView
import data.AttendanceLocal
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.launch
import java.sql.Time
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


class QrScanner : Fragment() {
    // TODO: Rename and change types of parameters


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_qr_scanner, container, false)
    }

    private var _binding: FragmentQrScannerBinding? = null
    private val binding get() = _binding!!
    private var activityId: Int = -1

    private lateinit var barcodeView: DecoratedBarcodeView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        _binding = FragmentQrScannerBinding.bind(view)
        barcodeView = binding.barcodeScanner
        startScanner()
        // get the activityid
        activityId = requireArguments().getInt("activity_id", -1)
        Log.d("gello", "$activityId")
        ActivityCompat.requestPermissions(
            requireActivity(),
            arrayOf(android.Manifest.permission.CAMERA),
            1001
        )
    }

    private fun showResultPopup(result: String, date:String, now: String, scanned_by: Int) {
        androidx.appcompat.app.AlertDialog.Builder(requireContext())
            .setTitle("QR Code Scanned")
            .setMessage(
                """
                Iskolar No.: $result
                
                Scanned At:
                $date
                $now
                Scanned By:
                Officer ID $scanned_by
                
                """.trimIndent()
                        )
            .setCancelable(false)
            .setPositiveButton("OK") { dialog, _ ->
                // save attendance data to db
                lifecycleScope.launch {
                    val db = InitializeDb().initializeDb()

                    val existing = db.from("attendance_record")
                        .select()
                        .decodeList<AttendanceLocal>()
                        .firstOrNull {
                            it.activityid == activityId &&
                                    it.scholar_id == result &&
                                    it.date == date
                        } // check if may record na sa db

                    // IF WALANG RECORD THEN PUT DATA
                    if(existing == null){
                        val record = AttendanceLocal(activityId, result, date, timein = now)
                       db.from("attendance_record").insert(record
                        ) {
                           select()
                       }.decodeSingle<AttendanceLocal>()
                    } else if (existing.timein != null && existing.timeout == null) {
                            // IF MAY TIME IN AND NO TIME OUT??
                            db.from("attendance_record").update(
                                {
                                    set("timeout", now)
                                    set("scanned_by", scanned_by)
                                    set("attendance_status", "present")
                                }
                            ) {
                                filter {
                                    eq("activityid", activityId)
                                    eq("scholar_id", result)
                                    eq("date", date)
                                }
                            }
                    }
                    dialog.dismiss()
                    barcodeView.resume()
                }
            }.show()
    }
    private fun startScanner() {

        barcodeView.decodeContinuous(object : BarcodeCallback {
            override fun barcodeResult(result: BarcodeResult?) {
                result?.let {
                    val scannedScholar = it.text
                    val date = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
                    val now = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())

                    // get userid in session
                    val sharedPref = requireContext().getSharedPreferences("user_session", 0)
                    val officerId = sharedPref.getString("user_id", null)
                    val scanned_by = officerId.toString().toInt()
                    barcodeView.pause()
                    // show popup
                    showResultPopup(scannedScholar,date, now, scanned_by)
                }
            }
            override fun possibleResultPoints(resultPoints: List<com.google.zxing.ResultPoint>) {}
        })
    }

    override fun onResume() {
        super.onResume()
        barcodeView.resume()
    }

    override fun onPause() {
        super.onPause()
        barcodeView.pause()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}