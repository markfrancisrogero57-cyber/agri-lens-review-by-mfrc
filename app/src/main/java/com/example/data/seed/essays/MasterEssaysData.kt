package com.example.data.seed.essays

import com.example.data.model.SubjectFullEssay

object MasterEssaysData {
    val allEssays: List<SubjectFullEssay> = listOf(
        CropScienceEssay.essay,
        SoilScienceEssay.essay,
        CropProtectionEssay.essay,
        AnimalScienceEssay.essay,
        AgriEconomicsEssay.essay,
        AgriExtensionEssay.essay
    )

    val bySubjectId: Map<String, SubjectFullEssay> = allEssays.associateBy { it.subjectId }
}
