package com.example.util

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import androidx.core.content.FileProvider
import com.example.data.model.Lesson
import com.example.data.model.Subject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

data class ExportedPdfInfo(
    val fileName: String,
    val filePath: String,
    val fileSizeBytes: Long
)

object PdfExporter {

    suspend fun exportSubjectPdf(
        context: Context,
        subject: Subject,
        lessons: List<Lesson>
    ): Result<ExportedPdfInfo> = withContext(Dispatchers.IO) {
        runCatching {
            val pdfDir = File(context.filesDir, "pdfs").apply { mkdirs() }
            val safeName = "AgriLens_${subject.id}.pdf"
            val outFile = File(pdfDir, safeName)

            val doc = PdfDocument()
            val pageWidth = 595 // A4 points
            val pageHeight = 842
            val margin = 46f
            val contentWidth = pageWidth - margin * 2

            val headerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.rgb(61, 85, 22)
                textSize = 20f
                typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)
            }
            val subHeaderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.rgb(160, 112, 16)
                textSize = 11f
                typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
            }
            val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.rgb(30, 36, 24)
                textSize = 14f
                typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
            }
            val labelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.rgb(79, 119, 33)
                textSize = 10f
                typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
            }
            val bodyPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.rgb(42, 46, 38)
                textSize = 10.5f
                typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
            }
            val rulePaint = Paint().apply {
                color = Color.rgb(210, 214, 195)
                strokeWidth = 1f
            }

            var pageNum = 1
            var page = doc.startPage(PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNum).create())
            var canvas = page.canvas
            var y = margin + 20f

            fun newPageIfNeeded(neededHeight: Float) {
                if (y + neededHeight > pageHeight - margin - 24f) {
                    canvas.drawText("Agri Lens Review By MFRC — Page $pageNum", margin, pageHeight - 24f, subHeaderPaint)
                    doc.finishPage(page)
                    pageNum++
                    page = doc.startPage(PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNum).create())
                    canvas = page.canvas
                    y = margin + 12f
                }
            }

            fun drawWrapped(text: String, paint: Paint, lineHeight: Float = 15f) {
                val paragraphs = text.split("\n")
                for (para in paragraphs) {
                    if (para.isBlank()) {
                        y += 8f
                        continue
                    }
                    val words = para.split(" ")
                    var line = ""
                    for (word in words) {
                        val candidate = if (line.isEmpty()) word else "$line $word"
                        if (paint.measureText(candidate) > contentWidth) {
                            newPageIfNeeded(lineHeight)
                            canvas.drawText(line, margin, y, paint)
                            y += lineHeight
                            line = word
                        } else {
                            line = candidate
                        }
                    }
                    if (line.isNotEmpty()) {
                        newPageIfNeeded(lineHeight)
                        canvas.drawText(line, margin, y, paint)
                        y += lineHeight
                    }
                }
            }

            // Cover Masthead
            canvas.drawText("AGRI LENS REVIEW BY MFRC", margin, y, subHeaderPaint)
            y += 24f
            canvas.drawText(subject.titleEn, margin, y, headerPaint)
            y += 18f
            drawWrapped("Board Exam Weight: ${subject.weightPercent}%  |  ${subject.descriptionEn}", bodyPaint, 14f)
            y += 8f
            canvas.drawLine(margin, y, pageWidth - margin, y, rulePaint)
            y += 18f

            lessons.forEach { lesson ->
                newPageIfNeeded(60f)
                canvas.drawText("LESSON ${lesson.order}: ${lesson.titleEn}", margin, y, titlePaint)
                y += 16f

                canvas.drawText("SHORT SUMMARY", margin, y, labelPaint)
                y += 14f
                drawWrapped(lesson.shortNotesEn, bodyPaint)
                y += 6f

                canvas.drawText("STEP-BY-STEP GUIDE", margin, y, labelPaint)
                y += 14f
                lesson.stepByStepGuide.forEach { step -> drawWrapped("• $step", bodyPaint, 14f) }
                y += 6f

                canvas.drawText("DETAILED LECTURE NOTES", margin, y, labelPaint)
                y += 14f
                drawWrapped(lesson.detailedLecture, bodyPaint, 14f)
                y += 6f

                canvas.drawText("KEY TERMS: ${lesson.keyTerms.joinToString(", ")}", margin, y, labelPaint)
                y += 14f
                canvas.drawLine(margin, y, pageWidth - margin, y, rulePaint)
                y += 20f
            }

            canvas.drawText("Created by Mark Francis Rogero Cosme, RAgr • Free Offline Review Booklet — Page $pageNum", margin, pageHeight - 24f, subHeaderPaint)
            doc.finishPage(page)

            FileOutputStream(outFile).use { stream ->
                doc.writeTo(stream)
            }
            doc.close()

            ExportedPdfInfo(
                fileName = safeName,
                filePath = outFile.absolutePath,
                fileSizeBytes = outFile.length()
            )
        }
    }

    fun sharePdf(context: Context, filePath: String, title: String) {
        val file = File(filePath)
        if (!file.exists()) return
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "application/pdf"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, "Agri Lens Review - $title")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, "Open or Share Study PDF"))
    }
}
