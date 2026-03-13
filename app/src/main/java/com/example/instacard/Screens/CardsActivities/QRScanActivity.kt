//package com.example.instacard.Screens.CardsActivities
//
//import android.os.Bundle
//import com.journeyapps.barcodescanner.CaptureActivity
//
//class QRScanActivity : CaptureActivity()

package com.example.instacard.Screens.CardsActivities

import android.Manifest
import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import android.view.animation.LinearInterpolator
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.platform.LocalContext
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.example.instacard.R
import com.google.zxing.BinaryBitmap
import com.google.zxing.MultiFormatReader
import com.google.zxing.NotFoundException
import com.google.zxing.RGBLuminanceSource
import com.google.zxing.common.HybridBinarizer
import com.google.zxing.integration.android.IntentIntegrator
import com.journeyapps.barcodescanner.DecoratedBarcodeView

class QRScanActivity : AppCompatActivity() {

    private lateinit var barcodeView: DecoratedBarcodeView
    private lateinit var btnFlash: ImageButton
    private lateinit var btnGallery: ImageButton
    private lateinit var txtFlash: TextView
    private lateinit var scanLine: View

    val context = this

    private var isFlashOn = false
    private var scanAnimator: ObjectAnimator? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_qr_scan)

        barcodeView = findViewById(R.id.barcode_scanner)
        btnGallery = findViewById(R.id.btnGallery)
        btnFlash = findViewById(R.id.btnFlash)
        txtFlash = findViewById(R.id.txtFlash)
        scanLine = findViewById(R.id.scanLine)

        btnGallery.setOnClickListener {
            //galleryLauncher.launch("image/*")

            val intent = Intent(this, EnterAmtActivity::class.java)
            startActivity(intent)
        }

        btnFlash.setOnClickListener {
            toggleFlash()
        }

        checkCameraPermission()
    }

    // ✅ CAMERA PERMISSION
    private fun checkCameraPermission() {
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            startScanner()
        } else {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.CAMERA),
                100
            )
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        if (requestCode == 100 && grantResults.isNotEmpty()
            && grantResults[0] == PackageManager.PERMISSION_GRANTED
        ) {
            startScanner()
        }
    }


    // ✅ START SCANNER
    private fun startScanner() {

        barcodeView.decodeContinuous { result ->
            result.text?.let { qrText ->

                barcodeView.pause()  // stop scanning

                Toast.makeText(this, qrText, Toast.LENGTH_LONG).show()

                // You can pass result to another activity here
            }
        }

        barcodeView.resume()
        startScanAnimation()
    }

    // ✅ LIFECYCLE
    override fun onResume() {
        super.onResume()
        barcodeView.resume()
    }

    override fun onPause() {
        super.onPause()
        barcodeView.pause()
    }

    // ✅ FLASH TOGGLE
    private fun toggleFlash() {

        isFlashOn = !isFlashOn

        if (isFlashOn) {
            barcodeView.setTorchOn()
            btnFlash.setImageResource(R.drawable.baseline_flashlight_on_24)
            txtFlash.text = "Flash On"
        } else {
            barcodeView.setTorchOff()
            btnFlash.setImageResource(R.drawable.baseline_flashlight_off_24)
            txtFlash.text = "Flash Off"
        }
    }

    // ✅ PERFECT SCAN ANIMATION (Dynamic height)
    private fun startScanAnimation() {

        scanLine.post {

            val parentHeight = findViewById<View>(R.id.scanBox).height

            scanAnimator = ObjectAnimator.ofFloat(
                scanLine,
                "translationY",
                -parentHeight / 2f,
                parentHeight / 2f
            )

            scanAnimator?.apply {
                duration = 1500
                repeatCount = ValueAnimator.INFINITE
                repeatMode = ValueAnimator.REVERSE
                interpolator = LinearInterpolator()
                start()
            }
        }
    }

    override fun onDestroy() {
        scanAnimator?.cancel()
        super.onDestroy()
    }

    //-------Gallery
    private val galleryLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->

            uri?.let {
                try {
                    val bitmap = MediaStore.Images.Media.getBitmap(contentResolver, it)
                    decodeQRFromBitmap(bitmap)
                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(this, "Failed to read image", Toast.LENGTH_SHORT).show()
                }
            }
        }
    //-----------------
    private fun decodeQRFromBitmap(bitmap: Bitmap) {

        val intArray = IntArray(bitmap.width * bitmap.height)
        bitmap.getPixels(
            intArray,
            0,
            bitmap.width,
            0,
            0,
            bitmap.width,
            bitmap.height
        )

        val source = RGBLuminanceSource(bitmap.width, bitmap.height, intArray)
        val binaryBitmap = BinaryBitmap(HybridBinarizer(source))

        try {
            val result = MultiFormatReader().decode(binaryBitmap)

            Toast.makeText(this, result.text, Toast.LENGTH_LONG).show()

        } catch (e: NotFoundException) {
            Toast.makeText(this, "No QR code found", Toast.LENGTH_SHORT).show()
        }
    }


}

