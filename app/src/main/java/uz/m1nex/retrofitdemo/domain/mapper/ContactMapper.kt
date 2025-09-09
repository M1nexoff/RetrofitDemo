package uz.m1nex.retrofitdemo.domain.mapper

import uz.m1nex.retrofitdemo.data.remote.model.ContactResponse
import uz.m1nex.retrofitdemo.domain.model.Contact

fun ContactResponse.toDomain() = Contact(
    id = id,
    name = name,
    surname = surname
)