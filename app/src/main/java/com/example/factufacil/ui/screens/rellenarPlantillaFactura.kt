package com.example.factufacil.ui.screens

import android.R.attr.font
import android.content.Context
import android.content.Intent
import android.util.Log
import android.util.Log.e
import androidx.core.content.FileProvider
import com.tom_roush.pdfbox.android.PDFBoxResourceLoader
import com.tom_roush.pdfbox.pdmodel.PDDocument
import java.io.File
import android.net.Uri
import android.widget.Toast
import com.example.factufacil.model.Cliente


fun rellenarPlantillaFactura(
    context: Context,
    nfactura: String,
    fecha: String,
    concepto: String,
    importe: String,
    iva: String,
    total: String,
    cliente: String
){
    try{

        Log.d("PDF_DEBUG", "Iniciando proceso de PDF...")

        PDFBoxResourceLoader.init(context)

        context.assets.list("")?.forEach { Log.d("PDF_DEBUG", "Asset: $it") }

        context.assets.open("formulario_alquiler.pdf").use { inputStream ->
            val document = PDDocument.load(inputStream)
            val acroForm = document.documentCatalog.acroForm

            if (acroForm != null) {
                // Imprimir los nombres reales de los campos (para diagnóstico)
                acroForm.fields.forEach { field ->
                    Log.d("PDF_FIELD", "Campo: ${field.fullyQualifiedName} - Tipo: ${field.javaClass.simpleName}")
                }

                //Mapeamos y rellenamos los campos asignándoles el estilo
                val campos = listOf("nfactura", "fecha", "cliente", "concepto", "importe", "iva", "total")
                val valores = listOf(nfactura, fecha, cliente, concepto, importe, iva, total)

                for (i in campos.indices) {
                    val field = acroForm.getField(campos[i])
                    if (field != null) {
                        field.setValue(valores[i])
                    }else {
                        Log.w("PDF_DEBUG", "Campo no encontrado: ${campos[i]}")
                    }
                }

                // 5. OBLIGATORIO Y COMPATIBLE: Forzar a refrescar los gráficos del PDF en Android
                // Esto reemplaza al 'constructAppearances()' fallido y dibuja los textos en pantalla.
                try {
                    acroForm.refreshAppearances()
                } catch (e: Exception) {
                    e.printStackTrace()
                }

                // 6. Fusionamos permanentemente los textos con la plantilla
                acroForm.flatten()
            }

            // Guardar en el almacenamiento temporal interno
            val pdfResultante = File(context.cacheDir, "factura_emitida.pdf")
            document.save(pdfResultante)
            document.close()

            // Compartir y abrir mediante FileProvider
            val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", pdfResultante)
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, "application/pdf")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(Intent.createChooser(intent, "Ver Factura"))
        }

    }catch (e: Exception) {
        e.printStackTrace()
        Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_LONG).show()
        return
    }
}


//FACTURA VESTUARIO
fun rellenarPlantillaFacturaVestuario(
    context: Context,
    nfactura: String,
    fecha: String,
    concepto: String,
    importe: String,
    iva: String,
    irpf: String,
    total: String,
    cliente: String
){
    try{

        Log.d("PDF_DEBUG", "Iniciando proceso de PDF...")

        PDFBoxResourceLoader.init(context)

        context.assets.list("")?.forEach { Log.d("PDF_DEBUG", "Asset: $it") }

        context.assets.open("formulario_Vestuario.pdf").use { inputStream ->
            val document = PDDocument.load(inputStream)
            val acroForm = document.documentCatalog.acroForm

            if (acroForm != null) {
                // Imprimir los nombres reales de los campos (para diagnóstico)
                acroForm.fields.forEach { field ->
                    Log.d("PDF_FIELD", "Campo: ${field.fullyQualifiedName} - Tipo: ${field.javaClass.simpleName}")
                }

                //Mapeamos y rellenamos los campos asignándoles el estilo
                val campos = listOf("nfactura", "fecha", "cliente", "concepto", "importe", "iva", "irpf", "total")
                val valores = listOf(nfactura, fecha, cliente, concepto, importe, iva, irpf, total)

                for (i in campos.indices) {
                    val field = acroForm.getField(campos[i])
                    if (field != null) {
                        field.setValue(valores[i])
                    }else {
                        Log.w("PDF_DEBUG", "Campo no encontrado: ${campos[i]}")
                    }
                }

                // 5. OBLIGATORIO Y COMPATIBLE: Forzar a refrescar los gráficos del PDF en Android
                // Esto reemplaza al 'constructAppearances()' fallido y dibuja los textos en pantalla.
                try {
                    acroForm.refreshAppearances()
                } catch (e: Exception) {
                    e.printStackTrace()
                }

                // 6. Fusionamos permanentemente los textos con la plantilla
                acroForm.flatten()
            }

            // Guardar en el almacenamiento temporal interno
            val pdfResultante = File(context.cacheDir, "factura_emitida.pdf")
            document.save(pdfResultante)
            document.close()

            // Compartir y abrir mediante FileProvider
            val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", pdfResultante)
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, "application/pdf")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(Intent.createChooser(intent, "Ver Factura"))
        }

    }catch (e: Exception) {
        e.printStackTrace()
        Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_LONG).show()
        return
    }
}