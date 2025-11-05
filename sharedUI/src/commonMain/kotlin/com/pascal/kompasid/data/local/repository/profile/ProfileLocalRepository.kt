package com.pascal.kompasid.data.local.repository.profile

import com.pascal.kompasid.data.local.entity.ProfileEntity

interface ProfileLocalRepository {
    suspend fun getProfileById(id: Long): ProfileEntity?
    suspend fun getAllProfiles(): List<ProfileEntity>
    suspend fun deleteProfileById(item: ProfileEntity)
    suspend fun insertProfile(item: ProfileEntity)
}