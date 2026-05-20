package com.example.smarttaskmanager.data.mapper

import com.example.smarttaskmanager.data.local.entity.CategoryEntity
import com.example.smarttaskmanager.domain.model.Category

fun CategoryEntity.toDomain(): Category {
    return Category(
        id = id,
        name = name
    )
}

fun Category.toEntity(): CategoryEntity {
    return CategoryEntity(
        id = id,
        name = name
    )
}